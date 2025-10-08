package ug2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;
import wq4.p22;
import wq4.z81;

/* loaded from: classes2.dex */
public abstract class c implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final z81 f372832d;

    /* renamed from: e, reason: collision with root package name */
    public final p22 f372833e;

    /* renamed from: f, reason: collision with root package name */
    public int f372834f;

    public c(z81 aggregationCard, p22 container) {
        kotlin.jvm.internal.o.g(aggregationCard, "aggregationCard");
        kotlin.jvm.internal.o.g(container, "container");
        this.f372832d = aggregationCard;
        this.f372833e = container;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }
}
