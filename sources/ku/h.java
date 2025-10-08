package ku;

import android.content.Context;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.BrandServiceCreationCenterInfoUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.i8;
import com.tencent.wechat.aff.brand_service.u;
import gu.w0;
import kotlin.jvm.internal.o;
import ku.h;
import ql.a0;
import sj1.w;

/* loaded from: classes12.dex */
public final class h {

    /* renamed from: a */
    public static final h f294039a = new h();

    /* renamed from: b */
    public static final r4 f294040b;

    /* renamed from: c */
    public static final w0 f294041c;

    /* renamed from: d */
    public static final IListener f294042d;

    static {
        r4 r4VarM = r4.M("brandService_accounts");
        o.f(r4VarM, "getSingleMMKV(...)");
        f294040b = r4VarM;
        f294041c = w0.f256071a;
        final b0 b0Var = b0.f50648d;
        f294042d = new IListener<BrandServiceCreationCenterInfoUpdateEvent>(b0Var) { // from class: com.tencent.mm.feature.brandecs.digest.BrandEcsFlutterDigestHelper$brandServiceCreationCenterInfoUpdateEvent$1
            {
                this.__eventId = -2069781423;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BrandServiceCreationCenterInfoUpdateEvent event = (BrandServiceCreationCenterInfoUpdateEvent) iEvent;
                o.g(event, "event");
                h.f294039a.a();
                return false;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:253:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0363  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 1067
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ku.h.a():void");
    }

    public final String b(String username, i8 info) {
        String strSubstring;
        String strSubstring2;
        o.g(username, "username");
        o.g(info, "info");
        if (info.getType() == -1879048173) {
            return j.f294044a.a(info);
        }
        String msgContent = username + ':' + info.j();
        w wVar = (w) n0.c(w.class);
        int type = info.getType();
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        ((com.tencent.mm.booter.notification.b) wVar).getClass();
        o.g(msgContent, "msgContent");
        String strL = a0.l(0, "service_officialaccounts", msgContent, type, context);
        int I = wk5.n0.I(strL, ":", 0, false, 6, null);
        if (I != -1) {
            strSubstring = strL.substring(0, I);
            o.f(strSubstring, "substring(...)");
            strSubstring2 = strL.substring(I + 1);
            o.f(strSubstring2, "substring(...)");
        } else {
            strSubstring = "";
            strSubstring2 = null;
        }
        return strSubstring + ':' + strSubstring2;
    }

    public final void c() {
        m2.j("MicroMsg.BrandEcsFlutterDigestHelper", "subscribeEvent", null);
        com.tencent.wechat.aff.brand_service.b0 b0Var = com.tencent.wechat.aff.brand_service.b0.f202669b;
        b0Var.a(Platform.ANDROID, a.f294032a);
        u.f202671b.u(Platform.ANDROID, b.f294033a);
        b0Var.e(Platform.ANDROID, c.f294034a);
        b0Var.d(Platform.ANDROID, d.f294035a);
        b0Var.f(Platform.ANDROID, e.f294036a);
        b0Var.c(Platform.ANDROID, f.f294037a);
        b0Var.b(Platform.ANDROID, g.f294038a);
        f294042d.alive();
    }
}
