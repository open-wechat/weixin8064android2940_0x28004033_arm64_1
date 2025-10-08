package t51;

import com.tencent.mm.plugin.appbrand.jsapi.native_navigator.NativeDataChannel$NativeToWxa$OnNativePostDataMessage;

/* loaded from: classes8.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f361569d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f361570e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, String str2) {
        super(1);
        this.f361569d = str;
        this.f361570e = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.luggage.sdk.processes.s it = (com.tencent.luggage.sdk.processes.s) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return new NativeDataChannel$NativeToWxa$OnNativePostDataMessage(this.f361569d, this.f361570e);
    }
}
