package androidx.compose.ui.platform;

import java.util.List;

/* loaded from: classes12.dex */
public final class y3 implements q2.s1 {

    /* renamed from: d, reason: collision with root package name */
    public final int f6515d;

    /* renamed from: e, reason: collision with root package name */
    public final List f6516e;

    /* renamed from: f, reason: collision with root package name */
    public Float f6517f;

    /* renamed from: g, reason: collision with root package name */
    public Float f6518g;

    /* renamed from: h, reason: collision with root package name */
    public u2.i f6519h;

    /* renamed from: i, reason: collision with root package name */
    public u2.i f6520i;

    public y3(int i16, List allScopes, Float f16, Float f17, u2.i iVar, u2.i iVar2) {
        kotlin.jvm.internal.o.g(allScopes, "allScopes");
        this.f6515d = i16;
        this.f6516e = allScopes;
        this.f6517f = f16;
        this.f6518g = f17;
        this.f6519h = iVar;
        this.f6520i = iVar2;
    }

    @Override // q2.s1
    public boolean isValid() {
        return this.f6516e.contains(this);
    }
}
