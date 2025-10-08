package sh1;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class w4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f356431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f356432e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356433f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f356434g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(boolean z16, int i16, SelectPackageUI selectPackageUI, long j16) {
        super(0);
        this.f356431d = z16;
        this.f356432e = i16;
        this.f356433f = selectPackageUI;
        this.f356434g = j16;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f356431d;
        int i16 = this.f356432e;
        long j16 = this.f356434g;
        SelectPackageUI selectPackageUI = this.f356433f;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "Delete backup record complete for pkgId=" + j16 + ", errorCode=" + i16, null);
            if (i16 != 0) {
                int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(selectPackageUI);
                b4Var.b(R.raw.exclamation_mark_circle_regular);
                b4Var.d(R.string.f48661my4);
                b4Var.c();
            }
        } else if (i16 == 0 || i16 == -2) {
            Iterator it = selectPackageUI.f87451i.f356291e.iterator();
            int i18 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i18 = -1;
                    break;
                }
                if (((com.tencent.wechat.aff.affroam.g) it.next()).f202440d == j16) {
                    break;
                }
                i18++;
            }
            if (i18 == -1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectPackageUI", "Fail to get position by pkgId=" + j16, null);
            } else {
                RecyclerView recyclerView = selectPackageUI.f87449g;
                if (recyclerView == null) {
                    kotlin.jvm.internal.o.o("packageRecyclerView");
                    throw null;
                }
                androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(i18);
                if (h3VarO0 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectPackageUI", "Fail to get viewHolder by position=" + i18 + ", pkgId=" + j16, null);
                    k4 k4Var = selectPackageUI.f87451i;
                    k4Var.x(j16);
                    if (k4Var.getItemCount() == 0) {
                        SelectPackageUI.Q6(selectPackageUI, true);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "start delete animation for pkgId=" + j16, null);
                    View itemView = h3VarO0.itemView;
                    kotlin.jvm.internal.o.f(itemView, "itemView");
                    v4 v4Var = new v4(j16, h3VarO0, selectPackageUI);
                    int i19 = itemView.getLayoutParams().height;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(itemView, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/AnimUtils", "animCollapseGone", "(Landroid/view/View;JLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    itemView.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(itemView, "com/tencent/mm/plugin/backup/roambackup/ui/anim/AnimUtils", "animCollapseGone", "(Landroid/view/View;JLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(itemView.getHeight(), 0);
                    valueAnimatorOfInt.addUpdateListener(new oh1.a(itemView));
                    valueAnimatorOfInt.addListener(new oh1.b(itemView, i19, v4Var));
                    valueAnimatorOfInt.setDuration(600L);
                    valueAnimatorOfInt.start();
                }
            }
        } else {
            int i26 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(selectPackageUI);
            b4Var2.b(R.raw.exclamation_mark_circle_regular);
            b4Var2.d(R.string.f48661my4);
            b4Var2.c();
        }
        return oh5.f0.f319900a;
    }
}
