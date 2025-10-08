package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.protocal.protobuf.FinderObject;
import nt0.kc;
import wq4.ry3;

/* loaded from: classes2.dex */
public final class q1 implements oj0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderObject f114948a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f114949b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ vg2.b f114950c;

    public q1(FinderObject finderObject, kotlin.jvm.internal.h0 h0Var, vg2.b bVar) {
        this.f114948a = finderObject;
        this.f114949b = h0Var;
        this.f114950c = bVar;
    }

    @Override // oj0.f
    public void a(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("LiveReplayConvert", "reportReadCacheTime: " + j16 + " feedId: " + ah0.v.t(this.f114948a.getId()) + " url: " + ((String) this.f114949b.f292782d), null);
        vg2.b bVar = this.f114950c;
        ry3 ry3Var = bVar.f381535s;
        ry3Var.set(1, Long.valueOf((long) (((int) ry3Var.getLong(1)) | 1)));
        bVar.f381535s.set(2, Integer.valueOf((int) j16));
        bVar.f381535s.set(3, Long.valueOf(kc.c()));
    }

    @Override // oj0.f
    public void b(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("LiveReplayConvert", "reportDownloadTime: " + j16 + " feedId: " + ah0.v.t(this.f114948a.getId()) + " url: " + ((String) this.f114949b.f292782d), null);
        vg2.b bVar = this.f114950c;
        ry3 ry3Var = bVar.f381535s;
        ry3Var.set(1, Long.valueOf((long) (((int) ry3Var.getLong(1)) | 1)));
        bVar.f381535s.set(2, Integer.valueOf((int) j16));
        bVar.f381535s.set(3, Long.valueOf(kc.c()));
    }
}
