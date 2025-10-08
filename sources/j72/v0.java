package j72;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.sj;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import md2.j4;
import md2.k4;
import org.json.JSONException;
import pp2.f5;
import pp2.i5;
import qb2.d4;
import r53.i3;
import wq4.cu2;
import wq4.e15;
import wq4.jb4;
import wq4.la0;
import wq4.ta4;
import wq4.ws1;
import wq4.xa4;
import y62.fl;
import zd2.n4;
import zd2.r4;

/* loaded from: classes3.dex */
public final class v0 {

    /* renamed from: a */
    public final View f278366a;

    /* renamed from: b */
    public final fl f278367b;

    /* renamed from: c */
    public final String f278368c;

    /* renamed from: d */
    public di5.q f278369d;

    public v0(View root, fl controller) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f278366a = root;
        this.f278367b = controller;
        this.f278368c = "Finder.MileStoneLotteryWidget";
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(j72.v0 r11, wq4.ws1 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.v0.a(j72.v0, wq4.ws1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(j72.v0 r38, wq4.ta4 r39, kotlin.coroutines.Continuation r40) {
        /*
            Method dump skipped, instructions count: 657
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.v0.b(j72.v0, wq4.ta4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void c(v0 v0Var, ta4 ta4Var) {
        oh5.f0 f0Var;
        String str;
        v0Var.getClass();
        if (ta4Var != null) {
            int i16 = ta4Var.f410615m;
            View view = v0Var.f278366a;
            if (i16 == 1) {
                String str2 = ta4Var.f410611f;
                str = str2 != null ? str2 : "";
                Intent intent = new Intent();
                intent.putExtra("finder_username", str);
                intent.putExtra("key_enter_profile_type", 11);
                ((f5) bv4.n0.c(f5.class)).getClass();
                b32.a1 a1Var = b32.a1.f11528a;
                Context context = view.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                a1Var.t(context, intent);
            } else if (i16 == 2) {
                String str3 = ta4Var.f410611f;
                str = str3 != null ? str3 : "";
                Intent intent2 = new Intent();
                intent2.putExtra("Contact_User", str);
                intent2.putExtra("force_get_contact", true);
                intent2.putExtra("key_use_new_contact_profile", true);
                oq4.l.j(view.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e(v0Var.f278368c, "jumpAccountProfile failed, account is null", null);
        }
    }

    public static final void d(v0 v0Var, jb4 jb4Var) throws IOException {
        com.tencent.mm.protobuf.g gVar;
        v0Var.getClass();
        cu2 cu2Var = new cu2();
        e15 e15Var = jb4Var.f402247h;
        byte[] bArr = (e15Var == null || (gVar = e15Var.f397839f) == null) ? null : gVar.f181696a;
        if (bArr == null) {
            cu2Var = null;
        } else {
            try {
                cu2Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (cu2Var == null) {
            m2.j(v0Var.f278368c, "click product, jumpInfo is null", null);
            return;
        }
        fl flVar = v0Var.f278367b;
        tb2.e liveRoomData = flVar.getStore().getLiveRoomData();
        byte[] bArrR0 = x8.r0();
        String str = "live_list_detail:" + ((zd2.x0) flVar.business(zd2.x0.class)).f444317q.getLong(0) + ':' + ((zd2.v0) flVar.business(zd2.v0.class)).f444185n + "::" + ((zd2.v0) flVar.business(zd2.v0.class)).f444144f2 + ':' + bArrR0 + ':' + ((zd2.v0) flVar.business(zd2.v0.class)).E3 + ':' + ((zd2.v0) flVar.business(zd2.v0.class)).T2;
        uk2.b2 b2Var = uk2.b2.f373613a;
        j11.w0 w0VarC = b2Var.c(cu2Var, 1177, bArrR0, str, liveRoomData, true);
        la0 la0VarI = j4.f304079a.i(w0VarC);
        com.tencent.mm.plugin.appbrand.config.k kVarE = w0VarC.G.e();
        kVarE.f73118u = b2Var.b(liveRoomData, new qd2.m0(cu2Var), la0VarI);
        w0VarC.G = kVarE.a();
        b2Var.k(w0VarC);
        d4 d4Var = d4.f334257a;
        Context context = v0Var.f278366a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        kc kcVar = flVar.f208501e;
        d4Var.o(context, liveRoomData, w0VarC, kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e(j72.v0 r5, android.view.View r6, wq4.ws1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5.getClass()
            boolean r0 = r8 instanceof j72.l0
            if (r0 == 0) goto L16
            r0 = r8
            j72.l0 r0 = (j72.l0) r0
            int r1 = r0.f278254h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f278254h = r1
            goto L1b
        L16:
            j72.l0 r0 = new j72.l0
            r0.<init>(r5, r8)
        L1b:
            java.lang.Object r8 = r0.f278252f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f278254h
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.f278251e
            android.widget.TextView r5 = (android.widget.TextView) r5
            java.lang.Object r6 = r0.f278250d
            wq4.ta4 r6 = (wq4.ta4) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L77
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            int r8 = r7.f413674g
            boolean r8 = ah0.v.y(r8, r3)
            wq4.wa4 r7 = r7.f413675h
            r2 = 0
            if (r7 == 0) goto L4b
            wq4.ta4 r7 = r7.f413243i
            goto L4c
        L4b:
            r7 = r2
        L4c:
            if (r6 == 0) goto L58
            r2 = 2131296417(0x7f0900a1, float:1.821075E38)
            android.view.View r6 = r6.findViewById(r2)
            android.widget.TextView r6 = (android.widget.TextView) r6
            goto L59
        L58:
            r6 = r2
        L59:
            if (r6 != 0) goto L5c
            goto L94
        L5c:
            if (r8 == 0) goto L68
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r7 = 2131764906(0x7f1026aa, float:1.9160959E38)
            java.lang.String r5 = r5.getString(r7)
            goto L91
        L68:
            r0.f278250d = r7
            r0.f278251e = r6
            r0.f278254h = r3
            java.lang.Object r8 = r5.f(r7, r0)
            if (r8 != r1) goto L75
            goto L96
        L75:
            r5 = r6
            r6 = r7
        L77:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            if (r7 == 0) goto L86
            if (r6 == 0) goto L8c
            java.lang.String r6 = r6.f410616n
            if (r6 != 0) goto L8e
            goto L8c
        L86:
            if (r6 == 0) goto L8c
            java.lang.String r6 = r6.f410612g
            if (r6 != 0) goto L8e
        L8c:
            java.lang.String r6 = ""
        L8e:
            r4 = r6
            r6 = r5
            r5 = r4
        L91:
            r6.setText(r5)
        L94:
            oh5.f0 r1 = oh5.f0.f319900a
        L96:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.v0.e(j72.v0, android.view.View, wq4.ws1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object f(ta4 ta4Var, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        if (ta4Var == null) {
            m2.e(this.f278368c, "check hasFollowedAccount failed, account is null", null);
            nVar.a(Boolean.FALSE);
        } else {
            int i16 = ta4Var.f410615m;
            if (i16 == 1) {
                ((com.tencent.mm.plugin.finder.service.t1) ((i5) bv4.n0.c(i5.class))).sa(ta4Var.f410611f, new a0(nVar, ta4Var));
            } else if (i16 != 2) {
                nVar.a(Boolean.FALSE);
            } else {
                d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(ta4Var.f410611f, true);
                nVar.a(Boolean.valueOf(d3VarN != null && d3VarN.u2()));
            }
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    /* JADX WARN: Removed duplicated region for block: B:232:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:286:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(android.view.View r32, android.widget.TextView r33, android.view.View r34, wq4.ws1 r35) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 925
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.v0.g(android.view.View, android.widget.TextView, android.view.View, wq4.ws1):void");
    }

    public final void h(ws1 ws1Var, n4 n4Var, View view, TextView textView) {
        boolean z16 = true;
        boolean zY = ah0.v.y(ws1Var.f413674g, 1);
        int i16 = n4Var.f443956b;
        if (!(1 <= i16 && i16 < 60) && !zY) {
            z16 = false;
        }
        m2.j(this.f278368c, "refreshCountDownText isAttend:" + zY + ", showCountDown:" + z16 + ", data.localRemainTime:" + n4Var.f443956b, null);
        TextView textView2 = view != null ? (TextView) view.findViewById(R.id.cji) : null;
        if (n4Var.f443956b <= 0 && zY) {
            if (textView != null) {
                textView.setText("");
            }
            if (textView2 == null) {
                return;
            }
            textView2.setText(this.f278366a.getContext().getString(R.string.dpn));
            return;
        }
        if (!z16) {
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget", "refreshCountDownText", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryInfo;Lcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveMilestoneLotterySlice$MilestoneLotteryInfoWrapper;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget", "refreshCountDownText", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryInfo;Lcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveMilestoneLotterySlice$MilestoneLotteryInfoWrapper;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (view != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget", "refreshCountDownText", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryInfo;Lcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveMilestoneLotterySlice$MilestoneLotteryInfoWrapper;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget", "refreshCountDownText", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryInfo;Lcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveMilestoneLotterySlice$MilestoneLotteryInfoWrapper;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String strA = xi0.l.a(xi0.m.f423963a, n4Var.f443956b, ":", false, false, false, 24, null);
        if (textView == null) {
            return;
        }
        textView.setText(strA);
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0536  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.tencent.mm.plugin.finder.storage.f40, kotlin.jvm.internal.i] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(java.lang.String r30, boolean r31, boolean r32, kotlin.coroutines.Continuation r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.v0.i(java.lang.String, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void j(View view, ws1 ws1Var) throws JSONException {
        View viewFindViewById = view.findViewById(R.id.is9);
        TextView textView = (TextView) view.findViewById(R.id.isb);
        if (textView != null) {
            sj.a(textView);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.kpk);
        if (textView2 != null) {
            sj.a(textView2);
        }
        g(viewFindViewById, textView2, view, ws1Var);
        View viewFindViewById2 = view.findViewById(R.id.cjh);
        TextView textView3 = (TextView) view.findViewById(R.id.cjk);
        n4 n4VarC3 = ((r4) this.f278367b.business(r4.class)).C3();
        if (n4VarC3 != null) {
            h(ws1Var, n4VarC3, viewFindViewById2, textView3);
        } else if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget", "refreshParticipateStatus", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneLotteryWidget", "refreshParticipateStatus", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveMilestoneLotteryInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f278369d = new u0(this, ws1Var, viewFindViewById2, textView3, viewFindViewById, textView2, view);
    }

    public final void k(View view, ws1 ws1Var) {
        TextView textView = view != null ? (TextView) view.findViewById(R.id.isd) : null;
        Context context = this.f278366a.getContext();
        long j16 = ws1Var.f413673f != null ? r1.f402245f : 0L;
        xa4 xa4Var = ws1Var.f413672e;
        boolean z16 = (xa4Var != null ? xa4Var.f414166m : 0) > 0;
        k4 k4Var = k4.f304092a;
        String string = context.getString(R.string.dq1, k4Var.T(j16, 4));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (!z16) {
            if (textView == null) {
                return;
            }
            textView.setText(string);
        } else {
            String string2 = context.getString(R.string.dq3, k4Var.T(ws1Var.f413672e != null ? r13.f414165i : 0L, 4));
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            if (textView == null) {
                return;
            }
            textView.setText(context.getString(R.string.dpz, string, string2));
        }
    }
}
