package u75;

/* loaded from: classes13.dex */
public final class q5 extends com.tencent.mm.network.r0 {
    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        z75.u uVar = z75.u.f442664a;
        int iF = uVar.f();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "onNetworkChange: " + iF, null);
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.s(de4.b0.a(iF), wk5.i0.k(uVar.e()), p5.f371123a);
    }
}
