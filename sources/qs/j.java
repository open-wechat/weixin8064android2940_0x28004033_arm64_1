package qs;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final i73.k f339432a;

    /* renamed from: b, reason: collision with root package name */
    public final g73.f f339433b;

    /* renamed from: c, reason: collision with root package name */
    public final xn4.h f339434c;

    /* renamed from: d, reason: collision with root package name */
    public g73.d f339435d;

    /* renamed from: e, reason: collision with root package name */
    public g73.f f339436e;

    /* renamed from: f, reason: collision with root package name */
    public int f339437f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f339438g;

    public j(i73.k sendTask, g73.f recordMsgInfo, xn4.h recordDataItem) {
        o.g(sendTask, "sendTask");
        o.g(recordMsgInfo, "recordMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        this.f339432a = sendTask;
        this.f339433b = recordMsgInfo;
        this.f339434c = recordDataItem;
        this.f339437f = 1;
        this.f339438g = new LinkedHashMap();
    }
}
