package mf;

/* loaded from: classes12.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f304644d;

    /* renamed from: e */
    public final /* synthetic */ int f304645e;

    /* renamed from: f */
    public final /* synthetic */ int f304646f;

    public d(f fVar, int i16, int i17) {
        this.f304644d = fVar;
        this.f304645e = i16;
        this.f304646f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        f fVar = this.f304644d;
        fVar.getClass();
        int i17 = this.f304645e;
        if (i17 < 0 || (i16 = this.f304646f) < 0 || i17 > i16) {
            return;
        }
        try {
            fVar.f304657w.setSelection(i17, i16);
        } catch (Exception unused) {
        }
    }
}
