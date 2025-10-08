package pg2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.al2;

/* loaded from: classes9.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f327028d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f327029e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f327030f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z16, g gVar, al2 al2Var) {
        super(0);
        this.f327028d = z16;
        this.f327029e = gVar;
        this.f327030f = al2Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.s("NearbyLiveSquareTabLayoutUIC", "fetchLiveSquareTabs success:" + this.f327028d, null);
        this.f327029e.c(this.f327030f);
        return f0.f319900a;
    }
}
