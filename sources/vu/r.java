package vu;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.m2;
import cv.k2;
import cv.n2;
import yy0.j1;

/* loaded from: classes12.dex */
public final class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f386173d;

    /* renamed from: e */
    public final /* synthetic */ p0 f386174e;

    public r(String str, p0 p0Var) {
        this.f386173d = str;
        this.f386174e = p0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n2 n2Var = n2.f206282a;
        String strG = j1.g(this.f386174e.f66635a.f395287h);
        kotlin.jvm.internal.o.f(strG, "skstringToString(...)");
        String type = this.f386173d;
        kotlin.jvm.internal.o.g(type, "type");
        if (!n2.f206286e) {
            m2.s("MicroMsg.FlutterBrandServiceBridge", "onReceiveXmlPush hasInit=" + n2.f206286e, null);
        } else if (gu.r.f256012a.f()) {
            com.tencent.wechat.aff.brand_service.u.f202671b.o(type, strG, k2.f206252a);
        } else {
            m2.e("MicroMsg.FlutterBrandServiceBridge", "onReceiveXmlPush but not use aff. discard this msg", null);
        }
    }
}
