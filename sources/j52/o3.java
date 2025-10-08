package j52;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import wq4.it1;
import wq4.jp1;
import wq4.ms0;

/* loaded from: classes.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s3 f277144d;

    /* renamed from: e */
    public final /* synthetic */ Context f277145e;

    /* renamed from: f */
    public final /* synthetic */ long f277146f;

    /* renamed from: g */
    public final /* synthetic */ long f277147g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f277148h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(s3 s3Var, Context context, long j16, long j17, di5.l lVar) {
        super(1);
        this.f277144d = s3Var;
        this.f277145e = context;
        this.f277146f = j16;
        this.f277147g = j17;
        this.f277148h = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        jp1 jp1Var = (jp1) obj;
        if (jp1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLivePersonalCente", "showReplayCancelWidget:liveInfo is null", null);
        } else {
            int integer = jp1Var.getInteger(31);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "Current replay status: " + integer, null);
            s3 s3Var = this.f277144d;
            if (integer == 1) {
                String string = s3Var.getContext().getResources().getString(R.string.nn8);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(this.f277145e);
                b4Var.f198353c = string;
                b4Var.c();
            } else if (integer != 3) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLivePersonalCente", "showReplayCancelWidget Unexpected replay status: " + jp1Var.getInteger(31), null);
            } else {
                Context context = this.f277145e;
                long j16 = this.f277146f;
                long j17 = this.f277147g;
                s3Var.getClass();
                c2 c2Var = new c2(s3Var, context, this.f277148h);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "[cancelLongFeedGen]", null);
                ms0 ms0Var = new ms0();
                ms0Var.set(0, 0);
                it1 it1Var = new it1();
                it1Var.set(0, 0);
                it1Var.set(1, 0);
                it1Var.set(2, 0);
                it1Var.set(3, 0);
                it1Var.set(4, 0);
                it1Var.set(5, 1);
                it1Var.set(6, 0);
                ms0Var.set(1, com.tencent.mm.protobuf.g.b(it1Var.toByteArray()));
                s3Var.E3(context, j16, j17, ms0Var, c2Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
