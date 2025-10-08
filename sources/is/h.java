package is;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.UUID;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f272260a;

    /* renamed from: b, reason: collision with root package name */
    public final gt.b f272261b;

    /* renamed from: c, reason: collision with root package name */
    public final xn4.h f272262c;

    /* renamed from: d, reason: collision with root package name */
    public final String f272263d;

    /* renamed from: e, reason: collision with root package name */
    public g73.f f272264e;

    /* renamed from: f, reason: collision with root package name */
    public int f272265f;

    /* renamed from: g, reason: collision with root package name */
    public int f272266g;

    /* renamed from: h, reason: collision with root package name */
    public WeakReference f272267h;

    public h(String mediaId, gt.b attachType, xn4.h dataItem, String downloadPath) {
        o.g(mediaId, "mediaId");
        o.g(attachType, "attachType");
        o.g(dataItem, "dataItem");
        o.g(downloadPath, "downloadPath");
        this.f272260a = mediaId;
        this.f272261b = attachType;
        this.f272262c = dataItem;
        this.f272263d = downloadPath;
        o.f(UUID.randomUUID().toString(), "toString(...)");
        new HashMap();
        this.f272265f = 1;
    }
}
