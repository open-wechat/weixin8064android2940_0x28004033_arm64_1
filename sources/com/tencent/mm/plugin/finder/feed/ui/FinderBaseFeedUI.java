package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.l0;
import com.tencent.mm.plugin.finder.feed.r0;
import com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.cz;
import com.tencent.mm.plugin.finder.viewmodel.component.qy;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderBaseFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/r0;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tencent/mm/plugin/finder/feed/l0;", "P", "Lcom/tencent/mm/plugin/finder/ui/MMFinderFeedDetailUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderBaseFeedUI<V extends com.tencent.mm.plugin.finder.feed.r0, P extends com.tencent.mm.plugin.finder.feed.l0> extends MMFinderFeedDetailUI {

    /* renamed from: q, reason: collision with root package name */
    public y32.o f103379q;

    public abstract com.tencent.mm.plugin.finder.feed.l0 T6();

    public abstract com.tencent.mm.plugin.finder.feed.r0 U6();

    public void V6() {
    }

    public abstract void W6();

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{com.tencent.mm.plugin.finder.viewmodel.component.di.class, FinderBulletUIC.class, FinderSpeedControlUIC.class, com.tencent.mm.plugin.finder.viewmodel.component.n2.class, cz.class, com.tencent.mm.plugin.finder.viewmodel.component.y7.class, qy.class, com.tencent.mm.plugin.finder.viewmodel.component.jf.class});
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isHideStatusBar() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        FinderVideoLayout finderVideoLayout;
        super.onActivityResult(i16, i17, intent);
        if (-1 == i17 && i16 == 101) {
            RecyclerView recyclerView = U6().getRecyclerView();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(((LinearLayoutManager) layoutManager).w());
                c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
                if (s0Var == null || (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) == null) {
                    return;
                }
                long longExtra = intent != null ? intent.getLongExtra("KEY_CACHE_OBJECT_ID", -1L) : -1L;
                long longExtra2 = intent != null ? intent.getLongExtra("KEY_VIDEO_START_PLAY_TIME_MS", -1L) : -1L;
                com.tencent.mm.sdk.platformtools.m2.j("FinderBaseFeedUI", "[onActivityResult] feedId=" + ah0.v.t(longExtra) + " seekTime=" + longExtra2, null);
                if (longExtra2 != -1) {
                    FinderVideoLayout.Z(finderVideoLayout, longExtra2, 0, 0.0f, false, null, 30, null);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBackPressed() {
        /*
            r2 = this;
            com.tencent.mm.plugin.finder.feed.l0 r0 = r2.T6()
            boolean r0 = r0.R()
            if (r0 != 0) goto L24
            d05.z r0 = d05.z.f207384a
            d05.v r0 = r0.a(r2)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.pg> r1 = com.tencent.mm.plugin.finder.viewmodel.component.pg.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            com.tencent.mm.plugin.finder.viewmodel.component.pg r0 = (com.tencent.mm.plugin.finder.viewmodel.component.pg) r0
            r1 = 0
            boolean r0 = r0.C3(r1)
            if (r0 == 0) goto L25
        L24:
            r1 = 1
        L25:
            if (r1 != 0) goto L2a
            r2.finish()
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI.onBackPressed():void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1024 | 256);
        getWindow().setStatusBarColor(0);
        getController().W0(this, getResources().getColor(R.color.a9e));
        com.tencent.mm.ui.t0.a(this, false);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        LayoutInflater layoutInflaterB = com.tencent.mm.ui.ad.b(getContext());
        View bodyView = getBodyView();
        kotlin.jvm.internal.o.e(bodyView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) bodyView;
        View viewInflate = layoutInflaterB.inflate(R.layout.aj9, viewGroup, false);
        viewGroup.addView(viewInflate);
        this.f103379q = y32.o.a(viewInflate);
        int iH = com.tencent.mm.ui.nk.h(this);
        y32.o oVar = this.f103379q;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
            throw null;
        }
        oVar.f429268f.setPadding(0, iH, 0, 0);
        y32.o oVar2 = this.f103379q;
        if (oVar2 == null) {
            kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
            throw null;
        }
        oVar2.f429264b.setOnClickListener(new r1(this));
        if (com.tencent.mm.ui.oj.y()) {
            y32.o oVar3 = this.f103379q;
            if (oVar3 == null) {
                kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
                throw null;
            }
            oVar3.f429274l.setVisibility(0);
            y32.o oVar4 = this.f103379q;
            if (oVar4 == null) {
                kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
                throw null;
            }
            oVar4.f429273k.setVisibility(0);
        } else {
            y32.o oVar5 = this.f103379q;
            if (oVar5 == null) {
                kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
                throw null;
            }
            oVar5.f429274l.setVisibility(8);
            y32.o oVar6 = this.f103379q;
            if (oVar6 == null) {
                kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
                throw null;
            }
            oVar6.f429273k.setVisibility(8);
        }
        y32.o oVar7 = this.f103379q;
        if (oVar7 == null) {
            kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
            throw null;
        }
        oVar7.f429274l.setOnClickListener(new u1(this));
        CharSequence mMTitle = getMMTitle();
        if (mMTitle == null || mMTitle.length() == 0) {
            y32.o oVar8 = this.f103379q;
            if (oVar8 == null) {
                kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
                throw null;
            }
            oVar8.f429266d.setVisibility(8);
        } else {
            y32.o oVar9 = this.f103379q;
            if (oVar9 == null) {
                kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
                throw null;
            }
            oVar9.f429266d.setVisibility(0);
            y32.o oVar10 = this.f103379q;
            if (oVar10 == null) {
                kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
                throw null;
            }
            oVar10.f429266d.setText(getMMTitle());
        }
        com.tencent.mm.ui.oj.f0(getWindow(), false);
        com.tencent.mm.ui.oj.e0(getWindow(), false);
        setNavigationbarColor(getResources().getColor(R.color.f35550f3));
        y32.o oVar11 = this.f103379q;
        if (oVar11 == null) {
            kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
            throw null;
        }
        oVar11.f429268f.setVisibility(0);
        View viewFindViewById = findViewById(R.id.m6e);
        if (viewFindViewById != null) {
            viewFindViewById.setLayoutParams(new androidx.coordinatorlayout.widget.c(-1, -1));
            viewFindViewById.setBackgroundResource(R.color.f35990rk);
        }
        W6();
        T6().M(U6());
        V6();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        T6().onDetach();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        T6().d0();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        T6().f0();
    }
}
