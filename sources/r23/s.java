package r23;

import com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding;

/* loaded from: classes8.dex */
public final class s extends AppBrandJsBridgeBinding {

    /* renamed from: a, reason: collision with root package name */
    public final fk.p f341652a;

    public s(fk.p jsRuntime) {
        kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
        this.f341652a = jsRuntime;
    }

    @Override // com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding
    public void invokeCallbackHandler(int i16, String str, String str2) {
        ((fk.a) this.f341652a).h(new q(this, i16, str, str2), false);
    }

    @Override // com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding
    public void subscribeHandler(String str, String str2, int i16, String str3) {
        ((fk.a) this.f341652a).h(new r(this, str, str2, i16, str3), false);
    }
}
