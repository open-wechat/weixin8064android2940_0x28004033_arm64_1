package u73;

import com.tencent.mm.plugin.multitalk.ilinkservice.v4;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final b f370775a;

    /* renamed from: b, reason: collision with root package name */
    public final f83.b f370776b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f370777c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f370778d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f370779e;

    /* renamed from: f, reason: collision with root package name */
    public final v4 f370780f;

    public n(b decodeResultHandler, f83.b bufferManager) {
        o.g(decodeResultHandler, "decodeResultHandler");
        o.g(bufferManager, "bufferManager");
        this.f370775a = decodeResultHandler;
        this.f370776b = bufferManager;
        this.f370779e = oh5.h.a(new k(this));
        this.f370780f = new j(this);
    }
}
