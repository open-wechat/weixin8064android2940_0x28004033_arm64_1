package wm2;

import android.os.Bundle;
import android.view.View;
import b32.k1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.view.FinderChooseNewsView;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class y0 implements k1 {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f393670d;

    /* renamed from: e, reason: collision with root package name */
    public Bundle f393671e;

    /* renamed from: f, reason: collision with root package name */
    public final FinderChooseNewsView f393672f;

    /* renamed from: g, reason: collision with root package name */
    public int f393673g;

    public y0(MMActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f393670d = activity;
        View viewFindViewById = activity.findViewById(R.id.buf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f393672f = (FinderChooseNewsView) viewFindViewById;
    }

    @Override // b32.k1
    public void L0(q12.b account) {
        kotlin.jvm.internal.o.g(account, "account");
        a();
    }

    public final void a() {
        MMActivity mMActivity = this.f393670d;
        View viewFindViewById = mMActivity.findViewById(R.id.bue);
        k12.b bVar = k12.b.f285577e;
        q12.b bVarT = k12.a.T(bVar, np2.c.e(mMActivity), false, 2, null);
        boolean z16 = ((((bVarT != null ? bVarT.field_extFlag : 0) & 8192) != 0) || ((Number) ((o32.g) ((oh5.n) c70.f119447d).getValue()).p()).intValue() == 1) && this.f393673g == 0;
        int i16 = z16 ? 0 : 8;
        FinderChooseNewsView finderChooseNewsView = this.f393672f;
        finderChooseNewsView.setVisibility(i16);
        int i17 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/upload/postui/postwidget/FinderSetNewsFeedWidget", "refresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/upload/postui/postwidget/FinderSetNewsFeedWidget", "refresh", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        q12.b bVarT2 = k12.a.T(bVar, np2.c.e(mMActivity), false, 2, null);
        if ((((bVarT2 != null ? bVarT2.field_extFlag : 0) & 8192) != 0) && finderChooseNewsView.a()) {
            Bundle bundle = this.f393671e;
            if (bundle != null) {
                bundle.putInt("KEY_POST_OBJECT_TYPE", 1);
                return;
            }
            return;
        }
        Bundle bundle2 = this.f393671e;
        if (bundle2 != null) {
            bundle2.putInt("KEY_POST_OBJECT_TYPE", 0);
        }
    }
}
