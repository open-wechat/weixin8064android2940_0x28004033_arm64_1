package t42;

import android.content.res.Configuration;

/* loaded from: classes2.dex */
public final class n6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Configuration f361117d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(Configuration configuration) {
        super(1);
        this.f361117d = configuration;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        observer.r(this.f361117d);
        return oh5.f0.f319900a;
    }
}
