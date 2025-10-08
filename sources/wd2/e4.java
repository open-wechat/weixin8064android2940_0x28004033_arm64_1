package wd2;

import android.content.Context;
import android.os.MessageQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes13.dex */
public final class e4 extends d05.k0 implements v52.a5 {

    /* renamed from: e, reason: collision with root package name */
    public boolean f390848e;

    /* renamed from: d, reason: collision with root package name */
    public final List f390847d = Collections.synchronizedList(new ArrayList());

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f390849f = oh5.h.a(c4.f390817d);

    /* renamed from: g, reason: collision with root package name */
    public final MessageQueue.IdleHandler f390850g = new d4(this);

    public e4() {
        pl2.j jVar = pl2.j.f328145d;
        pl2.j.f328150i.add(new a4(this));
    }

    public xh0.w A3(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        boolean z16 = false;
        if (i16 == 1 || !B3()) {
            return new yh0.c(context, i16, false);
        }
        List preloadPlayer = this.f390847d;
        kotlin.jvm.internal.o.f(preloadPlayer, "preloadPlayer");
        yh0.c cVar = (yh0.c) ph5.h0.B(preloadPlayer);
        if (cVar == null) {
            cVar = new yh0.c(context, i16, true);
        } else {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePlayerFactory", "getOrCreate: useCache=" + z16 + ", customRenderMode=" + i16, null);
        ah0.v.V(new b4("getOrCreate", this));
        if (cVar.S == i16) {
            return cVar;
        }
        cVar.S = i16;
        cVar.D = i16;
        ((yh0.i) cVar.m()).f436889b.P3(i16);
        return cVar;
    }

    public final boolean B3() {
        return ((Boolean) ((oh5.n) this.f390849f).getValue()).booleanValue();
    }
}
