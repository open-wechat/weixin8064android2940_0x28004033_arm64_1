package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f82468d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f82469e;

    public x(y yVar, boolean z16) {
        this.f82469e = yVar;
        this.f82468d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        y yVar = this.f82469e;
        if (yVar.f82471a.m(false)) {
            o0 o0Var = yVar.f82471a;
            k kVar = o0Var.C;
            if (kVar != null && (cVar = o0Var.f82437p) != null) {
                ((p0) kVar).b(cVar.f82341i, this.f82468d ? n.OTHER_VIDEO_AUTO_PLAY : n.OTHER_VIDEO_PLAY);
            }
            yVar.f82471a.a("processTransferFromOnPlay");
            m2.j(yVar.f82471a.f82422a, "processTransferFromOnPlay, clearPipVideoRelated", null);
            yVar.f82471a.e(true, true);
        }
    }
}
