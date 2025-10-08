package bd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;

/* loaded from: classes3.dex */
public final class a implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final xd2.m f14460d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14461e;

    public a(xd2.m data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f14460d = data;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof a)) {
            return -1;
        }
        return this.f14460d.d(((a) obj).f14460d);
    }

    @Override // c75.c
    public long getItemId() {
        return this.f14460d.f422690d.f64540e;
    }

    @Override // c75.c
    public int h() {
        return a.class.hashCode();
    }
}
