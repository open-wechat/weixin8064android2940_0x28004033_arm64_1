package v00;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.l1;
import androidx.lifecycle.m1;
import bv4.n0;
import com.tencent.mm.plugin.finder.nearby.live.square.find.FinderLiveFindPageUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import l44.a0;
import qb2.xc;

@cv4.b
/* loaded from: classes9.dex */
public final class s extends bv4.w implements bc.n, m1 {

    /* renamed from: d, reason: collision with root package name */
    public final l1 f377689d = new l1();

    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa(android.content.Context r13, android.content.Intent r14) {
        /*
            r12 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.Class<l00.e> r0 = l00.e.class
            bv4.m r0 = bv4.n0.c(r0)
            l00.e r0 = (l00.e) r0
            k00.f r0 = (k00.f) r0
            java.lang.String r1 = ""
            java.lang.String r2 = "enterLiveEntranceUI"
            r0.Ba(r1, r2)
            qh2.d r0 = qh2.d.f337028a
            r1 = 1
            r0.i(r1)
            r0 = 0
            if (r14 == 0) goto L28
            java.lang.String r2 = "KEY_ENTER_LIVE_PARAM_INTENT_DATA"
            android.os.Parcelable r2 = r14.getParcelableExtra(r2)
            android.content.Intent r2 = (android.content.Intent) r2
            goto L29
        L28:
            r2 = r0
        L29:
            r3 = 0
            if (r2 != 0) goto L52
            if (r14 == 0) goto L38
            java.lang.String r2 = "nearby_live_forbid_enter_preload_params_key"
            boolean r2 = r14.getBooleanExtra(r2, r3)
            if (r2 != r1) goto L38
            goto L39
        L38:
            r1 = r3
        L39:
            if (r1 != 0) goto L52
            fc5.e r5 = fc5.e.f227798e
            java.lang.Class<fc5.f> r1 = fc5.f.class
            bv4.m r1 = bv4.n0.c(r1)
            java.lang.String r2 = "getService(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            r4 = r1
            fc5.f r4 = (fc5.f) r4
            r6 = 0
            r7 = 0
            r8 = 6
            r9 = 0
            fc5.f.Be(r4, r5, r6, r7, r8, r9)
        L52:
            if (r14 != 0) goto L59
            android.content.Intent r14 = new android.content.Intent
            r14.<init>()
        L59:
            boolean r1 = r13 instanceof android.app.Activity
            if (r1 != 0) goto L5e
            r0 = r14
        L5e:
            if (r0 == 0) goto L65
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r0.addFlags(r2)
        L65:
            java.lang.Class<pp2.b8> r0 = pp2.b8.class
            bv4.m r2 = bv4.n0.c(r0)
            pp2.b8 r2 = (pp2.b8) r2
            com.tencent.mm.plugin.finder.service.l3 r2 = (com.tencent.mm.plugin.finder.service.l3) r2
            boolean r2 = r2.Ca(r13)
            if (r2 != 0) goto L8f
            if (r1 == 0) goto L89
            bv4.m r0 = bv4.n0.c(r0)
            pp2.b8 r0 = (pp2.b8) r0
            r1 = r13
            android.app.Activity r1 = (android.app.Activity) r1
            com.tencent.mm.plugin.finder.service.l3 r0 = (com.tencent.mm.plugin.finder.service.l3) r0
            boolean r0 = r0.ga(r1)
            if (r0 == 0) goto L89
            goto L8f
        L89:
            java.lang.Class<com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceUI> r0 = com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceUI.class
            r14.setClass(r13, r0)
            goto L94
        L8f:
            java.lang.Class<com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceWithAffinityUI> r0 = com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceWithAffinityUI.class
            r14.setClass(r13, r0)
        L94:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.add(r14)
            java.util.Collections.reverse(r0)
            java.lang.Object[] r5 = r0.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter"
            java.lang.String r7 = "enterLiveEntranceUI"
            java.lang.String r8 = "(Landroid/content/Context;Landroid/content/Intent;)V"
            java.lang.String r9 = "Undefined"
            java.lang.String r10 = "startActivity"
            java.lang.String r11 = "(Landroid/content/Intent;)V"
            r4 = r13
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r14 = r0.get(r3)
            android.content.Intent r14 = (android.content.Intent) r14
            r13.startActivity(r14)
            java.lang.String r1 = "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter"
            java.lang.String r2 = "enterLiveEntranceUI"
            java.lang.String r3 = "(Landroid/content/Context;Landroid/content/Intent;)V"
            java.lang.String r4 = "Undefined"
            java.lang.String r5 = "startActivity"
            java.lang.String r6 = "(Landroid/content/Intent;)V"
            r0 = r13
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v00.s.aa(android.content.Context, android.content.Intent):void");
    }

    public void da(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        ((k00.f) ((l00.e) n0.c(l00.e.class))).Ba("", "enterFinderLiveFindPageUI");
        if (intent == null) {
            intent = new Intent();
        }
        mh2.d dVar = mh2.d.f304978a;
        dVar.k(intent);
        qh2.s sVar = qh2.s.f337091a;
        sVar.c(true, false);
        if (!sVar.a()) {
            dVar.l(intent, 88890, 0, "\u63a8\u8350");
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderLiveFindPageUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterFinderLiveFindPageUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterFinderLiveFindPageUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void fa(Context context, Intent intent, String themeId) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(themeId, "themeId");
        if (((a0) n0.c(a0.class)).isTeenMode()) {
            m2.s("FinderLiveSquareService", "enterLiveSpecialThemeUI: is in teen mode, themeId=".concat(themeId), null);
            ((a0) n0.c(a0.class)).b8(context);
            return;
        }
        Intent intent2 = intent == null ? new Intent() : intent;
        if (!intent2.hasExtra("KEY_PARAMS_CONFIG_THEME_SPECIAL_BUBBLE_KEY")) {
            xc.f335132j.b(intent2, new xc(themeId, "", "", null, null, null, false, 0, 0, false));
        }
        m2.j("FinderLiveSquareService", "enterLiveSpecialThemeUI: enter live theme, themeId=".concat(themeId), null);
        vf2.i.f381328a.a(context, intent2);
    }

    public int ga(int i16, int i17) {
        return (i16 * 100000) + jg2.a.f279819a.a(i16, i17);
    }

    @Override // androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public l1 getViewModel() {
        return this.f377689d;
    }
}
