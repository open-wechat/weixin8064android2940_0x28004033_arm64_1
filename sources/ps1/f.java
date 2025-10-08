package ps1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ os1.a f330487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f330488e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f330489f;

    public f(h hVar, os1.a aVar, long j16) {
        this.f330489f = hVar;
        this.f330487d = aVar;
        this.f330488e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        os1.a aVar = this.f330487d;
        h hVar = this.f330489f;
        try {
            int i16 = hVar.j().getDownloadTaskState(aVar.field_downloadUrl).mState;
            if (i16 == 1 || i16 == 2) {
                hVar.j().pauseDownloadTask(aVar.field_downloadUrl);
                m2.j("MicroMsg.FileDownloaderImplTMAssistant", "pauseDownloadTask: %d ", Long.valueOf(this.f330488e));
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", "pauseDownloadTask: %s", e16.toString());
            m2.n("MicroMsg.FileDownloaderImplTMAssistant", e16, "", new Object[0]);
        }
    }
}
