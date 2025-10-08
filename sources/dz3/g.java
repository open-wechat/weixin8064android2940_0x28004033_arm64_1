package dz3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f217595d;

    public g(h hVar) {
        this.f217595d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance$handleSelect$2");
        h hVar = this.f217595d;
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
        Context context = hVar.f217597a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance$handleSelect$2");
    }
}
