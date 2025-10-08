package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.protocal.protobuf.FinderObject;
import nt0.kc;
import wq4.ry3;

/* loaded from: classes2.dex */
public final class o2 implements oj0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f114920a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderObject f114921b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f114922c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vg2.b f114923d;

    public o2(boolean z16, FinderObject finderObject, String str, vg2.b bVar) {
        this.f114920a = z16;
        this.f114921b = finderObject;
        this.f114922c = str;
        this.f114923d = bVar;
    }

    @Override // oj0.f
    public void a(long j16) {
        if (this.f114920a) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "reportReadCacheTime: " + j16 + " feedId: " + ah0.v.t(this.f114921b.getId()) + " url: " + this.f114922c, null);
            vg2.b bVar = this.f114923d;
            ry3 ry3Var = bVar.f381535s;
            ry3Var.set(1, Long.valueOf((long) (((int) ry3Var.getLong(1)) | 1)));
            bVar.f381535s.set(2, Integer.valueOf((int) j16));
            bVar.f381535s.set(3, Long.valueOf(kc.c()));
        }
    }

    @Override // oj0.f
    public void b(long j16) {
        if (this.f114920a) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "reportDownloadTime: " + j16 + " feedId: " + ah0.v.t(this.f114921b.getId()) + " url: " + this.f114922c, null);
            vg2.b bVar = this.f114923d;
            ry3 ry3Var = bVar.f381535s;
            ry3Var.set(1, Long.valueOf((long) (((int) ry3Var.getLong(1)) | 1)));
            bVar.f381535s.set(2, Integer.valueOf((int) j16));
            bVar.f381535s.set(3, Long.valueOf(kc.c()));
        }
    }
}
