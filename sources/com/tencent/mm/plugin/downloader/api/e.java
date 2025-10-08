package com.tencent.mm.plugin.downloader.api;

import android.os.Looper;
import com.tencent.mm.autogen.events.GetAppIdByUrlEvent;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;
import qd3.p;

/* loaded from: classes9.dex */
class e implements k0 {
    private e() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        String strD = null;
        if (iPCString == null) {
            return null;
        }
        String str = iPCString.f64406d;
        String str2 = (String) ((ConcurrentHashMap) f.f91544b).get(str);
        if (x8.K0(str2)) {
            GetAppIdByUrlEvent getAppIdByUrlEvent = new GetAppIdByUrlEvent();
            getAppIdByUrlEvent.f51724g.f212798a = str;
            getAppIdByUrlEvent.e();
            str2 = getAppIdByUrlEvent.f51725h.f212923a;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            m2.j("MicroMsg.GameDownloadExtension", "getOpenId invoke in main thread", null);
            m mVarI = w.i(str2, false, false);
            if (mVarI != null && !x8.K0(mVarI.field_openId)) {
                strD = mVarI.field_openId;
            }
        } else {
            m2.j("MicroMsg.GameDownloadExtension", "getOpenId invoke in worker thread", null);
            strD = p.ya().d(str2);
        }
        return new IPCString(strD);
    }
}
