package com.tencent.mm.plugin.profile;

import android.content.Intent;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes7.dex */
public class p0 implements com.tencent.mm.ui.base.preference.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f144858a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f144859b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f144860c;

    public p0(l lVar, String str, String str2) {
        this.f144860c = lVar;
        this.f144858a = str;
        this.f144859b = str2;
    }

    @Override // com.tencent.mm.ui.base.preference.r0
    public boolean a(Preference preference) {
        Intent intent = new Intent();
        intent.putExtra("geta8key_scene", 58);
        String str = this.f144858a;
        intent.putExtra("geta8key_username", str);
        intent.putExtra("msgUsername", str);
        intent.putExtra("rawUrl", this.f144859b);
        oq4.l.j(this.f144860c.f144801d, "webview", ".ui.tools.WebViewUI", intent, null);
        return true;
    }
}
