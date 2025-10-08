package kk2;

import com.tencent.mm.plugin.finder.live.plugin.rk;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import oh5.f0;

/* loaded from: classes3.dex */
public final class b implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f290853d;

    public b(WeakReference rPlugin) {
        kotlin.jvm.internal.o.g(rPlugin, "rPlugin");
        this.f290853d = rPlugin;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String giftId = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(giftId, "giftId");
        m2.j("CustomGiftResourceDownloadListener", giftId + " download success:" + zBooleanValue, null);
        rk rkVar = (rk) this.f290853d.get();
        if (rkVar != null && zBooleanValue) {
            zs4.b.g(new a(rkVar));
        }
        return f0.f319900a;
    }
}
