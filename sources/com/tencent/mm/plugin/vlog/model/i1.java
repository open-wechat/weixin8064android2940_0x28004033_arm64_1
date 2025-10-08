package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.plugin.recordvideo.jumper.MediaEditReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.decoder.logger.Logger;
import wm4.f2;
import wm4.g2;

/* loaded from: classes13.dex */
public final class i1 implements l0 {

    /* renamed from: a */
    public final String f165545a;

    /* renamed from: b */
    public final int f165546b;

    /* renamed from: c */
    public final int f165547c;

    /* renamed from: d */
    public final int f165548d;

    /* renamed from: e */
    public final mj3.d f165549e;

    /* renamed from: f */
    public int f165550f;

    /* renamed from: g */
    public int f165551g;

    /* renamed from: h */
    public float f165552h;

    /* renamed from: i */
    public final y f165553i;

    /* renamed from: j */
    public int f165554j;

    /* renamed from: k */
    public final MediaEditReportInfo.EditItem f165555k;

    /* renamed from: l */
    public final l65.j f165556l;

    static {
        Logger.setLogProxy(new f2());
        Logger.setLevel(2);
        r65.b.f342889a = new g2();
        l65.m mVar = l65.m.f296207a;
        l65.m.f296209c = 4000L;
    }

    public i1(String path, int i16, int i17) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f165545a = path;
        this.f165546b = i16;
        this.f165547c = i17;
        int iHashCode = hashCode();
        this.f165548d = iHashCode;
        this.f165549e = new mj3.d(0L, false, 3, null);
        this.f165552h = 1.0f;
        this.f165553i = new y();
        this.f165554j = -1;
        this.f165555k = new MediaEditReportInfo.EditItem();
        m2.j("MicroMsg.VLogCompositionTrack", "create VLogCompositionTrack path:" + path + ", type:" + i16 + ", id:" + iHashCode, null);
        String strI = w6.i(path, false);
        this.f165556l = new l65.j(strI == null ? "" : strI, i16);
    }

    public void a(long j16) {
        this.f165556l.b(j16);
    }

    public void b(float f16) {
        l65.j jVar = this.f165556l;
        if (f16 > 0.0f) {
            jVar.f296193h = f16;
        } else {
            jVar.getClass();
        }
    }

    public void c(long j16) {
        this.f165556l.d(j16);
    }

    public void d(long j16) {
        this.f165556l.e(j16);
    }

    public /* synthetic */ i1(String str, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(str, i16, (i18 & 4) != 0 ? 0 : i17);
    }
}
