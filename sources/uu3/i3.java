package uu3;

import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f375839d;

    /* renamed from: e, reason: collision with root package name */
    public int f375840e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f375841f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d3 f375842g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f375843h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ImageView.ScaleType f375844i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(JSONObject jSONObject, d3 d3Var, AppCompatImageView appCompatImageView, ImageView.ScaleType scaleType, Continuation continuation) {
        super(2, continuation);
        this.f375841f = jSONObject;
        this.f375842g = d3Var;
        this.f375843h = appCompatImageView;
        this.f375844i = scaleType;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$applyImage$1");
        i3 i3Var = new i3(this.f375841f, this.f375842g, this.f375843h, this.f375844i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$applyImage$1");
        return i3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$applyImage$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$applyImage$1");
        Object objInvokeSuspend = ((i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$applyImage$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$applyImage$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0188 A[PHI: r20 r21
  0x0188: PHI (r20v5 java.lang.String) = (r20v3 java.lang.String), (r20v9 java.lang.String) binds: [B:64:0x0182, B:55:0x015f] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r21v5 uh5.a) = (r21v3 uh5.a), (r21v9 uh5.a) binds: [B:64:0x0182, B:55:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0227  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.i3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
