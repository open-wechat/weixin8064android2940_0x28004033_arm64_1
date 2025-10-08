package xr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f427282a;

    static {
        new b(null);
        f427282a = new c("global");
    }

    public c(String logTag) {
        o.g(logTag, "logTag");
        new LinkedHashMap();
        new LinkedHashMap();
    }

    public final c a(String tag) {
        SnsMethodCalculate.markStartTimeMs("begin", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        o.g(tag, "tag");
        SnsMethodCalculate.markEndTimeMs("begin", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        return this;
    }

    public final c b(String tag) {
        SnsMethodCalculate.markStartTimeMs("end", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        o.g(tag, "tag");
        SnsMethodCalculate.markEndTimeMs("end", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        return this;
    }

    public final c c(String tag) {
        SnsMethodCalculate.markStartTimeMs("markEnd", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        o.g(tag, "tag");
        SnsMethodCalculate.markEndTimeMs("markEnd", "com.tencent.mm.plugin.sns.ad.improve.helper.AdTrace");
        return this;
    }
}
