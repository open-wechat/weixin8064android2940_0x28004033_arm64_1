package dz3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import tw4.h4;

/* loaded from: classes4.dex */
public final class k0 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f217611a;

    /* renamed from: b, reason: collision with root package name */
    public final String f217612b;

    public k0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f217611a = context;
        this.f217612b = "MicroMsg.SpringEntrance";
    }

    @Override // dz3.c
    public h4 a() {
        SnsMethodCalculate.markStartTimeMs("buildMenuItem", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SpringEntrance");
        h4 h4VarK = kx3.g.k(this.f217611a);
        SnsMethodCalculate.markEndTimeMs("buildMenuItem", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SpringEntrance");
        return h4VarK;
    }

    @Override // dz3.c
    public Object b(di5.l lVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("handleSelect", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SpringEntrance");
        lVar.invoke(Boolean.TRUE);
        Context context = this.f217611a;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            kx3.g.E(activity);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("handleSelect", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SpringEntrance");
        return f0Var;
    }

    @Override // dz3.c
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SpringEntrance");
        m2.j(this.f217612b, "onActivityResult: " + i16 + ' ' + i17, null);
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SpringEntrance");
    }

    @Override // dz3.c
    public boolean show() {
        SnsMethodCalculate.markStartTimeMs("show", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SpringEntrance");
        boolean zV = kx3.g.v();
        SnsMethodCalculate.markEndTimeMs("show", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SpringEntrance");
        return zV;
    }

    @Override // dz3.c
    public int type() {
        SnsMethodCalculate.markStartTimeMs("type", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SpringEntrance");
        int iH = d.f217577m.h();
        SnsMethodCalculate.markEndTimeMs("type", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.SpringEntrance");
        return iH;
    }
}
