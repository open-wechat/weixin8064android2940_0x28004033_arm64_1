package ol0;

/* loaded from: classes11.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f320422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f320423e;

    public d(boolean z16, int i16) {
        this.f320422d = z16;
        this.f320423e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f320422d;
        int i16 = this.f320423e;
        c cVar = f.f320425a;
        if (cVar != null) {
            c.a(cVar, z16, i16, null, 4, null);
        }
        c cVar2 = f.f320426b;
        if (cVar2 != null) {
            c.a(cVar2, z16, i16, null, 4, null);
        }
        c cVar3 = f.f320427c;
        if (cVar3 != null) {
            c.a(cVar3, z16, i16, null, 4, null);
        }
        c cVar4 = f.f320428d;
        if (cVar4 != null) {
            c.a(cVar4, z16, i16, null, 4, null);
        }
        c cVar5 = f.f320429e;
        if (cVar5 != null) {
            c.a(cVar5, z16, i16, null, 4, null);
        }
    }
}
