package u20;

import bv4.w;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;
import com.tencent.mm.plugin.handoff.model.HandOffFile;
import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.o;
import wq4.zk0;

@cv4.b
/* loaded from: classes6.dex */
public final class e extends w implements v20.e {
    public AbsHandOffFile aa(String fullPath, String fileType, String title, String md52, long j16, int i16, String svrId, String extId, String cdnURL, String aesKey, String authKey, int i17, String appId, int i18, String mediaId, long j17, int i19, String from, String to5) {
        o.g(fullPath, "fullPath");
        o.g(fileType, "fileType");
        o.g(title, "title");
        o.g(md52, "md5");
        o.g(svrId, "svrId");
        o.g(extId, "extId");
        o.g(cdnURL, "cdnURL");
        o.g(aesKey, "aesKey");
        o.g(authKey, "authKey");
        o.g(appId, "appId");
        o.g(mediaId, "mediaId");
        o.g(from, "from");
        o.g(to5, "to");
        return new HandOffFile(fullPath, fileType, title, md52, j16, i16, svrId, extId, cdnURL, aesKey, authKey, i17, appId, i18, mediaId, j17, i19, from, to5, null, 524288, null);
    }

    public AbsHandOffFile da(zk0 dataItem, String str, i8 i8Var, String str2) {
        o.g(dataItem, "dataItem");
        return HandOffFile.Companion.b(dataItem, str, i8Var, str2);
    }
}
