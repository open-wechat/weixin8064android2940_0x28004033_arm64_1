package ho1;

/* loaded from: classes7.dex */
public final class m0 implements com.tencent.mm.modelbase.j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        dw0.w0 w0VarJ;
        long j16;
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof oh3.l0) {
                j16 = ((oh3.l0) n1Var).f319741m;
            } else if (n1Var instanceof com.tencent.mm.modelimage.c1) {
                j16 = ((com.tencent.mm.modelimage.c1) n1Var).f66835q;
            } else if (n1Var instanceof aw0.p0) {
                j16 = ((aw0.p0) n1Var).f9870m.f9977n;
            } else if (!(n1Var instanceof dw0.l) || (w0VarJ = dw0.x0.j(((dw0.l) n1Var).f216664f)) == null) {
                return;
            } else {
                j16 = w0VarJ.f216745m;
            }
            vl1.x.f384279a.p(j16);
            vl1.x.f384289k = System.currentTimeMillis();
        }
    }
}
