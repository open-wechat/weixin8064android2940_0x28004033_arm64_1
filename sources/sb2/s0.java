package sb2;

import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class s0 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ od2.b2 f354578a;

    /* renamed from: b */
    public final /* synthetic */ String f354579b;

    /* renamed from: c */
    public final /* synthetic */ t0 f354580c;

    /* renamed from: d */
    public final /* synthetic */ Context f354581d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.span.d0 f354582e;

    public s0(od2.b2 b2Var, String str, t0 t0Var, Context context, com.tencent.mm.pluginsdk.ui.span.d0 d0Var) {
        this.f354578a = b2Var;
        this.f354579b = str;
        this.f354580c = t0Var;
        this.f354581d = context;
        this.f354582e = d0Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        od2.b2 b2Var = this.f354578a;
        Object tag = b2Var.itemView.getTag();
        String str = this.f354579b;
        boolean zB = kotlin.jvm.internal.o.b(tag, str);
        t0 t0Var = this.f354580c;
        if (zB) {
            if (bitmap != null) {
                ah0.v.V(new r0(this.f354581d, bitmap, t0Var, this.f354582e, this.f354578a));
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(t0Var.f354591i, "CommentItemGiftWall resource is null!", null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(t0Var.f354591i, "onBind tag:" + b2Var.itemView.getTag() + ", old tag:" + str, null);
    }
}
