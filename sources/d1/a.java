package d1;

import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f207388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f207389e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(l lVar, boolean z16) {
        super(0);
        this.f207388d = lVar;
        this.f207389e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f207388d.invoke(Boolean.valueOf(!this.f207389e));
        return f0.f319900a;
    }
}
