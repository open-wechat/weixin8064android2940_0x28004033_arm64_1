package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fav.FinderGlobalFavFeedFragment;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.ui.gk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import kotlin.Metadata;
import wq4.xl0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/fav/ui/FavFinderFilterUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lq00/h;", "<init>", "()V", "ui-fav_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FavFinderFilterUI extends MMSecDataActivity implements q00.h {

    /* renamed from: p */
    public static final /* synthetic */ int f94803p = 0;

    /* renamed from: e */
    public Animation f94804e;

    /* renamed from: f */
    public Animation f94805f;

    /* renamed from: g */
    public q00.g f94806g;

    /* renamed from: h */
    public String f94807h;

    /* renamed from: m */
    public float f94809m;

    /* renamed from: n */
    public float f94810n;

    /* renamed from: i */
    public int f94808i = -1;

    /* renamed from: o */
    public int f94811o = -1;

    @Override // q00.h
    public boolean J5(int i16) throws Resources.NotFoundException {
        N6().B3(2, false);
        if (!(this.f94811o == 1) || M6().f419177d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", "[onItemClick] position = " + i16 + ", un filter click", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", "[onItemClick] position = " + i16 + ", filter click", null);
        vz1.d2 d2VarC3 = L6().C3(i16);
        if (d2VarC3 != null) {
            String str = this.f94807h;
            if (str == null) {
                kotlin.jvm.internal.o.o("toUser");
                throw null;
            }
            if (str.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavFinderFilterUI", "[showTransmitDialog] toUser empty, return", null);
            } else {
                vz1.x3 x3Var = (vz1.x3) bv4.n0.c(vz1.x3.class);
                AppCompatActivity context = getContext();
                String str2 = this.f94807h;
                if (str2 == null) {
                    kotlin.jvm.internal.o.o("toUser");
                    throw null;
                }
                ((b12.z) x3Var).aa(context, str2, d2VarC3, R.string.ya, true, new q2(this, d2VarC3));
            }
        }
        return true;
    }

    public final x02.d L6() {
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(context).a(x02.d.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (x02.d) c1VarA;
    }

    public final x02.r M6() {
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(context).a(x02.r.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (x02.r) c1VarA;
    }

    public final x02.s N6() {
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(context).a(x02.s.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (x02.s) c1VarA;
    }

    @Override // q00.h
    public void T(View view, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", "[onItemLongClick] position = " + i16 + ", rawX = " + this.f94809m + ", rawY = " + this.f94810n, null);
        int[] iArr = {(int) this.f94809m, (int) this.f94810n};
        this.f94808i = i16;
        M6().G3(view, this.f94808i, 0L, iArr);
    }

    @Override // q00.h
    public void X2(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", "[onItemSelectStateChang] position = " + i16 + ", type = " + i17, null);
        if (!M6().f419177d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", "[onItemSelectStateChang] not in more state, maybe finder fragment bug", null);
            return;
        }
        if (i17 == 111) {
            L6().G3(i16);
        } else {
            L6().I3(i16);
        }
        if (((ArrayList) L6().F3()).isEmpty()) {
            M6().B3(false);
        } else {
            M6().B3(true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavFinderFilterUI", "[dispatchTouchEvent] motion event null", null);
        } else if (motionEvent.getAction() == 0) {
            this.f94809m = motionEvent.getRawX();
            this.f94810n = motionEvent.getRawY();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", "[dispatchTouchEvent] ACTION_DOWN, mRawX = " + this.f94809m + ", mRawY = " + this.f94810n, null);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ab3;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        q00.g gVar = this.f94806g;
        if (gVar != null) {
            ((FinderGlobalFavFeedFragment) gVar).d0(i16, i17, intent);
        } else {
            kotlin.jvm.internal.o.o("mGlobalFavFragment");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!M6().f419177d) {
            finish();
            return;
        }
        q00.g gVar = this.f94806g;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("mGlobalFavFragment");
            throw null;
        }
        ((FinderGlobalFavFeedFragment) gVar).f0();
        M6().C3();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        View view;
        super.onCreate(bundle);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.ct);
        kotlin.jvm.internal.o.f(animationLoadAnimation, "loadAnimation(...)");
        this.f94804e = animationLoadAnimation;
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.cu);
        kotlin.jvm.internal.o.f(animationLoadAnimation2, "loadAnimation(...)");
        this.f94805f = animationLoadAnimation2;
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(android.R.transition.fade);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        transitionInflateTransition.excludeTarget(decorView.findViewById(R.id.ei), true);
        transitionInflateTransition.excludeTarget(android.R.id.statusBarBackground, true);
        getWindow().setEnterTransition(transitionInflateTransition);
        this.f94811o = getIntent().getIntExtra("key_enter_fav_search_from", -1);
        this.f94807h = String.valueOf(getIntent().getStringExtra("key_to_user"));
        StringBuilder sb6 = new StringBuilder("[FavFinderFilterUI] from = ");
        sb6.append(this.f94811o);
        sb6.append(", toUser = ");
        String str = this.f94807h;
        if (str == null) {
            kotlin.jvm.internal.o.o("toUser");
            throw null;
        }
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", sb6.toString(), null);
        ((com.tencent.mm.plugin.finder.service.z2) ((q00.f) bv4.n0.c(q00.f.class))).getClass();
        this.f94806g = new FinderGlobalFavFeedFragment("Masonry");
        M6().f419179f = new n2(this);
        hideTitleView();
        int iD3 = L6().D3();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderFilterUI", "[initContentView] data size = " + iD3, null);
        if (iD3 == 0) {
            View viewFindViewById = findViewById(R.id.me2);
            View viewFindViewById2 = findViewById(R.id.gd9);
            if (viewFindViewById.getVisibility() != 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavFinderFilterUI", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/fav/ui/FavFinderFilterUI", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                Animation animation = this.f94804e;
                if (animation == null) {
                    kotlin.jvm.internal.o.o("mFadeIn");
                    throw null;
                }
                viewFindViewById.startAnimation(animation);
            }
            if (8 != viewFindViewById2.getVisibility()) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavFinderFilterUI", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/fav/ui/FavFinderFilterUI", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                Animation animation2 = this.f94805f;
                if (animation2 != null) {
                    viewFindViewById2.startAnimation(animation2);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("mFadeOut");
                    throw null;
                }
            }
            return;
        }
        View viewFindViewById3 = findViewById(R.id.me2);
        View viewFindViewById4 = findViewById(R.id.gd9);
        if (8 != viewFindViewById3.getVisibility()) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            view = viewFindViewById4;
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/FavFinderFilterUI", "showFinderDataFragment", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/fav/ui/FavFinderFilterUI", "showFinderDataFragment", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Animation animation3 = this.f94805f;
            if (animation3 == null) {
                kotlin.jvm.internal.o.o("mFadeOut");
                throw null;
            }
            viewFindViewById3.startAnimation(animation3);
        } else {
            view = viewFindViewById4;
        }
        if (view.getVisibility() != 0) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            View view2 = view;
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/fav/ui/FavFinderFilterUI", "showFinderDataFragment", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavFinderFilterUI", "showFinderDataFragment", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Animation animation4 = this.f94804e;
            if (animation4 == null) {
                kotlin.jvm.internal.o.o("mFadeIn");
                throw null;
            }
            view.startAnimation(animation4);
        }
        androidx.fragment.app.i2 i2VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
        q00.g gVar = this.f94806g;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("mGlobalFavFragment");
            throw null;
        }
        i2VarBeginTransaction.k(R.id.gd9, (FinderGlobalFavFeedFragment) gVar, null);
        q00.g gVar2 = this.f94806g;
        if (gVar2 == null) {
            kotlin.jvm.internal.o.o("mGlobalFavFragment");
            throw null;
        }
        ((FinderGlobalFavFeedFragment) gVar2).f121455w = this;
        i2VarBeginTransaction.d();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        kotlin.jvm.internal.o.g(menu, "menu");
        MenuItem menuItemAdd = menu.add(0, 10, 0, R.string.jzr);
        AppCompatActivity context = getContext();
        AppCompatActivity context2 = getContext();
        Object obj = u3.j.f369215a;
        menuItemAdd.setIcon(gk.e(context, R.raw.actionbar_icon_dark_search, u3.f.a(context2, R.color.FG_0)));
        menuItemAdd.setShowAsAction(2);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        byte[] byteArray;
        kotlin.jvm.internal.o.g(item, "item");
        if (item.getItemId() != 10) {
            return super.onOptionsItemSelected(item);
        }
        Intent intent = new Intent();
        intent.putExtra("key_enter_fav_search_from", 0);
        intent.putExtra("key_preset_search_type", 20);
        intent.putExtra("key_search_type", 0);
        xl0 xl0Var = (xl0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(this, 17, xl0.class);
        if (xl0Var != null) {
            try {
                byteArray = xl0Var.toByteArray();
            } catch (IOException unused) {
            }
        } else {
            byteArray = null;
        }
        intent.putExtra("ReportKey.CommonReportObjKey", byteArray);
        ob.e(getContext(), false, intent);
        return true;
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(x02.r.class);
        set.add(x02.d.class);
        set.add(x02.s.class);
    }
}
