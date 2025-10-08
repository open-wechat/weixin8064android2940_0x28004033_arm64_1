package lf1;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DoFavoriteEvent f298034d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(DoFavoriteEvent doFavoriteEvent) {
        super(0);
        this.f298034d = doFavoriteEvent;
    }

    @Override // di5.a
    public Object invoke() {
        this.f298034d.e();
        return f0.f319900a;
    }
}
