package jm3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.ringtone.uic.y1;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes9.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f281286d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f281287e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f281288f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMAnimateView f281289g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c0 f281290h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f281291i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f281292m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f281293n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ y1 f281294o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ cm3.i f281295p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c0 f281296q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f281297r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f281298s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f281299t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f281300u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ String f281301v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ boolean f281302w;

    public l(di5.l lVar, h0 h0Var, boolean z16, MMAnimateView mMAnimateView, c0 c0Var, View view, Context context, View view2, y1 y1Var, cm3.i iVar, c0 c0Var2, long j16, int i16, String str, boolean z17, String str2, boolean z18) {
        this.f281286d = lVar;
        this.f281287e = h0Var;
        this.f281288f = z16;
        this.f281289g = mMAnimateView;
        this.f281290h = c0Var;
        this.f281291i = view;
        this.f281292m = context;
        this.f281293n = view2;
        this.f281294o = y1Var;
        this.f281295p = iVar;
        this.f281296q = c0Var2;
        this.f281297r = j16;
        this.f281298s = i16;
        this.f281299t = str;
        this.f281300u = z17;
        this.f281301v = str2;
        this.f281302w = z18;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f281286d;
        if (lVar != null) {
            lVar.invoke(this.f281287e.f292782d);
        }
        if (!this.f281288f) {
            ie0.a.h(this, "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        MMAnimateView mMAnimateView = this.f281289g;
        mMAnimateView.y();
        c0 c0Var = this.f281290h;
        boolean z17 = c0Var.f292771d;
        View view2 = this.f281293n;
        Context context = this.f281292m;
        View view3 = this.f281291i;
        if (z17) {
            str = "(Landroid/view/View;)V";
            z16 = false;
            view3.setBackground(context.getDrawable(R.drawable.axo));
            mMAnimateView.setVisibility(8);
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            view3.setBackground(context.getDrawable(R.drawable.axn));
            mMAnimateView.setVisibility(0);
            if (view2 == null) {
                str = "(Landroid/view/View;)V";
                z16 = false;
            } else {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                str = "(Landroid/view/View;)V";
                z16 = false;
                ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$6", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            mMAnimateView.x();
        }
        y1 y1Var = this.f281294o;
        cm3.i iVar = this.f281295p;
        if (y1Var != null) {
            y1Var.a(iVar, 0L, !c0Var.f292771d);
        }
        c0Var.f292771d = !c0Var.f292771d;
        String strD = iVar.d();
        long jC = iVar.c();
        boolean z18 = this.f281296q.f292771d;
        boolean z19 = y1Var != null ? y1Var.f149217b.f424743s : z16;
        long j16 = this.f281297r;
        int i16 = this.f281298s;
        String str2 = this.f281299t;
        dm3.a.d(strD, jC, j16, 3L, i16, (64 & 32) != 0 ? "" : str2, (64 & 64) != 0 ? false : false, (64 & 128) != 0 ? false : z18, (64 & 256) != 0 ? "" : str2, (64 & 512) != 0 ? false : this.f281300u, (64 & 1024) != 0 ? false : z19, (64 & 2048) != 0 ? "" : this.f281301v, (64 & 4096) != 0 ? false : this.f281302w);
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/widget/RingtoneHalfBottomDialog$showRingtoneSettingHalfUI$1$6", "android/view/View$OnClickListener", "onClick", str);
    }
}
