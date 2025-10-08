package nx;

import android.content.Context;
import android.util.Base64;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.feature.ecs.card.view.EcsPriceView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import gf5.b6;
import gf5.c4;
import gf5.c6;
import gf5.x5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import ox.n1;
import ox.o1;
import wq4.ln2;
import wq4.vi2;
import wq4.xd0;

@cv4.b
/* loaded from: classes8.dex */
public final class l extends bv4.w implements o1 {

    /* renamed from: d */
    public final n1 f314966d = new qx.e();

    /* renamed from: e */
    public final HashMap f314967e = new HashMap();

    /* renamed from: f */
    public final HashMap f314968f = new HashMap();

    public static final void aa(l lVar, qx.g gVar) {
        synchronized (lVar) {
            lVar.f314967e.remove(gVar.getKey());
            List list = (List) lVar.f314968f.remove(gVar.getKey());
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    lVar.ma((qx.g) it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String Ba(wq4.xd0 r18, int r19, java.lang.String r20, long r21) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nx.l.Ba(wq4.xd0, int, java.lang.String, long):java.lang.String");
    }

    public String Ca(rn0.q qVar) {
        String string;
        pp2.l lVar;
        vi2 vi2Var;
        if (qVar == null || (lVar = (pp2.l) qVar.x(pp2.l.class)) == null || (vi2Var = lVar.f329499b) == null || (string = vi2Var.getString(9)) == null) {
            string = "";
        }
        String string2 = a3.f181960a.getString(R.string.o0v, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }

    public int Fa(i8 msg, String talker, boolean z16) {
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(talker, "talker");
        zu4.o.e(msg);
        return qx.f.f340791a.a(msg.G0(), msg.Y0(), z16);
    }

    public final String Ia(String str, String str2) {
        if (str.length() == 0) {
            str = a3.f181960a.getString(R.string.nco);
            kotlin.jvm.internal.o.f(str, "getString(...)");
        }
        return "[" + str + "] " + str2;
    }

    public String Ka(rn0.q qVar) {
        String string;
        String string2;
        pp2.m mVar;
        ln2 ln2Var = (qVar == null || (mVar = (pp2.m) qVar.x(pp2.m.class)) == null) ? null : mVar.f329506b;
        String str = "";
        if (ln2Var == null || (string = ln2Var.getString(16)) == null) {
            string = "";
        }
        if (ln2Var != null && (string2 = ln2Var.getString(2)) != null) {
            str = string2;
        }
        return Ia(string, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x006d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Ma(android.content.Context r11, java.lang.String r12, com.tencent.mm.storage.i8 r13, kotlin.coroutines.Continuation r14) {
        /*
            r10 = this;
            qx.l r0 = new qx.l
            r0.<init>()
            java.lang.String r1 = r13.X1()
            rn0.q r1 = rn0.q.u(r1)
            r2 = 0
            if (r1 == 0) goto L1e
            java.lang.Class<pp2.l> r3 = pp2.l.class
            rn0.h r3 = r1.x(r3)
            pp2.l r3 = (pp2.l) r3
            if (r3 == 0) goto L1e
            wq4.vi2 r3 = r3.f329499b
            r5 = r3
            goto L1f
        L1e:
            r5 = r2
        L1f:
            if (r1 == 0) goto L2e
            java.lang.Class<yi.a> r3 = yi.a.class
            rn0.h r1 = r1.x(r3)
            yi.a r1 = (yi.a) r1
            if (r1 == 0) goto L2e
            cn4.e r1 = r1.f436996b
            goto L2f
        L2e:
            r1 = r2
        L2f:
            oh5.f0 r9 = oh5.f0.f319900a
            if (r5 == 0) goto L60
            java.lang.String r2 = r13.G0()
            java.lang.String r3 = "getFromUsername(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            java.lang.String r3 = r13.Y0()
            java.lang.String r4 = "getToUsername(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            java.lang.String r6 = qx.h.a(r13)
            if (r1 == 0) goto L51
            java.lang.String r13 = r1.a()
            if (r13 != 0) goto L53
        L51:
            java.lang.String r13 = ""
        L53:
            r7 = r13
            r1 = r11
            r4 = r12
            r8 = r14
            java.lang.Object r11 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8)
            uh5.a r12 = uh5.a.f373049d
            if (r11 != r12) goto L67
            goto L68
        L60:
            java.lang.String r11 = "ProductCardJumpDelegate"
            java.lang.String r12 = "open product detail content is null"
            com.tencent.mm.sdk.platformtools.m2.j(r11, r12, r2)
        L67:
            r11 = r9
        L68:
            uh5.a r12 = uh5.a.f373049d
            if (r11 != r12) goto L6d
            return r11
        L6d:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: nx.l.Ma(android.content.Context, java.lang.String, com.tencent.mm.storage.i8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object Na(Context context, String str, i8 i8Var, Continuation continuation) {
        Object objA = new qx.w().a(context, str, i8Var, continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    public void Ra(Context context, String str, long j16, String str2) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        if (x8.K0(str2)) {
            m2.j("Ecs.EcsCardMgrService", "finalJumpInfoBase64 nil", null);
            return;
        }
        bv4.m mVarC = bv4.n0.c(np.m.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        np.a aVar = new np.a(context);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("entranceGMsgID", fa(str, j16));
        aVar.c(jSONObject);
        kotlin.jvm.internal.o.d(str2);
        np.m.J4((np.m) mVarC, aVar, str2, null, 4, null);
    }

    public void Sa(Context context, xd0 xd0Var, String str, int i16, long j16) throws JSONException {
        String strBa;
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("Ecs.EcsCardMgrService", "processSnsProductJump", null);
        try {
            strBa = Ba(xd0Var, i16, str, j16);
        } catch (Exception e16) {
            m2.e("Ecs.EcsCardMgrService", "getFinalJumpInfoBase64 exp:" + e16, null);
            strBa = "";
        }
        Ra(context, str, j16, strBa);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Ta(gf5.k40 r5, int r6, boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof nx.k
            if (r0 == 0) goto L13
            r0 = r8
            nx.k r0 = (nx.k) r0
            int r1 = r0.f314965f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f314965f = r1
            goto L18
        L13:
            nx.k r0 = new nx.k
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f314963d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f314965f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.List r5 = ph5.b0.c(r5)
            r0.f314965f = r3
            kotlinx.coroutines.r r8 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r8.<init>(r0, r3)
            r8.j()
            qx.r r0 = new qx.r
            r0.<init>(r6, r5, r7)
            nx.e r6 = new nx.e
            r6.<init>(r0, r5, r4, r8)
            r0.f340815d = r6
            r4.ga(r0)
            java.lang.Object r8 = r8.i()
            if (r8 != r1) goto L5a
            return r1
        L5a:
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L65
            java.lang.Object r5 = ph5.n0.X(r8)
            gf5.n40 r5 = (gf5.n40) r5
            goto L66
        L65:
            r5 = 0
        L66:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: nx.l.Ta(gf5.k40, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean c(i8 msgInfo, Context context) {
        LinkedList linkedList;
        LinkedList linkedList2;
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        if (context == null) {
            m2.j("Ecs.EcsCardMgrService", "processBulkBuyCardJump with null context", null);
            return false;
        }
        cn4.e eVarYa = ya(msgInfo.X1());
        if (eVarYa == null) {
            m2.j("Ecs.EcsCardMgrService", "processBulkBuyCardJump: ecs info is null", null);
            return false;
        }
        String strV0 = msgInfo.V0();
        kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
        qx.o oVar = new qx.o(eVarYa, Fa(msgInfo, strV0, false));
        n1 n1Var = this.f314966d;
        String key = oVar.getKey();
        qx.e eVar = (qx.e) n1Var;
        eVar.getClass();
        kotlin.jvm.internal.o.g(key, "key");
        qx.b bVar = (qx.b) eVar.f340790c.get(key);
        StringBuilder sb6 = new StringBuilder("get getJumpInfoCache of key ");
        sb6.append(key);
        sb6.append(", cache time:");
        sb6.append(bVar != null ? Long.valueOf(bVar.f340783b) : null);
        m2.j("Ecs.DefaultEcsCardInfoCacheStrategy", sb6.toString(), null);
        x5 x5Var = bVar != null ? bVar.f340782a : null;
        if (((x5Var == null || (linkedList2 = x5Var.f246012h) == null) ? 0 : linkedList2.size()) == 0) {
            StringBuilder sb7 = new StringBuilder("processBulkBuyCardJump fetch invalid jumpPriority:");
            sb7.append((x5Var == null || (linkedList = x5Var.f246012h) == null) ? null : Integer.valueOf(linkedList.size()));
            sb7.append(", try parse xml jumpInfo");
            m2.j("Ecs.EcsCardMgrService", sb7.toString(), null);
            if (eVarYa.r().length() > 0) {
                x5Var = new x5();
                String base64Str = eVarYa.r();
                kotlin.jvm.internal.o.g(base64Str, "base64Str");
                try {
                    x5Var.parseFrom(Base64.decode(base64Str, 0));
                } catch (IOException e16) {
                    m2.n("EcsJumpInfo", e16, "parse bytes failed", new Object[0]);
                } catch (IllegalArgumentException e17) {
                    m2.n("EcsJumpInfo", e17, "invalid base64", new Object[0]);
                }
                StringBuilder sb8 = new StringBuilder("parse xml jumpPriority:");
                LinkedList linkedList3 = x5Var.f246012h;
                sb8.append(linkedList3 != null ? Integer.valueOf(linkedList3.size()) : null);
                m2.j("Ecs.EcsCardMgrService", sb8.toString(), null);
            } else {
                m2.j("Ecs.EcsCardMgrService", "parse xml: jumpInfo str empty", null);
            }
        }
        x5 x5Var2 = x5Var;
        if (x5Var2 == null || x5Var2.f246012h.size() <= 0) {
            m2.j("Ecs.EcsCardMgrService", "processBulkBuyCardJump: jumpInfo not found", null);
            return false;
        }
        m2.j("Ecs.EcsCardMgrService", "processBulkBuyCardJump: handle with jumpInfo", null);
        String strV02 = msgInfo.V0();
        if (strV02 == null) {
            strV02 = "";
        }
        j.b bVar2 = j.b.f275242a;
        int iB = bVar2.b(strV02);
        qx.a[] aVarArr = qx.a.f340781d;
        String str = ":" + iB + ':' + bVar2.a(strV02) + ":0:wxec_card_type#4";
        np.a aVar = new np.a(context);
        b6 b6Var = new b6();
        b6Var.f238496o = str;
        b6Var.f238497p[9] = true;
        c6 c6Var = aVar.f313046b;
        c6Var.f238817f = b6Var;
        c6Var.f238819h[3] = true;
        bv4.m mVarC = bv4.n0.c(np.m.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        np.m.Zg((np.m) mVarC, aVar, x5Var2, null, 4, null);
        return true;
    }

    public void cb(View view, com.tencent.mm.protobuf.f shareObject, float f16, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        if (!(shareObject instanceof vi2) || !(view instanceof EcsPriceView)) {
            m2.j("Ecs.EcsCardMgrService", "update price view illegal params: " + kotlin.jvm.internal.i0.a(view.getClass()).g() + '_' + kotlin.jvm.internal.i0.a(shareObject.getClass()).g(), null);
            return;
        }
        EcsPriceView ecsPriceView = (EcsPriceView) view;
        vi2 vi2Var = (vi2) shareObject;
        float fQ = is4.a.q(ecsPriceView.getContext());
        float f17 = z16 ? EcsPriceView.f62183p : EcsPriceView.f62180m;
        if (z17 && fQ > 1.0f) {
            f17 *= fQ;
        }
        float f18 = f17;
        Context context = ecsPriceView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean z18 = vi2Var.getInteger(10) > 0;
        boolean z19 = vi2Var.getBoolean(27);
        String string = vi2Var.getString(32);
        rx.b bVarA = ecsPriceView.a(context, vi2Var, f16, true, true, z18, z19, !(string == null || string.length() == 0), f18);
        bVarA.f350393l = false;
        ecsPriceView.c(4, vi2Var, bVarA);
    }

    public Object da(List list, int i16, boolean z16, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        qx.u uVar = new qx.u(i16, list, z16);
        uVar.f340822d = new f(uVar, list, this, rVar);
        ga(uVar);
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final String fa(String str, long j16) {
        if (x8.K0(str)) {
            return "";
        }
        c4 c4Var = new c4();
        c4Var.f238790i = str;
        boolean[] zArr = c4Var.f238791m;
        zArr[6] = true;
        c4Var.f238789h = j16;
        zArr[5] = true;
        String strEncodeToString = Base64.encodeToString(c4Var.toByteArray(), 2);
        kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final void ga(qx.g gVar) {
        m2.j("Ecs.EcsCardMgrService", "request " + gVar.getCardType() + " of type: $" + gVar.b() + " with batch size: " + gVar.c() + ", ignoreCache cache: " + gVar.a(), null);
        synchronized (this) {
            String key = gVar.getKey();
            qx.g gVar2 = (qx.g) this.f314967e.get(key);
            m2.j("Ecs.EcsCardMgrService", "batchRequestProductCardInfo for key:" + key, null);
            if (gVar2 != null) {
                List arrayList = (List) this.f314968f.get(key);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(gVar);
                this.f314968f.put(key, arrayList);
                m2.j("Ecs.EcsCardMgrService", "batchRequest " + gVar.getCardType() + " task running, pending size:" + arrayList.size(), null);
            } else {
                m2.j("Ecs.EcsCardMgrService", "batchRequest " + gVar.getCardType() + " execute now", null);
                ma(gVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ma(qx.g r22) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nx.l.ma(qx.g):void");
    }

    public final cn4.e ya(String str) {
        boolean z16 = false;
        if (str == null || str.length() == 0) {
            return null;
        }
        qn4.c cVar = new qn4.c();
        cVar.fromXml(str);
        bn4.b bVarM = cVar.m();
        cn4.e eVar = bVarM != null ? (cn4.e) bVarM.getCustom(bVarM.f17155e + 72) : null;
        if (eVar != null && eVar.t()) {
            z16 = true;
        }
        if (z16) {
            return eVar;
        }
        return null;
    }
}
