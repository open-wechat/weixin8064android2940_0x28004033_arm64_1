package vn;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes8.dex */
public class h0 extends r0 {

    /* renamed from: d, reason: collision with root package name */
    public final q0 f384827d;

    public h0(q0 q0Var) {
        super(q0Var);
        this.f384827d = new s0(CdnLogic.kAppTypeFestivalVideo);
    }

    @Override // vn.r0
    public String b() {
        String strA = this.f384827d.a("1234567890ABCDEF");
        if ("1234567890ABCDEF".equals(strA)) {
            return null;
        }
        x0.a(1064, 0, 1, true);
        return strA;
    }

    @Override // vn.r0
    public void c() {
    }

    @Override // vn.r0
    public void d() {
        x0.a(1064, 3, 1, true);
    }
}
