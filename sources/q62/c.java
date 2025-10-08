package q62;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.i;
import com.tencent.mm.plugin.finder.live.view.finderlivelogo.FinderLiveLogoGroupView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import tb2.e;

/* loaded from: classes3.dex */
public final class c implements a {

    /* renamed from: d */
    public final View f333469d;

    /* renamed from: e */
    public final Context f333470e;

    /* renamed from: f */
    public b f333471f;

    /* renamed from: g */
    public List f333472g;

    public c(View viewRoot, Context context, e liveData, aj0.c statusMonitor, i plugin) {
        o.g(viewRoot, "viewRoot");
        o.g(context, "context");
        o.g(liveData, "liveData");
        o.g(statusMonitor, "statusMonitor");
        o.g(plugin, "plugin");
        this.f333469d = viewRoot;
        this.f333470e = context;
        this.f333472g = new ArrayList();
    }

    public final void c() {
        b bVar = this.f333471f;
        if (bVar != null) {
            FinderLiveLogoGroupView finderLiveLogoGroupView = ((d) bVar).f333474e;
            if (finderLiveLogoGroupView != null) {
                finderLiveLogoGroupView.setVisibility(8);
            }
            if (finderLiveLogoGroupView != null) {
                m2.j("FinderLiveLogoGroupView", "#reset", null);
                q2 q2Var = finderLiveLogoGroupView.f109953e;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                ((ArrayList) finderLiveLogoGroupView.f109955g).clear();
                finderLiveLogoGroupView.f109956h = null;
                finderLiveLogoGroupView.f109954f.removeAllViews();
                finderLiveLogoGroupView.f109957i = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(java.util.List r11) {
        /*
            r10 = this;
            java.lang.String r0 = "FinderLiveLogoPresenter"
            java.lang.String r1 = "#updateBubbleInfo"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            if (r11 == 0) goto L78
            boolean r1 = r11.isEmpty()
            if (r1 == 0) goto L11
            goto L78
        L11:
            r10.f333472g = r11
            q62.b r0 = r10.f333471f
            if (r0 == 0) goto L77
            q62.d r0 = (q62.d) r0
            boolean r1 = r11.isEmpty()
            r3 = 1
            r1 = r1 ^ r3
            if (r1 == 0) goto L77
            r1 = 0
            com.tencent.mm.plugin.finder.live.view.finderlivelogo.FinderLiveLogoGroupView r0 = r0.f333474e
            if (r0 == 0) goto L71
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "#render taskInfo size: "
            r4.<init>(r5)
            int r5 = r11.size()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "FinderLiveLogoGroupView"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r4, r2)
            java.util.List r4 = r0.f109955g
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            r4.clear()
            r4.addAll(r11)
            kotlinx.coroutines.q2 r11 = r0.f109953e
            if (r11 == 0) goto L59
            kotlinx.coroutines.a r11 = (kotlinx.coroutines.a) r11
            boolean r11 = r11.a()
            r11 = r11 ^ r3
            if (r11 != r3) goto L56
            r11 = r3
            goto L57
        L56:
            r11 = r1
        L57:
            if (r11 == 0) goto L71
        L59:
            kotlinx.coroutines.q2 r11 = r0.f109953e
            if (r11 == 0) goto L60
            kotlinx.coroutines.o2.a(r11, r2, r3, r2)
        L60:
            kotlinx.coroutines.x0 r4 = r0.f109952d
            r5 = 0
            r6 = 0
            rd2.b r7 = new rd2.b
            r7.<init>(r0, r2)
            r8 = 3
            r9 = 0
            kotlinx.coroutines.q2 r11 = kotlinx.coroutines.l.d(r4, r5, r6, r7, r8, r9)
            r0.f109953e = r11
        L71:
            if (r0 != 0) goto L74
            goto L77
        L74:
            r0.setVisibility(r1)
        L77:
            return
        L78:
            ph5.p0 r11 = ph5.p0.f327427d
            r10.f333472g = r11
            r10.c()
            java.lang.String r11 = "#updateBubbleInfo data is null, return"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r11, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q62.c.e(java.util.List):void");
    }

    @Override // gj2.a
    public void onDetach() {
        c();
    }
}
