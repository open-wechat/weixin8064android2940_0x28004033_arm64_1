package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import dl.s2;

/* loaded from: classes6.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f179315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f179316e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f179317f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f179318g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f179319h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f179320i;

    public j(p pVar, int i16, int i17, String str, int i18, boolean z16, String str2) {
        this.f179315d = i16;
        this.f179316e = i17;
        this.f179317f = str;
        this.f179318g = i18;
        this.f179319h = z16;
        this.f179320i = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = new CheckResUpdateCacheFileEvent();
        int i16 = this.f179315d;
        s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
        s2Var.f214046a = i16;
        s2Var.f214047b = this.f179316e;
        s2Var.f214048c = this.f179317f;
        s2Var.f214049d = this.f179318g;
        s2Var.f214050e = this.f179319h;
        s2Var.f214051f = this.f179320i;
        checkResUpdateCacheFileEvent.e();
    }
}
