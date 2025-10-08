package dz3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.NoSuchAlgorithmException;
import kotlin.coroutines.Continuation;
import tw4.e1;
import tw4.h4;

/* loaded from: classes4.dex */
public final class j0 implements c {

    /* renamed from: a */
    public final Context f217609a;

    public j0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f217609a = context;
    }

    @Override // dz3.c
    public h4 a() {
        SnsMethodCalculate.markStartTimeMs("buildMenuItem", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance");
        Context context = this.f217609a;
        h4 h4Var = new h4(context, 7, 0);
        h4Var.f367656i = is4.a.r(context, R.string.btq);
        SnsMethodCalculate.markEndTimeMs("buildMenuItem", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance");
        return h4Var;
    }

    @Override // dz3.c
    public Object b(di5.l lVar, Continuation continuation) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("handleSelect", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance");
        Context context = this.f217609a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        boolean zB = kk3.c.f290903a.b(activity, "com.tencent.phoenix", "A24DC0755072F64C480DC06DCD3412BF");
        e1.j(activity, zB ? R.string.ub : R.string.ua, R.string.yv, R.string.x1, R.string.sg, new h0(lVar, zB, activity), new i0(lVar));
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("handleSelect", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance");
        return f0Var;
    }

    @Override // dz3.c
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance");
    }

    @Override // dz3.c
    public boolean show() {
        SnsMethodCalculate.markStartTimeMs("show", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance");
        boolean zNa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_home_to_ponenix_enable, false);
        m2.j("MicroMsg.SecondCutConfig", "SecondCutEntrance: " + zNa, null);
        SnsMethodCalculate.markEndTimeMs("show", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance");
        return zNa;
    }

    @Override // dz3.c
    public int type() {
        SnsMethodCalculate.markStartTimeMs("type", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance");
        int iH = d.f217576i.h();
        SnsMethodCalculate.markEndTimeMs("type", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SecondCutEntrance");
        return iH;
    }
}
