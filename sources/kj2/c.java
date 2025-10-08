package kj2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.protobuf.g;
import kotlin.jvm.internal.o;
import sf2.j5;

/* loaded from: classes2.dex */
public final class c implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final g f290581d;

    /* renamed from: e, reason: collision with root package name */
    public final int f290582e;

    public c(g shopInfo, int i16) {
        o.g(shopInfo, "shopInfo");
        this.f290581d = shopInfo;
        this.f290582e = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return c.class.hashCode();
    }
}
