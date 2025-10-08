package dw0;

import com.tencent.mm.autogen.mmdata.rpt.VoiceMessageDownloadStruct;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;

/* loaded from: classes7.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final u f216726a = new u();

    public static final void a(String fileName, int i16, int i17, long j16, boolean z16, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        f216726a.b(1, fileName, i16, i17, (int) j16, z16, str);
    }

    public static final void c(String fileName, int i16, int i17, long j16, boolean z16, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        f216726a.b(2, fileName, i16, i17, (int) j16, z16, str);
    }

    public final void b(int i16, String str, int i17, int i18, int i19, boolean z16, String str2) {
        VoiceMessageDownloadStruct voiceMessageDownloadStruct = new VoiceMessageDownloadStruct();
        voiceMessageDownloadStruct.f58768d = i16;
        voiceMessageDownloadStruct.f58769e = voiceMessageDownloadStruct.b(DownloadInfo.FILENAME, str, true);
        voiceMessageDownloadStruct.f58770f = i17;
        voiceMessageDownloadStruct.f58771g = i18;
        voiceMessageDownloadStruct.f58772h = i19;
        voiceMessageDownloadStruct.f58773i = z16 ? 2 : 1;
        if (str2 == null) {
            str2 = "";
        }
        voiceMessageDownloadStruct.f58774j = voiceMessageDownloadStruct.b("errMsg", str2, true);
        voiceMessageDownloadStruct.k();
    }
}
