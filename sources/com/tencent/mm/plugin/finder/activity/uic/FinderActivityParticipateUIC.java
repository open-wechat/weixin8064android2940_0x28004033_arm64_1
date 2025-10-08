package com.tencent.mm.plugin.finder.activity.uic;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ActivityFeedRemoveEvent;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d80.j2;
import dz0.a8;
import dz0.w6;
import fk2.f3;
import fk2.k2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.i9;
import vi2.p4;
import wq4.bb2;
import wq4.hm6;
import wq4.ql6;
import wq4.sw0;
import wq4.tw0;
import wq4.uw0;
import wq4.vr2;
import wq4.vt2;
import wq4.w76;
import wq4.wx3;
import wq4.xw0;

/* loaded from: classes2.dex */
public final class FinderActivityParticipateUIC extends b22.q {

    /* renamed from: g */
    public TextView f96324g;

    /* renamed from: h */
    public LinearLayout f96325h;

    /* renamed from: i */
    public WeImageView f96326i;

    /* renamed from: m */
    public TextView f96327m;

    /* renamed from: n */
    public FrameLayout f96328n;

    /* renamed from: o */
    public FrameLayout f96329o;

    /* renamed from: p */
    public com.tencent.mm.ui.widget.dialog.i1 f96330p;

    /* renamed from: q */
    public com.tencent.mm.ui.widget.dialog.i1 f96331q;

    /* renamed from: r */
    public int f96332r;

    /* renamed from: s */
    public final p4 f96333s;

    /* renamed from: t */
    public vi2.c f96334t;

    /* renamed from: u */
    public final oh5.g f96335u;

    /* renamed from: v */
    public final int f96336v;

    /* renamed from: w */
    public final long f96337w;

    /* renamed from: x */
    public final FinderActivityParticipateUIC$removeEvent$1 f96338x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.activity.uic.FinderActivityParticipateUIC$removeEvent$1] */
    public FinderActivityParticipateUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f96335u = oh5.h.a(new q(this));
        this.f96336v = 11;
        this.f96337w = System.currentTimeMillis();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f96338x = new IListener<ActivityFeedRemoveEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.activity.uic.FinderActivityParticipateUIC$removeEvent$1
            {
                this.__eventId = -478908231;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ActivityFeedRemoveEvent event = (ActivityFeedRemoveEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new r(this.f96339d));
                return false;
            }
        };
        oh5.h.a(p.f96445d);
        this.f96333s = new p4(activity);
    }

    @Override // b22.q
    public void D3() {
        super.D3();
        alive();
    }

    @Override // b22.q
    public void E3() {
        super.E3();
        R3((vr2) this.f11289d);
        this.f96328n = (FrameLayout) getContext().findViewById(R.id.jf);
        this.f96329o = (FrameLayout) getContext().findViewById(R.id.jg);
    }

    @Override // b22.q
    public void G3(com.tencent.mm.protobuf.f fVar) {
        sw0 sw0Var;
        tw0 tw0Var;
        bb2 bb2Var;
        super.G3((vr2) fVar);
        R3((vr2) this.f11289d);
        vr2 vr2Var = (vr2) this.f11289d;
        this.f96332r = vr2Var != null ? vr2Var.getInteger(2) : 0;
        vr2 vr2Var2 = (vr2) this.f11289d;
        if (vr2Var2 == null || (sw0Var = (sw0) vr2Var2.getCustom(16)) == null || (tw0Var = (tw0) sw0Var.getCustom(25)) == null || (bb2Var = (bb2) tw0Var.getCustom(0)) == null) {
            return;
        }
        vi2.c cVar = new vi2.c(getActivity());
        this.f96334t = cVar;
        g0 g0Var = new g0(this);
        ((j2) ((e80.c1) bv4.n0.c(e80.c1.class))).getClass();
        AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
        audioCacheInfo.f146496e = (int) System.currentTimeMillis();
        audioCacheInfo.f146497f = bb2Var.getString(5);
        String strC = j9.f96800a.c(bb2Var);
        audioCacheInfo.f146500i = strC;
        if (strC == null) {
            strC = "";
        }
        cVar.f382203d = strC;
        cVar.f382206g = g0Var;
        ((j2) ((e80.c1) bv4.n0.c(e80.c1.class))).aa(cVar.getContext(), audioCacheInfo, new vi2.b(cVar));
    }

    @Override // b22.q
    public void I3() throws Resources.NotFoundException {
        sw0 sw0Var;
        sw0 sw0Var2;
        xw0 xw0Var;
        int i16;
        a3();
        vr2 vr2Var = (vr2) this.f11289d;
        if (vr2Var != null && (sw0Var = (sw0) vr2Var.getCustom(16)) != null) {
            boolean z16 = (sw0Var.getLong(17) & 8) != 8;
            LinearLayout linearLayout = this.f96325h;
            String string = null;
            if (linearLayout != null) {
                if (z16) {
                    w12.g gVar = w12.g.f388338a;
                    Activity context = getContext();
                    vr2 vr2Var2 = (vr2) this.f11289d;
                    w12.g.c(gVar, context, "join_activity_publish", 0, 0, 0, vr2Var2 != null ? (sw0) vr2Var2.getCustom(16) : null, null, 88, null);
                    i16 = 0;
                } else {
                    i16 = 8;
                }
                linearLayout.setVisibility(i16);
            }
            if (z16) {
                if (K3(sw0Var.getInteger(12), sw0Var.getLong(13))) {
                    WeImageView weImageView = this.f96326i;
                    if (weImageView != null) {
                        weImageView.setVisibility(8);
                    }
                    TextView textView = this.f96327m;
                    if (textView != null) {
                        textView.setText(J3());
                    }
                } else {
                    WeImageView weImageView2 = this.f96326i;
                    if (weImageView2 != null) {
                        weImageView2.setVisibility(0);
                    }
                    TextView textView2 = this.f96327m;
                    if (textView2 != null) {
                        vr2 vr2Var3 = (vr2) this.f11289d;
                        if (vr2Var3 != null && (sw0Var2 = (sw0) vr2Var3.getCustom(16)) != null && (xw0Var = (xw0) sw0Var2.getCustom(18)) != null) {
                            string = xw0Var.getString(3);
                        }
                        if (string == null) {
                            string = getContext().getResources().getString(R.string.cj4);
                            kotlin.jvm.internal.o.f(string, "getString(...)");
                        }
                        textView2.setText(string);
                    }
                }
                TextView textView3 = this.f96327m;
                if (textView3 != null) {
                    oj.o0(textView3.getPaint(), 0.8f);
                }
            }
        }
        vr2 vr2Var4 = (vr2) this.f11289d;
        Q3(vr2Var4 != null ? vr2Var4.getInteger(2) : 0);
    }

    public final String J3() throws Resources.NotFoundException {
        sw0 sw0Var;
        xw0 xw0Var;
        vr2 vr2Var = (vr2) this.f11289d;
        String string = (vr2Var == null || (sw0Var = (sw0) vr2Var.getCustom(16)) == null || (xw0Var = (xw0) sw0Var.getCustom(18)) == null) ? null : xw0Var.getString(7);
        if (string != null) {
            return string;
        }
        String string2 = getContext().getResources().getString(R.string.civ);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }

    public final boolean K3(int i16, long j16) {
        return i16 > 0 || (j16 != 0 && j16 * ((long) 1000) < kc.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean L3() {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.uic.FinderActivityParticipateUIC.L3():boolean");
    }

    public final void M3() throws JSONException {
        sw0 sw0Var;
        hm6 hm6Var;
        vr2 vr2Var = (vr2) this.f11289d;
        sw0 sw0Var2 = vr2Var != null ? (sw0) vr2Var.getCustom(16) : null;
        hm6 hm6Var2 = sw0Var2 != null ? (hm6) sw0Var2.getCustom(26) : null;
        if (hm6Var2 == null) {
            m2.s("FinderActivityParticipateUIC", "maasTemplatePost: videoTemplateProto is null", null);
            return;
        }
        int integer = hm6Var2.getInteger(1);
        if (integer == 1) {
            Intent intent = new Intent();
            intent.putExtra("key_maas_entrance", 3);
            intent.putExtra("key_finder_post_router", 16);
            O3(intent);
            return;
        }
        if (integer == 2) {
            m2.j("FinderActivityParticipateUIC", "error event >> MaasTemplateCamera", null);
            return;
        }
        if (integer != 3) {
            StringBuilder sb6 = new StringBuilder("participate error for type:");
            vr2 vr2Var2 = (vr2) this.f11289d;
            sb6.append((vr2Var2 == null || (sw0Var = (sw0) vr2Var2.getCustom(16)) == null || (hm6Var = (hm6) sw0Var.getCustom(26)) == null) ? null : Integer.valueOf(hm6Var.getInteger(1)));
            m2.e("FinderActivityParticipateUIC", sb6.toString(), null);
            return;
        }
        vt2 vt2Var = new vt2();
        vt2Var.f412819d = hm6Var2.getString(2);
        vt2Var.f412820e = hm6Var2.getInteger(1);
        vt2Var.f412829q = 2;
        vt2Var.f412830r = 0;
        ql6 ql6Var = new ql6();
        w76 w76Var = (w76) hm6Var2.getCustom(0);
        ql6Var.f408388f = w76Var != null ? w76Var.getInteger(2) : 0;
        w76 w76Var2 = (w76) hm6Var2.getCustom(0);
        ql6Var.f408389g = w76Var2 != null ? w76Var2.getInteger(2) : 0;
        vt2Var.f412824i = ql6Var;
        Intent intent2 = new Intent();
        S3(intent2);
        ((w6) ((f5) bv4.n0.c(f5.class))).ob(getContext(), vt2Var, intent2, 11);
    }

    public final void N3() throws JSONException {
        wx3 wx3Var;
        vr2 vr2Var = (vr2) this.f11289d;
        sw0 sw0Var = vr2Var != null ? (sw0) vr2Var.getCustom(16) : null;
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        boolean z16 = false;
        long j16 = sw0Var != null ? sw0Var.getLong(0) : 0L;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        f3Var.Ye(2L, 1L, j16, jzVar != null ? jzVar.J3() : null);
        String str = rg0.j1.b().j() + '_' + System.currentTimeMillis();
        k2 k2Var = k2.f230402a;
        k2Var.V(k2Var.i(getActivity(), 9, false));
        k2Var.Q(str);
        hm6 hm6Var = sw0Var != null ? (hm6) sw0Var.getCustom(26) : null;
        if (L3()) {
            if ((hm6Var != null ? hm6Var.getInteger(3) : 0) == 0) {
                m2.j("FinderActivityParticipateUIC", "participate: template direct", null);
                M3();
                return;
            }
        }
        m2.j("FinderActivityParticipateUIC", "participate: show bottom sheet", null);
        if (sw0Var != null && (wx3Var = (wx3) sw0Var.getCustom(30)) != null && wx3Var.getBoolean(0)) {
            z16 = true;
        }
        if (z16) {
            U3(sw0Var);
        } else {
            T3(sw0Var);
        }
    }

    public final void O3(Intent intent) throws JSONException {
        S3(intent);
        String string = null;
        m2.j("Finder.ActivityParamStore", "save", null);
        if (w12.b.f388323b == null) {
            w12.b.f388323b = new Intent();
        }
        Intent intent2 = w12.b.f388323b;
        if (intent2 != null) {
            w12.b.f388322a.b(intent, intent2);
        }
        String stringExtra = getIntent().getStringExtra("key_udf_kv");
        if (stringExtra == null) {
            stringExtra = "";
        }
        JSONObject jSONObject = new JSONObject(stringExtra);
        try {
            if (jSONObject.has("vst_id")) {
                string = jSONObject.getString("vst_id");
            }
        } catch (Exception e16) {
            m2.m("safeGetString", "", e16);
        }
        intent.putExtra("vst_id", string);
        intent.putExtra("post_entry_type", 1);
        String stringExtra2 = getIntent().getStringExtra("CLIENT_KV_REPORTINFO");
        if (stringExtra2 != null) {
            intent.putExtra("CLIENT_KV_REPORTINFO", stringExtra2);
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ae(getContext(), intent);
    }

    public final void P3(y1 y1Var) throws JSONException {
        w12.g gVar = w12.g.f388338a;
        Activity context = getContext();
        vr2 vr2Var = (vr2) this.f11289d;
        w12.g.c(gVar, context, "join_activity_publish", 1, 0, 0, vr2Var != null ? (sw0) vr2Var.getCustom(16) : null, y1Var, 24, null);
        Activity context2 = getContext();
        Intent intent = getIntent();
        kotlin.jvm.internal.o.g(context2, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        long longExtra = intent.getLongExtra("key_feed_ref_id", 0L);
        int intExtra = intent.getIntExtra("key_from_comment_scene", 0);
        intent.putExtra("key_ref_feed_id", longExtra);
        intent.putExtra("key_ref_comment_scene", intExtra);
        k2.M(k2.f230402a, context2, 60, null, 0L, 0, 28, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q3(int r7) {
        /*
            r6 = this;
            com.tencent.mm.protobuf.f r0 = r6.f11289d
            wq4.vr2 r0 = (wq4.vr2) r0
            r1 = 0
            if (r0 == 0) goto L10
            r2 = 16
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r2)
            wq4.sw0 r0 = (wq4.sw0) r0
            goto L11
        L10:
            r0 = r1
        L11:
            r2 = 18
            if (r0 == 0) goto L1c
            com.tencent.mm.protobuf.f r3 = r0.getCustom(r2)
            wq4.xw0 r3 = (wq4.xw0) r3
            goto L1d
        L1c:
            r3 = r1
        L1d:
            boolean r3 = j42.v.b(r3)
            if (r3 == 0) goto L9e
            r3 = 11
            if (r0 == 0) goto L34
            com.tencent.mm.protobuf.f r4 = r0.getCustom(r2)
            wq4.xw0 r4 = (wq4.xw0) r4
            if (r4 == 0) goto L34
            java.lang.String r4 = r4.getString(r3)
            goto L35
        L34:
            r4 = r1
        L35:
            r5 = 0
            if (r4 == 0) goto L41
            int r4 = r4.length()
            if (r4 != 0) goto L3f
            goto L41
        L3f:
            r4 = r5
            goto L42
        L41:
            r4 = 1
        L42:
            if (r4 == 0) goto L7f
            r1 = 2
            java.lang.String r7 = com.tencent.mm.plugin.finder.assist.w2.g(r1, r7)
            if (r0 == 0) goto L6a
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r2)
            wq4.xw0 r0 = (wq4.xw0) r0
            if (r0 == 0) goto L6a
            java.lang.String r0 = r0.getString(r1)
            if (r0 == 0) goto L6a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r7)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto L8d
        L6a:
            android.app.Activity r0 = r6.getContext()
            r1 = 2131761612(0x7f1019cc, float:1.9154278E38)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r1 = r0.getString(r1, r7)
            java.lang.String r7 = "getString(...)"
            kotlin.jvm.internal.o.f(r1, r7)
            goto L8d
        L7f:
            if (r0 == 0) goto L8d
            com.tencent.mm.protobuf.f r7 = r0.getCustom(r2)
            wq4.xw0 r7 = (wq4.xw0) r7
            if (r7 == 0) goto L8d
            java.lang.String r1 = r7.getString(r3)
        L8d:
            android.widget.TextView r7 = r6.f96324g
            if (r7 != 0) goto L92
            goto L95
        L92:
            r7.setText(r1)
        L95:
            android.widget.TextView r7 = r6.f96324g
            if (r7 != 0) goto L9a
            goto La8
        L9a:
            r7.setVisibility(r5)
            goto La8
        L9e:
            android.widget.TextView r7 = r6.f96324g
            if (r7 != 0) goto La3
            goto La8
        La3:
            r0 = 8
            r7.setVisibility(r0)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.uic.FinderActivityParticipateUIC.Q3(int):void");
    }

    public final void R3(vr2 vr2Var) {
        wx3 wx3Var;
        hm6 hm6Var;
        hm6 hm6Var2;
        String string = null;
        sw0 sw0Var = vr2Var != null ? (sw0) vr2Var.getCustom(16) : null;
        if ((sw0Var != null ? (uw0) sw0Var.getCustom(29) : null) != null) {
            FrameLayout frameLayout = this.f11290e;
            this.f96324g = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.j6) : null;
            FrameLayout frameLayout2 = this.f11290e;
            this.f96325h = frameLayout2 != null ? (LinearLayout) frameLayout2.findViewById(R.id.j3) : null;
            FrameLayout frameLayout3 = this.f11290e;
            this.f96326i = frameLayout3 != null ? (WeImageView) frameLayout3.findViewById(R.id.j5) : null;
            FrameLayout frameLayout4 = this.f11290e;
            this.f96327m = frameLayout4 != null ? (TextView) frameLayout4.findViewById(R.id.j8) : null;
            FrameLayout frameLayout5 = this.f96329o;
            if (frameLayout5 != null) {
                frameLayout5.setVisibility(0);
            }
            FrameLayout frameLayout6 = this.f96328n;
            if (frameLayout6 != null) {
                frameLayout6.setVisibility(8);
            }
        } else {
            FrameLayout frameLayout7 = this.f11290e;
            this.f96324g = frameLayout7 != null ? (TextView) frameLayout7.findViewById(R.id.j1) : null;
            FrameLayout frameLayout8 = this.f11290e;
            this.f96325h = frameLayout8 != null ? (LinearLayout) frameLayout8.findViewById(R.id.j2) : null;
            FrameLayout frameLayout9 = this.f11290e;
            this.f96326i = frameLayout9 != null ? (WeImageView) frameLayout9.findViewById(R.id.j4) : null;
            FrameLayout frameLayout10 = this.f11290e;
            this.f96327m = frameLayout10 != null ? (TextView) frameLayout10.findViewById(R.id.j7) : null;
            FrameLayout frameLayout11 = this.f96329o;
            if (frameLayout11 != null) {
                frameLayout11.setVisibility(8);
            }
            FrameLayout frameLayout12 = this.f96328n;
            if (frameLayout12 != null) {
                frameLayout12.setVisibility(0);
            }
        }
        LinearLayout linearLayout = this.f96325h;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new t(this));
            String strT = ah0.v.t(sw0Var != null ? sw0Var.getLong(0) : 0L);
            k2 k2Var = k2.f230402a;
            oh5.l[] lVarArr = new oh5.l[4];
            lVarArr[0] = new oh5.l("page_activityid", strT);
            lVarArr[1] = new oh5.l("activityid", strT);
            lVarArr[2] = new oh5.l("template_type", (sw0Var == null || (hm6Var2 = (hm6) sw0Var.getCustom(26)) == null) ? null : Integer.valueOf(hm6Var2.getInteger(1)));
            if (sw0Var != null && (hm6Var = (hm6) sw0Var.getCustom(26)) != null) {
                string = hm6Var.getString(2);
            }
            lVarArr[3] = new oh5.l("templateid", string);
            k2.N(k2Var, linearLayout, "participate_activity_button", 0, ph5.c1.j(lVarArr), null, 20, null);
            if ((sw0Var == null || (wx3Var = (wx3) sw0Var.getCustom(30)) == null || !wx3Var.getBoolean(0)) ? false : true) {
                ((a8) ((i9) bv4.n0.c(i9.class))).ya(1, this.f96336v, this.f96337w, null);
            }
        }
    }

    public final void S3(Intent intent) throws JSONException {
        String username;
        String nickname;
        String headUrl;
        ArrayList arrayList;
        tw0 tw0Var;
        String str;
        xw0 xw0Var;
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        hm6 hm6Var;
        vr2 vr2Var = (vr2) this.f11289d;
        byte[] byteArray = null;
        sw0 sw0Var = vr2Var != null ? (sw0) vr2Var.getCustom(16) : null;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rg0.j1.b().j());
        sb6.append('_');
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        intent.putExtra("key_finder_post_id", sb6.toString());
        intent.putExtra("key_finder_post_from", 9);
        intent.putExtra("key_activity_camera_position", (sw0Var == null || (hm6Var = (hm6) sw0Var.getCustom(26)) == null) ? 1 : hm6Var.getInteger(4));
        intent.putExtra("saveActivity", true);
        intent.putExtra("key_activity_type", 102);
        String str2 = "";
        if (sw0Var == null || (finderContact3 = (FinderContact) sw0Var.getCustom(1)) == null || (username = finderContact3.getUsername()) == null) {
            username = "";
        }
        intent.putExtra("key_user_name", username);
        if (sw0Var == null || (finderContact2 = (FinderContact) sw0Var.getCustom(1)) == null || (nickname = finderContact2.getNickname()) == null) {
            nickname = "";
        }
        intent.putExtra("key_nick_name", nickname);
        if (sw0Var == null || (finderContact = (FinderContact) sw0Var.getCustom(1)) == null || (headUrl = finderContact.getHeadUrl()) == null) {
            headUrl = "";
        }
        intent.putExtra("key_avatar_url", headUrl);
        intent.putExtra("key_cover_url", r1());
        intent.putExtra("key_activity_display_mask", sw0Var != null ? sw0Var.getLong(17) : 0L);
        boolean z17 = false;
        intent.putExtra("key_topic_id", sw0Var != null ? Long.valueOf(sw0Var.getLong(0)) : null);
        intent.putExtra("key_activity_name", sw0Var != null ? sw0Var.getString(2) : null);
        intent.putExtra("key_activity_desc", sw0Var != null ? sw0Var.getString(3) : null);
        intent.putExtra("key_activity_end_time", sw0Var != null ? Long.valueOf(sw0Var.getLong(13)) : null);
        intent.putExtra("key_activity_post_wording", sw0Var != null ? sw0Var.getString(23) : null);
        LinkedList<FinderJumpInfo> list = sw0Var != null ? sw0Var.getList(22) : null;
        if (list != null) {
            arrayList = new ArrayList();
            for (FinderJumpInfo finderJumpInfo : list) {
                if (finderJumpInfo != null) {
                    arrayList.add(finderJumpInfo.toByteArray());
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            intent.putExtra("key_activity_jump_info_list", arrayList);
        }
        intent.putExtra("key_activity_src_type", "key_scene_from_profile");
        if (sw0Var != null) {
            intent.putExtra("KEY_POST_EVENT_TOPIC_ID", sw0Var.getLong(0));
            hm6 hm6Var2 = (hm6) sw0Var.getCustom(26);
            if (hm6Var2 != null) {
                try {
                    byteArray = hm6Var2.toByteArray();
                } catch (IOException unused) {
                }
            }
            kotlin.jvm.internal.o.d(intent.putExtra("KEY_POST_VIDEO_TEMPLATE_INFO", byteArray));
        }
        if (sw0Var != null && (xw0Var = (xw0) sw0Var.getCustom(18)) != null) {
            intent.putExtra("key_wording_info", xw0Var.toByteArray());
        }
        if (sw0Var != null && (tw0Var = (tw0) sw0Var.getCustom(25)) != null) {
            bb2 bb2Var = (bb2) tw0Var.getCustom(0);
            if (bb2Var != null) {
                intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_ID", bb2Var.getString(0));
                vi2.c cVar = this.f96334t;
                if (cVar != null && (str = cVar.f382203d) != null) {
                    str2 = str;
                }
                intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_PATH", str2);
                intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO", bb2Var.toByteArray());
                intent.putExtra("KEY_FINDER_POST_ORIGIN_BGM_URL", bb2Var.getString(10));
                intent.putExtra("KEY_FINDER_POST_ORIGIN_MUSIC_NAME", bb2Var.getString(2));
            }
            String strE = np2.c.e(getActivity());
            LinkedList list2 = tw0Var.getList(1);
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (strE.equals(((FinderContact) it.next()).getUsername())) {
                        z17 = true;
                    }
                }
            }
            intent.putExtra("KEY_FINDER_POST_BGM_IF_ORIGIN", z17);
        }
        ((w6) ((f5) bv4.n0.c(f5.class))).Me(getContext(), intent, 134, 11);
    }

    public final void T3(sw0 sw0Var) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var;
        if (this.f96330p == null) {
            bv4.m mVarC = bv4.n0.c(w00.e.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.ui.widget.dialog.i1 i1VarN5 = w00.e.n5((w00.e) mVarC, getContext(), null, 9, 2, null);
            i1VarN5.f198461i = new w(this, sw0Var);
            i1VarN5.f198469q = new x(this);
            i1VarN5.f198453d = new y(this);
            this.f96330p = i1VarN5;
        }
        boolean z16 = false;
        p4 p4Var = this.f96333s;
        if (p4Var != null && !p4Var.D3(new z(this, sw0Var), new a0(this))) {
            z16 = true;
        }
        if (z16 || (i1Var = this.f96330p) == null || i1Var.i()) {
            return;
        }
        i1Var.u();
    }

    public final void U3(sw0 sw0Var) throws JSONException {
        com.tencent.mm.ui.widget.dialog.i1 i1Var;
        if (this.f96331q == null) {
            f60.x xVar = (f60.x) bv4.n0.c(f60.x.class);
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("activity_enter_source", (String) ((oh5.n) this.f96335u).getValue());
            lVarArr[1] = new oh5.l("page_activityid", ah0.v.t(sw0Var != null ? sw0Var.getLong(0) : 0L));
            lVarArr[2] = new oh5.l("view_id", "participate_activity_button");
            ((fc3.n0) xVar).ya("view_clk", null, ph5.c1.j(lVarArr), false);
            bv4.m mVarC = bv4.n0.c(w00.e.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.ui.widget.dialog.i1 i1VarN5 = w00.e.n5((w00.e) mVarC, getContext(), null, 9, 2, null);
            i1VarN5.f198461i = new b0(sw0Var, this);
            i1VarN5.f198469q = new c0(this, sw0Var);
            i1VarN5.f198453d = new d0(this);
            this.f96331q = i1VarN5;
        }
        p4 p4Var = this.f96333s;
        if (((p4Var == null || p4Var.D3(new e0(this, sw0Var), new f0(this))) ? false : true) || (i1Var = this.f96331q) == null || i1Var.i()) {
            return;
        }
        ((a8) ((i9) bv4.n0.c(i9.class))).ya(2, this.f96336v, this.f96337w, null);
        i1Var.u();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && i16 == 20000) {
            N3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        dead();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        d05.e.launchUI$default(this, null, null, new s(this, null), 3, null);
        p4 p4Var = this.f96333s;
        if (p4Var != null) {
            p4Var.onResume();
        }
    }

    @Override // b22.q, b22.p
    public void p1() throws Resources.NotFoundException {
        sw0 sw0Var;
        xw0 xw0Var;
        sw0 sw0Var2;
        sw0 sw0Var3;
        vr2 vr2Var = (vr2) this.f11289d;
        int integer = (vr2Var == null || (sw0Var3 = (sw0) vr2Var.getCustom(16)) == null) ? 0 : sw0Var3.getInteger(12);
        vr2 vr2Var2 = (vr2) this.f11289d;
        boolean zK3 = K3(integer, (vr2Var2 == null || (sw0Var2 = (sw0) vr2Var2.getCustom(16)) == null) ? 0L : sw0Var2.getLong(13));
        TextView textView = this.f96324g;
        if (textView != null) {
            textView.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
        if (zK3) {
            LinearLayout linearLayout = this.f96325h;
            if (linearLayout != null) {
                linearLayout.setBackgroundResource(R.drawable.va);
            }
            TextView textView2 = this.f96327m;
            if (textView2 != null) {
                textView2.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_3));
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.f96325h;
        if (linearLayout2 != null) {
            linearLayout2.setBackgroundResource(R.drawable.v_);
        }
        int color = getContext().getResources().getColor(R.color.an);
        WeImageView weImageView = this.f96326i;
        if (weImageView != null) {
            weImageView.setIconColor(color);
            vr2 vr2Var3 = (vr2) this.f11289d;
            String string = (vr2Var3 == null || (sw0Var = (sw0) vr2Var3.getCustom(16)) == null || (xw0Var = (xw0) sw0Var.getCustom(18)) == null) ? null : xw0Var.getString(12);
            if (!(string == null || string.length() == 0)) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                p1Var.a().c(new oe2.w(string, null, 2, null), weImageView, p1Var.h(oe2.o1.f319037s));
            }
        }
        TextView textView3 = this.f96327m;
        if (textView3 != null) {
            textView3.setTextColor(color);
        }
    }

    @Override // b22.q, b22.p
    public void setNormalStyle() throws Resources.NotFoundException {
        sw0 sw0Var;
        xw0 xw0Var;
        sw0 sw0Var2;
        sw0 sw0Var3;
        vr2 vr2Var = (vr2) this.f11289d;
        int integer = (vr2Var == null || (sw0Var3 = (sw0) vr2Var.getCustom(16)) == null) ? 0 : sw0Var3.getInteger(12);
        vr2 vr2Var2 = (vr2) this.f11289d;
        boolean zK3 = K3(integer, (vr2Var2 == null || (sw0Var2 = (sw0) vr2Var2.getCustom(16)) == null) ? 0L : sw0Var2.getLong(13));
        TextView textView = this.f96324g;
        if (textView != null) {
            textView.setTextColor(getContext().getResources().getColor(R.color.FG_1));
        }
        if (zK3) {
            LinearLayout linearLayout = this.f96325h;
            if (linearLayout != null) {
                linearLayout.setBackgroundResource(R.drawable.vc);
            }
            TextView textView2 = this.f96327m;
            if (textView2 != null) {
                textView2.setTextColor(getContext().getResources().getColor(R.color.FG_2));
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.f96325h;
        if (linearLayout2 != null) {
            linearLayout2.setBackgroundResource(R.drawable.abg);
        }
        int color = getContext().getResources().getColor(R.color.an);
        WeImageView weImageView = this.f96326i;
        if (weImageView != null) {
            weImageView.setIconColor(color);
            vr2 vr2Var3 = (vr2) this.f11289d;
            String string = (vr2Var3 == null || (sw0Var = (sw0) vr2Var3.getCustom(16)) == null || (xw0Var = (xw0) sw0Var.getCustom(18)) == null) ? null : xw0Var.getString(12);
            if (!(string == null || string.length() == 0)) {
                oe2.p1 p1Var = oe2.p1.f319052a;
                p1Var.a().c(new oe2.w(string, null, 2, null), weImageView, p1Var.h(oe2.o1.f319037s));
            }
        }
        TextView textView3 = this.f96327m;
        if (textView3 != null) {
            textView3.setTextColor(color);
        }
    }
}
