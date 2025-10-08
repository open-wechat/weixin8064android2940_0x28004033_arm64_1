package pq3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes3.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f329966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f329967e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f329968f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f329969g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(com.tencent.mm.ui.widget.dialog.r3 r3Var, int i16, Context context, SnsInfo snsInfo, Continuation continuation) {
        super(2, continuation);
        this.f329966d = r3Var;
        this.f329967e = i16;
        this.f329968f = context;
        this.f329969g = snsInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1$1");
        i3 i3Var = new i3(this.f329966d, this.f329967e, this.f329968f, this.f329969g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1$1");
        return i3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1$1");
        Object objInvokeSuspend = ((i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f329966d.dismiss();
        if (this.f329967e == 1) {
            Context context = this.f329968f;
            u7.e(context, context.getString(R.string.jf7), R.raw.sns_icons_filled_top);
            gx3.x0.f256933a.a(1, 2, this.f329969g);
        } else {
            this.f329968f.getString(R.string.jey);
            Context context2 = this.f329968f;
            u7.e(context2, context2.getString(R.string.jey), R.raw.sns_icons_filled_top_off);
            gx3.x0.f256933a.a(2, 2, this.f329969g);
        }
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
        }
        pz3.f fVar = (pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class);
        long j16 = this.f329969g.field_snsId;
        kt4.b bVar = kt4.b.f294019b;
        Boolean boolValueOf = Boolean.valueOf(fVar.W3(j16, kt4.b.f294021d));
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1$1");
        return boolValueOf;
    }
}
