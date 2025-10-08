package ug2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import java.util.ArrayList;
import java.util.List;
import ph5.p0;
import sf2.j5;
import wq4.p22;

/* loaded from: classes9.dex */
public final class b implements j5, vg2.a {

    /* renamed from: d, reason: collision with root package name */
    public final p22 f372830d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f372831e;

    public b(p22 container) {
        kotlin.jvm.internal.o.g(container, "container");
        this.f372830d = container;
        this.f372831e = new ArrayList();
    }

    @Override // vg2.a
    public com.tencent.mm.protobuf.g a() {
        return this.f372830d.f407003n;
    }

    @Override // vg2.a
    public void b(int i16) {
        this.f372830d.f407001i = i16;
    }

    @Override // vg2.a
    public int c() {
        return this.f372831e.size();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof b) && ((b) obj).f372830d.f406996d == this.f372830d.f406996d) ? 0 : -1;
    }

    @Override // vg2.a
    public void f(com.tencent.mm.protobuf.g gVar) {
        this.f372830d.f407003n = gVar;
    }

    @Override // vg2.a
    public List g() {
        return p0.f327427d;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f372830d.f406996d;
    }

    @Override // c75.c
    public int h() {
        return 5;
    }

    @Override // vg2.a
    public int i() {
        return this.f372830d.f406996d;
    }
}
