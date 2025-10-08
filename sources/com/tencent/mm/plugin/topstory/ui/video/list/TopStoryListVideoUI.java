package com.tencent.mm.plugin.topstory.ui.video.list;

import aa4.k;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryCommentFloatDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.nc;
import com.tencent.mm.ui.oj;
import g94.m;
import g94.t;
import h94.b0;
import h94.v;
import hj1.l;
import ie0.a;
import j94.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import je0.c;
import k94.h;
import mh4.l2;
import rg0.j1;
import t0.o;
import tw4.e1;
import wq4.ea6;
import wq4.gt5;
import wq4.ha6;
import wq4.ja6;
import wq4.ma6;
import wq4.t20;
import x94.b1;
import x94.e;
import x94.g;
import x94.z0;
import y94.f;
import z94.b;
import z94.e0;
import z94.g0;
import z94.h0;
import z94.j;
import z94.j0;
import z94.k0;
import z94.l0;
import z94.m0;
import z94.n0;
import z94.o0;
import z94.p0;
import z94.q0;
import z94.r0;
import z94.s0;

/* loaded from: classes14.dex */
public class TopStoryListVideoUI extends TopStoryBaseVideoUI implements b {
    public View A1;
    public TopStoryCommentFloatDialog B1;
    public boolean C1;
    public long D1 = 0;
    public View Z;

    /* renamed from: l1 */
    public f f165185l1;

    /* renamed from: p0 */
    public TextView f165186p0;

    /* renamed from: p1 */
    public View f165187p1;

    /* renamed from: q1 */
    public View f165188q1;

    /* renamed from: r1 */
    public View f165189r1;

    /* renamed from: s1 */
    public View f165190s1;

    /* renamed from: t1 */
    public View f165191t1;

    /* renamed from: u1 */
    public Button f165192u1;

    /* renamed from: v1 */
    public View f165193v1;

    /* renamed from: w1 */
    public View f165194w1;

    /* renamed from: x0 */
    public ProgressDialog f165195x0;

    /* renamed from: x1 */
    public k f165196x1;

    /* renamed from: y0 */
    public j f165197y0;

    /* renamed from: y1 */
    public View f165198y1;

    /* renamed from: z1 */
    public k f165199z1;

    public static boolean b7(TopStoryListVideoUI topStoryListVideoUI, View view, float f16, float f17) {
        topStoryListVideoUI.getClass();
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        return f17 >= ((float) i17) && f17 <= ((float) (view.getMeasuredHeight() + i17)) && f16 >= ((float) i16) && f16 <= ((float) (view.getMeasuredWidth() + i16));
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI, x94.b
    public void C4(int i16, String str) {
        x3.h(new q0(this, str));
    }

    @Override // x94.b
    public void C5(ma6 ma6Var, g gVar, int i16, int i17) {
        d dVar;
        if (this.f165154p.f402228p != null || ma6Var == null || ma6Var.N == null || (dVar = this.I.f421618f) == null || dVar.f278700a == 0) {
            return;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - dVar.f278700a) / 1000;
        ha6 ha6Var = ma6Var.N;
        int i18 = ha6Var.f400690g - 10;
        int i19 = ((ha6Var.f400691h * i17) / 100) - 10;
        if (!ha6Var.f400693m && jCurrentTimeMillis >= i18 && i16 >= i19) {
            z0 z0Var = this.L;
            ja6 ja6Var = this.f165154p;
            int iE = z0Var.e();
            z0Var.getClass();
            m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "requestRelVideo %s %d %d", ma6Var.f404806h, Integer.valueOf(iE), Long.valueOf(jCurrentTimeMillis));
            if (z0Var.f421774e != null) {
                j1.d().d(z0Var.f421774e);
                z0Var.f421774e = null;
            }
            ja6 ja6VarA = b0.a(ja6Var);
            ja6VarA.f402231s = iE;
            z0Var.f421774e = new h(ja6VarA, z0Var.f421770a.S2(), 1, ma6Var, jCurrentTimeMillis);
            j1.d().g(z0Var.f421774e);
            j1.d().a(1943, z0Var.f421775f);
            ma6Var.N.f400693m = true;
        }
        ha6 ha6Var2 = ma6Var.N;
        if (ha6Var2.f400694n || jCurrentTimeMillis < i18 + 10 || i16 < i19 + 10) {
            return;
        }
        ha6Var2.f400694n = true;
        m2.j("MicroMsg.TopStory.TopStoryListVideoUI", "start to show second video info %d", Integer.valueOf(ha6Var2.f400692i.size()));
        Iterator it = ma6Var.N.f400692i.iterator();
        while (it.hasNext()) {
            ma6 ma6Var2 = (ma6) it.next();
            ha6 ha6Var3 = ma6Var2.N;
            if (ha6Var3 == null) {
                m2.j("MicroMsg.TopStory.TopStoryListVideoUI", "videoId %s not have secondInfo", ma6Var2.f404806h);
            } else {
                m2.j("MicroMsg.TopStory.TopStoryListVideoUI", "videoId %s secondVideoInfoType %d", ma6Var2.f404806h, Integer.valueOf(ha6Var3.f400687d));
                ha6 ha6Var4 = ma6Var2.N;
                if (ha6Var4.f400687d == 2) {
                    int i26 = ha6Var4.f400689f;
                    int i27 = this.f165154p.f402234v;
                    int i28 = (i26 > 0 ? i26 : 1) + i27;
                    int iE2 = this.L.e() - 1;
                    if (i28 > iE2) {
                        i28 = iE2;
                    }
                    ((LinkedList) this.L.b()).add(i28, ma6Var2);
                    m2.j("MicroMsg.TopStory.TopStoryListVideoUI", "high complete insert success curPos %s insertOffset %s pos:%s, vid[%s], title:%s", Integer.valueOf(i27), Integer.valueOf(i26), Integer.valueOf(i28), ma6Var2.f404806h, ma6Var2.f404802d);
                    getRecyclerView().post(new e0(this, i28));
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI, h94.w
    public void G(int i16, int i17) {
        if ((i17 == 2 || i17 == 1) && this.C1) {
            c7();
        }
        super.G(i16, i17);
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI, x94.b
    public void L1(List list, boolean z16) {
        super.L1(list, z16);
        x3.i(new p0(this), 50L);
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI
    public e L6() {
        j jVar = new j(this);
        this.f165197y0 = jVar;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.d22, (ViewGroup) null);
        viewInflate.setClickable(false);
        viewInflate.setFocusableInTouchMode(false);
        viewInflate.setFocusable(false);
        View viewFindViewById = viewInflate.findViewById(R.id.gy_);
        View viewFindViewById2 = viewInflate.findViewById(R.id.gyq);
        if (this.f165154p.f402228p != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "createHeaderView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "createHeaderView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "createHeaderView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewFindViewById2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "createHeaderView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) viewInflate.findViewById(R.id.gze);
            this.f165186p0 = textView;
            textView.setText(this.f165154p.f402228p.f400290i);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.nqb);
            if (x8.K0(this.f165154p.f402228p.f400291m)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(this.f165154p.f402228p.f400291m);
            }
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "createHeaderView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "createHeaderView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "createHeaderView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(viewFindViewById2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "createHeaderView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
        if (oj.u(this, false)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = oj.p(this);
        }
        viewInflate.setLayoutParams(layoutParams);
        o oVar = jVar.f421628d;
        oVar.g(oVar.h() + 100000, viewInflate);
        j jVar2 = this.f165197y0;
        View viewInflate2 = LayoutInflater.from(this).inflate(R.layout.d24, (ViewGroup) null);
        viewInflate2.setPadding(0, 0, 0, ((is4.a.k(getContext()) * 2) / 5) - getResources().getDimensionPixelSize(R.dimen.acn));
        viewInflate2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f165188q1 = viewInflate2.findViewById(R.id.gbx);
        this.f165187p1 = viewInflate2.findViewById(R.id.gc1);
        o oVar2 = jVar2.f421629e;
        oVar2.g(oVar2.h() + 200000, viewInflate2);
        return this.f165197y0;
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI
    public e M6() {
        f fVar = new f(this);
        this.f165185l1 = fVar;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.d24, (ViewGroup) null);
        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f165190s1 = viewInflate.findViewById(R.id.gbx);
        this.f165189r1 = viewInflate.findViewById(R.id.gc1);
        o oVar = fVar.f421629e;
        oVar.g(oVar.h() + 200000, viewInflate);
        return this.f165185l1;
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI
    public x94.d N6() {
        return new y94.d();
    }

    @Override // x94.b
    public void O0(ma6 ma6Var, g gVar, int i16, int i17) {
        ea6 ea6Var = ma6Var.Y;
        if (ea6Var == null || ea6Var.f398080n == null) {
            return;
        }
        if (i16 < ea6Var.f398073d || i16 > ea6Var.f398074e) {
            gVar.a();
        } else {
            if (ea6Var.f398081o) {
                return;
            }
            ea6Var.f398081o = true;
            gVar.o();
        }
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI
    public x94.d O6() {
        return new z94.e();
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI
    public void P6() {
        if (this.V) {
            View view = this.f165190s1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchNextPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchNextPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f165189r1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchNextPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchNextPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = this.f165188q1;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchNextPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchNextPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f165187p1;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchNextPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchNextPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        z0 z0Var = this.L;
        z0Var.p(z0Var.e());
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI
    public void S6() {
        super.S6();
        this.f165191t1 = findViewById(R.id.gfi);
        this.f165192u1 = (Button) findViewById(R.id.mcl);
        View viewFindViewById = findViewById(R.id.obv);
        this.Z = viewFindViewById;
        viewFindViewById.setOnClickListener(new k0(this));
        overridePendingTransition(nc.f196245a, nc.f196246b);
        if (this.f165154p.f402228p != null) {
            this.f165147f.setVisibility(8);
        }
        this.I.f421616d = 2;
        ja6 ja6Var = this.f165154p;
        if (!((ja6Var.f402224i == 36 || ja6Var.A) ? false : true)) {
            View view = this.f165188q1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f165187p1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (this.H.b()) {
            c7();
            this.C1 = false;
            ja6 ja6Var2 = this.f165154p;
            if (ja6Var2.f402224i != 21 && ja6Var2.f402228p == null) {
                this.f165195x0 = e1.P(this, "", getString(R.string.ggc), true, true, new l0(this));
            }
        } else {
            Toast.makeText(this, R.string.hsk, 1).show();
            this.C1 = true;
        }
        this.f165197y0.f442931h = true;
        if (this.f165154p.f402232t) {
            this.H.f421706a = true;
        }
        this.f165155q.post(new m0(this));
        new z94.d(this).b(this.f165155q);
        new y94.c().b(this.f165159u);
        this.f165193v1 = findViewById(R.id.czk);
        this.f165198y1 = findViewById(R.id.czl);
        View view3 = this.f165193v1;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f165194w1 = findViewById(R.id.czd);
        this.A1 = findViewById(R.id.cze);
        View view4 = this.f165194w1;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f165193v1.setOnTouchListener(new n0(this));
        this.f165194w1.setOnTouchListener(new o0(this));
        TopStoryCommentFloatDialog topStoryCommentFloatDialog = (TopStoryCommentFloatDialog) findViewById(R.id.c72);
        this.B1 = topStoryCommentFloatDialog;
        topStoryCommentFloatDialog.setVisibility(8);
        this.B1.d(this);
        d7();
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI
    public void T6() {
        super.T6();
        ma6 ma6Var = this.f165154p.f402227o;
        if (ma6Var != null) {
            z0 z0Var = this.L;
            synchronized (z0Var) {
                ((LinkedList) z0Var.b()).add(ma6Var);
            }
        }
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI
    public void U6() {
        if (this.V) {
            i();
            return;
        }
        if (this.f165154p != null) {
            this.I.a();
            Intent intent = new Intent();
            intent.putExtra("isMute", this.f165154p.f402236x);
            intent.putExtra("MOBILE_CHECK_FLAG", this.f165154p.f402238z);
            intent.putExtra("key_video_play_info", x8.c1(this.I.f421619g, ";"));
            intent.putExtra("key_search_id", this.f165154p.f402225m);
            setResult(-1, intent);
        }
        if (!this.f165163y.U(2, false)) {
            finish();
        }
        if (this.f165164z.p2(2)) {
            return;
        }
        finish();
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI
    public void V6(int i16) {
        boolean z16 = Settings.System.getInt(getContentResolver(), "accelerometer_rotation", 0) == 1;
        m2.j("MicroMsg.TopStory.TopStoryListVideoUI", "onDeviceOrientationChange, orientation: %s sysOrienOn: %s", Integer.valueOf(i16), Boolean.valueOf(z16));
        if (z16) {
            if (i16 == 90 || i16 == 270) {
                if (this.V) {
                    return;
                }
                v();
            } else if ((i16 == 180 || i16 == 0) && this.V) {
                i();
            }
        }
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI
    public void W6(ma6 ma6Var, View view, boolean z16) {
        k kVar;
        String str;
        String str2;
        m2.j("MicroMsg.TopStory.TopStoryListVideoUI", "onLikeSceneEnd vid:%s, thumb:%s", ma6Var.f404806h, Boolean.valueOf(z16));
        if (!z16) {
            if (this.f165194w1.getVisibility() == 0) {
                k kVar2 = this.f165199z1;
                if (kVar2 == null || (str2 = kVar2.f2104f) == null || !str2.equals(ma6Var.f404806h)) {
                    return;
                }
                View view2 = this.f165194w1;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (this.f165193v1.getVisibility() != 0 || (kVar = this.f165196x1) == null || (str = kVar.f2104f) == null || !str.equals(ma6Var.f404806h)) {
                return;
            }
            View view3 = this.f165193v1;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        String str3 = "" + System.currentTimeMillis();
        String str4 = ma6Var.G;
        String str5 = ma6Var.f404802d;
        ja6 ja6Var = this.f165154p;
        k94.f fVar = new k94.f(str3, str4, "", "", "", "", str5, ja6Var.f402225m, ja6Var.f402224i, j6() ? e81.f.CTRL_INDEX : e81.j.CTRL_INDEX, ma6Var.f404806h, ma6Var.S, 1);
        if (!this.V) {
            View view4 = this.f165194w1;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f165193v1;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(view5, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            k kVar3 = new k(this, this.f165198y1, new j0(this, ma6Var), fVar, ma6Var.f404806h);
            this.f165196x1 = kVar3;
            kVar3.a(view, false, 0, (int) ((8.0f * getResources().getDisplayMetrics().density) + 0.5f));
            return;
        }
        View view6 = this.f165194w1;
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal4 = c.f279565a;
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
        a.f(view6, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view7 = this.f165193v1;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
        a.f(view7, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view8 = this.A1;
        this.f165199z1 = new k(this, view8, new g0(this, ma6Var), fVar, ma6Var.f404806h);
        int i16 = (int) ((10.0f * getResources().getDisplayMetrics().density) + 0.5f);
        Context context = view.getContext();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        view.getHeight();
        int width = view.getWidth();
        int i17 = oj.h(context).x;
        view8.measure(0, 0);
        int measuredHeight = view8.getMeasuredHeight();
        int measuredWidth = view8.getMeasuredWidth();
        int[] iArr2 = {(iArr[0] + (width / 2)) - (measuredWidth / 2), iArr[1] - measuredHeight};
        m2.j("PopupUtil", "window pos x:" + iArr2[0] + ", windowWidth:" + measuredWidth + ", screenWidth:" + i17, null);
        if (iArr2[0] + measuredWidth > i17) {
            iArr2[0] = i17 - measuredWidth;
        }
        iArr2[0] = iArr2[0] + 0;
        iArr2[1] = iArr2[1] + i16;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view8.getLayoutParams();
        layoutParams.leftMargin = iArr2[0];
        layoutParams.topMargin = iArr2[1];
        view8.setLayoutParams(layoutParams);
        this.f165194w1.postDelayed(new h0(this), 1800L);
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI
    public void X6() {
        super.X6();
        if (this.V || this.Z.getAlpha() == 0.0f) {
            return;
        }
        this.Z.animate().cancel();
        View view = this.Z;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onRecyclerViewScroll", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onRecyclerViewScroll", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void c7() {
        if (this.V) {
            View view = this.f165190s1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f165189r1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = this.f165188q1;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f165187p1;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.L.p(0);
    }

    public final void d7() {
        if (oj.u(this, false)) {
            int iP = oj.p(this);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f165146e.getLayoutParams();
            layoutParams.topMargin = iP;
            layoutParams.leftMargin = 0;
            this.f165146e.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.Z.getLayoutParams();
            layoutParams2.height += iP;
            this.Z.setLayoutParams(layoutParams2);
        }
    }

    @Override // x94.b
    public int e1() {
        return 0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return (!this.V || j6()) ? 1 : 0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d25;
    }

    public void i() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.D1 < 1000) {
            return;
        }
        this.D1 = jCurrentTimeMillis;
        ji1.h0.b();
        g gVar = this.K.f421713c;
        if (gVar != null) {
            this.f165154p.f402235w = gVar.getControlBar().getmPosition();
            if (this.K.f421713c.getControlBar().getVideoTotalTime() - this.f165154p.f402235w < 2) {
                return;
            }
        }
        Y6(false);
        this.V = false;
        View view = this.f165194w1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "exitFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "exitFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f165193v1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "exitFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "exitFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!j6()) {
            setRequestedOrientation(1);
        }
        aa4.h hVar = this.Q;
        if (hVar != null && hVar.isShowing()) {
            this.Q.dismiss();
            this.Q = null;
        }
        View view3 = this.Z;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "exitFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "exitFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f165154p.f402228p == null) {
            this.f165147f.setVisibility(0);
        }
        this.f165155q.setVisibility(0);
        this.f165159u.setVisibility(8);
        this.f165185l1.notifyDataSetChanged();
        View view4 = this.f165191t1;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "exitFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "exitFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        j jVar = this.f165197y0;
        jVar.f442932i = true;
        LinearLayoutManager linearLayoutManager = this.f165156r;
        int iX = this.f165154p.f402234v + jVar.x();
        int iN4 = n4();
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Integer.valueOf(iN4));
        arrayList5.add(Integer.valueOf(iX));
        Collections.reverse(arrayList5);
        a.d(linearLayoutManager, arrayList5.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "exitFullScreen", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList5.get(0)).intValue(), ((Integer) arrayList5.get(1)).intValue());
        a.f(linearLayoutManager, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "exitFullScreen", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        getSwipeBackLayout().setEnableGesture(true);
        Y6(true);
        d7();
    }

    @Override // x94.b
    public void l5(int i16, gt5 gt5Var) throws ClassNotFoundException {
        if (this.V) {
            i();
        }
        boolean z16 = true;
        this.H.f421706a = true;
        this.K.m();
        ma6 ma6VarD = this.L.d(this.f165154p.f402234v);
        ja6 ja6VarA = b0.a(this.f165154p);
        ja6VarA.f402230r = UUID.randomUUID().toString();
        ja6VarA.f402219d = ma6VarD.f404806h;
        ja6VarA.f402223h = gt5Var.f400287f;
        ja6VarA.f402227o = null;
        ja6VarA.f402228p = gt5Var;
        ja6VarA.f402232t = this.H.f421706a;
        Iterator it = ja6VarA.f402229q.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            t20 t20Var = (t20) it.next();
            if ("show_tag_list".equals(t20Var.f410410d)) {
                t20Var.f410412f = gt5Var.f400285d;
                break;
            }
        }
        if (!z16) {
            t20 t20Var2 = new t20();
            t20Var2.f410410d = "show_tag_list";
            t20Var2.f410412f = gt5Var.f400285d;
            ja6VarA.f402229q.add(t20Var2);
        }
        l2.q(this, ja6VarA, 10001);
        oh4.a.a(28);
        t tVarDa = ((m) ((v) bv4.n0.c(v.class))).da();
        ja6 ja6Var = this.f165154p;
        tVarDa.a(ja6Var, ma6VarD, ja6Var.f402234v, 4, gt5Var.f400286e + ":" + gt5Var.f400285d);
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI, x94.b
    public void m() {
        TextView textView;
        if (this.V) {
            View view = this.f165194w1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onEnterImmersionModel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onEnterImmersionModel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            this.Z.animate().alpha(1.0f).setDuration(200L).setStartDelay(1800L);
        }
        this.f165146e.animate().alpha(0.1f).setDuration(200L).setStartDelay(1800L);
        if (this.f165154p.f402228p == null || (textView = this.f165186p0) == null) {
            return;
        }
        textView.animate().alpha(0.1f).setDuration(200L).setStartDelay(1800L);
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI, x94.b
    public int n4() {
        return oj.u(this, false) ? o94.a.f317426a + oj.p(this) : o94.a.f317426a;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        ja6 ja6Var;
        ja6 ja6Var2;
        b1.f421620b.b(this, i16, i17, intent);
        if (i16 == 10001) {
            h3 h3VarE = z94.e.e(this);
            if (h3VarE != null && (h3VarE instanceof x94.m)) {
                ((x94.m) h3VarE).r(false);
            }
            if (intent != null && intent.hasExtra("isMute") && (ja6Var2 = this.f165154p) != null) {
                a7(intent.getBooleanExtra("isMute", ja6Var2.f402236x));
            }
            if (intent == null || !intent.hasExtra("MOBILE_CHECK_FLAG") || (ja6Var = this.f165154p) == null) {
                return;
            }
            this.f165154p.f402238z = intent.getIntExtra("MOBILE_CHECK_FLAG", ja6Var.f402238z);
        }
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 28) {
            customfixStatusbar(true);
        }
        super.onCreate(bundle);
        ((gj1.d) ((l) bv4.n0.c(l.class))).ga(hj1.b.f262048c, 885);
        oh4.a.a(13);
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.B1.f165284h.d();
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || this.B1.getVisibility() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        this.B1.b();
        return true;
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        TopStoryCommentFloatDialog topStoryCommentFloatDialog = this.B1;
        topStoryCommentFloatDialog.f165284h.f197543b = null;
        j1.d().s(2906, topStoryCommentFloatDialog);
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        TopStoryCommentFloatDialog topStoryCommentFloatDialog = this.B1;
        topStoryCommentFloatDialog.f165284h.f197543b = topStoryCommentFloatDialog;
        j1.d().a(2906, topStoryCommentFloatDialog);
    }

    @Override // com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI, x94.b
    public void t() {
        TextView textView;
        this.f165146e.animate().cancel();
        View view = this.f165146e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onExitImmersionModel", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "onExitImmersionModel", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if (this.f165154p.f402228p == null || (textView = this.f165186p0) == null) {
            return;
        }
        textView.setAlpha(1.0f);
    }

    public void v() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.D1 < 1000) {
            return;
        }
        this.D1 = jCurrentTimeMillis;
        ji1.h0.a(true, true, true);
        g gVar = this.K.f421713c;
        if (gVar != null) {
            this.f165154p.f402235w = gVar.getControlBar().getmPosition();
            if (this.K.f421713c.getControlBar().getVideoTotalTime() - this.f165154p.f402235w < 2) {
                return;
            }
        }
        Y6(false);
        this.V = true;
        View view = this.f165194w1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f165193v1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!j6()) {
            setRequestedOrientation(0);
        }
        aa4.h hVar = this.Q;
        if (hVar != null && hVar.isShowing()) {
            this.Q.dismiss();
            this.Q = null;
        }
        View view3 = this.Z;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f165147f.setVisibility(8);
        this.f165151m.setVisibility(8);
        this.f165155q.setVisibility(8);
        this.f165159u.setVisibility(0);
        this.f165197y0.notifyDataSetChanged();
        if (j1.u().d().r(y2.USERINFO_TOP_STORY_SHORT_VIDEO_FS_SCROLL_TIPS_INT, 0) == 0) {
            this.K.h();
            View view4 = this.f165191t1;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f165191t1.setOnTouchListener(new r0(this));
            this.f165192u1.setOnClickListener(new s0(this));
        } else {
            View view5 = this.f165191t1;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            a.f(view5, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f165185l1.f433286i = true;
        LinearLayoutManager linearLayoutManager = this.f165160v;
        int i16 = this.f165154p.f402234v;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(0);
        arrayList6.add(Integer.valueOf(i16));
        Collections.reverse(arrayList6);
        a.d(linearLayoutManager, arrayList6.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList6.get(0)).intValue(), ((Integer) arrayList6.get(1)).intValue());
        a.f(linearLayoutManager, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "enterFullScreen", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        getSwipeBackLayout().setEnableGesture(false);
        Y6(true);
        if (oj.u(this, false)) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f165146e.getLayoutParams();
            layoutParams.topMargin = 0;
            layoutParams.leftMargin = is4.a.b(getContext(), 24);
            this.f165146e.setLayoutParams(layoutParams);
        }
    }

    @Override // x94.b
    public boolean v1(int i16) {
        View view = this.f165193v1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "tryToPlayPositionVideo", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "tryToPlayPositionVideo", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f165194w1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "tryToPlayPositionVideo", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "tryToPlayPositionVideo", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m2.j("MicroMsg.TopStory.TopStoryListVideoUI", "tryToPlayPositionVideo %d", Integer.valueOf(i16));
        try {
            if (this.V) {
                if (i16 < (this.f165161w.getItemCount() - this.f165161w.w()) - this.f165161w.x()) {
                    RecyclerView recyclerView = this.f165159u;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList3);
                    a.d(recyclerView, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "tryToPlayPositionVideo", "(I)Z", "Undefined", "smoothScrollToPosition", "(I)V");
                    recyclerView.b1(((Integer) arrayList3.get(0)).intValue());
                    a.f(recyclerView, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI", "tryToPlayPositionVideo", "(I)Z", "Undefined", "smoothScrollToPosition", "(I)V");
                    return true;
                }
                m2.s("MicroMsg.TopStory.TopStoryListVideoUI", "tryToPlayPositionVideo fullScreen, position invalid, pos:%s, itemCount:%s, footer:%s, header:%s", Integer.valueOf(i16), Integer.valueOf(this.f165161w.getItemCount()), Integer.valueOf(this.f165161w.w()), Integer.valueOf(this.f165161w.x()));
            } else {
                if (i16 < (this.f165197y0.getItemCount() - this.f165197y0.w()) - this.f165197y0.x()) {
                    this.f165158t.d(this, i16 + this.f165197y0.x());
                    return true;
                }
                m2.s("MicroMsg.TopStory.TopStoryListVideoUI", "tryToPlayPositionVideo, position invalid, pos:%s, itemCount:%s, footer:%s, header:%s", Integer.valueOf(i16), Integer.valueOf(this.f165197y0.getItemCount()), Integer.valueOf(this.f165197y0.w()), Integer.valueOf(this.f165197y0.x()));
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.TopStory.TopStoryListVideoUI", "tryToPlayPositionVideo Exception:%s", e16.getMessage());
        }
        return false;
    }
}
