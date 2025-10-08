package qz3;

import android.os.HandlerThread;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import kotlinx.coroutines.h2;

/* loaded from: classes3.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f341237a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f341238b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static HandlerThread f341239c;

    /* renamed from: d, reason: collision with root package name */
    public static yk5.d f341240d;

    public static final /* synthetic */ HashMap a() {
        SnsMethodCalculate.markStartTimeMs("access$getDownloadingTask$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        HashMap map = f341237a;
        SnsMethodCalculate.markEndTimeMs("access$getDownloadingTask$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        return map;
    }

    public static final void b(String str) {
        SnsMethodCalculate.markStartTimeMs("removeTask", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("removeTask", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
            return;
        }
        yk5.d dVar = f341240d;
        if (dVar == null) {
            SnsMethodCalculate.markEndTimeMs("removeTask", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        } else {
            kotlinx.coroutines.l.d(h2.f293122d, dVar, null, new k(str, null), 2, null);
            SnsMethodCalculate.markEndTimeMs("removeTask", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        }
    }
}
