package nz4;

import com.tencent.mm.storage.i8;
import r53.i3;

/* loaded from: classes13.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f315631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f315632e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f315633f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f315634g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(i0 i0Var, int i16, int i17, String str) {
        super(0);
        this.f315631d = i0Var;
        this.f315632e = i16;
        this.f315633f = i17;
        this.f315634g = str;
    }

    @Override // di5.a
    public Object invoke() {
        i0 i0Var = this.f315631d;
        Long lM3 = i0Var.M3();
        i8 i8VarN3 = i0Var.N3();
        if (lM3 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "msgId is null", null);
        } else {
            int i16 = this.f315633f;
            if (i16 != 0 && vs4.c.a()) {
                co.a.makeText(i0Var.getActivity(), "errCode[" + i16 + ']', 0).show();
            }
            if ((i16 == -5103087 || i16 == -5103059 || i16 == -5103017) && i8VarN3 != null) {
                ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(i8VarN3, i0Var.J3(), 4, true);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(i8VarN3.getMsgId(), i8VarN3, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "msgId:%s fail, errCode:%s", lM3, Integer.valueOf(i16));
            }
            if (i16 == -5103059) {
                ft4.f fVarD3 = i0Var.D3();
                if (fVarD3 != null) {
                    fVarD3.v(new jy4.b());
                }
            } else {
                i0Var.R3(false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FileDownLoadUIC", "dealFailMsg msgId:%s fail, errCode:%s, errMsg:%s, errType:%s", lM3, Integer.valueOf(i16), this.f315634g, Integer.valueOf(this.f315632e));
            }
        }
        return oh5.f0.f319900a;
    }
}
