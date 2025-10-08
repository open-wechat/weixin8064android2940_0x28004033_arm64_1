package iw4;

import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f274848d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(0);
        this.f274848d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f274848d;
        lVar.f274849b.post(new j(lVar));
        return f0.f319900a;
    }
}
