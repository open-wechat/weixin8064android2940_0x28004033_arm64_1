package y62;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import org.json.JSONException;
import org.json.JSONObject;
import org.libpag.PAGFile;
import wq4.ko1;
import wq4.so1;
import wq4.ww1;

/* loaded from: classes3.dex */
public final class to extends d72.b implements d72.e, h72.a {

    /* renamed from: m */
    public final String f431830m;

    /* renamed from: n */
    public final String f431831n;

    /* renamed from: o */
    public final boolean f431832o;

    /* renamed from: p */
    public PAGFile f431833p;

    /* renamed from: q */
    public RfxPagFile f431834q;

    /* renamed from: r */
    public final com.tencent.mm.sdk.platformtools.e4 f431835r;

    /* renamed from: s */
    public final kotlinx.coroutines.flow.i2 f431836s;

    /* renamed from: t */
    public final kotlinx.coroutines.flow.i2 f431837t;

    /* renamed from: u */
    public String f431838u;

    /* renamed from: v */
    public int f431839v;

    /* renamed from: w */
    public ko1 f431840w;

    /* renamed from: x */
    public com.tencent.mm.plugin.finder.live.view.yc f431841x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431830m = "LiveProductGiftBubbleController";
        this.f431831n = "finder_live_product_gift_bubble.pag";
        this.f431832o = x52.nl.f420402a.a(s65.x5.f352675c2);
        this.f431835r = new com.tencent.mm.sdk.platformtools.e4("LiveProductGiftBubbleController::Timer", (com.tencent.mm.sdk.platformtools.d4) new ro(this), true);
        this.f431836s = kotlinx.coroutines.flow.h3.a(-1);
        this.f431837t = kotlinx.coroutines.flow.h3.a(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(y62.to r17, android.content.Context r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.to.N3(y62.to, android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void O3() {
        so1 so1Var;
        ww1 ww1Var;
        so1 so1Var2;
        ww1 ww1Var2;
        boolean zS3 = S3(this.f431840w);
        String str = this.f431830m;
        if (zS3) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "followAttend failed, isAttend", null);
            return;
        }
        ko1 ko1Var = this.f431840w;
        String string = ko1Var != null ? ko1Var.getString(0) : null;
        if (string == null || string.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "followAttend failed, activityId:" + string, null);
            return;
        }
        ko1 ko1Var2 = this.f431840w;
        if ((ko1Var2 == null || (so1Var2 = (so1) ko1Var2.getCustom(1)) == null || (ww1Var2 = (ww1) so1Var2.getCustom(10)) == null || ww1Var2.getInteger(0) != 4) ? false : true) {
            ld2.u.d(this, kotlinx.coroutines.p1.f293216c, null, new Cdo(this, string, null), 2, null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("followAttend failed, attend_type:");
        ko1 ko1Var3 = this.f431840w;
        sb6.append((ko1Var3 == null || (so1Var = (so1) ko1Var3.getCustom(1)) == null || (ww1Var = (ww1) so1Var.getCustom(10)) == null) ? null : Integer.valueOf(ww1Var.getInteger(0)));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
    }

    public final MMPAGView P3() {
        View viewQ3 = Q3();
        if (viewQ3 == null) {
            viewQ3 = (ViewGroup) F3(R.id.szm);
        }
        MMPAGView mMPAGView = (MMPAGView) (viewQ3 != null ? viewQ3.findViewById(R.id.vc) : null);
        if (mMPAGView == null) {
            return null;
        }
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        mMPAGView.o(x52.nl.f420402a.a(s65.x5.f352675c2));
        return mMPAGView;
    }

    public final FrameBubbleContentLayout Q3() {
        ViewGroup viewGroup = (ViewGroup) F3(R.id.szm);
        ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
        if (parent instanceof FrameBubbleContentLayout) {
            return (FrameBubbleContentLayout) parent;
        }
        return null;
    }

    public final TextView R3() {
        View viewQ3 = Q3();
        if (viewQ3 == null) {
            viewQ3 = (ViewGroup) F3(R.id.szm);
        }
        return (TextView) (viewQ3 != null ? viewQ3.findViewById(R.id.odf) : null);
    }

    public final boolean S3(ko1 ko1Var) {
        boolean zY = ah0.v.y(ko1Var != null ? ko1Var.getInteger(7) : 0, 1);
        com.tencent.mm.sdk.platformtools.m2.j(this.f431830m, "isAttend:" + zY, null);
        return zY;
    }

    public final boolean T3() {
        kotlinx.coroutines.flow.i2 i2Var = this.f431837t;
        return ((Number) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).intValue() == 1 || ((Number) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).intValue() == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U3(boolean r7) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onBubbleStatusChanged isNewBubble:"
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r6.f431830m
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            wq4.ko1 r0 = r6.f431840w
            r3 = 1
            if (r0 == 0) goto L29
            r4 = 0
            if (r0 == 0) goto L26
            r5 = 6
            int r0 = r0.getInteger(r5)
            r5 = 3
            if (r0 != r5) goto L26
            r0 = r3
            goto L27
        L26:
            r0 = r4
        L27:
            if (r0 == 0) goto L2a
        L29:
            r4 = r3
        L2a:
            if (r7 == 0) goto L43
            if (r4 != 0) goto L43
            com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout r7 = r6.Q3()
            if (r7 == 0) goto L37
            r7.e()
        L37:
            com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout r7 = r6.Q3()
            if (r7 == 0) goto L40
            r7.d()
        L40:
            r6.W3(r3)
        L43:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "onBubbleStatusChanged canHide:"
            r7.<init>(r0)
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r2)
            if (r4 == 0) goto L60
            com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout r7 = r6.Q3()
            if (r7 == 0) goto L63
            r7.c()
            goto L63
        L60:
            r6.V3()
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.to.U3(boolean):void");
    }

    public final void V3() {
        TextView textViewR3;
        com.tencent.mm.sdk.platformtools.m2.j(this.f431830m, "refreshViews", null);
        if (this.f431840w != null) {
            TextView textViewR32 = R3();
            CharSequence text = textViewR32 != null ? textViewR32.getText() : null;
            if ((text == null || text.length() == 0) && (textViewR3 = R3()) != null) {
                textViewR3.setVisibility(8);
            }
            ko1 ko1Var = this.f431840w;
            Integer numValueOf = ko1Var != null ? Integer.valueOf(ko1Var.getInteger(6)) : null;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                com.tencent.mm.sdk.platformtools.e4 e4Var = this.f431835r;
                e4Var.d();
                ko1 ko1Var2 = this.f431840w;
                if (ko1Var2 != null && ko1Var2.getInteger(6) == 1) {
                    ((kotlinx.coroutines.flow.g3) this.f431836s).i(Integer.valueOf(Math.min(ko1Var2.getInteger(5), ko1Var2.getInteger(3) - nt0.kc.e())));
                    e4Var.c(1000L, 1000L);
                }
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                ko1 ko1Var3 = this.f431840w;
                if (ah0.v.y(ko1Var3 != null ? ko1Var3.getInteger(7) : 0, 16)) {
                    TextView textViewR33 = R3();
                    if (textViewR33 != null) {
                        textViewR33.setText(B3().getResources().getString(R.string.nj5));
                    }
                } else {
                    TextView textViewR34 = R3();
                    if (textViewR34 != null) {
                        textViewR34.setText(B3().getResources().getString(R.string.nj4));
                    }
                }
                TextView textViewR35 = R3();
                if (textViewR35 != null) {
                    textViewR35.setVisibility(0);
                }
            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                TextView textViewR36 = R3();
                if (textViewR36 != null) {
                    textViewR36.setText(B3().getResources().getString(R.string.nj5));
                }
                TextView textViewR37 = R3();
                if (textViewR37 != null) {
                    textViewR37.setVisibility(0);
                }
            }
            FrameBubbleContentLayout frameBubbleContentLayoutQ3 = Q3();
            if (frameBubbleContentLayoutQ3 != null) {
                frameBubbleContentLayoutQ3.setOnClickListener(new po(this));
            }
        }
    }

    public final void W3(int i16) throws JSONException {
        String string;
        String string2;
        if (md2.k4.f304092a.A1()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f431830m, "report21084 type:" + i16 + ", but is anchor", null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        ko1 ko1Var = this.f431840w;
        String str = "";
        if (ko1Var == null || (string = ko1Var.getString(0)) == null) {
            string = "";
        }
        jSONObject.put(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, string);
        ko1 ko1Var2 = this.f431840w;
        if (ko1Var2 != null && (string2 = ko1Var2.getString(8)) != null) {
            str = string2;
        }
        jSONObject.put("order_id", str);
        String string3 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        String strR = wk5.i0.r(string3, ",", ";", false);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.H2, strR, 0L, null, null, null, null, null, 252, null);
    }

    public final void X3(boolean z16) {
        kotlinx.coroutines.q2 q2VarP;
        FrameLayout frameLayout = (FrameLayout) F3(R.id.t1z);
        boolean z17 = frameLayout != null && frameLayout.getVisibility() == 0;
        String str = this.f431830m;
        if (z17 && z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "showCard but cardContainer is visible", null);
            return;
        }
        FrameLayout frameLayout2 = (FrameLayout) F3(R.id.t1z);
        ko1 ko1Var = this.f431840w;
        if (frameLayout2 == null || ko1Var == null) {
            q2VarP = null;
        } else {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            q2VarP = ld2.u.p(this, kotlinx.coroutines.internal.b0.f293133a, null, new qo(ko1Var, z16, this, frameLayout2, null), 2, null);
        }
        if (q2VarP == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "showCard, cardContainer:" + ((FrameLayout) F3(R.id.t1z)) + ", productGiftInfo:" + this.f431840w, null);
        }
    }

    public final void Y3(ko1 info) {
        kotlin.jvm.internal.o.g(info, "info");
        ko1 ko1Var = this.f431840w;
        String str = this.f431830m;
        boolean z16 = true;
        if (ko1Var != null && kotlin.jvm.internal.o.b(info.getString(8), ko1Var.getString(8))) {
            int integer = ko1Var.getInteger(6);
            int integer2 = info.getInteger(6);
            int integer3 = ko1Var.getInteger(5);
            int integer4 = info.getInteger(5);
            com.tencent.mm.sdk.platformtools.m2.j(str, "localStatus:" + integer + ", remoteStatus:" + integer2 + ", localRemainTime:" + integer3 + ", remoteRemainTime:" + integer4, null);
            if (integer2 != 1 || integer4 >= integer3) {
                if (integer2 == 1 && integer3 < integer4) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "remainTime RemoteItem:" + integer2 + " invalid", null);
                } else if ((integer2 == 1 && integer != 1) || (integer2 == 2 && integer == 3)) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "status RemoteItem:" + integer2 + " invalid", null);
                }
                z16 = false;
            }
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "invalid remote info", null);
            return;
        }
        this.f431840w = info;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        ld2.u.p(this, kotlinx.coroutines.internal.b0.f293133a, null, new so(ko1Var, info, this, null), 2, null);
        com.tencent.mm.sdk.platformtools.m2.j(str, "gift info updated to " + info.toJSON(), null);
        ((kotlinx.coroutines.flow.g3) this.f431837t).i(Integer.valueOf(info.getInteger(6)));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) throws JSONException {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        FrameBubbleContentLayout frameBubbleContentLayoutQ3 = Q3();
        if (frameBubbleContentLayoutQ3 != null) {
            frameBubbleContentLayoutQ3.setSceneStateListener(new ko(this));
        }
        FrameBubbleContentLayout frameBubbleContentLayoutQ32 = Q3();
        if (frameBubbleContentLayoutQ32 != null) {
            frameBubbleContentLayoutQ32.b();
        }
        if (this.f431840w != null) {
            U3(true);
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        ld2.u.p(this, kotlinx.coroutines.internal.b0.f293133a, null, new oo(this, null), 2, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        MMPAGView mMPAGViewP3 = P3();
        if (mMPAGViewP3 != null) {
            mMPAGViewP3.n();
        }
        FrameLayout frameLayout = (FrameLayout) F3(R.id.t1z);
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        FrameLayout frameLayout2 = (FrameLayout) F3(R.id.t1z);
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        this.f431841x = null;
    }
}
