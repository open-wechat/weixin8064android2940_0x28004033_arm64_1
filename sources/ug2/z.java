package ug2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import java.util.ArrayList;
import java.util.List;
import sf2.j5;
import wq4.p22;

/* loaded from: classes9.dex */
public final class z implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final String f372876d;

    /* renamed from: e, reason: collision with root package name */
    public final p22 f372877e;

    /* renamed from: f, reason: collision with root package name */
    public final List f372878f;

    public z(String content, p22 container) {
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(container, "container");
        this.f372876d = content;
        this.f372877e = container;
        this.f372878f = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof z) && kotlin.jvm.internal.o.b(((z) obj).f372876d, this.f372876d)) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return -5000;
    }
}
