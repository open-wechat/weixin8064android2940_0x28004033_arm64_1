package ck1;

import android.content.Context;
import wq4.oh5;
import wq4.rk5;

/* loaded from: classes12.dex */
public class f extends dk1.a {

    /* renamed from: k */
    public static vw4.b f24461k;

    /* renamed from: h */
    public CharSequence f24462h;

    /* renamed from: i */
    public String f24463i;

    /* renamed from: j */
    public final String f24464j;

    public f(Object obj, String str) {
        super(6, obj);
        this.f24464j = str;
    }

    @Override // vw4.c
    public void a(Context context, vw4.a aVar, Object... objArr) {
        Object obj;
        if (this.f387033c) {
            return;
        }
        if (context == null || aVar == null || (obj = this.f387032b) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizRecommDataItem", "Context or ViewHolder or DataItem or DataItem.data is null.", null);
            return;
        }
        if (!(aVar instanceof e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizRecommDataItem", "The DataItem is not a instance of BizProductViewHolder.", null);
            return;
        }
        if (!(obj instanceof rk5)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizRecommDataItem", "The data is not a instance of SearchOrRecommendItem.", null);
            return;
        }
        e eVar = (e) aVar;
        rk5 rk5Var = (rk5) obj;
        oh5 oh5Var = rk5Var.f409119e;
        String str = oh5Var != null ? oh5Var.f406577d : "";
        try {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = eVar.f24453c.getTextSize();
            ((w90.e) xVar).getClass();
            this.f24462h = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize);
        } catch (Exception unused) {
            this.f24462h = "";
        }
        this.f24463i = rk5Var.f409118d.f406577d;
    }

    @Override // vw4.c
    public vw4.a b() {
        return new e();
    }

    @Override // vw4.c
    public vw4.b c() {
        if (f24461k == null) {
            f24461k = new d(this);
        }
        return f24461k;
    }
}
