package a91;

import com.tencent.luggage.sdk.processes.s;
import com.tencent.mm.plugin.appbrand.language.AppBrandOnLanguageChangeIPCMessage;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ String f1760d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str) {
        super(1);
        this.f1760d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s it = (s) obj;
        o.g(it, "it");
        return new AppBrandOnLanguageChangeIPCMessage(it.f29200a, this.f1760d);
    }
}
