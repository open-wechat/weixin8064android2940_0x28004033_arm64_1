package h95;

import kotlin.jvm.internal.q;
import wd5.i;

/* loaded from: classes4.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f260200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f260201e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, int i16) {
        super(0);
        this.f260200d = str;
        this.f260201e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        String str = "GLHandlerThread-" + this.f260200d + '-' + this.f260201e;
        int i16 = i.f391268b;
        return wd5.f.a(str, -4);
    }
}
