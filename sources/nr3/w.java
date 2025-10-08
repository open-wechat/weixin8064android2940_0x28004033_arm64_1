package nr3;

import android.content.Context;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class w implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ Context f313892a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f313893b;

    /* renamed from: c */
    public final /* synthetic */ kotlinx.coroutines.x0 f313894c;

    /* renamed from: d */
    public final /* synthetic */ di5.p f313895d;

    /* renamed from: e */
    public final /* synthetic */ CheckBox f313896e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 f313897f;

    /* renamed from: g */
    public final /* synthetic */ js3.w f313898g;

    /* renamed from: h */
    public final /* synthetic */ CheckBox f313899h;

    public w(Context context, com.tencent.mm.ui.widget.dialog.o3 o3Var, kotlinx.coroutines.x0 x0Var, di5.p pVar, CheckBox checkBox, com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 i2Var, js3.w wVar, CheckBox checkBox2) {
        this.f313892a = context;
        this.f313893b = o3Var;
        this.f313894c = x0Var;
        this.f313895d = pVar;
        this.f313896e = checkBox;
        this.f313897f = i2Var;
        this.f313898g = wVar;
        this.f313899h = checkBox2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7");
        Context context = this.f313892a;
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, context.getString(R.string.yv), this.f313892a.getString(R.string.j7k), true, true, null);
        this.f313893b.z();
        kotlinx.coroutines.x0 x0Var = this.f313894c;
        if (x0Var != null) {
            kotlinx.coroutines.q0 q0Var = y.f313923a;
            SnsMethodCalculate.markStartTimeMs("getExceptionHandler", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper");
            kotlinx.coroutines.q0 q0Var2 = y.f313923a;
            SnsMethodCalculate.markEndTimeMs("getExceptionHandler", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper");
            ((kotlinx.coroutines.b3) kotlinx.coroutines.l.d(x0Var, q0Var2, null, new u(r3VarP, this.f313895d, this.f313896e, this.f313897f, this.f313898g, this.f313899h, null), 2, null)).N(new v(r3VarP));
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7");
    }
}
