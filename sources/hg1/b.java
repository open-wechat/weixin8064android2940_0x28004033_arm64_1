package hg1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f261320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f261321e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f261322f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f261323g;

    public b(boolean z16, int i16, byte[] bArr, int i17) {
        this.f261320d = z16;
        this.f261321e = i16;
        this.f261322f = bArr;
        this.f261323g = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = i.f261353i;
        if (hVar == null) {
            m2.s("MicroMsg.BackupBaseScene", "callbackToNotify, onNotify is null", null);
            return;
        }
        hVar.a(this.f261320d, this.f261321e, this.f261322f, this.f261323g);
    }
}
