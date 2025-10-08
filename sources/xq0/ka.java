package xq0;

/* loaded from: classes6.dex */
public final class ka implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ma f426491d;

    /* renamed from: e */
    public final /* synthetic */ int f426492e;

    /* renamed from: f */
    public final /* synthetic */ boolean f426493f;

    public ka(ma maVar, int i16, boolean z16) {
        this.f426491d = maVar;
        this.f426492e = i16;
        this.f426493f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ma maVar = this.f426491d;
        maVar.f426557d.smoothScrollBy(1, 0);
        or0.f.a(maVar.f426557d, this.f426492e, this.f426493f);
    }
}
