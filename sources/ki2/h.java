package ki2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.d0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.d2;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.x0;
import oh5.n;
import x90.x;
import y42.l0;
import y42.t2;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a */
    public static final h f289923a = new h();

    /* renamed from: b */
    public static final oh5.g f289924b = oh5.h.a(a.f289901d);

    /* renamed from: c */
    public static final oh5.g f289925c = oh5.h.a(b.f289902d);

    public final void a(Context context, FinderJumpInfo finderJumpInfo, int i16) {
        o.g(context, "context");
        if (finderJumpInfo == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(oa.b.SOURCE, Integer.valueOf(i16));
        ((d2) ((pa) n0.c(pa.class))).getClass();
        t2 t2Var = t2.f429717a;
        l0 l0Var = new l0(finderJumpInfo);
        l0Var.Z = map;
        t2.L(t2Var, context, l0Var, 0, false, null, 0.0f, 60, null);
    }

    public final void b(Context context, Intent intent) {
        o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, FinderLiveOrderUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/order/FinderLiveOrderUtil", "enterFinderLiveOrderUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/order/FinderLiveOrderUtil", "enterFinderLiveOrderUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0250  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:189:0x0241 -> B:190:0x0248). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(android.content.Context r18, java.util.LinkedList r19, int r20, kotlin.coroutines.Continuation r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki2.h.c(android.content.Context, java.util.LinkedList, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int d() {
        return ((Number) ((n) f289924b).getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(android.content.Context r7, wq4.uc0 r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "order"
            kotlin.jvm.internal.o.g(r8, r0)
            j11.w0 r0 = new j11.w0
            r0.<init>()
            r1 = 13
            java.lang.String r2 = r8.getString(r1)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L22
            int r2 = r2.length()
            if (r2 != 0) goto L20
            goto L22
        L20:
            r2 = r3
            goto L23
        L22:
            r2 = r4
        L23:
            if (r2 != 0) goto L44
            r2 = 14
            java.lang.String r5 = r8.getString(r2)
            if (r5 == 0) goto L33
            int r5 = r5.length()
            if (r5 != 0) goto L34
        L33:
            r3 = r4
        L34:
            if (r3 == 0) goto L37
            goto L44
        L37:
            java.lang.String r1 = r8.getString(r1)
            r0.f275950a = r1
            java.lang.String r1 = r8.getString(r2)
            r0.f275960f = r1
            goto L4c
        L44:
            java.lang.String r1 = "wxb1b30dcd0a6be5cb"
            r0.f275952b = r1
            java.lang.String r1 = "pages/detail/index.html"
            r0.f275960f = r1
        L4c:
            r0.f275967k = r9
            md2.j4 r9 = md2.j4.f304079a
            int r9 = r9.x()
            r0.f275954c = r9
            ki2.e r9 = new ki2.e
            r9.<init>(r8)
            r0.f275965i = r9
            java.lang.Class<com.tencent.mm.plugin.appbrand.service.b5> r8 = com.tencent.mm.plugin.appbrand.service.b5.class
            bv4.m r8 = bv4.n0.c(r8)
            com.tencent.mm.plugin.appbrand.service.b5 r8 = (com.tencent.mm.plugin.appbrand.service.b5) r8
            com.tencent.mm.plugin.appbrand.launching.oc r8 = (com.tencent.mm.plugin.appbrand.launching.oc) r8
            r8.Ia(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ki2.h.e(android.content.Context, wq4.uc0, int):void");
    }

    public final d0 f(Context context, String msg, List spans, boolean z16) {
        int length;
        o.g(context, "context");
        o.g(msg, "msg");
        o.g(spans, "spans");
        int size = spans.size();
        StringBuilder sb6 = new StringBuilder("");
        for (int i16 = 0; i16 < size; i16++) {
            sb6.append(" ");
        }
        if (z16) {
            sb6.append(msg);
            length = 0;
        } else {
            sb6.insert(0, msg);
            length = msg.length();
        }
        x xVar = (x) n0.c(x.class);
        String strValueOf = String.valueOf(sb6);
        ((w90.e) xVar).getClass();
        d0 d0Var = new d0(a0.i(context, strValueOf));
        for (int i17 = 0; i17 < size; i17++) {
            int i18 = length + i17;
            d0Var.b(spans.get(i17), i18, i18 + 1, 33);
        }
        return d0Var;
    }

    public final void g(TextView name, String desc, LinkedList headLabel, int i16, x0 x0Var) {
        o.g(name, "name");
        o.g(desc, "desc");
        o.g(headLabel, "headLabel");
        if (x0Var != null) {
            l.d(x0Var, null, null, new f(name, desc, headLabel, i16, null), 3, null);
        } else {
            m2.j("FinderLiveOrderUtil", "setOrderName scope is null!", null);
            name.setText(desc);
        }
    }

    public final void h(TextView name, String desc, LinkedList linkedList, int i16, x0 x0Var) {
        o.g(name, "name");
        o.g(desc, "desc");
        if (x0Var != null) {
            l.d(x0Var, null, null, new g(name, linkedList, desc, i16, null), 3, null);
        } else {
            m2.j("FinderLiveOrderUtil", "setPlatformName scope is null!", null);
            name.setText(desc);
        }
    }
}
