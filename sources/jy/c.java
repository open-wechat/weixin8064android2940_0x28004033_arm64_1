package jy;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import gf5.i6;
import gf5.x5;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public String f284620a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f284621b = "";

    /* renamed from: c, reason: collision with root package name */
    public x5 f284622c;

    /* renamed from: d, reason: collision with root package name */
    public l f284623d;

    public final void a(i6 resp) {
        o.g(resp, "resp");
        if (this.f284623d == null) {
            m2.e("ECS_O.callback", "callback \u53ef\u80fd\u88ab\u6267\u884c\u591a\u6b21, name: " + this.f284620a + ", type: " + this.f284621b + ", jumpInfo: " + this.f284622c, null);
            return;
        }
        if (resp.f240893f == -1) {
            StringBuilder sb6 = new StringBuilder("callback failed, name: ");
            sb6.append(this.f284620a);
            sb6.append(", type: ");
            sb6.append(this.f284621b);
            sb6.append(", jumpInfo: ");
            sb6.append(this.f284622c);
            sb6.append(", errMsg: ");
            sb6.append(resp.f240897m[4] ? resp.f240894g : "");
            m2.e("ECS_O.callback", sb6.toString(), null);
        } else {
            m2.j("ECS_O.callback", "callback success, name: " + this.f284620a + ", type: " + this.f284621b + ", jumpInfo: " + this.f284622c, null);
        }
        l lVar = this.f284623d;
        if (lVar != null) {
            lVar.invoke(resp);
        }
        this.f284623d = null;
    }

    public final void b(String str) {
        i6 i6Var = new i6();
        i6Var.f240893f = -1;
        boolean[] zArr = i6Var.f240897m;
        zArr[3] = true;
        i6Var.f240894g = str;
        zArr[4] = true;
        a(i6Var);
    }

    public final void c() {
        i6 i6Var = new i6();
        i6Var.f240893f = 0;
        i6Var.f240897m[3] = true;
        a(i6Var);
    }
}
