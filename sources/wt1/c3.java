package wt1;

/* loaded from: classes.dex */
public class c3 implements com.tencent.mm.modelbase.j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EmojiFeatureService", "received onSceneEnd when account was not ready, errType %d,errCode %d,errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "errType %d,errCode %d,errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var instanceof du1.y) {
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).ya(i16, i17);
        }
    }
}
