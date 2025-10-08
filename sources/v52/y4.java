package v52;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.ia;
import pp2.qa;
import wq4.jp1;
import wq4.ps;
import wq4.s12;
import wq4.uz1;
import wq4.vz1;

@cv4.b
/* loaded from: classes9.dex */
public final class y4 extends bv4.w implements zb5.i0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f378758d = "FinderReplayFeatureService";

    public void Ba(boolean z16, long j16, String pageType, int i16, int i17) throws JSONException {
        kotlin.jvm.internal.o.g(pageType, "pageType");
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("object_id", ah0.v.t(j16));
            jSONObject.put("page_type", pageType);
            jSONObject.put("object_type", i16);
            jSONObject.put("page_sub_type", i17);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            yc2.f3[] f3VarArr = yc2.f3.f433863d;
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((yc2.h0) qaVar).sd("watch_live_expose", string);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("object_id", ah0.v.t(j16));
        jSONObject2.put("page_type", pageType);
        jSONObject2.put("object_type", i16);
        jSONObject2.put("page_sub_type", i17);
        qa qaVar2 = (qa) bv4.n0.c(qa.class);
        yc2.f3[] f3VarArr2 = yc2.f3.f433863d;
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        ((yc2.h0) qaVar2).sd("watch_live_record", string2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean Ca(java.lang.String r18, android.view.View r19, android.view.View r20, long r21) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = r20
            java.lang.Class<s00.x0> r3 = s00.x0.class
            bv4.m r4 = bv4.n0.c(r3)
            s00.x0 r4 = (s00.x0) r4
            com.tencent.mm.feature.finder.live.v4 r4 = (com.tencent.mm.feature.finder.live.v4) r4
            r6 = r21
            wq4.jp1 r4 = r4.mc(r6)
            if (r4 == 0) goto L20
            r5 = r18
            boolean r1 = r0.Fa(r5, r4)
            goto Laa
        L20:
            bv4.m r3 = bv4.n0.c(r3)
            java.lang.String r4 = "getService(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            r5 = r3
            s00.x0 r5 = (s00.x0) r5
            r8 = 0
            r9 = 0
            r10 = 0
            xb5.d r3 = xb5.d.f422270e
            r11 = 4
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 224(0xe0, float:3.14E-43)
            r16 = 0
            r6 = r21
            s00.x0.g9(r5, r6, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r3 = r2 instanceof com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget
            java.lang.String r4 = r0.f378758d
            r5 = 0
            if (r3 == 0) goto L54
            com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget r2 = (com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget) r2
            int r2 = r2.getVisibility()
            if (r2 != 0) goto L54
            java.lang.String r1 = "routerToReplayUI liveEndTag visible!"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r5)
            goto La9
        L54:
            boolean r2 = r1 instanceof com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget
            if (r2 == 0) goto La3
            com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget r1 = (com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget) r1
            int r2 = r1.getVisibility()
            if (r2 != 0) goto La3
            java.lang.String r1 = r1.getF123420x()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "routerToReplayUI liveTag visible,text:"
            r2.<init>(r3)
            r2.append(r1)
            r3 = 33
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r5)
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131763353(0x7f102099, float:1.9157809E38)
            java.lang.String r2 = r2.getString(r3)
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.D0(r1, r2)
            if (r2 != 0) goto La1
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131763352(0x7f102098, float:1.9157807E38)
            java.lang.String r2 = r2.getString(r3)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.D0(r1, r2)
            if (r1 == 0) goto La9
        La1:
            r1 = 1
            goto Laa
        La3:
            java.lang.String r1 = "routerToReplayUI all tag invisible!"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r5)
        La9:
            r1 = 0
        Laa:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.y4.Ca(java.lang.String, android.view.View, android.view.View, long):boolean");
    }

    public boolean Fa(String str, jp1 jp1Var) {
        if (jp1Var == null) {
            return false;
        }
        boolean zIa = Ia(str, jp1Var);
        boolean z16 = jp1Var.getInteger(2) == 2;
        boolean zFa = fa(4, jp1Var);
        com.tencent.mm.sdk.platformtools.m2.j(this.f378758d, "routerToReplayUI liveId:" + jp1Var.getLong(0) + " is replay:" + zIa + ",liveEnd:" + z16 + ", isReplayTransition:" + zFa, null);
        return zIa || (z16 && zFa);
    }

    public boolean Ia(String str, jp1 jp1Var) {
        if (ya(jp1Var)) {
            return true;
        }
        if (jp1Var != null && jp1Var.getInteger(31) == 4) {
            return true;
        }
        if (jp1Var != null && jp1Var.getInteger(31) == 2) {
            return true;
        }
        if (jp1Var != null && jp1Var.getInteger(31) == 6) {
            return true;
        }
        if (jp1Var != null && jp1Var.getInteger(31) == 5) {
            if (!(str == null || str.length() == 0)) {
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                if (kotlin.jvm.internal.o.b(str, np2.c.e(context))) {
                    if (!(qd2.a.i(qd2.a.f335566a, jp1Var, "showReplay", false, 2, null).length() == 0)) {
                        return true;
                    }
                }
            }
        }
        return (jp1Var != null && jp1Var.getInteger(31) == 1) && ah0.v.y(jp1Var.getInteger(37), 524288);
    }

    public void aa(Intent intent, Context context, long j16, long j17, String anchorUserName, String nonceId, String str, String contextId, boolean z16) {
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        com.tencent.mm.sdk.platformtools.m2.j(this.f378758d, "enterFinderLiveReplayUI objectId:" + j16 + ",liveId:" + j17 + ",anchorUserName:" + anchorUserName + ",nonceId:" + nonceId + ",desc:" + str + ",contextId:" + contextId + ",forceCheckTeenMode:" + z16, null);
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && !((ad0) ((ia) bv4.n0.c(ia.class))).aa() && z16) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(context);
            return;
        }
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s00.x0 x0Var = (s00.x0) mVarC;
        x4 x4Var = new x4(this, anchorUserName, contextId, intent, context, j16, nonceId, str);
        xb5.d dVar = xb5.d.f422270e;
        s00.x0.g9(x0Var, j17, true, null, x4Var, 4, null, null, null, la.CTRL_INDEX, null);
    }

    public void da(jp1 jp1Var, Intent intent, Context context, long j16, long j17, String anchorUserName, String nonceId, String str) {
        jp1 jp1Var2;
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        Intent intent2 = intent == null ? new Intent() : intent;
        sf2.n2 n2Var = sf2.o2.f355499p;
        LinkedList linkedList = new LinkedList();
        Long lValueOf = Long.valueOf(j17);
        FinderObject finderObject = new FinderObject();
        if (jp1Var == null) {
            jp1Var2 = new jp1();
            jp1Var2.set(0, Long.valueOf(lValueOf != null ? lValueOf.longValue() : 0L));
        } else {
            jp1Var2 = jp1Var;
        }
        finderObject.setLiveInfo(jp1Var2);
        finderObject.setObjectNonceId(nonceId);
        finderObject.setId(j16);
        finderObject.setUsername(anchorUserName);
        FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
        finderObjectDesc.setDescription(str);
        LinkedList<FinderMedia> linkedList2 = new LinkedList<>();
        finderObjectDesc.setMediaType(9);
        finderObjectDesc.setMedia(linkedList2);
        finderObject.setObjectDesc(finderObjectDesc);
        linkedList.add(new sf2.o2(finderObject, 0));
        intent2.putExtra("KEY_PARAMS_KEY_VALUE", sf2.n2.b(n2Var, linkedList, null, 0, 0, 14, null).toByteArray());
        bv4.m mVarC = bv4.n0.c(dz0.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.qa qaVar = (dz0.qa) mVarC;
        Context context2 = context == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : context;
        kotlin.jvm.internal.o.d(context2);
        dz0.qa.Se(qaVar, context2, intent2, false, 4, null);
    }

    public boolean fa(int i16, jp1 jp1Var) {
        uz1 uz1Var;
        vz1 vz1Var = (jp1Var == null || (uz1Var = (uz1) jp1Var.getCustom(44)) == null) ? null : (vz1) uz1Var.getCustom(5);
        if (vz1Var != null && vz1Var.getInteger(5) == 0) {
            ps psVar = (ps) md2.k4.f304092a.W0(i16, jp1Var, ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).ld().G0(jp1Var.getLong(0))).f319908e;
            String str = psVar != null ? psVar.f407593e : null;
            if (!(str == null || str.length() == 0)) {
                return true;
            }
        }
        return false;
    }

    public boolean ga(String str, int i16, String str2) {
        return i16 == 4 || i16 == 6 || Ia(str2, ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).mc(ah0.v.Y(str)));
    }

    public boolean ma(s12 shareObject) {
        kotlin.jvm.internal.o.g(shareObject, "shareObject");
        return ga(shareObject.getString(0), shareObject.getInteger(22), shareObject.getString(1));
    }

    public boolean sa(jp1 jp1Var) {
        if (jp1Var != null && jp1Var.getInteger(31) == 3) {
            if (qd2.a.i(qd2.a.f335566a, jp1Var, "replayAuditing", false, 2, null).length() == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean ya(jp1 jp1Var) {
        if (jp1Var != null && jp1Var.getInteger(31) == 1) {
            if (!(qd2.a.i(qd2.a.f335566a, jp1Var, "replayReadyToPlay", false, 2, null).length() == 0)) {
                return true;
            }
        }
        return false;
    }
}
