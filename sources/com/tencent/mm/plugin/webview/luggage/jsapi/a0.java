package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class a0 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ zc.b f172217d;

    /* renamed from: e */
    public final /* synthetic */ b0 f172218e;

    public a0(b0 b0Var, zc.b bVar) {
        this.f172218e = b0Var;
        this.f172217d = bVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == (this.f172218e.hashCode() & 65535)) {
            boolean booleanExtra = intent != null ? intent.getBooleanExtra("key_pick_local_media_show_memory_warning", false) : false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "request to open file chooser, result code = %d, hasShowMemoryWarning = %b", Integer.valueOf(i17), Boolean.valueOf(booleanExtra));
            HashMap map = new HashMap();
            if (booleanExtra) {
                map.put("memoryWarning", Boolean.TRUE);
            }
            zc.b bVar = this.f172217d;
            if (i17 == -1) {
                String stringExtra = intent != null ? intent.getStringExtra("key_pick_local_pic_callback_local_ids") : null;
                if (x8.K0(stringExtra)) {
                    bVar.b("fail", map);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "localIds = %s", stringExtra);
                    map.put("localIds", stringExtra);
                    String stringExtra2 = intent.getStringExtra("key_pick_local_pic_source_type");
                    if (stringExtra2 != null) {
                        map.put("sourceType", stringExtra2);
                    }
                    bVar.d(map);
                }
            } else if (i17 != 0) {
                bVar.b("fail", map);
            } else {
                bVar.b("cancel", map);
            }
            ((MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d).mmSetOnActivityResultCallback(null);
        }
    }
}
