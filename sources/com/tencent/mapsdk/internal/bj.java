package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.ko;
import com.tencent.mapsdk.shell.events.ReportEvent;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class bj {

    /* renamed from: a, reason: collision with root package name */
    private static volatile bj f30411a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f30412b = false;

    private bj() {
    }

    public static bj a() {
        if (f30411a == null) {
            synchronized (bj.class) {
                if (f30411a == null) {
                    f30411a = new bj();
                }
            }
        }
        return f30411a;
    }

    public final synchronized void a(bn bnVar) {
        if (this.f30412b) {
            return;
        }
        if (bnVar != null && !bnVar.w().a()) {
            ko.a((ko.g) new ko.g<Boolean>() { // from class: com.tencent.mapsdk.internal.bj.1
                private static Boolean a() {
                    try {
                        dx dxVar = (dx) cp.a(dx.class);
                        if (TextUtils.isEmpty(hn.e())) {
                            hn.e();
                        }
                        NetResponse netResponseLaunchStat = ((di) dxVar.i()).launchStat(hs.a(), URLEncoder.encode(hs.c(), ProtocolPackage.ServerEncoding), hn.d(), hn.e(), hn.j(), hn.k(), hn.n(), hn.c(), hn.g());
                        if (netResponseLaunchStat != null) {
                            LogUtil.b("LaunchStat data with response:".concat(new String(netResponseLaunchStat.data, netResponseLaunchStat.charset)));
                        }
                    } catch (Exception e16) {
                        LogUtil.d("err:" + e16.getMessage());
                    }
                    HashMap map = new HashMap();
                    map.put("cm_model", hs.c());
                    u.a();
                    new ReportEvent("cm_stat", map);
                    return Boolean.TRUE;
                }

                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return a();
                }
            }).a((ko.b.a) Boolean.FALSE);
            this.f30412b = true;
        }
    }
}
