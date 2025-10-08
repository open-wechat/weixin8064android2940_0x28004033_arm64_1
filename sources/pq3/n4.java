package pq3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.ad;

/* loaded from: classes.dex */
public final class n4 {

    /* renamed from: a */
    public static final n4 f330024a = new n4();

    /* renamed from: b */
    public static int f330025b = 0;

    /* renamed from: c */
    public static int f330026c = 10;

    public final void a(Context context, di5.a func) {
        SnsMethodCalculate.markStartTimeMs("showFirstSettingDialog", "com.tencent.mm.plugin.sns.SnsStarUIHelper");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(func, "func");
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 2, 0, false);
        o3Var.w(context.getResources().getString(R.string.jf2));
        o3Var.v(1);
        View viewInflate = ad.b(context).inflate(R.layout.crr, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        o3Var.j(viewInflate);
        o3Var.F = new l4(o3Var);
        o3Var.l(new m4(func));
        o3Var.A();
        SnsMethodCalculate.markStartTimeMs("setSnsFirstSettingIsShow", "com.tencent.mm.plugin.sns.ui.config.SnsStarConfig");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SNS_STAR_SETTING_TEACH_SHOW_INT, 1);
        SnsMethodCalculate.markEndTimeMs("setSnsFirstSettingIsShow", "com.tencent.mm.plugin.sns.ui.config.SnsStarConfig");
        SnsMethodCalculate.markEndTimeMs("showFirstSettingDialog", "com.tencent.mm.plugin.sns.SnsStarUIHelper");
    }
}
