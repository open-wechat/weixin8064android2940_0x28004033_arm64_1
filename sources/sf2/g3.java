package sf2;

import android.content.Context;
import android.text.SpannableString;
import wq4.io2;
import wq4.km;

/* loaded from: classes2.dex */
public final class g3 implements j5, c75.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final io2 f355368d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f355369e;

    /* renamed from: f, reason: collision with root package name */
    public final SpannableString f355370f;

    /* renamed from: g, reason: collision with root package name */
    public final int f355371g;

    public g3(io2 divider) {
        kotlin.jvm.internal.o.g(divider, "divider");
        this.f355368d = divider;
        this.f355369e = oh5.h.a(new f3(this));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string = divider.getString(1);
        ((w90.e) xVar).getClass();
        this.f355370f = com.tencent.mm.pluginsdk.ui.span.a0.i(context, string);
        this.f355371g = divider.getInteger(2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof g3)) {
            return -1;
        }
        io2 io2Var = ((g3) obj).f355368d;
        long j16 = io2Var.getLong(3);
        io2 io2Var2 = this.f355368d;
        if (j16 != io2Var2.getLong(3) || io2Var.getInteger(2) != io2Var2.getInteger(2) || !kotlin.jvm.internal.o.b(io2Var.getString(1), io2Var2.getString(1))) {
            return -1;
        }
        km kmVar = (km) io2Var.getCustom(8);
        String string = kmVar != null ? kmVar.getString(0) : null;
        km kmVar2 = (km) io2Var2.getCustom(8);
        if (!kotlin.jvm.internal.o.b(string, kmVar2 != null ? kmVar2.getString(0) : null)) {
            return -1;
        }
        km kmVar3 = (km) io2Var.getCustom(8);
        Integer numValueOf = kmVar3 != null ? Integer.valueOf(kmVar3.getInteger(1)) : null;
        km kmVar4 = (km) io2Var2.getCustom(8);
        return kotlin.jvm.internal.o.b(numValueOf, kmVar4 != null ? Integer.valueOf(kmVar4.getInteger(1)) : null) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return ((Number) ((oh5.n) this.f355369e).getValue()).longValue();
    }

    @Override // c75.c
    public int h() {
        return 2023;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("ItemId=");
        sb6.append(getItemId());
        sb6.append(",ItemType=2023 tipStyle=");
        sb6.append(this.f355371g);
        sb6.append(" tip=");
        sb6.append((Object) this.f355370f);
        sb6.append(",wording=");
        io2 io2Var = this.f355368d;
        sb6.append(io2Var.getString(1));
        sb6.append(",bubble=");
        km kmVar = (km) io2Var.getCustom(8);
        sb6.append(kmVar != null ? kmVar.getString(0) : null);
        sb6.append('(');
        km kmVar2 = (km) io2Var.getCustom(8);
        sb6.append(kmVar2 != null ? Integer.valueOf(kmVar2.getInteger(1)) : null);
        sb6.append("s)");
        return sb6.toString();
    }
}
