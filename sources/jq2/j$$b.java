package jq2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final /* synthetic */ class j$$b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f282151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f282152e;

    public /* synthetic */ j$$b(j jVar, String str) {
        this.f282151d = jVar;
        this.f282152e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f282151d;
        jVar.getClass();
        m2.j("MicroMsg.FaceFlashManagerRecorder", this.f282152e, null);
        jVar.d();
    }
}
