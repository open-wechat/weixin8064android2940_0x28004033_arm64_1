package com.tencent.mm.smiley;

import android.graphics.drawable.Drawable;
import android.text.Spannable;
import com.tencent.mm.pointers.PInt;

/* loaded from: classes10.dex */
public final class n0 implements a1 {

    /* renamed from: a */
    public final /* synthetic */ kotlin.jvm.internal.f0 f182830a;

    /* renamed from: b */
    public final /* synthetic */ PInt f182831b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.f0 f182832c;

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.f0 f182833d;

    /* renamed from: e */
    public final /* synthetic */ p0 f182834e;

    /* renamed from: f */
    public final /* synthetic */ Spannable f182835f;

    public n0(kotlin.jvm.internal.f0 f0Var, PInt pInt, kotlin.jvm.internal.f0 f0Var2, kotlin.jvm.internal.f0 f0Var3, p0 p0Var, Spannable spannable) {
        this.f182830a = f0Var;
        this.f182831b = pInt;
        this.f182832c = f0Var2;
        this.f182833d = f0Var3;
        this.f182834e = p0Var;
        this.f182835f = spannable;
    }

    @Override // com.tencent.mm.smiley.a1
    public boolean a(z0 item, int i16, int i17) throws Throwable {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.f0 f0Var = this.f182830a;
        if (f0Var.f292775d < this.f182831b.value && (item instanceof a2)) {
            int i18 = e.f182757b;
            e eVar = d.f182746a;
            a2 a2Var = (a2) item;
            String key = String.valueOf(a2Var.f182730a.f182767d);
            eVar.getClass();
            kotlin.jvm.internal.o.g(key, "key");
            bq.q qVar = bq.q.f17332a;
            if (((on0.f) bq.q.f17333b.f17335b).k(key)) {
                this.f182832c.f292775d++;
            } else {
                this.f182833d.f292775d++;
            }
            f0Var.f292775d++;
            this.f182834e.getClass();
            Drawable drawableA = eVar.a(a2Var, true);
            if (drawableA != null) {
                this.f182835f.setSpan(new q0(drawableA, false, i16, i17), i16, i17, 33);
            }
        }
        return false;
    }
}
