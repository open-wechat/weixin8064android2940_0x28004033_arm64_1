package rz0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class s0 extends ht4.y0 {

    /* renamed from: d */
    public final /* synthetic */ t0 f351006d;

    public s0(t0 t0Var) {
        this.f351006d = t0Var;
    }

    @Override // ht4.y0
    public boolean f() {
        t0 t0Var = this.f351006d;
        ht4.i0 i0Var = t0Var.f351015d;
        if (i0Var != null && !i0Var.m()) {
            return true;
        }
        Object[] objArr = new Object[1];
        ht4.i0 i0Var2 = t0Var.f351015d;
        objArr[0] = i0Var2 == null ? "null" : Boolean.valueOf(i0Var2.m());
        m2.s("MicroMsg.GoogleContact.GoogleFriendUI", "shouldProcessEvent db is close :%s", objArr);
        return false;
    }
}
