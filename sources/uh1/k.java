package uh1;

import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes14.dex */
public final class k extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f372976d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar) {
        super(2);
        this.f372976d = mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String wifiDeviceName = (String) obj2;
        o.g(wifiDeviceName, "wifiDeviceName");
        a aVar = this.f372976d.f372985g;
        if (aVar == null) {
            return null;
        }
        aVar.a(str, wifiDeviceName);
        return f0.f319900a;
    }
}
