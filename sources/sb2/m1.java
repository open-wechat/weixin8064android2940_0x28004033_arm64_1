package sb2;

import android.content.Context;
import android.graphics.Bitmap;
import qb2.fd;

/* loaded from: classes3.dex */
public final class m1 implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ od2.b2 f354530a;

    /* renamed from: b */
    public final /* synthetic */ fd f354531b;

    /* renamed from: c */
    public final /* synthetic */ Context f354532c;

    /* renamed from: d */
    public final /* synthetic */ o1 f354533d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.span.d0 f354534e;

    /* renamed from: f */
    public final /* synthetic */ int f354535f;

    public m1(od2.b2 b2Var, fd fdVar, Context context, o1 o1Var, com.tencent.mm.pluginsdk.ui.span.d0 d0Var, int i16) {
        this.f354530a = b2Var;
        this.f354531b = fdVar;
        this.f354532c = context;
        this.f354533d = o1Var;
        this.f354534e = d0Var;
        this.f354535f = i16;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        od2.b2 b2Var = this.f354530a;
        Object tag = b2Var.itemView.getTag();
        fd fdVar = this.f354531b;
        if (!kotlin.jvm.internal.o.b(tag, Long.valueOf(fdVar.l()))) {
            com.tencent.mm.sdk.platformtools.m2.j("CommentItemNotify", "onBindNotifyMsg tag:" + b2Var.itemView.getTag() + ", seq:" + fdVar.l(), null);
            return;
        }
        if (bitmap != null) {
            ah0.v.V(new l1(this.f354532c, bitmap, this.f354533d, this.f354534e, this.f354535f, this.f354530a));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("CommentItemNotify", "onBindNotifyMsg " + fdVar.l() + " resource is null!", null);
    }
}
