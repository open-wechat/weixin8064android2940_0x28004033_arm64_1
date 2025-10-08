package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final z f284578a = new z();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f284579b = new LinkedHashMap();

    public final void a(String localId, b0 postInfo) {
        SnsMethodCalculate.markStartTimeMs("addPostingItem", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionManager");
        kotlin.jvm.internal.o.g(localId, "localId");
        kotlin.jvm.internal.o.g(postInfo, "postInfo");
        f284579b.put(localId, postInfo);
        SnsMethodCalculate.markEndTimeMs("addPostingItem", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionManager");
    }

    public final b0 b(String localId) {
        SnsMethodCalculate.markStartTimeMs("findPostInfoByLocalId", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionManager");
        kotlin.jvm.internal.o.g(localId, "localId");
        b0 b0Var = (b0) ((LinkedHashMap) f284579b).get(localId);
        SnsMethodCalculate.markEndTimeMs("findPostInfoByLocalId", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionManager");
        return b0Var;
    }
}
