package com.tencent.mm.plugin.finder.live.widget;

import wq4.ok1;
import wq4.qx2;
import wq4.vx2;

/* loaded from: classes3.dex */
public final class l10 implements j11.p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ok1 f112397d;

    public l10(ok1 ok1Var) {
        this.f112397d = ok1Var;
    }

    @Override // j11.p0
    public String a() {
        String string;
        vx2 vx2Var;
        com.tencent.mm.protobuf.g byteString;
        qx2 qx2Var = (qx2) this.f112397d.getCustom(7);
        if (qx2Var == null || (vx2Var = (vx2) qx2Var.getCustom(10)) == null || (byteString = vx2Var.getByteString(3)) == null) {
            string = null;
        } else {
            try {
                lf0.g gVar = new lf0.g(byteString.i());
                gVar.r("usePushAnimation", true);
                string = gVar.toString();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderLiveVisitorGameTeamWidget", e16, "extraData error", new Object[0]);
            }
            if (string == null) {
                string = "";
            }
        }
        return string == null ? "" : string;
    }
}
