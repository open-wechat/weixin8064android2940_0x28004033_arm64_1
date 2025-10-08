package q40;

import bv4.n0;
import com.tencent.mm.autogen.events.DownloadPageActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.h4;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import q40.m0;
import qq1.c;

@cv4.b
/* loaded from: classes9.dex */
public final class m0 extends bv4.w implements r40.f0 {

    /* renamed from: f, reason: collision with root package name */
    public IListener f332983f;

    /* renamed from: d, reason: collision with root package name */
    public final int f332981d = 2;

    /* renamed from: e, reason: collision with root package name */
    public final String f332982e = "MicroMsg.NavigationJump3rdAppLogicService";

    /* renamed from: g, reason: collision with root package name */
    public String f332984g = "";

    public void aa(boolean z16) {
        StringBuilder sb6 = new StringBuilder("changeListenTencentMapDownloadPageEvent: ");
        sb6.append(z16);
        sb6.append(", ");
        sb6.append(this.f332983f != null);
        m2.j(this.f332982e, sb6.toString(), null);
        if (!z16) {
            IListener iListener = this.f332983f;
            if (iListener != null) {
                iListener.dead();
            }
            this.f332983f = null;
            return;
        }
        if (this.f332983f == null) {
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            IListener<DownloadPageActionEvent> iListener2 = new IListener<DownloadPageActionEvent>(b0Var) { // from class: com.tencent.mm.feature.location.NavigationJump3rdAppLogicService$changeListenTencentMapDownloadPageEvent$1
                {
                    this.__eventId = 556451357;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    DownloadPageActionEvent event = (DownloadPageActionEvent) iEvent;
                    o.g(event, "event");
                    h4 h4Var = event.f51441g;
                    if (!o.b(h4Var.f212993b, "mmdownloadapp_JjNedmtv7FDUquSYR5")) {
                        return true;
                    }
                    m0 m0Var = this.f63370d;
                    m0Var.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int i16 = h4Var.f212992a;
                    if (i16 >= 0) {
                        linkedHashMap.put("navigation_button_click", Integer.valueOf(i16));
                    }
                    String str = h4Var.f212992a == -1 ? "page_in" : "click_navigation_page";
                    v vVar = (v) n0.c(v.class);
                    c cVar = c.MainUI;
                    ((a) vVar).qc(50244, str, m0Var.da(linkedHashMap), 34048);
                    return true;
                }
            };
            this.f332983f = iListener2;
            iListener2.alive();
        }
    }

    public final Map da(Map map) {
        return ph5.c1.l(ph5.b1.d(new oh5.l("click_navigation_sid", this.f332984g)), map);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int fa(java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case -103524794: goto L29;
                case 40719148: goto L1e;
                case 744792033: goto L13;
                case 1254578009: goto L8;
                default: goto L7;
            }
        L7:
            goto L34
        L8:
            java.lang.String r0 = "com.autonavi.minimap"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L11
            goto L34
        L11:
            r2 = 3
            goto L35
        L13:
            java.lang.String r0 = "com.baidu.BaiduMap"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L1c
            goto L34
        L1c:
            r2 = 4
            goto L35
        L1e:
            java.lang.String r0 = "com.google.android.apps.maps"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L27
            goto L34
        L27:
            r2 = 2
            goto L35
        L29:
            java.lang.String r0 = "com.tencent.map"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L32
            goto L34
        L32:
            r2 = 1
            goto L35
        L34:
            r2 = 0
        L35:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: q40.m0.fa(java.lang.String):int");
    }

    public final boolean ga(Map map) {
        boolean zContainsKey = map.containsKey("com.tencent.map");
        m2.j(this.f332982e, "install tencent map: %s.", Boolean.valueOf(zContainsKey));
        return zContainsKey;
    }

    public final void ma(String str, boolean z16, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_installation", Integer.valueOf(z16 ? 1 : 0));
        linkedHashMap.put("navigation_software_id", Integer.valueOf(fa(str)));
        linkedHashMap.toString();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        qq1.c cVar = qq1.c.MainUI;
        ((kq1.a) vVar).qc(50243, "click_the_navigation_software", da(linkedHashMap), 34048);
    }
}
