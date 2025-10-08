package od2;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.th1;

/* loaded from: classes3.dex */
public final class z5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderContact f318760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f5 f318761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f6 f318762f;

    public z5(FinderContact finderContact, f5 f5Var, f6 f6Var) {
        this.f318760d = finderContact;
        this.f318761e = f5Var;
        this.f318762f = f6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$setAvatar$clickToOpenSwitchRolePanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        FinderContact finderContact = this.f318760d;
        String username = finderContact != null ? finderContact.getUsername() : null;
        f5 f5Var = this.f318761e;
        th1 th1Var = f5Var.f318127a;
        p0Var.Ke(5, (24 & 2) != 0 ? null : username, (24 & 4) != 0 ? null : th1Var != null ? Integer.valueOf(th1Var.getInteger(7)) : null, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        f6.v(this.f318762f, f5Var);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveMemberLinearAdapter$setAvatar$clickToOpenSwitchRolePanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
