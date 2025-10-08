package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes4.dex */
public final class kb extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final kb f176185d = new kb();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Context context = env.f247396a;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        gj4.g gVar = env.f247399d;
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShowBottomToast", "invoke, activity is null", null);
            gVar.c(msg.f247558c, msg.f247564i + ":fail, activity is null!", null);
            return true;
        }
        String str = (String) msg.f247333a.get(gl.d4.COL_ID);
        String str2 = (String) msg.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && !com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            String str3 = (String) msg.f247333a.get("subtitle");
            if (kotlin.jvm.internal.o.b(msg.f247333a.get("clickable"), "true")) {
                com.tencent.mm.ui.widget.snackbar.j.b(str2, str3, activity, new jb(str, env), null);
            } else {
                com.tencent.mm.ui.widget.snackbar.j.b(str2, str3, activity, null, null);
            }
            return true;
        }
        gVar.c(msg.f247558c, msg.f247564i + ":fail, id or title is null!", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.bio.face.e.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "showBottomToast";
    }
}
