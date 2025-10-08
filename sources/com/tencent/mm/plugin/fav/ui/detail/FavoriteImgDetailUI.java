package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.plugin.fav.ui.y5;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMLoadScrollView;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import v80.q2;
import vz1.g3;
import vz1.g4;
import w80.n2;
import wq4.zk0;

/* loaded from: classes13.dex */
public class FavoriteImgDetailUI extends BaseFavDetailReportUI implements g3 {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f95040x = 0;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f95041n;

    /* renamed from: p, reason: collision with root package name */
    public vz1.d2 f95043p;

    /* renamed from: r, reason: collision with root package name */
    public Bitmap f95045r;

    /* renamed from: t, reason: collision with root package name */
    public w80.g2 f95047t;

    /* renamed from: o, reason: collision with root package name */
    public int f95042o = 0;

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f95044q = new HashMap();

    /* renamed from: s, reason: collision with root package name */
    public boolean f95046s = true;

    /* renamed from: u, reason: collision with root package name */
    public final View.OnClickListener f95048u = new s0(this);

    /* renamed from: v, reason: collision with root package name */
    public final View.OnLongClickListener f95049v = new t0(this);

    /* renamed from: w, reason: collision with root package name */
    public final IListener f95050w = new IListener<RecogQBarOfImageFileResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.fav.ui.detail.FavoriteImgDetailUI.14
        {
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            String str = recogQBarOfImageFileResultEvent.f52010g.f212846a;
            FavoriteImgDetailUI favoriteImgDetailUI = FavoriteImgDetailUI.this;
            x0 x0Var = null;
            for (x0 x0Var2 : favoriteImgDetailUI.f95044q.values()) {
                if (str.equals(vz1.o1.x(x0Var2.f95209a))) {
                    x0Var = x0Var2;
                }
            }
            if (x0Var == null) {
                return true;
            }
            i6 i6Var = i6.f181266a;
            String strD = i6Var.d(recogQBarOfImageFileResultEvent);
            int iB = i6Var.b(recogQBarOfImageFileResultEvent);
            int iC = i6Var.c(recogQBarOfImageFileResultEvent);
            boolean z16 = x8.f182599a;
            x0Var.f95213e = strD;
            x0Var.f95214f = iB;
            x0Var.f95215g = iC;
            x0Var.f95216h = str;
            if (!x0Var.f95211c.i()) {
                return true;
            }
            FavoriteImgDetailUI.O6(favoriteImgDetailUI, x0Var);
            return true;
        }
    };

    public static void O6(FavoriteImgDetailUI favoriteImgDetailUI, x0 x0Var) {
        favoriteImgDetailUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = x0Var.f95211c;
        i1Var.f198461i = new u0(favoriteImgDetailUI, i1Var, x0Var);
        i1Var.f198469q = new v0(favoriteImgDetailUI, x0Var);
        i1Var.f198453d = new w0(favoriteImgDetailUI, x0Var);
        if (favoriteImgDetailUI.getContext().isFinishing()) {
            return;
        }
        i1Var.u();
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI
    public MMLoadScrollView M6() {
        return (MMLoadScrollView) findViewById(R.id.mcm);
    }

    public final Bitmap P6(zk0 zk0Var) {
        Bitmap bitmapI = fa.i(zk0Var, this.f95043p);
        if (bitmapI != null) {
            return bitmapI;
        }
        if (this.f95045r == null) {
            this.f95045r = ao.b.decodeResource(getResources(), R.raw.fav_list_img_default, null);
        }
        return this.f95045r;
    }

    public final void Q6(x0 x0Var) {
        rg0.j1.e().j(new r0(this, x0Var));
    }

    public final void R6() {
        int dimensionPixelOffset = oj.h(getContext()).x - (getResources().getDimensionPixelOffset(R.dimen.f36582er) * 2);
        this.f95042o = dimensionPixelOffset;
        this.f95042o = Math.max(dimensionPixelOffset, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.acb;
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (1 == i16) {
            if (-1 != i17) {
                return;
            }
            if (new vz1.l2().a(this.f95043p)) {
                tw4.e1.S(getContext(), getString(R.string.f45678e));
                return;
            }
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            r3 r3VarP = tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null);
            AppCompatActivity context = getContext();
            vz1.d2 d2Var = this.f95043p;
            i0 i0Var = new i0(this, r3VarP);
            LinkedList linkedList = new LinkedList();
            linkedList.add(d2Var);
            y5 y5Var = new y5();
            y5Var.f95940b = stringExtra;
            y5Var.f95941c = stringExtra2;
            y5Var.f95943e = linkedList;
            q5.h(context, y5Var, i0Var);
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        R6();
        Iterator it = this.f95044q.entrySet().iterator();
        while (it.hasNext()) {
            Q6((x0) ((Map.Entry) it.next()).getValue());
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        qo4.l1.f(this);
        super.onCreate(bundle);
        R6();
        this.f95041n = (LinearLayout) findViewById(R.id.duv);
        long longExtra = getIntent().getLongExtra("key_detail_info_id", -1L);
        vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(longExtra);
        this.f95043p = d2VarV;
        if (d2VarV == null) {
            finish();
            return;
        }
        N6(d2VarV);
        Iterator it = this.f95043p.field_favProto.f410838f.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            String str = zk0Var.T;
            x0 x0Var = new x0(this, null);
            x0Var.f95209a = zk0Var;
            int i17 = i16 + 1;
            ImageView imageView = new ImageView(getContext());
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36735j3);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            if (i16 > 0) {
                layoutParams.topMargin = dimensionPixelSize;
            }
            this.f95041n.addView(imageView, layoutParams);
            imageView.setTag(zk0Var);
            int i18 = dimensionPixelSize / 2;
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setPadding(i18, i18, i18, i18);
            imageView.setMinimumWidth(is4.a.b(getContext(), 50));
            imageView.setMinimumHeight(is4.a.b(getContext(), 50));
            imageView.setImageResource(R.raw.fav_list_img_default);
            imageView.setOnClickListener(this.f95048u);
            imageView.setOnLongClickListener(this.f95049v);
            imageView.setOnTouchListener(new h0(this, zk0Var, imageView, i18));
            x0Var.f95210b = imageView;
            this.f95044q.put(zk0Var.T, x0Var);
            Q6(x0Var);
            if (zk0Var.O1 != 0) {
                this.f95046s = false;
            }
            i16 = i17;
        }
        setMMTitle(getString(R.string.c_m));
        t1.a(this, this.f95043p);
        setBackBtn(new j0(this));
        addIconOptionMenu(0, R.string.jzq, R.raw.actionbar_icon_dark_more, new o0(this, longExtra));
        qo4.l1.c(this);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().C1(this);
        this.f95050w.alive();
        n2 n2Var = (n2) bv4.n0.c(n2.class);
        p0 p0Var = new p0(this);
        ((q2) n2Var).getClass();
        this.f95047t = new ScanCodeSheetItemLogic(this, p0Var);
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().y0(this);
        this.f95050w.dead();
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Iterator it = this.f95044q.entrySet().iterator();
        while (it.hasNext()) {
            Q6((x0) ((Map.Entry) it.next()).getValue());
        }
    }

    @Override // vz1.g3
    public void r5(vz1.s1 s1Var) {
        if (s1Var == null || !s1Var.F0()) {
            return;
        }
        m2.j("MicroMsg.FavoriteImgDetailUI", "on cdn status change, dataid[%s]", s1Var.field_dataId);
        x0 x0Var = (x0) this.f95044q.get(s1Var.field_dataId);
        if (x0Var != null) {
            Q6(x0Var);
        }
    }
}
