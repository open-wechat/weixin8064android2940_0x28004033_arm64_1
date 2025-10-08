package n53;

import gf5.lv;

/* loaded from: classes2.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f308995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f308996e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f308997f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f308998g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ lv f308999h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f309000i;

    public s0(int i16, int i17, byte[] bArr, int i18, lv lvVar, di5.l lVar) {
        this.f308995d = i16;
        this.f308996e = i17;
        this.f308997f = bArr;
        this.f308998g = i18;
        this.f308999h = lvVar;
        this.f309000i = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f308995d;
        int i17 = this.f308996e;
        int i18 = this.f308998g;
        lv lvVar = this.f308999h;
        byte[] lastBuffer = this.f308997f;
        kotlin.jvm.internal.o.g(lastBuffer, "lastBuffer");
        di5.l callback = this.f309000i;
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlinx.coroutines.l.d((kotlinx.coroutines.x0) ((oh5.n) e1.f308955b).getValue(), null, null, new u0(i18, lvVar, lastBuffer, i16, i17, callback, null), 3, null);
    }
}
