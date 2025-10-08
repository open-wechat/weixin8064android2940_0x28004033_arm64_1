package gj4;

import android.webkit.ValueCallback;

/* loaded from: classes3.dex */
public class i0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f247393a;

    public i0(m mVar, String str) {
        this.f247393a = str;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "handle url %s, re %s", this.f247393a, (String) obj);
    }
}
