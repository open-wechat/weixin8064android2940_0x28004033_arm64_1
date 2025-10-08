package com.tencent.mm.smiley;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class o0 implements a1 {

    /* renamed from: a */
    public final /* synthetic */ StringBuilder f182837a;

    /* renamed from: b */
    public final /* synthetic */ String f182838b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.f0 f182839c;

    /* renamed from: d */
    public final /* synthetic */ p0 f182840d;

    public o0(StringBuilder sb6, String str, kotlin.jvm.internal.f0 f0Var, p0 p0Var) {
        this.f182837a = sb6;
        this.f182838b = str;
        this.f182839c = f0Var;
        this.f182840d = p0Var;
    }

    @Override // com.tencent.mm.smiley.a1
    public boolean a(z0 item, int i16, int i17) {
        kotlin.jvm.internal.o.g(item, "item");
        if (item instanceof a2) {
            kotlin.jvm.internal.f0 f0Var = this.f182839c;
            int i18 = f0Var.f292775d;
            StringBuilder sb6 = this.f182837a;
            sb6.append((CharSequence) this.f182838b, i18, i16);
            int i19 = ((a2) item).f182730a.f182767d;
            this.f182840d.getClass();
            p pVar = m.f182826a;
            z1 z1Var = (z1) pVar.f182844b.get(i19, null);
            String str = (String) pVar.f182846d.get(z1Var != null ? z1Var.f182934d : 0, null);
            if (str != null) {
                sb6.append(str);
            } else {
                sb6.append(a3.f181960a.getString(R.string.tg));
            }
            f0Var.f292775d = i17;
        }
        return false;
    }
}
