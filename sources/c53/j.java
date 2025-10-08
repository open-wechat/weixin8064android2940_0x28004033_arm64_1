package c53;

/* loaded from: classes3.dex */
public final class j implements oq3.e {

    /* renamed from: d */
    public final /* synthetic */ l f19668d;

    public j(l lVar) {
        this.f19668d = lVar;
    }

    @Override // oq3.e
    public void a(int i16) {
        l lVar = this.f19668d;
        m mVar = (m) lVar.f(m.class);
        if (mVar != null) {
            int i17 = i16 * 1000;
            s sVar = (s) mVar;
            sVar.K("onSeekEnd: " + i17, new Object[0]);
            f53.a aVar = sVar.f19687q;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            f53.i iVar = (f53.i) aVar;
            iVar.f226000b.a(i17, true);
            iVar.g(f53.c.f225989e);
        }
        lVar.T(true);
    }

    @Override // oq3.e
    public void b() {
        l lVar = this.f19668d;
        lVar.T(false);
    }

    @Override // oq3.e
    public void d(int i16) {
        m mVar = (m) this.f19668d.f(m.class);
        if (mVar != null) {
            int i17 = i16 * 1000;
            s sVar = (s) mVar;
            sVar.I("onSeeking: " + i17, new Object[0]);
            f53.a aVar = sVar.f19687q;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            if (((f53.i) aVar).f226000b.isPlaying()) {
                f53.a aVar2 = sVar.f19687q;
                if (aVar2 == null) {
                    kotlin.jvm.internal.o.o("controller");
                    throw null;
                }
                ((f53.i) aVar2).d();
            }
            f53.a aVar3 = sVar.f19687q;
            if (aVar3 == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            ((f53.i) aVar3).f226000b.a(i17, false);
        }
    }
}
