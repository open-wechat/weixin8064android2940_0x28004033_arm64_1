package bb4;

import com.tencent.mm.sdk.platformtools.m2;
import l65.w;

/* loaded from: classes13.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f14077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f14078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f14079f;

    public b(f fVar, String str, w wVar) {
        this.f14077d = fVar;
        this.f14078e = str;
        this.f14079f = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f14077d;
        m2.j(fVar.f14093a, "exporting cancel by controller: " + this.f14078e, null);
        this.f14079f.d();
        fVar.f14095c = true;
    }
}
