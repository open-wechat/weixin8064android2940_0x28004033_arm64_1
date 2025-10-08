package mh4;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public class x2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f305323a;

    /* renamed from: b, reason: collision with root package name */
    public final int f305324b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f305325c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public final List f305326d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public long f305327e;

    public x2(int i16) {
        this.f305323a = "MicroMsg.WebSearch.WebSearchPreloadMgr";
        this.f305324b = i16;
        this.f305323a = "MicroMsg.WebSearch.WebSearchPreloadMgr_" + i16;
    }

    public void a(String str) {
        if (!com.tencent.mm.sdk.platformtools.a3.v()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f305323a, "preload please call from tools proc", null);
            return;
        }
        if (this.f305325c.get()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f305323a, "preloading webview %s", Integer.valueOf(this.f305324b));
            return;
        }
        if (((LinkedList) this.f305326d).size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f305323a, "already preload webview %s", Integer.valueOf(this.f305324b));
            return;
        }
        this.f305325c.set(true);
        com.tencent.mm.sdk.platformtools.m2.j(this.f305323a, "start to preload webview %d", Integer.valueOf(this.f305324b));
        ((rd5.t0) rd5.t0.f344539d).B(new q2(this, str));
    }
}
