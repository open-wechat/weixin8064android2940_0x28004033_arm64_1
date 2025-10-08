package gh2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.i52;
import wq4.p22;

/* loaded from: classes9.dex */
public final class a implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final i52 f247113d;

    /* renamed from: e, reason: collision with root package name */
    public final p22 f247114e;

    public a(i52 tabInfo, p22 container) {
        o.g(tabInfo, "tabInfo");
        o.g(container, "container");
        this.f247113d = tabInfo;
        this.f247114e = container;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
