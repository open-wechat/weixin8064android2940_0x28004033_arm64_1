package dz3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.h4;

/* loaded from: classes4.dex */
public final class g0 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f217596a;

    public g0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f217596a = context;
    }

    @Override // dz3.c
    public h4 a() {
        SnsMethodCalculate.markStartTimeMs("buildMenuItem", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.RecordEntrance");
        Context context = this.f217596a;
        h4 h4Var = new h4(context, 3, 0);
        h4Var.f367656i = is4.a.r(context, R.string.f46378u4);
        h4Var.f367660p = is4.a.r(context, R.string.f46383u9);
        SnsMethodCalculate.markEndTimeMs("buildMenuItem", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.RecordEntrance");
        return h4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @Override // dz3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(di5.l r37, kotlin.coroutines.Continuation r38) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz3.g0.b(di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // dz3.c
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.RecordEntrance");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.RecordEntrance");
    }

    @Override // dz3.c
    public boolean show() {
        SnsMethodCalculate.markStartTimeMs("show", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.RecordEntrance");
        SnsMethodCalculate.markEndTimeMs("show", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.RecordEntrance");
        return true;
    }

    @Override // dz3.c
    public int type() {
        SnsMethodCalculate.markStartTimeMs("type", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.RecordEntrance");
        int iH = d.f217574g.h();
        SnsMethodCalculate.markEndTimeMs("type", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.RecordEntrance");
        return iH;
    }
}
