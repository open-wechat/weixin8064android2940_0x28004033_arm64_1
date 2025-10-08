package com.tencent.mm.plugin.topstory.ui.webview;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class a implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f165200a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f165201b;

    public a(String str, String str2) {
        this.f165200a = str;
        this.f165201b = str2;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("MicroMsg.TopStory.TopStoryJsEventNotifier", "notifyJsEvent received value %s %s", this.f165200a, this.f165201b);
    }
}
