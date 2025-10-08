package c0;

import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f18919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f18920e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, boolean z16) {
        super(0);
        this.f18919d = eVar;
        this.f18920e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f18919d.setEnabled(this.f18920e);
        return f0.f319900a;
    }
}
