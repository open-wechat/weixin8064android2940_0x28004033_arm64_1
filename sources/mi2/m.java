package mi2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;

/* loaded from: classes3.dex */
public final class m implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final int f305498d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.a f305499e;

    public m(int i16, di5.a onClick) {
        o.g(onClick, "onClick");
        this.f305498d = i16;
        this.f305499e = onClick;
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
        return m.class.hashCode();
    }
}
