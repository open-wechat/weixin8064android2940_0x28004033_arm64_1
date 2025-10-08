package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import java.util.LinkedList;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.yq0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/b9;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class b9 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void invoke(Bundle bundle, com.tencent.mm.ipcinvoker.r rVar) {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreloadFinderFeed", "start preload", null);
            lf0.e eVar = new lf0.e(bundle != null ? bundle.getString("KEY_REQUEST_DATA") : null);
            int i16 = bundle != null ? bundle.getInt("KEY_REQUEST_SCENE", 0) : 0;
            LinkedList linkedList = new LinkedList();
            int length = eVar.length();
            if (length > 20) {
                length = 20;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreloadFinderFeed", "preload %s", Integer.valueOf(eVar.length()));
            for (int i17 = 0; i17 < length; i17++) {
                yq0 yq0Var = new yq0();
                Object obj = eVar.get(i17);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.json.InnerJSONObject");
                lf0.c cVar = (lf0.c) obj;
                yq0Var.set(0, Long.valueOf(ah0.v.Y(cVar.getString("feedId"))));
                yq0Var.set(1, cVar.getString("encryptId"));
                yq0Var.set(2, cVar.getString("nonceId"));
                linkedList.add(yq0Var);
            }
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Sf(linkedList, 39, i16);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiPreloadFinderFeed", e16, "", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreloadFinderFeed", "callback", null);
        if (rVar != null) {
            rVar.a(new IPCVoid());
        }
    }
}
