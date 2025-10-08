package dv0;

/* loaded from: classes11.dex */
public class f0 implements com.tencent.mm.modelbase.u0 {
    public f0(i0 i0Var) {
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetPushSync", "NetSceneNotifyData onSceneEnd: %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        n1Var.setHasCallbackToQueue(true);
    }
}
