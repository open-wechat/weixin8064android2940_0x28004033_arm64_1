package com.tencent.mm.app;

import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;

/* loaded from: classes11.dex */
public final class b3 extends d3 {

    /* renamed from: k, reason: collision with root package name */
    public final c3 f50653k;

    /* renamed from: l, reason: collision with root package name */
    public final c3 f50654l;

    /* renamed from: m, reason: collision with root package name */
    public final c3 f50655m;

    /* renamed from: n, reason: collision with root package name */
    public final c3 f50656n;

    /* renamed from: o, reason: collision with root package name */
    public final c3 f50657o;

    /* renamed from: p, reason: collision with root package name */
    public final c3 f50658p;

    /* renamed from: q, reason: collision with root package name */
    public final c3 f50659q;

    /* renamed from: r, reason: collision with root package name */
    public final c3 f50660r;

    /* renamed from: s, reason: collision with root package name */
    public final c3 f50661s;

    /* renamed from: t, reason: collision with root package name */
    public final c3 f50662t;

    /* renamed from: u, reason: collision with root package name */
    public final c3 f50663u;

    /* renamed from: v, reason: collision with root package name */
    public final c3 f50664v;

    public b3() {
        super("app.status", true);
        this.f50653k = new c3(this.f50694j, "history", false, false, null, null, null);
        this.f50654l = new c3(this.f50694j, TPDownloadProxyEnum.USER_DEVICE_ID, false, false, null, null, null);
        this.f50655m = new c3(this.f50694j, "start_time", false, false, null, null, null);
        this.f50656n = new c3(this.f50694j, "process", false, false, null, null, null);
        this.f50657o = new c3(this.f50694j, "current_thread", false, false, null, null, null);
        this.f50658p = new c3(this.f50694j, "foreground", false, false, null, null, null);
        this.f50659q = new c3(this.f50694j, "current_scene", false, false, null, null, null);
        this.f50660r = new c3(this.f50694j, "classloader", false, false, null, null, null);
        this.f50661s = new c3(this.f50694j, "activity_dump", false, false, null, null, null);
        this.f50662t = new c3(this.f50694j, "thread_dump", false, false, null, new b3$$a(), null);
        this.f50663u = new c3(this.f50694j, "storage", false, false, null, new b3$$b(), null);
        this.f50664v = new c3(this.f50694j, "memory", false, false, null, new b3$$c(), null);
    }
}
