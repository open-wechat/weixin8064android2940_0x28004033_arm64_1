package ie2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dz0.d2;
import dz0.pa;
import md2.k4;
import org.json.JSONObject;
import ph5.b1;
import qb2.d4;
import qb2.nc;
import y62.cg;
import yc2.q3;

/* loaded from: classes3.dex */
public final class t implements c {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f269587a = oh5.h.a(p.f269567d);

    public static final void e(t tVar, Context context, FinderJumpInfo finderJumpInfo, String str, String str2) {
        cg cgVar;
        tVar.getClass();
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore == null || (cgVar = (cg) liveRoomControllerStore.controller(cg.class)) == null) {
            return;
        }
        if (cgVar.I3()) {
            cgVar.K3(new s(tVar, context, finderJumpInfo, str, str2));
        } else {
            tVar.h(context, finderJumpInfo, str, str2);
        }
    }

    @Override // ie2.c
    public Integer b() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x047d A[Catch: Exception -> 0x04d2, TryCatch #3 {Exception -> 0x04d2, blocks: (B:104:0x0461, B:106:0x0467, B:111:0x0475, B:116:0x047d, B:119:0x0489, B:122:0x04a8, B:123:0x04c9), top: B:140:0x0461 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0489 A[Catch: Exception -> 0x04d2, TryCatch #3 {Exception -> 0x04d2, blocks: (B:104:0x0461, B:106:0x0467, B:111:0x0475, B:116:0x047d, B:119:0x0489, B:122:0x04a8, B:123:0x04c9), top: B:140:0x0461 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x04a8 A[Catch: Exception -> 0x04d2, TryCatch #3 {Exception -> 0x04d2, blocks: (B:104:0x0461, B:106:0x0467, B:111:0x0475, B:116:0x047d, B:119:0x0489, B:122:0x04a8, B:123:0x04c9), top: B:140:0x0461 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x050d A[PHI: r3
  0x050d: PHI (r3v28 ie2.t) = (r3v4 ie2.t), (r3v45 ie2.t) binds: [B:82:0x0326, B:70:0x02de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0265 A[Catch: Exception -> 0x02ba, TryCatch #1 {Exception -> 0x02ba, blocks: (B:43:0x0249, B:45:0x024f, B:50:0x025d, B:55:0x0265, B:58:0x0271, B:61:0x0290, B:62:0x02b1), top: B:136:0x0249 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0271 A[Catch: Exception -> 0x02ba, TryCatch #1 {Exception -> 0x02ba, blocks: (B:43:0x0249, B:45:0x024f, B:50:0x025d, B:55:0x0265, B:58:0x0271, B:61:0x0290, B:62:0x02b1), top: B:136:0x0249 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0290 A[Catch: Exception -> 0x02ba, TryCatch #1 {Exception -> 0x02ba, blocks: (B:43:0x0249, B:45:0x024f, B:50:0x025d, B:55:0x0265, B:58:0x0271, B:61:0x0290, B:62:0x02b1), top: B:136:0x0249 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0418  */
    @Override // ie2.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View c(android.view.View r29, qb2.fd r30, he2.o0 r31) {
        /*
            Method dump skipped, instructions count: 1295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ie2.t.c(android.view.View, qb2.fd, he2.o0):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    @Override // ie2.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(android.view.View r5, qb2.fd r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            java.lang.Object r6 = r6.B()
            boolean r0 = r6 instanceof wq4.pd1
            r1 = 0
            if (r0 == 0) goto Lc
            wq4.pd1 r6 = (wq4.pd1) r6
            goto Ld
        Lc:
            r6 = r1
        Ld:
            r0 = 0
            r2 = 1
            if (r6 == 0) goto L18
            int r3 = r6.getInteger(r0)
            if (r3 != r2) goto L18
            r0 = r2
        L18:
            if (r0 == 0) goto L67
            r0 = 2131301637(0x7f091505, float:1.8221338E38)
            android.view.View r5 = r5.findViewById(r0)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r0 = 1094713344(0x41400000, float:12.0)
            r5.setTextSize(r2, r0)
            wq4.dc1 r0 = new wq4.dc1
            r0.<init>()
            com.tencent.mm.protobuf.g r6 = r6.getByteString(r2)
            if (r6 == 0) goto L38
            byte[] r6 = r6.g()
            goto L39
        L38:
            r6 = r1
        L39:
            if (r6 != 0) goto L3d
        L3b:
            r0 = r1
            goto L4e
        L3d:
            r0.parseFrom(r6)     // Catch: java.lang.Exception -> L41
            goto L4e
        L41:
            r6 = move-exception
            java.lang.String r0 = ""
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r2 = "safeParser"
            com.tencent.mm.sdk.platformtools.m2.m(r2, r0, r6)
            goto L3b
        L4e:
            if (r0 == 0) goto L58
            r6 = 7
            com.tencent.mm.protobuf.f r6 = r0.getCustom(r6)
            r1 = r6
            wq4.wv1 r1 = (wq4.wv1) r1
        L58:
            if (r5 == 0) goto L67
            if (r1 == 0) goto L67
            zk2.z r6 = zk2.z.f445886a
            java.lang.Object r5 = r6.f(r5, r1, r7)
            uh5.a r6 = uh5.a.f373049d
            if (r5 != r6) goto L67
            return r5
        L67:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ie2.t.d(android.view.View, qb2.fd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final float f() {
        return ((Number) ((oh5.n) this.f269587a).getValue()).floatValue();
    }

    public final void g(int i16, int i17, String str, com.tencent.mm.protobuf.g gVar) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("msg_type", i17);
        jSONObject.put("msg_txt", str);
        jSONObject.put("game_json", gVar != null ? new String(gVar.g(), wk5.c.f393260a) : "");
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, q3.f434348d2, strR, 0L, null, null, null, null, null, 252, null);
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.e4k;
    }

    public final void h(Context context, FinderJumpInfo finderJumpInfo, String str, String str2) {
        Intent intent;
        String stringExtra;
        pa paVar = (pa) bv4.n0.c(pa.class);
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("backendExtData", str);
        jSONObject.put("uxInfo", k4.f304092a.k0(context));
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        String str3 = ex1.a.f224471n;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("commentScene", str3);
        jSONObject.put("enterImmerseType", d4.f334257a.g(((yc2.p0) bv4.n0.c(yc2.p0.class)).L, "enter_immerse_type"));
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null && (intent = mMActivity.getIntent()) != null && (stringExtra = intent.getStringExtra("KEY_GAMECENTER_PARAMS_ID")) != null) {
            str4 = stringExtra;
        }
        jSONObject.put("gameClientParams", str4);
        m2.j("LiveGamePromoteBulletItem", "onclick-tag, json = " + jSONObject, null);
        sVar.d(b1.d(new oh5.l("preInjectData", jSONObject.toString())));
        ((d2) paVar).Nc(context, finderJumpInfo, sVar);
    }
}
