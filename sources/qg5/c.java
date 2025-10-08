package qg5;

import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;

/* loaded from: classes9.dex */
public class c extends we5.b {
    @Override // we5.b
    public int b(String str, String str2) {
        ShareTinkerLog.v("Tinker.TinkerServerPatchListener", "receive a patch file: %s, file size:%d", str, Long.valueOf(SharePatchFileUtil.getFileOrDirectorySize(new File(str))));
        int iB = super.b(str, str2);
        if (iB != 0) {
            return iB;
        }
        int i16 = rg5.c.f345917a;
        return 0;
    }
}
