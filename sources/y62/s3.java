package y62;

import android.content.Context;
import com.tencent.mm.R;
import wq4.ng1;

/* loaded from: classes.dex */
public final class s3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f431668a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f431669b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u3 f431670c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ng1 f431671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f431672e;

    public s3(int i16, kotlin.jvm.internal.c0 c0Var, u3 u3Var, ng1 ng1Var, String str) {
        this.f431668a = i16;
        this.f431669b = c0Var;
        this.f431670c = u3Var;
        this.f431671d = ng1Var;
        this.f431672e = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            kotlin.jvm.internal.c0 c0Var = this.f431669b;
            ng1 ng1Var = this.f431671d;
            u3 u3Var = this.f431670c;
            int i16 = this.f431668a;
            if (i16 == 1) {
                c0Var.f292771d = true;
                u3Var.X3(new u7(ng1Var.getString(3), null, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47254nf0), null, R.drawable.f38527d01, R.color.aaz));
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                tw4.u7.m(context, context.getString(R.string.f47257nf3));
                if (ng1Var.getInteger(2) > 0) {
                    u3Var.a4(ng1Var.getInteger(2), "on subscribe");
                } else {
                    u3Var.a4(5000L, "on subscribe");
                }
                u3Var.b4(2);
            } else if (i16 == 2) {
                c0Var.f292771d = false;
                u3Var.X3(new u7(ng1Var.getString(3), null, this.f431672e, null, 0, 0, 48, null));
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                tw4.u7.h(context2, context2.getString(R.string.cn8));
                Long lValueOf = Long.valueOf(ng1Var.getInteger(1));
                if (!(lValueOf.longValue() > 0)) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    u3Var.a4(lValueOf.longValue(), "on unsubscribe");
                }
                u3Var.b4(4);
            }
        }
        return oh5.f0.f319900a;
    }
}
