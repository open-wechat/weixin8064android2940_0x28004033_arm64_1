package ps1;

import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;

/* loaded from: classes9.dex */
public class c extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f330483h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f330484i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, long j16, TMAssistantDownloadTaskInfo tMAssistantDownloadTaskInfo, String str) {
        super(j16, tMAssistantDownloadTaskInfo);
        this.f330484i = hVar;
        this.f330483h = str;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        try {
            return this.f330484i.j().getDownloadTaskState(this.f330483h);
        } catch (Exception e16) {
            m2.e("MicroMsg.FileDownloaderImplTMAssistant", "queryDownloadStateSync faile: " + e16.toString(), null);
            return null;
        }
    }
}
