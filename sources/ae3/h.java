package ae3;

import com.tencent.mm.plugin.palm.ui.PalmPrintMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.NoSuchAlgorithmException;
import oh5.f0;
import wq4.bz;

/* loaded from: classes13.dex */
public final class h implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f2713a;

    public h(k kVar) {
        this.f2713a = kVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws NoSuchAlgorithmException {
        byte[] bArrInitialProtobufBytes;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        t tVar = t.f2739a;
        k kVar = this.f2713a;
        String str = kVar.f2722d.f144071g;
        Integer numValueOf = Integer.valueOf(fVar.f66521b);
        String str2 = fVar.f66522c;
        bz bzVar = (bz) fVar.f66523d;
        tVar.c("checkpalmuseronlineopenresource", str, numValueOf, str2, (bzVar == null || (bArrInitialProtobufBytes = bzVar.initialProtobufBytes()) == null) ? null : Integer.valueOf(bArrInitialProtobufBytes.length));
        boolean zB = kotlin.jvm.internal.o.b(kVar.f2722d.f144072h, "1");
        m2.j("MicroMsg.PalmPrintLogic", "[doCheckPalmResult] resp: " + fVar + ", needPalmInfo:" + zB, null);
        int i16 = fVar.f66520a;
        g gVar = g.f2712a;
        if (i16 == 0 && fVar.f66521b == 0) {
            gVar.i(kVar.f2722d, 0, "ok", zB ? kVar.f2725g : null, zB ? kVar.f2726h : null);
        } else {
            PalmPrintMainUI palmPrintMainUI = kVar.f2722d;
            int i17 = fVar.f66521b;
            if (i17 == 0) {
                i17 = 80021;
            }
            int i18 = i17;
            String str3 = fVar.f66522c;
            gVar.i(palmPrintMainUI, i18, !(str3 == null || str3.length() == 0) ? fVar.f66522c : "ERR_PALM_SERVER_OPEN_RESULT_FAILED", zB ? kVar.f2725g : null, zB ? kVar.f2726h : null);
        }
        return f0.f319900a;
    }
}
