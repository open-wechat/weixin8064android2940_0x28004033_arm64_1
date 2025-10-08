package com.tencent.mm.plugin.webview.luggage.jsapi;

/* loaded from: classes12.dex */
public class j6 implements f6 {

    /* renamed from: a */
    public final /* synthetic */ LuggageUploadMediaFileManager$UploadMediaFileTask f172342a;

    public j6(LuggageUploadMediaFileManager$UploadMediaFileTask luggageUploadMediaFileManager$UploadMediaFileTask) {
        this.f172342a = luggageUploadMediaFileManager$UploadMediaFileTask;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.f6
    public void a(boolean z16, String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadMediaTask", "success = %b, mediaId = %s, mediaUrl = %s", Boolean.valueOf(z16), str, str2);
        LuggageUploadMediaFileManager$UploadMediaFileTask luggageUploadMediaFileManager$UploadMediaFileTask = this.f172342a;
        luggageUploadMediaFileManager$UploadMediaFileTask.f172215n = z16;
        luggageUploadMediaFileManager$UploadMediaFileTask.f172213i = str;
        luggageUploadMediaFileManager$UploadMediaFileTask.f172214m = str2;
        luggageUploadMediaFileManager$UploadMediaFileTask.c();
    }
}
