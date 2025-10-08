package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nr3.b5;
import pp2.q8;

/* loaded from: classes2.dex */
public final class a2 implements wi2.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2 f118555a;

    public a2(c2 c2Var) {
        this.f118555a = c2Var;
    }

    @Override // wi2.r
    public void a(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    @Override // wi2.r
    public void b(String mediaId, dj2.m task) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        q8 q8Var = this.f118555a.f118573b;
        if (q8Var != null) {
            ((b5) q8Var).a(task.W1);
        }
    }

    @Override // wi2.r
    public void c(String mediaId, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        q8 q8Var = this.f118555a.f118573b;
        if (q8Var != null) {
            ((b5) q8Var).a(task.W1);
        }
    }

    @Override // wi2.r
    public void d(String mediaId, String msg, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(task, "task");
        q8 q8Var = this.f118555a.f118573b;
        if (q8Var != null) {
            ((b5) q8Var).a(task.W1);
        }
    }

    @Override // wi2.r
    public void e(String mediaId, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
    }

    @Override // wi2.r
    public void f(String mediaId, int i16, int i17, String fileFormat, String codingFormat, dj2.m task) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(fileFormat, "fileFormat");
        kotlin.jvm.internal.o.g(codingFormat, "codingFormat");
        kotlin.jvm.internal.o.g(task, "task");
        if (this.f118555a.f118573b != null) {
            long j16 = task.W1;
            SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$AdPreloadVideoCallback");
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdPreloadHelper", "preloadVideo onStart, feedId is " + j16, null);
            SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$AdPreloadVideoCallback");
        }
    }

    @Override // wi2.r
    public void g(String mediaId, int i16, long j16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    @Override // wi2.r
    public void h(String mediaId, boolean z16, int i16, dj2.m task, long j16, int i17, int i18) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        if (this.f118555a.f118573b != null) {
            long j17 = task.W1;
            SnsMethodCalculate.markStartTimeMs("onSuccessfully", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$AdPreloadVideoCallback");
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdPreloadHelper", "preloadVideo onSuccessfully, feedId is " + j17 + ", isAllCompleted is " + z16 + ", percent is " + i16 + ", receivedSize is " + j16, null);
            SnsMethodCalculate.markEndTimeMs("onSuccessfully", "com.tencent.mm.plugin.sns.ad.helper.FinderAdPreloadHelper$AdPreloadVideoCallback");
        }
    }
}
