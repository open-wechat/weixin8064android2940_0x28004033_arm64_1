package hw2;

import java.util.Map;
import nt0.y7;

/* loaded from: classes7.dex */
public final class c0 implements dw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f265407a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f265408b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y7 f265409c;

    public c0(String str, kotlin.jvm.internal.h0 h0Var, y7 y7Var) {
        this.f265407a = str;
        this.f265408b = h0Var;
        this.f265409c = y7Var;
    }

    @Override // dw2.x
    public final void a(Map map) {
        ah0.v.V(new b0(map, this.f265407a, this.f265408b, this.f265409c));
    }
}
