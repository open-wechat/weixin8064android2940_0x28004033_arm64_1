package kg3;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMNeat7extView;
import rg0.j1;
import wq4.a21;
import wq4.j5;
import wq4.jp1;
import yy0.t1;

/* loaded from: classes13.dex */
public final class v0 implements s00.u0 {

    /* renamed from: a */
    public final /* synthetic */ x0 f289379a;

    /* renamed from: b */
    public final /* synthetic */ j5 f289380b;

    /* renamed from: c */
    public final /* synthetic */ String f289381c;

    public v0(x0 x0Var, j5 j5Var, String str) {
        this.f289379a = x0Var;
        this.f289380b = j5Var;
        this.f289381c = str;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) throws Exception {
        x0 x0Var = this.f289379a;
        if (j16 == 0) {
            m2.j(x0Var.f289387f, "query fail, liveId = 0", null);
        }
        j5 j5Var = this.f289380b;
        if (!j5Var.f402087f.equals(x0Var.f289389h.getTag(R.id.bph))) {
            m2.j(x0Var.f289387f, "recycled", null);
            return;
        }
        String strValueOf = "";
        if (obj != null && (obj instanceof a21)) {
            a21 a21Var = (a21) obj;
            if (!t1.b(a21Var.getString(4))) {
                strValueOf = String.valueOf(a21Var.getString(4));
            }
        }
        if (t1.b(strValueOf)) {
            x0Var.f289390i.setVisibility(8);
        } else {
            x0Var.f289390i.setVisibility(0);
            x0Var.f289390i.setText(strValueOf);
        }
        if (obj == null || !(obj instanceof a21)) {
            return;
        }
        a21 a21Var2 = (a21) obj;
        if (((jp1) a21Var2.getCustom(1)) != null) {
            ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).H(j5Var.f402087f, (jp1) a21Var2.getCustom(1));
            xi1.h hVar = xi1.h.f423997a;
            jp1 jp1Var = (jp1) a21Var2.getCustom(1);
            MMNeat7extView mMNeat7extView = x0Var.f289389h;
            kotlin.jvm.internal.o.f(mMNeat7extView, "<get-leftTextTv>(...)");
            hVar.k(jp1Var, mMNeat7extView, this.f289381c);
        }
    }
}
