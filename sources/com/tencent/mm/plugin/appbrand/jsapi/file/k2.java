package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.appbrand.jsapi.file.OpenFileRequest;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes13.dex */
public class k2 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenFileRequest.a f76316d;

    public k2(OpenFileRequest.a aVar) {
        this.f76316d = aVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCInteger iPCInteger = (IPCInteger) obj;
        if (iPCInteger == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.OpenFileRequest", "fav ipc callback data null", null);
            return;
        }
        int i16 = iPCInteger.f64404d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.OpenFileRequest", "fav result:%d", Integer.valueOf(i16));
        MMActivity activityContext = this.f76316d.getActivityContext();
        if (i16 == 0) {
            x3.h(new j2(this, activityContext));
        }
    }
}
