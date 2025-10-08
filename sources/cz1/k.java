package cz1;

import com.tencent.mm.plugin.facedetect.model.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class k implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f207012a;

    public k(l lVar) {
        this.f207012a = lVar;
    }

    public void a(String str, int i16, int i17) {
        m2.j("MicroMsg.ExtQrCodeHandler", "hy: result: %s, code type: %d, code version: %d", str, Integer.valueOf(i16), Integer.valueOf(i17));
        boolean zK0 = x8.K0(str);
        l lVar = this.f207012a;
        if (!zK0) {
            lVar.c(new o(i16, str, i17));
        } else {
            m2.s("MicroMsg.ExtQrCodeHandler", "hy: not retrieved result!", null);
            lVar.c(null);
        }
    }
}
