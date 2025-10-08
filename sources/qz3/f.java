package qz3;

import android.content.Context;
import android.view.GestureDetector;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f341230a;

    /* renamed from: b, reason: collision with root package name */
    public final GestureDetector f341231b;

    public f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f341230a = "ImproveDebugUtil";
        this.f341231b = new GestureDetector(context, new e(this));
    }

    public static final /* synthetic */ String a(f fVar) {
        SnsMethodCalculate.markStartTimeMs("access$getTag$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil");
        String str = fVar.f341230a;
        SnsMethodCalculate.markEndTimeMs("access$getTag$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil");
        return str;
    }
}
