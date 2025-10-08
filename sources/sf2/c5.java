package sf2;

import wq4.gm6;
import wq4.vr2;
import wq4.w30;
import wq4.wt2;

/* loaded from: classes2.dex */
public final class c5 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final vr2 f355295d;

    /* renamed from: e, reason: collision with root package name */
    public final wt2 f355296e;

    public c5(vr2 topicInfo) {
        kotlin.jvm.internal.o.g(topicInfo, "topicInfo");
        this.f355295d = topicInfo;
        this.f355296e = (wt2) topicInfo.getCustom(23);
    }

    public final String a() {
        gm6 gm6Var;
        w30 w30Var;
        wt2 wt2Var = (wt2) this.f355295d.getCustom(23);
        String str = (wt2Var == null || (gm6Var = (gm6) wt2Var.getCustom(1)) == null || (w30Var = gm6Var.f400054g) == null) ? null : w30Var.f413116g;
        return str == null ? "" : str;
    }

    public final String b() {
        gm6 gm6Var;
        w30 w30Var;
        wt2 wt2Var = (wt2) this.f355295d.getCustom(23);
        String str = (wt2Var == null || (gm6Var = (gm6) wt2Var.getCustom(1)) == null || (w30Var = gm6Var.f400054g) == null) ? null : w30Var.f413113d;
        return str == null ? "" : str;
    }

    public final int c() {
        gm6 gm6Var;
        w30 w30Var;
        wt2 wt2Var = (wt2) this.f355295d.getCustom(23);
        if (wt2Var == null || (gm6Var = (gm6) wt2Var.getCustom(1)) == null || (w30Var = gm6Var.f400054g) == null) {
            return 0;
        }
        return w30Var.f413114e;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        wt2 wt2Var;
        gm6 gm6Var;
        String str;
        gm6 gm6Var2;
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof c5) || (wt2Var = this.f355296e) == null || (gm6Var = (gm6) wt2Var.getCustom(1)) == null || (str = gm6Var.f400051d) == null) {
            return 0;
        }
        wt2 wt2Var2 = ((c5) obj).f355296e;
        String str2 = (wt2Var2 == null || (gm6Var2 = (gm6) wt2Var2.getCustom(1)) == null) ? null : gm6Var2.f400051d;
        if (str2 == null) {
            str2 = "";
        }
        return str.compareTo(str2);
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return c5.class.getName().hashCode();
    }
}
