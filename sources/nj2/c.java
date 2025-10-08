package nj2;

import android.text.TextUtils;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.e54;
import wq4.h54;
import wq4.l54;

/* loaded from: classes2.dex */
public final class c implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final l54 f311859d;

    /* renamed from: e, reason: collision with root package name */
    public final e54 f311860e;

    /* renamed from: f, reason: collision with root package name */
    public int f311861f;

    /* renamed from: g, reason: collision with root package name */
    public int f311862g;

    public c(l54 item, e54 e54Var) {
        o.g(item, "item");
        this.f311859d = item;
        this.f311860e = e54Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        if (!(obj instanceof c)) {
            return 1;
        }
        StringBuilder sb6 = new StringBuilder();
        l54 l54Var = ((c) obj).f311859d;
        sb6.append(l54Var.f403761d);
        h54 h54Var = l54Var.B;
        sb6.append(h54Var != null ? h54Var.f400543d : null);
        String string = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        l54 l54Var2 = this.f311859d;
        sb7.append(l54Var2.f403761d);
        h54 h54Var2 = l54Var2.B;
        sb7.append(h54Var2 != null ? h54Var2.f400543d : null);
        return !TextUtils.equals(string, sb7.toString()) ? 1 : 0;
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
