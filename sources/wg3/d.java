package wg3;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.downloader.model.r0;
import gx.v1;

/* loaded from: classes.dex */
public class d implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoP = r0.i().p(((IPCLong) obj).f64405d);
        Bundle bundle = new Bundle();
        bundle.putInt("download_status", fileDownloadTaskInfoP.f91602f);
        bundle.putFloat("download_progress", (fileDownloadTaskInfoP.f91606m * 1.0f) / fileDownloadTaskInfoP.f91607n);
        bundle.putString("download_apk_path", fileDownloadTaskInfoP.f91603g);
        rVar.a(bundle);
    }
}
