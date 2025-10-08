package ge2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;
import wq4.e70;
import wq4.ij1;

/* loaded from: classes.dex */
public final class d implements j5 {

    /* renamed from: f */
    public static final c f237729f = new c(null);

    /* renamed from: d */
    public final ij1 f237730d;

    /* renamed from: e */
    public final e70 f237731e;

    public d(ij1 gift, e70 e70Var) {
        kotlin.jvm.internal.o.g(gift, "gift");
        this.f237730d = gift;
        this.f237731e = e70Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        if (this.f237730d.getString(0) != null) {
            return r0.hashCode();
        }
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
