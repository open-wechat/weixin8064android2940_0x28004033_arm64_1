package fe0;

import android.content.Intent;
import ar4.c;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.autogen.events.WebViewExWindowCloseEvent;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import dl.si;
import fe0.b;
import fe0.i;
import i40.g0;
import kotlin.jvm.internal.o;
import zn4.a;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a */
    public static final i f227985a = new i();

    /* renamed from: b */
    public static zn4.a f227986b;

    /* renamed from: c */
    public static final IListener f227987c;

    /* renamed from: d */
    public static final IListener f227988d;

    static {
        final b0 b0Var = b0.f50648d;
        f227987c = new IListener<WebViewExWindowCloseEvent>(b0Var) { // from class: com.tencent.mm.guidance.CommonLiteAppGuidanceManager$exWindowCloseEventIListener$1
            {
                this.__eventId = 1684674094;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0091  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r10) {
                /*
                    r9 = this;
                    com.tencent.mm.autogen.events.WebViewExWindowCloseEvent r10 = (com.tencent.mm.autogen.events.WebViewExWindowCloseEvent) r10
                    java.lang.String r0 = "event"
                    kotlin.jvm.internal.o.g(r10, r0)
                    dl.p20 r0 = r10.f52330g
                    java.lang.String r0 = r0.f213809a
                    java.lang.String r1 = "escape_common_lite_app_guidance"
                    boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
                    r1 = 0
                    if (r0 == 0) goto L99
                    fe0.i r0 = fe0.i.f227985a
                    zn4.a r2 = fe0.i.f227986b
                    java.lang.String r3 = "MicroMsg.CommonLiteAppGuidanceManager"
                    r4 = 0
                    if (r2 == 0) goto L91
                    java.lang.String r5 = r2.p()
                    java.lang.String r6 = "yes"
                    boolean r5 = kotlin.jvm.internal.o.b(r5, r6)
                    if (r5 == 0) goto L53
                    android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
                    r6 = 2131756065(0x7f100421, float:1.9143027E38)
                    java.lang.String r6 = r5.getString(r6)
                    fe0.e r7 = fe0.e.f227981d
                    com.tencent.mm.ui.widget.dialog.r3 r5 = com.tencent.mm.ui.widget.dialog.r3.d(r5, r6, r1, r1, r7)
                    r5.show()
                    rg0.m r6 = rg0.j1.b()
                    rg0.b r6 = r6.f345549g
                    com.tencent.mm.sdk.coroutines.LifecycleScope r6 = r6.f345451e
                    if (r6 == 0) goto L51
                    fe0.d r7 = new fe0.d
                    r7.<init>(r2, r10, r5, r4)
                    r2 = 1
                    kotlinx.coroutines.q2 r2 = us4.i.d(r6, r4, r7, r2, r4)
                    goto L8f
                L51:
                    r2 = r4
                    goto L8f
                L53:
                    java.lang.String r5 = "closeWindow !isSyncEscape"
                    com.tencent.mm.sdk.platformtools.m2.e(r3, r5, r4)
                    r0.a(r10)
                    oz0.c r5 = new oz0.c
                    int r6 = r2.k()
                    rg0.b0 r7 = rg0.j1.u()
                    com.tencent.mm.storage.r2 r7 = r7.d()
                    r8 = 274436(0x43004, float:3.84567E-40)
                    java.lang.Object r7 = r7.l(r8, r4)
                    boolean r8 = r7 instanceof java.lang.String
                    if (r8 == 0) goto L77
                    java.lang.String r7 = (java.lang.String) r7
                    goto L78
                L77:
                    r7 = r4
                L78:
                    if (r7 != 0) goto L7c
                    java.lang.String r7 = ""
                L7c:
                    java.lang.String r2 = r2.o()
                    r5.<init>(r6, r7, r2)
                    com.tencent.mm.modelbase.s1 r2 = rg0.j1.d()
                    boolean r2 = r2.h(r5, r1)
                    java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                L8f:
                    if (r2 != 0) goto L99
                L91:
                    java.lang.String r2 = "closeWindow without lastInfo"
                    com.tencent.mm.sdk.platformtools.m2.e(r3, r2, r4)
                    r0.a(r10)
                L99:
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.guidance.CommonLiteAppGuidanceManager$exWindowCloseEventIListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        f227988d = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.guidance.CommonLiteAppGuidanceManager$liteAppWindowCloseEventIListener$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiteAppLifeCycleEvent event = (LiteAppLifeCycleEvent) iEvent;
                o.g(event, "event");
                si siVar = event.f51815g;
                if (siVar.f214096a != 3) {
                    return false;
                }
                String str = siVar.f214098c;
                a aVar = i.f227986b;
                if (!x8.D0(str, aVar != null ? aVar.getAppid() : null)) {
                    return false;
                }
                m2.j("MicroMsg.CommonLiteAppGuidanceManager", "closeLiteApp", null);
                i iVar = i.f227985a;
                d0.d(z9.f182650b, null, c.class, b.f227974d);
                return false;
            }
        };
    }

    public final void a(WebViewExWindowCloseEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        Object obj = event.f52330g.f213810b.get("liteAppUuid");
        String str = obj instanceof String ? (String) obj : null;
        long j16 = str != null ? Long.parseLong(str) : 0L;
        m2.j("MicroMsg.CommonLiteAppGuidanceManager", "NEXT_ESCAPE_COMMON_LITE_APP_GUIDANCE, liteAppUuid=" + j16, null);
        g0 g0Var = (g0) n0.c(g0.class);
        Intent intent = new Intent();
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        LiteAppCenter.closeWindow(j16, intent);
    }
}
