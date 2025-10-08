package sb2;

import android.content.Context;
import android.graphics.Bitmap;
import wq4.ub1;

/* loaded from: classes3.dex */
public final class z implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ od2.b2 f354618a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ub1 f354619b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f354620c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f354621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354622e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f354623f;

    public z(od2.b2 b2Var, ub1 ub1Var, f0 f0Var, Context context, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.f0 f0Var2) {
        this.f354618a = b2Var;
        this.f354619b = ub1Var;
        this.f354620c = f0Var;
        this.f354621d = context;
        this.f354622e = h0Var;
        this.f354623f = f0Var2;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        od2.b2 b2Var = this.f354618a;
        Object tag = b2Var.itemView.getTag();
        ub1 ub1Var = this.f354619b;
        boolean zB = kotlin.jvm.internal.o.b(tag, ub1Var.getString(4));
        f0 f0Var = this.f354620c;
        if (zB) {
            if (bitmap != null) {
                ah0.v.V(new y(this.f354621d, bitmap, f0Var, this.f354622e, this.f354623f, this.f354618a));
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(f0Var.f354483i, "onBindComboLiveRewardMsg resource is null!", null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(f0Var.f354483i, "onBindComboLiveRewardMsg tag:" + b2Var.itemView.getTag() + ",payload id:" + ub1Var.getString(4), null);
    }
}
