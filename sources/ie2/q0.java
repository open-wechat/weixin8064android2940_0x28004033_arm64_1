package ie2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import dz0.p7;
import g32.i4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import org.json.JSONException;
import pp2.f5;
import qb2.a7;
import qb2.fd;
import qb2.nc;
import v52.d5;
import wq4.cu2;
import wq4.f22;
import wq4.h22;
import wq4.i22;
import wq4.jp1;
import wq4.kd1;
import wq4.wv1;
import yc2.u3;
import zd2.x0;

/* loaded from: classes3.dex */
public final class q0 implements c {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tencent.mm.protobuf.e, wq4.yn1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e(ie2.q0 r9, android.widget.TextView r10, long r11, com.tencent.mm.plugin.finder.live.view.k0 r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r9.getClass()
            boolean r0 = r15 instanceof ie2.l0
            if (r0 == 0) goto L16
            r0 = r15
            ie2.l0 r0 = (ie2.l0) r0
            int r1 = r0.f269549g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f269549g = r1
            goto L1b
        L16:
            ie2.l0 r0 = new ie2.l0
            r0.<init>(r9, r15)
        L1b:
            java.lang.Object r15 = r0.f269547e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f269549g
            r3 = 5
            r4 = 3
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 != r5) goto L32
            java.lang.Object r9 = r0.f269546d
            r10 = r9
            android.widget.TextView r10 = (android.widget.TextView) r10
            kotlin.ResultKt.throwOnFailure(r15)
            goto Lc0
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            kotlin.ResultKt.throwOnFailure(r15)
            r0.f269546d = r10
            r0.f269549g = r5
            kotlinx.coroutines.r r15 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r15.<init>(r0, r5)
            r15.j()
            us4.n r0 = new us4.n
            r0.<init>(r15)
            wq4.xn1 r2 = new wq4.xn1
            r2.<init>()
            g32.i4 r6 = g32.i4.f235504a
            r7 = 6211(0x1843, float:8.703E-42)
            wq4.rq0 r6 = r6.a(r7)
            r2.set(r5, r6)
            java.lang.Class<zd2.x0> r5 = zd2.x0.class
            androidx.lifecycle.c1 r6 = r13.business(r5)
            zd2.x0 r6 = (zd2.x0) r6
            long r6 = r6.f444313m
            r8 = 2
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r2.set(r8, r6)
            androidx.lifecycle.c1 r6 = r13.business(r5)
            zd2.x0 r6 = (zd2.x0) r6
            wq4.jp1 r6 = r6.f444317q
            r7 = 0
            long r6 = r6.getLong(r7)
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r2.set(r4, r6)
            androidx.lifecycle.c1 r13 = r13.business(r5)
            zd2.x0 r13 = (zd2.x0) r13
            java.lang.String r13 = r13.f444321u
            r5 = 4
            r2.set(r5, r13)
            java.lang.Long r11 = java.lang.Long.valueOf(r11)
            r2.set(r3, r11)
            r11 = 11
            java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
            r2.set(r11, r12)
            r11 = 13
            r2.set(r11, r14)
            com.tencent.mm.modelbase.i r11 = r2.d()
            ma5.g r11 = r11.j()
            ie2.m0 r12 = new ie2.m0
            r12.<init>(r0, r9)
            r11.K(r12)
            java.lang.Object r15 = r15.i()
            if (r15 != r1) goto Lc0
            goto Lf3
        Lc0:
            r1 = r15
            wq4.yn1 r1 = (wq4.yn1) r1
            if (r1 == 0) goto Lf3
            com.tencent.mm.protobuf.f r9 = r1.getCustom(r4)
            wq4.cu2 r9 = (wq4.cu2) r9
            if (r9 == 0) goto Lf3
            int r9 = r9.getInteger(r3)
            android.content.Context r11 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r11 = r11.getResources()
            java.lang.Class<v52.d5> r12 = v52.d5.class
            bv4.m r12 = bv4.n0.c(r12)
            v52.d5 r12 = (v52.d5) r12
            dz0.p7 r12 = (dz0.p7) r12
            java.lang.String r9 = r12.sa(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r12 = 2131766176(0x7f102ba0, float:1.9163535E38)
            java.lang.String r9 = r11.getString(r12, r9)
            r10.setText(r9)
        Lf3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ie2.q0.e(ie2.q0, android.widget.TextView, long, com.tencent.mm.plugin.finder.live.view.k0, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ie2.c
    public Integer b() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [kotlinx.coroutines.e1] */
    @Override // ie2.c
    public View c(View rootView, fd liveMsg, he2.o0 widget) throws JSONException {
        String string;
        String str;
        String str2;
        kd1 kd1Var;
        ?? B;
        n82.b viewScope;
        LinkedList list;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(widget, "widget");
        View viewFindViewById = rootView.findViewById(R.id.cg7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.rbw);
        ((TextView) viewFindViewById2).setTextSize(1, 12.0f);
        kotlin.jvm.internal.o.f(viewFindViewById2, "also(...)");
        TextView textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.l7a);
        ((TextView) viewFindViewById3).setTextSize(1, 12.0f);
        kotlin.jvm.internal.o.f(viewFindViewById3, "also(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.f42748l74);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.tod);
        TextView textView3 = (TextView) viewFindViewById5;
        textView3.setTextSize(1, 14.0f);
        j42.n.b(textView3, false);
        kotlin.jvm.internal.o.f(viewFindViewById5, "also(...)");
        TextView textView4 = (TextView) viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.t9_);
        TextView textView5 = (TextView) rootView.findViewById(R.id.lod);
        textView5.setTextSize(1, 10.0f);
        Object objB = liveMsg.B();
        kd1 kd1Var2 = objB instanceof kd1 ? (kd1) objB : null;
        if (kd1Var2 != null) {
            StringBuilder sb6 = new StringBuilder("on bind ShoppingHotSaleNotificationItem, productInfo = ");
            cu2 cu2Var = (cu2) kd1Var2.getCustom(0);
            sb6.append(cu2Var != null ? cu2Var.toJSON() : null);
            m2.j("ShoppingHotSaleNotificationItem", sb6.toString(), null);
            cu2 cu2Var2 = (cu2) kd1Var2.getCustom(0);
            if (cu2Var2 == null || (string = cu2Var2.getString(1)) == null) {
                string = "";
            }
            textView2.setText(string);
            if (kd1Var2.getInteger(5) == 1) {
                viewGroup.setBackgroundResource(R.drawable.ct6);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                str = "";
                str2 = null;
                ie0.a.d(viewFindViewById6, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/ShoppingHotSaleNotificationItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById6.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/ShoppingHotSaleNotificationItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView5.setVisibility(8);
                textView.setText(kd1Var2.getString(1));
                sj.a(textView);
            } else {
                str = "";
                str2 = null;
                if (kd1Var2.getInteger(5) == 2) {
                    viewGroup.setBackgroundResource(R.drawable.d0c);
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById6, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/ShoppingHotSaleNotificationItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById6.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/ShoppingHotSaleNotificationItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    textView5.setVisibility(0);
                    textView5.setText(kd1Var2.getString(1));
                }
            }
            m1 m1Var = new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue());
            d5 d5Var = (d5) bv4.n0.c(d5.class);
            cu2 cu2Var3 = (cu2) kd1Var2.getCustom(0);
            m1Var.a(((p7) d5Var).aa((cu2Var3 == null || (list = cu2Var3.getList(2)) == null) ? str2 : (String) ph5.n0.X(list), f40.f119622f)).c(imageView);
            nc ncVar = nc.f334681a;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
            cu2 cu2Var4 = (cu2) kd1Var2.getCustom(0);
            long j16 = cu2Var4 != null ? cu2Var4.getLong(0) : 0L;
            if (k0Var == null || (viewScope = k0Var.getViewScope()) == null) {
                kd1Var = kd1Var2;
                B = str2;
            } else {
                kd1Var = kd1Var2;
                B = kotlinx.coroutines.l.b(viewScope, null, null, new p0(this, textView4, j16, k0Var, kd1Var, null), 3, null);
            }
            rootView.setOnClickListener(new o0(this, kd1Var, k0Var, B, rootView));
            kd1 kd1Var3 = kd1Var;
            f(kd1Var3, false);
            g(u3.M, kd1Var3, str);
        }
        return rootView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ie2.c
    public Object d(View view, fd fdVar, Continuation continuation) {
        Object objE;
        Object objB = fdVar.B();
        kd1 kd1Var = objB instanceof kd1 ? (kd1) objB : null;
        byte b16 = kd1Var != null && kd1Var.getInteger(5) == 1;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (b16 == true) {
            TextView textView = (TextView) view.findViewById(R.id.cjk);
            textView.setTextSize(1, 12.0f);
            Object objB2 = fdVar.B();
            kd1 kd1Var2 = objB2 instanceof kd1 ? (kd1) objB2 : null;
            if (kd1Var2 != null && kd1Var2.getInteger(5) == 1) {
                wv1 wv1Var = (wv1) kd1Var2.getCustom(4);
                cu2 cu2Var = (cu2) kd1Var2.getCustom(0);
                long j16 = cu2Var != null ? cu2Var.getLong(0) : 0L;
                if (textView != null && wv1Var != null && (objE = zk2.z.f445886a.e(textView, j16, wv1Var, "notification", continuation)) == uh5.a.f373049d) {
                    return objE;
                }
            }
        } else {
            if (kd1Var != null && kd1Var.getInteger(5) == 2) {
                Object objB3 = j1.b(((fdVar instanceof a7 ? (a7) fdVar : null) != null ? r3.f334156b : 0) * 1000, continuation);
                if (objB3 == uh5.a.f373049d) {
                    return objB3;
                }
            }
        }
        return f0Var;
    }

    public final void f(kd1 kd1Var, boolean z16) {
        String str;
        byte[] bArr;
        jp1 jp1Var;
        LinkedList linkedList = new LinkedList();
        h22 h22Var = new h22();
        cu2 cu2Var = (cu2) kd1Var.getCustom(0);
        h22Var.set(0, Long.valueOf(cu2Var != null ? cu2Var.getLong(0) : 0L));
        h22Var.set(1, kd1Var.getString(7));
        f22 f22Var = new f22();
        f22Var.set(0, Integer.valueOf(z16 ? 3 : 2));
        f22Var.set(2, h22Var);
        linkedList.add(f22Var);
        i22 i22Var = new i22();
        i22Var.set(1, i4.f235504a.a(13215));
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        i22Var.set(3, Long.valueOf((eVar == null || (jp1Var = ((x0) eVar.a(x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0)));
        tb2.e eVar2 = nc.E;
        i22Var.set(4, Long.valueOf(eVar2 != null ? ((x0) eVar2.a(x0.class)).f444313m : 0L));
        tb2.e eVar3 = nc.E;
        i22Var.set(2, (eVar3 == null || (bArr = ((x0) eVar3.a(x0.class)).f444314n) == null) ? null : new com.tencent.mm.protobuf.g(bArr, 0, bArr.length));
        tb2.e eVar4 = nc.E;
        if (eVar4 == null || (str = ((x0) eVar4.a(x0.class)).f444321u) == null) {
            str = "";
        }
        i22Var.set(5, str);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        i22Var.set(6, np2.c.e(context));
        i22Var.set(7, linkedList);
        i22Var.d().j().K(new k0(this, z16));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(yc2.u3 r26, wq4.kd1 r27, java.lang.String r28) throws org.json.JSONException {
        /*
            r25 = this;
            r0 = r27
            r1 = 0
            com.tencent.mm.protobuf.f r2 = r0.getCustom(r1)
            wq4.cu2 r2 = (wq4.cu2) r2
            if (r2 == 0) goto L10
            long r1 = r2.getLong(r1)
            goto L12
        L10:
            r1 = 0
        L12:
            r3 = 4
            com.tencent.mm.protobuf.f r4 = r0.getCustom(r3)
            wq4.wv1 r4 = (wq4.wv1) r4
            java.lang.Class<yc2.p0> r5 = yc2.p0.class
            bv4.m r5 = bv4.n0.c(r5)
            java.lang.String r6 = "getService(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            r7 = r5
            yc2.p0 r7 = (yc2.p0) r7
            r9 = 0
            java.lang.String r10 = ah0.v.t(r1)
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            r6 = 5
            int r0 = r0.getInteger(r6)
            java.lang.String r6 = "notice_type"
            r5.put(r6, r0)
            if (r4 == 0) goto L8a
            qb2.nc r0 = qb2.nc.f334681a
            java.lang.Class<zd2.c6> r6 = zd2.c6.class
            androidx.lifecycle.c1 r0 = r0.i(r6)
            zd2.c6 r0 = (zd2.c6) r0
            if (r0 == 0) goto L76
            java.util.Map r0 = r0.f443667v1
            if (r0 == 0) goto L76
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L76
            int r1 = r4.getInteger(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r0.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L76
            long r0 = r0.longValue()
            goto L7b
        L76:
            r0 = 2
            long r0 = r4.getLong(r0)
        L7b:
            java.lang.String r2 = "cur_initial_value"
            r5.put(r2, r0)
            r0 = 3
            long r0 = r4.getLong(r0)
            java.lang.String r2 = "cur_end_value"
            r5.put(r2, r0)
        L8a:
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 7928(0x1ef8, float:1.111E-41)
            r24 = 0
            r8 = r26
            r17 = r5
            r22 = r28
            yc2.p0.Zb(r7, r8, r9, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ie2.q0.g(yc2.u3, wq4.kd1, java.lang.String):void");
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.dov;
    }
}
