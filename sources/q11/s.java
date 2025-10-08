package q11;

import android.util.Log;
import com.tencent.mm.app.b0;
import com.tencent.mm.plugin.appbrand.config.WxaAttrStorageNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import gl.v8;
import gl.w8;
import ht4.i0;
import ht4.l0;
import java.util.List;
import kotlin.jvm.internal.o;
import q11.m;
import q11.n;
import rd5.t0;
import wk5.n0;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f332197d = {l0.getCreateSQLs(g.f332186r, "PersistentWxaSyncInvalidCodeCmd"), l0.getCreateSQLs(h.f332187r, "PersistentWxaSyncInvalidContactCmd")};

    /* renamed from: e, reason: collision with root package name */
    public static p f332198e;

    /* renamed from: f, reason: collision with root package name */
    public static o f332199f;

    /* renamed from: a, reason: collision with root package name */
    public final i0 f332200a;

    /* renamed from: b, reason: collision with root package name */
    public final q f332201b;

    /* renamed from: c, reason: collision with root package name */
    public final r f332202c;

    public s(i0 db6) {
        kotlin.jvm.internal.o.g(db6, "db");
        this.f332200a = db6;
        final b0 b0Var = b0.f50648d;
        new IListener<WxaAttrStorageNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.appcache.predownload.storage.WxaSyncCmdPersistentStorage$1
            {
                this.__eventId = -1646206336;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WxaAttrStorageNotifyEvent event = (WxaAttrStorageNotifyEvent) iEvent;
                o.g(event, "event");
                if (this.f71497d.f332200a.m()) {
                    dead();
                } else {
                    boolean z16 = true;
                    if (o.b("single", event.f72978g)) {
                        Object obj = event.f72980i;
                        String string = obj != null ? obj.toString() : null;
                        if (string != null && string.length() != 0) {
                            z16 = false;
                        }
                        if (!z16) {
                            ((t0) t0.f344539d).h(new m(this.f71497d, string), "MicroMsg.WxaSyncCmdPersistentStorage");
                        }
                    } else if (o.b("batch", event.f72978g)) {
                        Object obj2 = event.f72980i;
                        List list = obj2 instanceof List ? (List) obj2 : null;
                        if (list != null && !list.isEmpty()) {
                            z16 = false;
                        }
                        if (!z16) {
                            ((t0) t0.f344539d).h(new n(list, this.f71497d), "MicroMsg.WxaSyncCmdPersistentStorage");
                        }
                    }
                }
                return false;
            }
        }.alive();
        this.f332201b = new q(db6, g.f332186r, v8.f253165h);
        this.f332202c = new r(db6, h.f332187r, w8.f253346h);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x003a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.plugin.appbrand.appcache.z9 r14) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q11.s.a(com.tencent.mm.plugin.appbrand.appcache.z9):void");
    }

    public int b(String str) {
        if (str == null || str.length() == 0) {
            return -1;
        }
        h hVar = new h();
        hVar.field_username = str;
        if (this.f332202c.get(hVar, new String[0])) {
            return hVar.field_reportId;
        }
        return -1;
    }

    public boolean c(String str) {
        q qVar = this.f332201b;
        boolean z16 = true;
        if (str == null || str.length() == 0) {
            return false;
        }
        g gVar = new g();
        gVar.field_appId = str;
        try {
            if (qVar.get(gVar, new String[0])) {
                int i16 = gVar.field_reportId;
                boolean zDelete = qVar.delete(gVar, new String[0]);
                if (zDelete && f332199f != null) {
                    o11.f.INSTANCE.b(i16, 192);
                }
                z16 = zDelete;
            }
            return z16;
        } catch (Exception e16) {
            m2.e("MicroMsg.WxaSyncCmdPersistentStorage", "removeInvalidCodeTimestampForAppId appId:" + str + " exception:" + e16, null);
            return false;
        }
    }

    public boolean d(String str) {
        r rVar = this.f332202c;
        boolean z16 = true;
        if (str == null || str.length() == 0) {
            return false;
        }
        h hVar = new h();
        hVar.field_username = str;
        try {
            if (rVar.get(hVar, new String[0])) {
                int i16 = hVar.field_reportId;
                boolean zDelete = rVar.delete(hVar, new String[0]);
                if (zDelete && f332199f != null) {
                    o11.f.INSTANCE.b(i16, 200);
                }
                z16 = zDelete;
            }
            return z16;
        } catch (Exception e16) {
            m2.e("MicroMsg.WxaSyncCmdPersistentStorage", "removeInvalidContactTimestampForUsername username:" + str + ", exception:" + e16, null);
            return false;
        }
    }

    public final g e(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        g gVar = new g();
        gVar.field_appId = str;
        int iH = n0.H(str, '$', 0, false, 6, null);
        if (iH >= 0) {
            m2.e("MicroMsg.WxaSyncCmdPersistentStorage", "getInvalidCodeTimestampForAppId get invalid appId(" + str + "), stack:" + Log.getStackTraceString(new Throwable()), null);
            String strSubstring = str.substring(0, iH);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            gVar.field_appId = strSubstring;
            if (strSubstring.length() == 0) {
                return null;
            }
        }
        if (this.f332201b.get(gVar, new String[0])) {
            return gVar;
        }
        return null;
    }
}
