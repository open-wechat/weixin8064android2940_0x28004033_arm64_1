package com.tencent.mm.plugin.appbrand.profile;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class m implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f82597a;

    public m(String str) {
        this.f82597a = str;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("Luggage.LuggageProfileManager", "onInspectorMsg it:" + ((String) obj) + " msg:" + this.f82597a, null);
    }
}
