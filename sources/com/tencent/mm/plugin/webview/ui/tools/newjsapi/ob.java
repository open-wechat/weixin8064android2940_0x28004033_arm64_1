package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;

/* loaded from: classes.dex */
public final class ob extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ob f176295d = new ob();

    /* renamed from: e, reason: collision with root package name */
    public static String f176296e;

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        f176296e = msg.f247558c;
        Bundle bundle = new Bundle();
        String str = (String) msg.f247333a.get(MimeTypes.BASE_TYPE_TEXT);
        String str2 = (String) msg.f247333a.get("placeholder");
        Object obj = msg.f247333a.get("maxLength");
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1(obj instanceof String ? (String) obj : null, 0);
        Object obj2 = msg.f247333a.get("showRemindWordCount");
        int iD12 = com.tencent.mm.sdk.platformtools.x8.D1(obj2 instanceof String ? (String) obj2 : null, 0);
        boolean z16 = !com.tencent.mm.sdk.platformtools.x8.y((String) msg.f247333a.get("hidden"), false);
        String str3 = (String) msg.f247333a.get("customParams");
        bundle.putString("show_kb_placeholder", str2);
        bundle.putInt("show_kb_max_length", iD1);
        bundle.putInt("show_kb_show_remind_word_count", iD12);
        bundle.putString("show_kb_text", str);
        bundle.putBoolean("show_kb_to_show", z16);
        bundle.putString("key_show_kb_custom_params", str3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowKeyBoard", "showKeyboard text=" + str + ", placeholder=" + str2 + ", maxLength=" + iD1 + ", showRemindWordCount=" + iD12 + ", toShow=" + z16 + ", customParamsString=" + str3, null);
        com.tencent.mm.plugin.webview.stub.z0 z0VarB = env.b();
        if (z0VarB != null) {
            z0VarB.f1(37, bundle);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 187;
    }

    @Override // gj4.q2
    public String c() {
        return m51.v.NAME;
    }
}
