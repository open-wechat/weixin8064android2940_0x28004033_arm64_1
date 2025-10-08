package r74;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import oh5.f0;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DoFavoriteEvent f342995d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(DoFavoriteEvent doFavoriteEvent) {
        super(0);
        this.f342995d = doFavoriteEvent;
    }

    @Override // di5.a
    public Object invoke() {
        this.f342995d.e();
        return f0.f319900a;
    }
}
