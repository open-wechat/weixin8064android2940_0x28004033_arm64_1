package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.sq1;
import wq4.th1;
import wq4.uq1;

/* loaded from: classes9.dex */
public final class wu {

    /* renamed from: a */
    public final ViewGroup f113560a;

    /* renamed from: b */
    public final k72.r0 f113561b;

    /* renamed from: c */
    public final TextView f113562c;

    /* renamed from: d */
    public final TextView f113563d;

    /* renamed from: e */
    public final MMRoundCornerImageView f113564e;

    /* renamed from: f */
    public final MMPAGView f113565f;

    /* renamed from: g */
    public final WeButton f113566g;

    /* renamed from: h */
    public final WeButton f113567h;

    /* renamed from: i */
    public final TextView f113568i;

    /* renamed from: j */
    public final WeButton f113569j;

    /* renamed from: k */
    public final ImageView f113570k;

    /* renamed from: l */
    public final TextView f113571l;

    public wu(ViewGroup root, k72.r0 controller, kotlinx.coroutines.x0 x0Var) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f113560a = root;
        this.f113561b = controller;
        this.f113562c = (TextView) root.findViewById(R.id.jyj);
        this.f113563d = (TextView) root.findViewById(R.id.qg7);
        this.f113564e = (MMRoundCornerImageView) root.findViewById(R.id.qf5);
        MMPAGView mMPAGView = (MMPAGView) root.findViewById(R.id.jz2);
        this.f113565f = mMPAGView;
        this.f113566g = (WeButton) root.findViewById(R.id.rek);
        this.f113567h = (WeButton) root.findViewById(R.id.rea);
        this.f113568i = (TextView) root.findViewById(R.id.s9b);
        this.f113569j = (WeButton) root.findViewById(R.id.reh);
        this.f113570k = (ImageView) root.findViewById(R.id.rs7);
        this.f113571l = (TextView) root.findViewById(R.id.s9q);
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        if (mMPAGView != null) {
            mMPAGView.o(x52.nl.f420402a.a(s65.x5.f352694r));
        }
        if (mMPAGView != null) {
            AssetManager assets = mMPAGView.getContext().getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView.k(assets, "finder_live_music_play.pag");
        }
        if (mMPAGView != null) {
            mMPAGView.setRepeatCount(0);
        }
        c();
    }

    public static final void a(wu wuVar, sq1 sq1Var) {
        wuVar.getClass();
        boolean z16 = sq1Var.f410099n;
        k72.r0 r0Var = wuVar.f113561b;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSingingSongWidget", "resume song " + sq1Var.f410093e + ", name: " + sq1Var.f410100o.f412736d.f411871e, null);
            r82.o2 o2Var = (r82.o2) r0Var.controller(r82.o2.class);
            if (o2Var != null) {
                ld2.u.d(o2Var, null, null, new r82.u1(o2Var, sq1Var, new lu(wuVar, sq1Var), null), 3, null);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSingingSongWidget", "pause song " + sq1Var.f410093e + ", name: " + sq1Var.f410100o.f412736d.f411871e, null);
        r82.o2 o2Var2 = (r82.o2) r0Var.controller(r82.o2.class);
        if (o2Var2 != null) {
            ld2.u.d(o2Var2, null, null, new r82.m1(o2Var2, sq1Var, new mu(wuVar, sq1Var), null), 3, null);
        }
    }

    public final Context b() {
        return this.f113560a.getContext();
    }

    public final void c() {
        ViewGroup viewGroup = this.f113560a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewGroup, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewGroup.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewGroup, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMPAGView mMPAGView = this.f113565f;
        if (mMPAGView != null) {
            mMPAGView.n();
        }
    }

    public final void d(sq1 sq1Var) throws JSONException, Resources.NotFoundException {
        WeButton weButton;
        WeButton weButton2;
        MMPAGView mMPAGView;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSingingSongWidget", "populate singing song " + sq1Var.f410092d + ", " + sq1Var.f410100o.f412736d.f411871e, null);
        uq1 uq1Var = sq1Var.f410100o.f412736d;
        String str = uq1Var.f411873g;
        CharSequence string = b().getResources().getString(R.string.d4r, str, xi0.m.f423963a.b(uq1Var.f411874h, ":"));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context contextB = b();
        String str2 = uq1Var.f411871e;
        TextView textView = this.f113562c;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(contextB, str2, textSize);
        boolean z16 = str == null || str.length() == 0;
        TextView textView2 = this.f113563d;
        if (!z16) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context contextB2 = b();
            float textSize2 = textView2.getTextSize();
            ((w90.e) xVar2).getClass();
            string = com.tencent.mm.pluginsdk.ui.span.a0.j(contextB2, string, textSize2);
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        oe2.z3 z3Var = new oe2.z3(uq1Var.f411875i, com.tencent.mm.plugin.finder.storage.f40.f119622f);
        ij0.f fVar = new ij0.f();
        fVar.f270473g = R.drawable.co_;
        gj0.c cVarB = dVarE.b(z3Var, fVar.a());
        MMRoundCornerImageView mMRoundCornerImageView = this.f113564e;
        kotlin.jvm.internal.o.d(mMRoundCornerImageView);
        cVarB.b(mMRoundCornerImageView, true);
        if (!sq1Var.f410099n && (mMPAGView = this.f113565f) != null) {
            if (mMPAGView.f()) {
                mMPAGView = null;
            }
            if (mMPAGView != null) {
                mMPAGView.g();
            }
        }
        textView.setText(spannableStringJ);
        textView2.setText(b().getString(R.string.mnr, string));
        th1 th1Var = sq1Var.f410097i;
        FinderContact finderContact = th1Var != null ? (FinderContact) th1Var.getCustom(0) : null;
        fj0.d dVarA = p1Var.a();
        oe2.w wVar = new oe2.w(finderContact != null ? finderContact.getHeadUrl() : null, null, 2, null);
        ImageView imageView = this.f113570k;
        kotlin.jvm.internal.o.d(imageView);
        dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
        this.f113571l.setText(finderContact != null ? finderContact.getNickname() : null);
        k72.r0 r0Var = this.f113561b;
        boolean zF3 = ((ae2.g) r0Var.business(ae2.g.class)).F3();
        boolean zV3 = r0Var.V3();
        WeButton weButton3 = this.f113569j;
        if (zV3 || zF3) {
            kotlin.jvm.internal.o.d(weButton3);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(weButton3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weButton3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(weButton3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            e(1, od2.f9.f318157f, 1, sq1Var.f410100o.f412736d);
        } else {
            kotlin.jvm.internal.o.d(weButton3);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(weButton3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weButton3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(weButton3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WeButton weButton4 = this.f113566g;
        TextView textView3 = this.f113568i;
        WeButton weButton5 = this.f113567h;
        if (zF3) {
            if (r0Var.V3()) {
                kotlin.jvm.internal.o.d(textView3);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                weButton2 = weButton5;
                ie0.a.d(textView3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(textView3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                kotlin.jvm.internal.o.d(weButton4);
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(weButton4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                weButton4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(weButton4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                e(1, od2.f9.f318161m, 1, sq1Var.f410100o.f412736d);
            } else {
                weButton2 = weButton5;
                kotlin.jvm.internal.o.d(textView3);
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(textView3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(textView3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                kotlin.jvm.internal.o.d(weButton4);
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(weButton4, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                weButton4.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(weButton4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                e(1, od2.f9.f318156e, 1, sq1Var.f410100o.f412736d);
            }
            kotlin.jvm.internal.o.d(weButton2);
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(weButton2, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            WeButton weButton6 = weButton2;
            weButton6.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(weButton6, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weButton = weButton6;
        } else {
            weButton = weButton5;
            kotlin.jvm.internal.o.d(textView3);
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(textView3, arrayList8.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView3.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(textView3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            kotlin.jvm.internal.o.d(weButton4);
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(weButton4, arrayList9.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weButton4.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(weButton4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (r0Var.V3()) {
                kotlin.jvm.internal.o.d(weButton);
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(0);
                Collections.reverse(arrayList10);
                ie0.a.d(weButton, arrayList10.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                weButton.setVisibility(((Integer) arrayList10.get(0)).intValue());
                ie0.a.f(weButton, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                e(1, sq1Var.f410099n ? od2.f9.f318164p : od2.f9.f318163o, 1, sq1Var.f410100o.f412736d);
            } else {
                kotlin.jvm.internal.o.d(weButton);
                ArrayList arrayList11 = new ArrayList();
                arrayList11.add(8);
                Collections.reverse(arrayList11);
                ie0.a.d(weButton, arrayList11.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                weButton.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(weButton, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget", "populateSong", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveKtvSongInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            weButton.setText(sq1Var.f410099n ? b().getString(R.string.mnx) : b().getString(R.string.mns));
        }
        weButton4.setOnClickListener(new nu(this, sq1Var));
        weButton.setOnClickListener(new ou(this, sq1Var));
        textView3.setOnClickListener(new pu(this, sq1Var));
        weButton3.setOnClickListener(new qu(this, sq1Var));
    }

    public final void e(int i16, od2.f9 element, int i17, uq1 uq1Var) throws JSONException {
        kotlin.jvm.internal.o.g(element, "element");
        boolean zB1 = md2.k4.f304092a.B1();
        int i18 = element.f318167d;
        if (zB1) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.T1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i16);
            jSONObject.put("element", i18);
            jSONObject.put("tab_name", b().getString(R.string.mni));
            jSONObject.put("pos", i17);
            if (uq1Var != null) {
                jSONObject.put("song_id", uq1Var.f411870d);
                jSONObject.put("song_name", uq1Var.f411871e);
                jSONObject.put("duration", uq1Var.f411874h);
                jSONObject.put("singer_mid", uq1Var.f411872f);
                jSONObject.put("singer_name", uq1Var.f411873g);
            }
            pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        yc2.q3 q3Var = yc2.q3.f434360k2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", i16);
        jSONObject2.put("element", i18);
        jSONObject2.put("tab_name", b().getString(R.string.mni));
        jSONObject2.put("pos", i17);
        if (uq1Var != null) {
            jSONObject2.put("song_id", uq1Var.f411870d);
            jSONObject2.put("song_name", uq1Var.f411871e);
            jSONObject2.put("duration", uq1Var.f411874h);
            jSONObject2.put("singer_mid", uq1Var.f411872f);
            jSONObject2.put("singer_name", uq1Var.f411873g);
        }
        yc2.p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }
}
