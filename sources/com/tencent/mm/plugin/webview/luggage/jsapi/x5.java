package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class x5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LuggageUploadMediaFileManager$UploadMediaFileTask f172484d;

    /* renamed from: e */
    public final /* synthetic */ l6 f172485e;

    public x5(l6 l6Var, LuggageUploadMediaFileManager$UploadMediaFileTask luggageUploadMediaFileManager$UploadMediaFileTask) {
        this.f172485e = l6Var;
        this.f172484d = luggageUploadMediaFileManager$UploadMediaFileTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuggageUploadMediaFileManager$UploadMediaFileTask luggageUploadMediaFileManager$UploadMediaFileTask = this.f172484d;
        luggageUploadMediaFileManager$UploadMediaFileTask.r();
        l6 l6Var = this.f172485e;
        com.tencent.mm.plugin.webview.luggage.y1 y1Var = l6Var.f172355b.f172155t;
        if (y1Var != null) {
            com.tencent.mm.ui.widget.dialog.g0 g0Var = y1Var.f172673t;
            if (g0Var != null) {
                g0Var.dismiss();
                y1Var.f172673t = null;
            }
            l6Var.f172355b.f172155t.setCloseWindowConfirmInfo(null);
        }
        if (!luggageUploadMediaFileManager$UploadMediaFileTask.f172215n) {
            ((n5) l6Var.f172359f).a(false, null);
            return;
        }
        HashMap map = new HashMap();
        String str = luggageUploadMediaFileManager$UploadMediaFileTask.f172213i;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        map.put("serverId", str);
        String str2 = luggageUploadMediaFileManager$UploadMediaFileTask.f172214m;
        map.put("mediaUrl", str2 != null ? str2 : "");
        ((n5) l6Var.f172359f).a(true, map);
    }
}
