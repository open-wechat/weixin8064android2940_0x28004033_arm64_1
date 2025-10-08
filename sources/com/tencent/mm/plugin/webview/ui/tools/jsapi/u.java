package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Intent f175314d;

    /* renamed from: e */
    public final /* synthetic */ gj4.j f175315e;

    /* renamed from: f */
    public final /* synthetic */ gj4.y2 f175316f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Intent intent, gj4.j jVar, gj4.y2 y2Var) {
        super(0);
        this.f175314d = intent;
        this.f175315e = jVar;
        this.f175316f = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        HashMap map = new HashMap();
        Intent intent = this.f175314d;
        String stringExtra = intent.getStringExtra("key_pick_local_pic_callback_local_ids");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChoosePassport", "localIds = %s", stringExtra);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(stringExtra);
        gj4.y2 y2Var = this.f175316f;
        gj4.j jVar = this.f175315e;
        if (zK0) {
            jVar.f247399d.c(y2Var.f247558c, "choosePassport:fail", null);
        } else {
            try {
                JSONArray jSONArray = new JSONArray(stringExtra);
                if (jSONArray.length() > 0) {
                    map.put(gl.d4.COL_LOCALID, jSONArray.get(0).toString());
                    if (intent.getStringExtra("key_pick_local_pic_source_type") != null) {
                        map.put("sourceType", FFmpegMetadataRetriever.METADATA_KEY_ALBUM);
                    }
                    jVar.f247399d.c(y2Var.f247558c, "choosePassport:ok", map);
                } else {
                    jVar.f247399d.c(y2Var.f247558c, "choosePassport:fail", null);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChoosePassport", e16, "", new Object[0]);
                jVar.f247399d.c(y2Var.f247558c, "choosePassport:fail", null);
            }
        }
        return oh5.f0.f319900a;
    }
}
