package com.tencent.mm.plugin.profile;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.Preference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class q0 implements com.tencent.mm.ui.base.preference.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mx0.e0 f144861a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f144862b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f144863c;

    public q0(l lVar, mx0.e0 e0Var, String str) {
        this.f144863c = lVar;
        this.f144861a = e0Var;
        this.f144862b = str;
    }

    @Override // com.tencent.mm.ui.base.preference.r0
    public boolean a(Preference preference) {
        String strOptString;
        Intent intent = new Intent();
        try {
            strOptString = new JSONObject(this.f144861a.f307433e).optString("url");
        } catch (JSONException e16) {
            m2.n("MicroMsg.NewContactWidgetNormal", e16, "loadProfile", new Object[0]);
            strOptString = "";
        }
        intent.putExtra("geta8key_scene", 58);
        String str = this.f144862b;
        intent.putExtra("geta8key_username", str);
        intent.putExtra("msgUsername", str);
        intent.putExtra("rawUrl", strOptString);
        oq4.l.j(this.f144863c.f144801d, "webview", ".ui.tools.WebViewUI", intent, null);
        return true;
    }
}
