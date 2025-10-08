package com.tencent.mm.plugin.mv.ui;

import ah0.v;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.util.Size;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.lifecycle.k0;
import androidx.recyclerview.widget.RecyclerView;
import bb3.d0;
import bb3.i;
import bb3.j;
import bb3.j0;
import bb3.k;
import bb3.l;
import bb3.l0;
import bb3.m0;
import bb3.o;
import bb3.o0;
import bb3.p;
import bb3.q;
import bb3.r;
import bb3.s;
import bb3.t;
import bb3.u;
import bb3.x;
import bb3.y;
import bv4.n0;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.music.ui.transition.GravityArcMotion;
import com.tencent.mm.plugin.mv.ui.uic.c3;
import com.tencent.mm.plugin.mv.ui.uic.h4;
import com.tencent.mm.plugin.mv.ui.uic.l4;
import com.tencent.mm.plugin.mv.ui.uic.v4;
import com.tencent.mm.plugin.mv.ui.uic.x6;
import com.tencent.mm.plugin.mv.ui.uic.z5;
import com.tencent.mm.plugin.mv.ui.view.MusicMVCardChooseView;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMachineFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyFavFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyLikeFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyPostFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabSearchFragment;
import com.tencent.mm.plugin.mv.ui.view.b0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import d05.z;
import da3.j2;
import da3.z0;
import ft2.h1;
import ft2.p0;
import ft2.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import mb3.b;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.q1;
import rg0.j1;
import tw4.a;
import wq4.i72;
import wq4.jg4;
import wq4.lh4;
import wq4.vh4;
import xa3.g0;
import xa3.w;
import y50.r0;
import y80.e;

@a(33)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/MusicMvMakerUI;", "Lcom/tencent/mm/plugin/mv/ui/BaseMusicMvUI;", "Lcom/tencent/mm/plugin/mv/ui/view/b0;", "<init>", "()V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MusicMvMakerUI extends BaseMusicMvUI implements b0 {

    /* renamed from: v, reason: collision with root package name */
    public static int f142053v;

    /* renamed from: s, reason: collision with root package name */
    public int f142064s;

    /* renamed from: f, reason: collision with root package name */
    public final g f142054f = h.a(new r(this));

    /* renamed from: g, reason: collision with root package name */
    public final g f142055g = h.a(new p(this));

    /* renamed from: h, reason: collision with root package name */
    public final g f142056h = h.a(new k(this));

    /* renamed from: i, reason: collision with root package name */
    public final g f142057i = h.a(new t(this));

    /* renamed from: m, reason: collision with root package name */
    public final g f142058m = h.a(new u(this));

    /* renamed from: n, reason: collision with root package name */
    public final g f142059n = h.a(new o(this));

    /* renamed from: o, reason: collision with root package name */
    public final g f142060o = h.a(new i(this));

    /* renamed from: p, reason: collision with root package name */
    public final g f142061p = h.a(new j(this));

    /* renamed from: q, reason: collision with root package name */
    public final g f142062q = h.a(new q(this));

    /* renamed from: r, reason: collision with root package name */
    public final g f142063r = h.a(new l(this));

    /* renamed from: t, reason: collision with root package name */
    public final k0 f142065t = new s(this);

    /* renamed from: u, reason: collision with root package name */
    public final o0 f142066u = new o0(this);

    public static final void L6(MusicMvMakerUI musicMvMakerUI) {
        musicMvMakerUI.getClass();
        z zVar = z.f207384a;
        c1 c1VarA = zVar.a(musicMvMakerUI).a(c3.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        Integer num = (Integer) ((c3) c1VarA).B3().getValue();
        if (num != null && num.intValue() == 1) {
            v4 v4Var = (v4) zVar.a(musicMvMakerUI).a(v4.class);
            ProgressDialog progressDialog = v4Var.f142682q;
            if (progressDialog != null) {
                progressDialog.show();
            } else {
                Activity context = v4Var.getContext();
                Activity context2 = v4Var.getContext();
                r3 r3VarD = r3.d(context, context2 != null ? context2.getString(R.string.f46576zq) : null, false, 0, null);
                v4Var.f142682q = r3VarD;
                r3VarD.show();
            }
            jg4 jg4Var = new jg4();
            AppCompatActivity activity = v4Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            c1 c1VarA2 = zVar.a(activity).a(c3.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            c3 c3Var = (c3) c1VarA2;
            AppCompatActivity activity2 = v4Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            c1 c1VarA3 = zVar.a(activity2).a(b.class);
            kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
            jg4Var.set(0, c3Var.f142260e);
            v4Var.f142676h.d(new l4(jg4Var, v4Var, (b) c1VarA3, c3Var));
            return;
        }
        if (((h4) zVar.a(musicMvMakerUI).a(h4.class)).C3()) {
            h4 h4Var = (h4) zVar.a(musicMvMakerUI).a(h4.class);
            h4Var.getClass();
            Intent intent = new Intent(h4Var.getActivity(), (Class<?>) MusicMvMakerPreviewUI.class);
            lh4 lh4VarD3 = h4Var.D3(h4Var.f142357s);
            if (lh4VarD3 != null) {
                intent.putExtra("key_track_data", lh4VarD3.toByteArray());
            }
            intent.putExtra("key_seek_to_start", true);
            v.g(intent, h4Var.getActivity().getIntent(), "key_mv_from_scene", 0);
            AppCompatActivity activity3 = h4Var.getActivity();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity3, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerFixEditUIC", "onNextBtnClicked", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity3.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity3, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerFixEditUIC", "onNextBtnClicked", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ArrayList arrayList2 = h4Var.f142346e;
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((xa3.q) next).f421957o != null) {
                    arrayList3.add(next);
                }
            }
            g0.f421913a.a(0, arrayList3.size());
        }
    }

    public static final void M6(MusicMvMakerUI musicMvMakerUI) {
        musicMvMakerUI.getClass();
        musicMvMakerUI.T6(((h4) z.f207384a.a(musicMvMakerUI).a(h4.class)).C3());
    }

    public final boolean N6(int i16, int i17, boolean z16) {
        if (z16 && i16 <= 2000) {
            r1 r1Var = new r1(this);
            r1Var.g(getResources().getString(R.string.f48415h43));
            r1Var.n(getResources().getString(R.string.f46425vi));
            r1Var.o();
            return false;
        }
        c1 c1VarA = z.f207384a.a(this).a(c3.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        int i18 = this.f142064s + i17;
        this.f142064s = i18;
        lh4 lh4Var = (lh4) ((c3) c1VarA).f142262g.getValue();
        if (i18 <= (lh4Var != null ? lh4Var.getInteger(6) : 0)) {
            return true;
        }
        this.f142064s -= i17;
        r1 r1Var2 = new r1(this);
        r1Var2.g(getResources().getString(R.string.h4g));
        r1Var2.n(getResources().getString(R.string.f46425vi));
        r1Var2.o();
        return false;
    }

    public final View O6() {
        return (View) ((n) this.f142060o).getValue();
    }

    public final MMRoundCornerImageView P6() {
        return (MMRoundCornerImageView) ((n) this.f142061p).getValue();
    }

    public final MusicMVCardChooseView Q6() {
        return (MusicMVCardChooseView) ((n) this.f142059n).getValue();
    }

    public final void R6(w wVar, di5.a aVar) {
        if (wVar == null) {
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        View viewO6 = O6();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewO6, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI", "makeMediaThumbTransition", "(Lcom/tencent/mm/plugin/mv/model/MusicMvAnimationInfo;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO6.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewO6, "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI", "makeMediaThumbTransition", "(Lcom/tencent/mm/plugin/mv/model/MusicMvAnimationInfo;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMRoundCornerImageView mMRoundCornerImageViewP6 = P6();
        kotlin.jvm.internal.o.f(mMRoundCornerImageViewP6, "<get-albumFakeThumb>(...)");
        wVar.a(mMRoundCornerImageViewP6);
        P6().setRadius(0);
        int[] iArr = new int[2];
        g gVar = this.f142063r;
        ((RecyclerView) ((n) gVar).getValue()).getLocationInWindow(iArr);
        int i16 = iArr[0];
        int width = ((RecyclerView) ((n) gVar).getValue()).getWidth();
        Size size = wVar.f422003c;
        iArr[0] = i16 + ((width - size.getWidth()) / 2);
        iArr[1] = iArr[1] + ((((RecyclerView) ((n) gVar).getValue()).getHeight() - size.getHeight()) / 2);
        GravityArcMotion gravityArcMotion = new GravityArcMotion();
        Point point = wVar.f422002b;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(P6(), "x", "y", gravityArcMotion.getPath(point.x, point.y, iArr[0], iArr[1]));
        objectAnimatorOfFloat.setInterpolator(new r4.b());
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.addListener(new bb3.n(this, aVar));
        objectAnimatorOfFloat.start();
    }

    public void S6(int i16) {
        int i17;
        boolean z16;
        c1 c1VarA = z.f207384a.a(this).a(c3.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        Integer num = (Integer) ((c3) c1VarA).B3().getValue();
        if (num != null && num.intValue() == 0) {
            i17 = i16;
            z16 = true;
        } else {
            i17 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            z16 = false;
        }
        if (z16) {
            h4 h4Var = (h4) z.f207384a.a(this).a(h4.class);
            h4Var.getClass();
            ca3.t.g().a().pause();
            m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "takePhoto, minDuration:" + i16 + ", maxDuration:" + i17, null);
            Intent intent = new Intent(h4Var.getActivity(), (Class<?>) MusicMvRouterUI.class);
            intent.putExtra("KEY_MUSIC_ROUTER", 1);
            intent.putExtra("KEY_IS_FIX_CLIP_MODE", z16);
            intent.putExtra("KEY_MIN_RECORD_DURATION", i16);
            intent.putExtra("KEY_MAX_RECORD_DURATION", i17);
            h4Var.getActivity().startActivityForResult(intent, 1024);
            return;
        }
        v4 v4Var = (v4) z.f207384a.a(this).a(v4.class);
        v4Var.getClass();
        ca3.t.g().a().pause();
        m2.j("MicroMsg.Mv.MusicMvMakerFlexEditUIC", "takePhoto, minDuration:" + i16 + ", maxDuration:" + i17, null);
        Intent intent2 = new Intent(v4Var.getActivity(), (Class<?>) MusicMvRouterUI.class);
        intent2.putExtra("KEY_MUSIC_ROUTER", 1);
        intent2.putExtra("KEY_IS_FIX_CLIP_MODE", z16);
        intent2.putExtra("KEY_MIN_RECORD_DURATION", i16);
        intent2.putExtra("KEY_MAX_RECORD_DURATION", i17);
        v4Var.getActivity().startActivityForResult(intent2, 1025);
    }

    public final void T6(boolean z16) {
        g gVar = this.f142058m;
        g gVar2 = this.f142057i;
        if (z16) {
            View view = (View) ((n) gVar2).getValue();
            if (view != null) {
                view.setBackground(getResources().getDrawable(R.drawable.arv));
            }
            ((WeImageView) ((n) gVar).getValue()).setIconColor(a3.f181960a.getResources().getColor(R.color.f35393an));
            return;
        }
        View view2 = (View) ((n) gVar2).getValue();
        if (view2 != null) {
            view2.setBackground(getResources().getDrawable(R.drawable.aru));
        }
        ((WeImageView) ((n) gVar).getValue()).setIconColor(a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_1));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c56;
    }

    @Override // com.tencent.mm.plugin.mv.ui.BaseMusicMvUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, ph5.z.y0(new Class[]{h4.class, v4.class, z5.class, c3.class, x6.class}));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onBusinessPermissionDenied(String str) {
        ((v4) z.f207384a.a(this).a(v4.class)).onBackPressed();
    }

    @Override // com.tencent.mm.plugin.mv.ui.BaseMusicMvUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hideTitleView();
        setActionbarColor(getContext().getResources().getColor(R.color.a9e));
        hideActionbarLine();
        is4.a.B(this);
        f142053v = nk.b(this).y;
        View view = (View) ((n) this.f142056h).getValue();
        if (view != null) {
            view.setOnClickListener(new bb3.w(this));
        }
        z zVar = z.f207384a;
        c1 c1VarA = zVar.a(this).a(b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        b bVar = (b) c1VarA;
        c1 c1VarA2 = zVar.a(this).a(c3.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        c3 c3Var = (c3) c1VarA2;
        c1 c1VarA3 = zVar.a(this).a(v4.class);
        kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
        v4 v4Var = (v4) c1VarA3;
        c1 c1VarA4 = zVar.a(this).a(h4.class);
        kotlin.jvm.internal.o.f(c1VarA4, "get(...)");
        h4 h4Var = (h4) c1VarA4;
        View view2 = (View) ((n) this.f142057i).getValue();
        if (view2 != null) {
            view2.setOnClickListener(new x(this));
        }
        ((x50.o0) ((r0) n0.c(r0.class))).getClass();
        int i16 = j2.f209474a;
        ((LinearLayout) findViewById(R.id.k1x)).setVisibility(0);
        TextView textView = (TextView) findViewById(R.id.g8f);
        TextView textView2 = null;
        if (textView != null) {
            textView.setOnClickListener(new bb3.n0(c3Var));
        } else {
            textView = null;
        }
        TextView textView3 = (TextView) findViewById(R.id.g7f);
        if (textView3 != null) {
            textView3.setOnClickListener(new m0(c3Var));
            textView2 = textView3;
        }
        c3Var.B3().observe(this, new y(textView2, this, textView));
        c3Var.B3().observe(this, this.f142065t);
        c3Var.f142262g.observe(this, new d0(this, v4Var, bVar, h4Var, c3Var));
        ((z5) zVar.a(this).a(z5.class)).H = new j0(this, c3Var);
        xa3.j0 j0Var = xa3.j0.f421921a;
        i72 songInfo = c3Var.f142260e;
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        vh4 vh4Var = (vh4) ((e) ((z80.e) n0.c(z80.e.class))).ya(this, 7, vh4.class);
        if (vh4Var != null && 10 == vh4Var.f412524d) {
            j0Var.i(this, songInfo, new xa3.u(), 1, 1, "");
        }
        v4Var.f142673e.observe(this, new bb3.k0(this));
        v4Var.f142675g.observe(this, new l0(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MusicMVCardChooseView musicMVCardChooseViewQ6 = Q6();
        if (musicMVCardChooseViewQ6 != null) {
            ((q0) ((h1) n0.c(h1.class))).getClass();
            p0.j().f(musicMVCardChooseViewQ6);
            TabLayout tabLayout = musicMVCardChooseViewQ6.f142806d;
            if (tabLayout != null) {
                tabLayout.K.remove(musicMVCardChooseViewQ6.f142805J);
            }
            MusicMvTabSearchFragment musicMvTabSearchFragment = musicMVCardChooseViewQ6.f142816p;
            if (musicMvTabSearchFragment != null) {
                j1.d().s(3820, musicMvTabSearchFragment);
            }
            MusicMvTabMyFavFragment musicMvTabMyFavFragment = musicMVCardChooseViewQ6.f142832y;
            if (musicMvTabMyFavFragment != null) {
                j1.d().s(3966, musicMvTabMyFavFragment);
            }
            MusicMvTabMachineFragment musicMvTabMachineFragment = musicMVCardChooseViewQ6.f142829w;
            if (musicMvTabMachineFragment != null) {
                j1.d().s(6860, musicMvTabMachineFragment);
            }
            MusicMvTabMyPostFragment musicMvTabMyPostFragment = musicMVCardChooseViewQ6.f142830x;
            if (musicMvTabMyPostFragment != null) {
                j1.d().s(3736, musicMvTabMyPostFragment);
            }
            MusicMvTabMyLikeFragment musicMvTabMyLikeFragment = musicMVCardChooseViewQ6.f142834z;
            if (musicMvTabMyLikeFragment != null) {
                j1.d().s(3965, musicMvTabMyLikeFragment);
            }
            ((q0) ((h1) n0.c(h1.class))).getClass();
            p0.b();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        MusicMVCardChooseView musicMVCardChooseViewQ6 = Q6();
        if (musicMVCardChooseViewQ6 != null) {
            musicMVCardChooseViewQ6.P = true;
        }
        z0.a(z0.f209553a, false, 1, null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        MusicMVCardChooseView musicMVCardChooseViewQ6 = Q6();
        if (musicMVCardChooseViewQ6 != null) {
            musicMVCardChooseViewQ6.P = false;
        }
        ((x50.m0) ((y50.q0) n0.c(y50.q0.class))).getClass();
        getWindow().getDecorView().setSystemUiVisibility(5894);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        getWindow().setFormat(-3);
    }
}
