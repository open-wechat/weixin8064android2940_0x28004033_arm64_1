package oo1;

import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.j;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh5.h;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final a f321169a;

    /* renamed from: b, reason: collision with root package name */
    public final yo1.b f321170b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f321171c;

    /* renamed from: d, reason: collision with root package name */
    public final j f321172d;

    public e(a decodeResultHandler, yo1.b bufferManager) {
        o.g(decodeResultHandler, "decodeResultHandler");
        o.g(bufferManager, "bufferManager");
        this.f321169a = decodeResultHandler;
        this.f321170b = bufferManager;
        h.a(new d(this));
        this.f321171c = new HashMap();
        this.f321172d = new c(this);
    }
}
