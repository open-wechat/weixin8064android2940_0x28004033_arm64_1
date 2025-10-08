package sb2;

import android.content.Context;
import android.graphics.Bitmap;
import wq4.zb1;

/* loaded from: classes3.dex */
public final class n0 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ zb1 f354537a;

    /* renamed from: b */
    public final /* synthetic */ od2.b2 f354538b;

    /* renamed from: c */
    public final /* synthetic */ o0 f354539c;

    /* renamed from: d */
    public final /* synthetic */ Context f354540d;

    /* renamed from: e */
    public final /* synthetic */ oh5.l f354541e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.span.d0 f354542f;

    public n0(zb1 zb1Var, od2.b2 b2Var, o0 o0Var, Context context, oh5.l lVar, com.tencent.mm.pluginsdk.ui.span.d0 d0Var) {
        this.f354537a = zb1Var;
        this.f354538b = b2Var;
        this.f354539c = o0Var;
        this.f354540d = context;
        this.f354541e = lVar;
        this.f354542f = d0Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        StringBuilder sb6 = new StringBuilder();
        zb1 zb1Var = this.f354537a;
        sb6.append(zb1Var.getString(0));
        sb6.append('_');
        sb6.append(zb1Var.getString(1));
        sb6.append('_');
        sb6.append(zb1Var.getInteger(2));
        String string = sb6.toString();
        od2.b2 b2Var = this.f354538b;
        boolean zB = kotlin.jvm.internal.o.b(b2Var.itemView.getTag(), string);
        o0 o0Var = this.f354539c;
        if (zB) {
            if (bitmap != null) {
                ah0.v.V(new m0(this.f354540d, bitmap, o0Var, this.f354541e, this.f354542f, this.f354538b));
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(o0Var.f354546i, "CommentItemGiftFund resource is null!", null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(o0Var.f354546i, "onBind tag:" + b2Var.itemView.getTag() + ", old tag:" + string, null);
    }
}
