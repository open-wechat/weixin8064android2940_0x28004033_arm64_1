package mi2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;

/* loaded from: classes.dex */
public final class l implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final int f305494d;

    /* renamed from: e, reason: collision with root package name */
    public final String f305495e;

    /* renamed from: f, reason: collision with root package name */
    public int f305496f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f305497g;

    public l(int i16, String tabTitle, int i17) {
        o.g(tabTitle, "tabTitle");
        this.f305494d = i16;
        this.f305495e = tabTitle;
        this.f305496f = i17;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return ((obj instanceof l) && ((l) obj).f305494d == this.f305494d) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f305494d;
    }

    @Override // c75.c
    public int h() {
        return l.class.hashCode();
    }
}
