package r22;

import android.app.Activity;
import android.text.SpannableString;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b32.g1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.dialog.i1;
import d05.z;
import f12.o2;
import fk2.k2;
import g32.g0;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import ph5.c1;
import pp2.f5;
import pp2.la;
import sf2.c5;
import sf2.x1;
import wq4.al2;
import wq4.gm6;
import wq4.mj;
import wq4.vr2;
import wq4.vt2;
import wq4.wt2;
import y32.r0;

/* loaded from: classes2.dex */
public final class t extends b22.q {

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f341545g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f341546h;

    /* renamed from: i, reason: collision with root package name */
    public i1 f341547i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f341545g = oh5.h.a(new q(this));
        this.f341546h = oh5.h.a(p.f341539d);
    }

    public static final void J3(t tVar, vr2 vr2Var) {
        gm6 gm6Var;
        tVar.getClass();
        wt2 wt2Var = (wt2) vr2Var.getCustom(23);
        if (wt2Var == null || (gm6Var = (gm6) wt2Var.getCustom(1)) == null) {
            return;
        }
        vt2 vt2Var = new vt2();
        vt2Var.f412819d = gm6Var.f400051d;
        vt2Var.f412820e = gm6Var.f400052e;
        vt2Var.f412821f = gm6Var.f400053f;
        vt2Var.f412828p = vr2Var.getLong(1);
        bv4.m mVarC = n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        w00.e.m2((w00.e) mVarC, tVar.getContext(), vt2Var, 0L, 54, null, null, 0, false, 240, null);
    }

    @Override // b22.q
    public void I3() {
        gm6 gm6Var;
        gm6 gm6Var2;
        gm6 gm6Var3;
        FinderContact finderContact;
        FinderAuthInfo authInfo;
        gm6 gm6Var4;
        gm6 gm6Var5;
        gm6 gm6Var6;
        a3();
        vr2 vr2Var = (vr2) this.f11289d;
        if (vr2Var == null) {
            return;
        }
        c5 c5Var = new c5(vr2Var);
        TextView tmplTopicTitle = K3().f429312n;
        kotlin.jvm.internal.o.f(tmplTopicTitle, "tmplTopicTitle");
        sj.a(tmplTopicTitle);
        TextView textView = K3().f429312n;
        oh5.g gVar = this.f341546h;
        x90.x xVar = (x90.x) ((oh5.n) gVar).getValue();
        Activity context = getContext();
        String strB = c5Var.b();
        ((w90.e) xVar).getClass();
        textView.setText(a0.i(context, strB));
        wt2 wt2Var = (wt2) vr2Var.getCustom(23);
        if ((wt2Var == null || (gm6Var6 = (gm6) wt2Var.getCustom(1)) == null || gm6Var6.f400052e != 3) ? false : true) {
            K3().f429308j.setText(getContext().getResources().getString(R.string.mau));
        } else {
            K3().f429308j.setText(getContext().getResources().getString(R.string.mav));
        }
        if (c5Var.c() > 0) {
            K3().f429310l.setVisibility(0);
            K3().f429310l.setText(getContext().getResources().getString(R.string.f8i, w2.o(c5Var.c(), false)));
        } else {
            K3().f429310l.setVisibility(8);
        }
        TextView tmplTopicAuthor = K3().f429309k;
        kotlin.jvm.internal.o.f(tmplTopicAuthor, "tmplTopicAuthor");
        sj.a(tmplTopicAuthor);
        K3().f429309k.setOnClickListener(new r(this, vr2Var));
        TextView tmplPostSameTv = K3().f429308j;
        kotlin.jvm.internal.o.f(tmplPostSameTv, "tmplPostSameTv");
        sj.a(tmplPostSameTv);
        K3().f429307i.setOnClickListener(new s(this, vr2Var));
        k2 k2Var = k2.f230402a;
        LinearLayout linearLayout = K3().f429307i;
        oh5.l[] lVarArr = new oh5.l[2];
        wt2 wt2Var2 = (wt2) vr2Var.getCustom(23);
        lVarArr[0] = new oh5.l("templateid", (wt2Var2 == null || (gm6Var5 = (gm6) wt2Var2.getCustom(1)) == null) ? null : gm6Var5.f400051d);
        wt2 wt2Var3 = (wt2) vr2Var.getCustom(23);
        lVarArr[1] = new oh5.l("template_type", (wt2Var3 == null || (gm6Var4 = (gm6) wt2Var3.getCustom(1)) == null) ? null : Integer.valueOf(gm6Var4.f400052e));
        k2.N(k2Var, linearLayout, "template_feed_shoot", 0, c1.j(lVarArr), null, 20, null);
        p1 p1Var = p1.f319052a;
        fj0.d dVarE = p1Var.e();
        String strA = c5Var.a();
        f40 f40Var = f40.f119622f;
        z3 z3Var = new z3(strA, f40Var);
        ImageView tmplTopicCover = K3().f429311m;
        kotlin.jvm.internal.o.f(tmplTopicCover, "tmplTopicCover");
        o1 o1Var = o1.f319025d;
        dVarE.c(z3Var, tmplTopicCover, p1Var.h(o1Var));
        wt2 wt2Var4 = (wt2) vr2Var.getCustom(23);
        if (wt2Var4 != null && (finderContact = (FinderContact) wt2Var4.getCustom(0)) != null) {
            x90.x xVar2 = (x90.x) ((oh5.n) gVar).getValue();
            Activity context2 = getContext();
            String nickname = finderContact.getNickname();
            ((w90.e) xVar2).getClass();
            SpannableString spannableStringI = a0.i(context2, nickname);
            K3().f429309k.setText(spannableStringI);
            mj mjVarB = b32.d.b(finderContact, false);
            if (mjVarB == null || (authInfo = b32.d.e(mjVarB)) == null) {
                authInfo = finderContact.getAuthInfo();
            }
            ((f5) n0.c(f5.class)).getClass();
            g1 g1Var = g1.f11555a;
            ImageView authIcon = K3().f429300b;
            kotlin.jvm.internal.o.f(authIcon, "authIcon");
            FinderAuthInfo finderAuthInfo = authInfo;
            la.a(g1Var, authIcon, finderAuthInfo, 0, 4, null);
            K3().f429305g.setVisibility(0);
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w(finderContact.getHeadUrl(), null, 2, null);
            ImageView tmplDesignerAvatar = K3().f429303e;
            kotlin.jvm.internal.o.f(tmplDesignerAvatar, "tmplDesignerAvatar");
            dVarA.c(wVar, tmplDesignerAvatar, p1Var.h(o1.f319029h));
            TextView tmplDesignerAuthor = K3().f429302d;
            kotlin.jvm.internal.o.f(tmplDesignerAuthor, "tmplDesignerAuthor");
            sj.a(tmplDesignerAuthor);
            K3().f429302d.setText(spannableStringI);
            ((f5) n0.c(f5.class)).getClass();
            ImageView tmplDesignerAuthIcon = K3().f429301c;
            kotlin.jvm.internal.o.f(tmplDesignerAuthIcon, "tmplDesignerAuthIcon");
            la.a(g1Var, tmplDesignerAuthIcon, finderAuthInfo, 0, 4, null);
            wt2 wt2Var5 = (wt2) vr2Var.getCustom(23);
            int integer = wt2Var5 != null ? wt2Var5.getInteger(4) : 0;
            if (integer > 0 && finderContact.getFriend_follow_count() > 0) {
                K3().f429306h.setText(getContext().getResources().getString(R.string.max, Integer.valueOf(integer), Integer.valueOf(finderContact.getFriend_follow_count())));
            } else if (integer > 0) {
                K3().f429306h.setText(getContext().getResources().getString(R.string.may, Integer.valueOf(integer)));
            } else if (finderContact.getFriend_follow_count() > 0) {
                K3().f429306h.setText(getContext().getResources().getString(R.string.cy5, Integer.valueOf(finderContact.getFriend_follow_count())));
            }
            String username = finderContact.getUsername();
            if (username == null) {
                username = "";
            }
            K3().f429305g.setOnClickListener(new n(username, this));
            TextView tmplDesignerFollow = K3().f429304f;
            kotlin.jvm.internal.o.f(tmplDesignerFollow, "tmplDesignerFollow");
            sj.a(tmplDesignerFollow);
            K3().f429304f.setText(b32.g.h(b32.h.f11556a, username, null, false, false, 14, null) ? getString(R.string.f47309cy3) : getString(R.string.cxd));
            K3().f429304f.setOnClickListener(new o(username, this, finderContact));
        }
        View viewFindViewById = findViewById(R.id.r_4);
        ImageView imageView = (ImageView) viewFindViewById.findViewById(R.id.eon);
        TextView textView2 = (TextView) viewFindViewById.findViewById(R.id.eoo);
        TextView textView3 = (TextView) viewFindViewById.findViewById(R.id.eoq);
        viewFindViewById.setOnClickListener(l.f341531d);
        c5 c5Var2 = new c5(vr2Var);
        kotlin.jvm.internal.o.d(textView2);
        sj.a(textView2);
        x90.x xVar3 = (x90.x) ((oh5.n) gVar).getValue();
        Activity context3 = getContext();
        String strB2 = c5Var2.b();
        ((w90.e) xVar3).getClass();
        textView2.setText(a0.i(context3, strB2));
        if (c5Var2.c() > 0) {
            textView3.setVisibility(0);
            textView3.setText(getContext().getResources().getString(R.string.f8i, w2.o(c5Var2.c(), false)));
        } else {
            textView3.setVisibility(8);
        }
        fj0.d dVarE2 = p1Var.e();
        z3 z3Var2 = new z3(c5Var2.a(), f40Var);
        kotlin.jvm.internal.o.d(imageView);
        dVarE2.c(z3Var2, imageView, p1Var.h(o1Var));
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.atl);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new m(this, vr2Var));
        }
        TextView textView4 = (TextView) viewFindViewById.findViewById(R.id.atk);
        kotlin.jvm.internal.o.d(textView4);
        sj.a(textView4);
        wt2 wt2Var6 = (wt2) vr2Var.getCustom(23);
        textView4.setText(wt2Var6 != null && (gm6Var3 = (gm6) wt2Var6.getCustom(1)) != null && gm6Var3.f400052e == 3 ? getContext().getResources().getString(R.string.f9v) : getContext().getResources().getString(R.string.f9u));
        wt2 wt2Var7 = (wt2) vr2Var.getCustom(23);
        String str = (wt2Var7 == null || (gm6Var2 = (gm6) wt2Var7.getCustom(1)) == null) ? null : gm6Var2.f400051d;
        String str2 = str != null ? str : "";
        wt2 wt2Var8 = (wt2) vr2Var.getCustom(23);
        int i16 = (wt2Var8 == null || (gm6Var = (gm6) wt2Var8.getCustom(1)) == null) ? 0 : gm6Var.f400052e;
        m2.j("FinderTemplateTopicHeaderUIC", "[preloadCameraTemplate] templateId:" + str2 + " templateType:" + i16, null);
        if (i16 == 3) {
            bv4.m mVarC = n0.c(jb0.v.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((o2) ((jb0.v) mVarC)).Ka(54, str2, false);
        }
    }

    public final r0 K3() {
        return (r0) ((oh5.n) this.f341545g).getValue();
    }

    public final void L3(FinderContact finderContact, boolean z16) {
        int i16;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        if (z16) {
            int i17 = g0.f235462v;
            i16 = 1;
        } else {
            int i18 = g0.f235462v;
            i16 = 2;
        }
        int i19 = i16;
        x1 x1Var = x1.f355650a;
        String username = finderContact.getUsername();
        if (username == null) {
            username = "";
        }
        x1.d(x1Var, al2VarJ3, username, i19, 0L, false, null, null, null, 0, null, null, 0, null, 8184, null);
        K3().f429304f.setText(z16 ? getString(R.string.f47309cy3) : getString(R.string.cxd));
    }
}
