package kj2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;

/* loaded from: classes.dex */
public final class e implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final String f290583d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f290584e;

    public e(String title, boolean z16) {
        o.g(title, "title");
        this.f290583d = title;
        this.f290584e = z16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return 1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return e.class.hashCode();
    }
}
