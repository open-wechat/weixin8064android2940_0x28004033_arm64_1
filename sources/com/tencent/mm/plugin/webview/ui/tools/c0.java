package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;

/* loaded from: classes.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f173973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f173974e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f173975f;

    public c0(e0 e0Var, String str, String str2) {
        this.f173975f = e0Var;
        this.f173973d = str;
        this.f173974e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        intent.putExtra("key_pick_local_media_callback_type", 1);
        intent.putExtra("key_pick_local_media_local_id", this.f173973d);
        String str = this.f173974e;
        intent.putExtra("key_pick_local_media_thumb_local_id", str);
        e0 e0Var = this.f173975f;
        intent.putExtra("sourceType", e0Var.f174048e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "thumbLocalId:%s", str);
        e0Var.f174049f.setResult(-1, intent);
        e0Var.f174049f.finish();
    }
}
