package uu3;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class v3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f376053d;

    /* renamed from: e */
    public Object f376054e;

    /* renamed from: f */
    public int f376055f;

    /* renamed from: g */
    public final /* synthetic */ Context f376056g;

    /* renamed from: h */
    public final /* synthetic */ SnsInfo f376057h;

    /* renamed from: i */
    public final /* synthetic */ z3 f376058i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(Context context, SnsInfo snsInfo, z3 z3Var, Continuation continuation) {
        super(2, continuation);
        this.f376056g = context;
        this.f376057h = snsInfo;
        this.f376058i = z3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2");
        v3 v3Var = new v3(this.f376056g, this.f376057h, this.f376058i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2");
        return v3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException, Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2");
        Object objInvokeSuspend = ((v3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewPreloader$preloadDynamicView$2");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.v3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
