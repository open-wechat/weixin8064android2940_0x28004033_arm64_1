package b25;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.view.ShrinkBox;
import com.tencent.mm.plugin.media.view.ShrinkNestedLayout;
import com.tencent.mm.plugin.media.view.download.MediaDownloadText;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import hl.z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class t extends n43.g implements s43.a {
    public boolean A;
    public final Set B;
    public final n43.a C;
    public final n43.a D;
    public final n43.a E;
    public final n43.a F;

    /* renamed from: v, reason: collision with root package name */
    public z0 f11429v;

    /* renamed from: w, reason: collision with root package name */
    public i53.a f11430w;

    /* renamed from: x, reason: collision with root package name */
    public a25.a f11431x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f11432y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f11433z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(l43.p apiCenter) {
        super(apiCenter, "MediaGallery.LiveBottomBarLayer");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        this.B = new LinkedHashSet();
        this.C = R(this, "disabled", l.f11413d);
        this.D = R(this, "translate", new s(this));
        this.E = R(this, "normal", new p(this));
        this.F = R(this, "normalHd", new n(this));
    }

    public static final void X(t tVar, a53.q qVar) {
        l43.k kVar;
        a53.m mVar;
        l43.r rVar = tVar.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || (mVar = (a53.m) tVar.D(a53.m.class)) == null) {
            return;
        }
        mVar.E2(kVar, tVar.f308680s, qVar);
    }

    @Override // p43.b
    public void A() {
        l43.k kVar;
        V();
        l43.r rVar = this.f295706m;
        if (((rVar == null || (kVar = rVar.f295711a) == null) ? null : kVar.getLevel()) == l43.v.f295722d) {
            M(this, this.E);
        } else {
            M(this, this.F);
        }
        S();
    }

    @Override // l43.e, l43.l
    public void B() {
        l43.k kVar;
        this.f295707n = true;
        K("onSelected", new Object[0]);
        V();
        S();
        for (String viewId : this.B) {
            a25.a aVar = this.f11431x;
            if (aVar != null) {
                kotlin.jvm.internal.o.g(viewId, "viewId");
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).ya(aVar.f811a, aVar.f812b, 1, viewId);
            }
        }
        l43.r rVar = this.f295706m;
        if (((rVar == null || (kVar = rVar.f295711a) == null) ? null : kVar.getLevel()) == l43.v.f295722d) {
            a25.a.f810e = false;
        } else {
            a25.a.f810e = true;
        }
    }

    @Override // l43.e
    public View E(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e_5, (ViewGroup) null);
        this.f11429v = new z0(viewInflate);
        kotlin.jvm.internal.o.f(viewInflate, "getInflateRootView(...)");
        return viewInflate;
    }

    @Override // n43.g
    public void U(boolean z16) {
        if (z16) {
            return;
        }
        for (String viewId : this.B) {
            a25.a aVar = this.f11431x;
            if (aVar != null) {
                kotlin.jvm.internal.o.g(viewId, "viewId");
                v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
                ((u40.s) vVar).Ba(aVar.f811a, aVar.f812b, 1, viewId);
            }
        }
    }

    @Override // n43.g
    public void W() {
        if (this.f11432y) {
            return;
        }
        super.W();
    }

    public final boolean Y() {
        l43.k kVar;
        t43.a aVar;
        t43.b bVarR3;
        l43.r rVar = this.f295706m;
        return (rVar == null || (kVar = rVar.f295711a) == null || (aVar = (t43.a) D(t43.a.class)) == null || (bVarR3 = ((h0) aVar).R3(kVar)) == null || bVarR3.f361408b <= 0 || bVarR3.f361410d <= 0 || bVarR3.f361412f) ? false : true;
    }

    public final void Z() {
        l43.k kVar;
        t43.a aVar;
        t43.f fVarM3;
        l43.r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || (aVar = (t43.a) D(t43.a.class)) == null || (fVarM3 = ((t43.i) aVar).M3(kVar)) == null) {
            return;
        }
        if (fVarM3.f361431a == t43.e.f361426n) {
            M(this, this.D);
        } else if (kVar.getLevel() == l43.v.f295722d) {
            M(this, this.E);
        } else {
            M(this, this.F);
        }
    }

    public final void a0(View view, String str, View.OnClickListener onClickListener) {
        q qVar = new q(this, str);
        kotlin.jvm.internal.o.g(view, "<this>");
        String strP = P(view);
        Map map = this.f308676q;
        if (map.containsKey(strP)) {
            throw new RuntimeException("register visibilityListener, duplicate id: " + strP);
        }
        map.put(strP, qVar);
        n43.d.O(this, view, null, new r(onClickListener, view, this, str), 1, null);
    }

    @Override // n43.g, l43.e, l43.l
    public void b(l43.r bindContext) {
        kotlin.jvm.internal.o.g(bindContext, "bindContext");
        super.b(bindContext);
        this.A = false;
        this.f11433z = false;
        a25.a aVar = this.f11431x;
        if (aVar != null) {
            a25.a.f808c = 0;
        }
        l43.r rVar = this.f295706m;
        Object obj = rVar != null ? rVar.f295711a : null;
        w wVar = obj instanceof w ? (w) obj : null;
        if (wVar != null) {
            if (aVar != null) {
                i8 msgInfo = wVar.f11436a;
                kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
                aVar.f812b = msgInfo;
            }
            i53.a aVar2 = this.f11430w;
            if (aVar2 != null) {
                t43.e eVar = t43.e.f361419d;
                ((MediaDownloadText) aVar2).e(wVar, eVar, new t43.f(eVar, null, 0, 0.0f, 14, null));
            }
        }
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b0() {
        /*
            Method dump skipped, instructions count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b25.t.b0():void");
    }

    public final void c0() {
        l43.k kVar;
        l43.r rVar = this.f295706m;
        if (rVar == null || (kVar = rVar.f295711a) == null || kVar.getLevel() != l43.v.f295722d) {
            return;
        }
        K("tryDownloadHD execute", new Object[0]);
        kVar.b(l43.v.f295723e);
        s43.c cVar = (s43.c) f(s43.c.class);
        if (cVar != null) {
            ((s43.g) cVar).P();
        }
    }

    public void d0(t43.e state, t43.f extraInfo) {
        a25.a aVar;
        l43.k kVar;
        i53.a aVar2;
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(extraInfo, "extraInfo");
        l43.r rVar = this.f295706m;
        Object obj = rVar != null ? rVar.f295711a : null;
        w wVar = obj instanceof w ? (w) obj : null;
        if (wVar == null) {
            return;
        }
        if (wVar.f11438c == l43.v.f295723e) {
            if (rVar != null && (kVar = rVar.f295711a) != null && (aVar2 = this.f11430w) != null) {
                ((MediaDownloadText) aVar2).e(kVar, state, extraInfo);
            }
            if (state == t43.e.f361422g) {
                S();
            }
            if (state == t43.e.f361425m) {
                M(this, this.E);
            }
            if (state == t43.e.f361423h && (aVar = this.f11431x) != null) {
                Activity activity = aVar.f811a;
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.gallery.ImageGalleryUI");
                v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
                Activity activity2 = aVar.f811a;
                i8 i8Var = aVar.f812b;
                ((u40.s) vVar).Pa(activity2, i8Var, 1, 0, a25.a.f809d, ((ImageGalleryUI) activity).V6(i8Var));
                ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ka(activity, aVar.f812b, 1, a25.a.f809d);
                a25.a.f810e = true;
            }
        }
        if (state == t43.e.f361428p) {
            this.f11432y = true;
            View viewG = G();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/media/common/BottomBarOperationLayer", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewG.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewG, "com/tencent/mm/plugin/media/common/BottomBarOperationLayer", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            T();
        } else {
            this.f11432y = false;
            W();
        }
        if (state == t43.e.f361423h) {
            if (this.f11433z) {
                K("startPlay after onLiveLoadSuccess", new Object[0]);
                b0();
                this.f11433z = false;
            }
            if (this.A) {
                K("tryDownloadHD after onLiveLoadSuccess", new Object[0]);
                c0();
                this.A = false;
            }
        }
    }

    @Override // p43.b
    public void g() {
        V();
        M(this, this.D);
        S();
    }

    @Override // l43.l
    public void onPause() {
        T();
    }

    @Override // l43.l
    public void onResume() {
        V();
        S();
    }

    @Override // n43.g, l43.l
    public void p(float f16) {
        super.p(f16);
    }

    @Override // n43.g, l43.e, l43.l
    public void s(View parentView) throws Resources.NotFoundException, ClassNotFoundException {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        super.s(parentView);
        Context contextF = F();
        Activity activity = contextF instanceof Activity ? (Activity) contextF : null;
        if (activity != null) {
            this.f11431x = new a25.a(activity);
        }
        z0 z0Var = this.f11429v;
        if (z0Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        if (z0Var.f263078i == null) {
            z0Var.f263078i = (ShrinkNestedLayout) z0Var.f263070a.findViewById(R.id.tc9);
        }
        z0Var.f263078i.setPriority(0);
        z0 z0Var2 = this.f11429v;
        if (z0Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        if (z0Var2.f263076g == null) {
            z0Var2.f263076g = (ShrinkNestedLayout) z0Var2.f263070a.findViewById(R.id.tsn);
        }
        z0Var2.f263076g.setPriority(1);
        z0 z0Var3 = this.f11429v;
        if (z0Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        z0Var3.b().setPriority(0);
        z0 z0Var4 = this.f11429v;
        if (z0Var4 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        z0Var4.c().setPriority(1);
        z0 z0Var5 = this.f11429v;
        if (z0Var5 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        View viewB = z0Var5.b();
        kotlin.jvm.internal.o.f(viewB, "getBtnHd(...)");
        n43.d.Q(this, viewB, null, 1, null);
        a0(viewB, "pic_video_full_image", new f(this));
        z0 z0Var6 = this.f11429v;
        if (z0Var6 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        this.f11430w = z0Var6.b();
        z0 z0Var7 = this.f11429v;
        if (z0Var7 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        View viewC = z0Var7.c();
        kotlin.jvm.internal.o.f(viewC, "getBtnLive(...)");
        n43.d.Q(this, viewC, null, 1, null);
        Double dValueOf = Double.valueOf(1.5d);
        kotlin.jvm.internal.o.g(dValueOf, "<this>");
        int iF = (int) (is4.a.f(a3.f181960a, R.dimen.f36550dv) * dValueOf.floatValue());
        Double dValueOf2 = Double.valueOf(1.5d);
        kotlin.jvm.internal.o.g(dValueOf2, "<this>");
        N(viewC, new n43.j(0, iF, 0, (int) (is4.a.f(a3.f181960a, R.dimen.f36550dv) * dValueOf2.floatValue())), new g(this));
        z0 z0Var8 = this.f11429v;
        if (z0Var8 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        ShrinkBox shrinkBoxF = z0Var8.f();
        kotlin.jvm.internal.o.f(shrinkBoxF, "getBtnShare(...)");
        shrinkBoxF.setPriority(0);
        shrinkBoxF.setShrinkListener(new m0(shrinkBoxF));
        n43.d.Q(this, shrinkBoxF, null, 1, null);
        a0(shrinkBoxF, "pic_video_forward", new h(this));
        z0 z0Var9 = this.f11429v;
        if (z0Var9 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        ShrinkBox shrinkBoxA = z0Var9.a();
        kotlin.jvm.internal.o.f(shrinkBoxA, "getBtnGrid(...)");
        shrinkBoxA.setPriority(1);
        shrinkBoxA.setShrinkListener(new m0(shrinkBoxA));
        n43.d.Q(this, shrinkBoxA, null, 1, null);
        a0(shrinkBoxA, "pic_video_wall", new i(this));
        z0 z0Var10 = this.f11429v;
        if (z0Var10 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        ShrinkBox shrinkBoxE = z0Var10.e();
        kotlin.jvm.internal.o.f(shrinkBoxE, "getBtnSave(...)");
        shrinkBoxE.setPriority(2);
        shrinkBoxE.setShrinkListener(new m0(shrinkBoxE));
        n43.d.Q(this, shrinkBoxE, null, 1, null);
        a0(shrinkBoxE, "pic_video_save", new j(this));
        z0 z0Var11 = this.f11429v;
        if (z0Var11 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        ShrinkBox shrinkBoxD = z0Var11.d();
        kotlin.jvm.internal.o.f(shrinkBoxD, "getBtnMore(...)");
        shrinkBoxD.setPriority(3);
        shrinkBoxD.setShrinkListener(new m0(shrinkBoxD));
        n43.d.Q(this, shrinkBoxD, null, 1, null);
        a0(shrinkBoxD, "pic_video_three_dot", new k(this));
    }

    @Override // n43.g, n43.h
    public void t() {
        if (this.f11432y) {
            return;
        }
        super.t();
    }
}
