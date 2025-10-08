package tf3;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import nt0.d1;
import tw4.e1;
import tw4.u7;

/* loaded from: classes7.dex */
public class t extends lo.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f364281d;

    public t(a0 a0Var) {
        this.f364281d = a0Var;
    }

    @Override // nt0.d1
    public void a(int i16, int i17, String str, d1 d1Var) {
        lo.c cVar = (lo.c) d1Var;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        boolean z16 = x8.f182599a;
        objArr[2] = str == null ? "" : str;
        objArr[3] = cVar != null ? Integer.valueOf(cVar.f298863a) : "null";
        m2.j("MicroMsg.ProfileMenuManager", "moveInBlackList errType:%s errCode:%s errMsg:%s ret:%s", objArr);
        int i18 = this.f298863a;
        a0 a0Var = this.f364281d;
        if (i18 == 0) {
            a0Var.f364244e.r3();
            lo.b.b(a0Var.f364244e);
            u7.makeText(a0Var.f364243d, R.string.hmp, 1).show();
            return;
        }
        a0Var.f364244e.H2();
        lo.b.a(a0Var.f364244e);
        String str2 = x8.K0(this.f298864b) ? "" : this.f298864b;
        boolean zK0 = x8.K0(this.f298865c);
        MMActivity mMActivity = a0Var.f364243d;
        if (!zK0) {
            str = this.f298865c;
        } else if (x8.K0(str)) {
            str = mMActivity.getString(R.string.hmo);
        }
        e1.x(mMActivity, str, str2, mMActivity.getString(R.string.l_e), new s(this));
        a0.a(a0Var);
    }
}
