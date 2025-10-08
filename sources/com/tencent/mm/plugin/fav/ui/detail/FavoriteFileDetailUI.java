package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;
import com.tencent.mm.pluginsdk.ui.tools.i8;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import gf5.vc0;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import tw4.t4;
import vj.j8;
import vz1.g3;
import vz1.g4;
import vz1.s3;
import vz1.w2;
import vz1.x2;
import vz1.x3;
import vz1.y2;
import wq4.cl0;
import wq4.tl0;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class FavoriteFileDetailUI extends BaseFavDetailReportUI implements g3, ht4.o0 {

    /* renamed from: l1 */
    public static final /* synthetic */ int f95022l1 = 0;

    /* renamed from: y0 */
    public static final long f95023y0 = ho.c.j();
    public TextView B;
    public ImageView C;
    public TextView D;
    public q3 E;
    public vz1.d2 F;
    public zk0 G;
    public String M;
    public long N;
    public String P;
    public AbsHandOffFile T;
    public t02.a U;
    public y02.a V;
    public int X;
    public int Y;

    /* renamed from: n */
    public Button f95025n;

    /* renamed from: o */
    public Button f95026o;

    /* renamed from: p */
    public Button f95027p;

    /* renamed from: q */
    public MMImageView f95029q;

    /* renamed from: r */
    public TextView f95030r;

    /* renamed from: s */
    public TextView f95031s;

    /* renamed from: t */
    public TextView f95032t;

    /* renamed from: u */
    public TextView f95033u;

    /* renamed from: v */
    public TextView f95034v;

    /* renamed from: w */
    public ProgressBar f95035w;

    /* renamed from: x */
    public TextView f95036x;

    /* renamed from: y */
    public View f95038y;

    /* renamed from: z */
    public View f95039z;
    public w3 A = null;
    public boolean H = false;
    public final vz1.l2 I = new vz1.l2();

    /* renamed from: J */
    public boolean f95024J = false;
    public boolean K = false;
    public boolean L = true;
    public boolean Q = false;
    public boolean R = false;
    public boolean S = false;
    public o55.r W = null;
    public final t4 Z = new d0(this);

    /* renamed from: p0 */
    public final View.OnTouchListener f95028p0 = new e(this);

    /* renamed from: x0 */
    public final View.OnLongClickListener f95037x0 = new f(this);

    public static void O6(FavoriteFileDetailUI favoriteFileDetailUI, String str) {
        favoriteFileDetailUI.f95016h.f387317k++;
        vc0 vc0Var = vc0.TingScene_Fav;
        zk0 zk0Var = favoriteFileDetailUI.G;
        r4 r4Var = vz1.o1.f387406a;
        ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
        if (vz1.o1.l0(vc0Var, zk0Var, vz1.o1.x(zk0Var))) {
            return;
        }
        x3 x3Var = (x3) bv4.n0.c(x3.class);
        String str2 = favoriteFileDetailUI.G.K;
        ((b12.z) x3Var).getClass();
        ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).fa(favoriteFileDetailUI, str, str2, 2);
    }

    public static void P6(FavoriteFileDetailUI favoriteFileDetailUI) throws NoSuchAlgorithmException {
        m2.j("MicroMsg.FavoriteFileDetailUI", "click item favid %d, localid %d, itemstatus %d", Integer.valueOf(favoriteFileDetailUI.F.field_id), Long.valueOf(favoriteFileDetailUI.F.field_localId), Integer.valueOf(favoriteFileDetailUI.F.field_itemStatus));
        if (!eo.i.b()) {
            tw4.e1.i(favoriteFileDetailUI.getContext(), R.string.cbp, R.string.c__);
            return;
        }
        if (favoriteFileDetailUI.F.S0() || x8.K0(favoriteFileDetailUI.G.f416107s)) {
            vz1.o1.u0(favoriteFileDetailUI.F, true);
        } else if (favoriteFileDetailUI.K) {
            favoriteFileDetailUI.F.field_itemStatus = 7;
            vz1.o1.q0(favoriteFileDetailUI.G, true, 18, -1L);
        } else {
            vz1.o1.p0(favoriteFileDetailUI.F, favoriteFileDetailUI.G, true);
        }
        favoriteFileDetailUI.S6();
    }

    public static boolean W6(zk0 zk0Var) throws NoSuchAlgorithmException {
        if (zk0Var == null) {
            return false;
        }
        String str = zk0Var.K;
        if (str != null && str.equalsIgnoreCase("apk")) {
            return true;
        }
        ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
        String strX = vz1.o1.x(zk0Var);
        if (strX != null && strX.matches(".*\\.apk(.1)*")) {
            return true;
        }
        String str2 = zk0Var.f416077d;
        return str2 != null && str2.matches(".*\\.apk(.1)*");
    }

    @Override // com.tencent.mm.ui.MMActivity
    /* renamed from: Q6 */
    public MMActivity getContext() {
        return (MMActivity) super.getContext();
    }

    public final int R6() {
        cl0 cl0Var;
        cl0 cl0Var2;
        zk0 zk0Var = this.G;
        if (zk0Var == null) {
            m2.s("MicroMsg.FavoriteFileDetailUI", "get type but data item is null", null);
            return 8;
        }
        int i16 = zk0Var.I;
        if (i16 != 0) {
            return i16 == 15 ? (zk0Var == null || (cl0Var = zk0Var.F1) == null || (x8.K0(cl0Var.f396531d) && x8.K0(this.G.F1.f396534g))) ? 4 : 15 : i16;
        }
        m2.s("MicroMsg.FavoriteFileDetailUI", "get data type, but data item type is 0, info type %d", Integer.valueOf(this.F.field_type));
        int i17 = this.F.field_type;
        if (4 == i17) {
            return 4;
        }
        if (16 != i17) {
            return 8;
        }
        zk0 zk0Var2 = this.G;
        return (zk0Var2 == null || (cl0Var2 = zk0Var2.F1) == null || (x8.K0(cl0Var2.f396531d) && x8.K0(this.G.F1.f396534g))) ? 4 : 15;
    }

    public final void S6() {
        int i16;
        int i17;
        this.f95027p.setVisibility(8);
        this.f95025n.setVisibility(8);
        this.f95026o.setVisibility(8);
        this.f95032t.setVisibility(8);
        View view = this.f95038y;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        int i18 = 0;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initDownloadingStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initDownloadingStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        vz1.s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(this.G.T);
        if (s1VarB8 != null) {
            int iE0 = (int) s1VarB8.E0();
            int i19 = s1VarB8.field_offset;
            i16 = s1VarB8.field_totalLen;
            i18 = i19;
            i17 = iE0;
        } else {
            i16 = (int) this.G.R;
            i17 = 0;
        }
        if (this.F.V0() && x8.K0(this.G.f416107s)) {
            this.E.post(new l(this, i17, getString(R.string.cdv, vz1.o1.L(i18), vz1.o1.L(i16))));
        } else {
            this.E.post(new l(this, i17, getString(R.string.ca2, vz1.o1.L(i18), vz1.o1.L(i16))));
        }
    }

    public final void T6() {
        this.f95029q.setVisibility(8);
        this.f95030r.setVisibility(8);
        this.f95027p.setVisibility(8);
        this.f95025n.setVisibility(8);
        this.f95026o.setVisibility(8);
        View view = this.f95038y;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initOutOfDateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initOutOfDateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f95032t.setVisibility(8);
        this.C.setVisibility(0);
        this.D.setVisibility(0);
        if (this.G.I == 4) {
            this.f95032t.setGravity(17);
            this.f95032t.setText(R.string.cbv);
            return;
        }
        this.f95032t.setGravity(17);
        this.f95032t.setText(R.string.cbu);
        if (this.G.O1 == 2) {
            this.D.setText(R.string.c_o);
        } else {
            this.D.setText(R.string.c_p);
        }
    }

    public final void U6(boolean z16) throws NoSuchAlgorithmException, ClassNotFoundException {
        cl0 cl0Var;
        boolean zD0 = vz1.o1.d0(this.G);
        m2.j("MicroMsg.FavoriteFileDetailUI", "init status, info type %d, exist:%B path:%s", Integer.valueOf(this.F.field_itemStatus), Boolean.valueOf(zD0), vz1.o1.x(this.G));
        if (this.G.O1 != 0) {
            T6();
            return;
        }
        if (!this.F.P0() && !zD0 && x8.K0(this.G.f416107s)) {
            vz1.d2 d2Var = this.F;
            if (d2Var.field_itemStatus == 8) {
                if (!x8.K0(this.G.f416107s)) {
                    V6();
                    if (z16) {
                        tw4.e1.S(getContext(), getString(R.string.brf));
                        return;
                    }
                    return;
                }
                T6();
                if (z16) {
                    int iR6 = R6();
                    tw4.e1.S(getContext(), getString((4 == iR6 || 15 == iR6) ? R.string.ccc : R.string.cc7));
                    return;
                }
                return;
            }
            if (d2Var.S0()) {
                V6();
                if (z16) {
                    tw4.e1.S(getContext(), getString(R.string.c_9));
                    return;
                }
                return;
            }
            if (this.F.Q0() || this.F.V0()) {
                S6();
                return;
            } else {
                m2.s("MicroMsg.FavoriteFileDetailUI", "other status, not done, downloading, uploading, downloadfail, uploadfail", null);
                V6();
                return;
            }
        }
        if (!zD0) {
            if (x8.K0(this.G.f416107s)) {
                T6();
                return;
            } else {
                m2.s("MicroMsg.FavoriteFileDetailUI", "? info is done, source file not exist, cdn data url is not null", null);
                V6();
                return;
            }
        }
        if (R6() == 15 && (cl0Var = this.G.F1) != null && !x8.K0(cl0Var.f396531d) && !x8.K0(this.G.F1.f396534g)) {
            this.R = true;
            this.f95029q.setVisibility(8);
            View view = this.f95038y;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f95027p.setVisibility(8);
            this.f95025n.setVisibility(8);
            this.f95026o.setVisibility(8);
            this.f95032t.setVisibility(8);
            String strX = vz1.o1.x(this.G);
            eo.k.b();
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.oy7);
            this.A = i8.a(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            viewGroup.addView((View) this.A, 0, layoutParams);
            this.A.setVideoCallback(new h(this));
            eo.k.b();
            if (strX != null) {
                this.A.stop();
                this.A.setVideoPath(strX);
            }
            eo.k.b();
            iv0.m.j();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11444, 4);
        }
        if (R6() == 15 || R6() == 4) {
            if (!this.R) {
                View view2 = this.f95038y;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f95027p.setVisibility(8);
                this.f95025n.setVisibility(8);
                this.f95026o.setVisibility(0);
                this.f95026o.setText(R.string.cb9);
                this.f95032t.setVisibility(8);
                X6();
            }
            rg0.j1.e().j(new i(this));
        } else {
            if (vz1.o1.d0(this.G) && com.tencent.mm.sdk.platformtools.y1.c(vz1.o1.x(this.G))) {
                View view3 = this.f95038y;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f95027p.setVisibility(8);
                this.f95025n.setVisibility(0);
                this.f95026o.setVisibility(8);
                this.f95032t.setVisibility(8);
                this.f95025n.setOnClickListener(new j(this));
            } else {
                View view4 = this.f95038y;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initOpenFileStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f95027p.setVisibility(8);
                if (x8.K0(this.G.A)) {
                    this.f95025n.setVisibility(8);
                } else {
                    this.f95025n.setVisibility(0);
                }
                this.f95026o.setVisibility(0);
                this.f95016h.f387316j = true;
                if (W6(this.G)) {
                    this.f95033u.setVisibility(0);
                    this.f95034v.setVisibility(0);
                    this.f95026o.setVisibility(8);
                    this.f95032t.setVisibility(8);
                } else if (this.H) {
                    this.f95026o.setText(R.string.x2);
                    this.f95032t.setVisibility(8);
                } else {
                    this.f95032t.setVisibility(0);
                }
            }
        }
        if (this.T.getFileStatus() != 1) {
            this.T.setFileStatus(1);
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(this.T);
        }
        int intExtra = getIntent().getIntExtra("key_detail_open_way", 0);
        if (this.H) {
            this.f95026o.performClick();
            return;
        }
        if (intExtra == 1) {
            vl0 vl0Var = new vl0();
            vl0Var.f412611m = 2;
            ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(getContext(), this.F, vl0Var);
            return;
        }
        if (intExtra == 2) {
            vl0 vl0Var2 = new vl0();
            vl0Var2.f412611m = 2;
            zk0 zk0Var = this.G;
            if (zk0Var.I != 8 || !x8.D0(zk0Var.T, this.P)) {
                ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(getContext(), this.F, vl0Var2);
                return;
            }
            vz1.d2 d2VarClone = this.F.clone();
            d2VarClone.field_type = 8;
            d2VarClone.f387299u1 = true;
            d2VarClone.f387300v1 = this.F;
            d2VarClone.f387301w1 = this.F.field_localId + "_" + this.P;
            d2VarClone.f387302x1 = this.P;
            tl0 tl0VarA = xz1.c.a(this.F.field_favProto);
            d2VarClone.field_favProto = tl0VarA;
            tl0VarA.f410838f = new LinkedList();
            d2VarClone.field_favProto.f410838f.add(this.G);
            d2VarClone.field_favProto.p(this.G.f416077d);
            ((b12.i) ((s3) bv4.n0.c(s3.class))).aa(getContext(), d2VarClone, vl0Var2);
        }
    }

    public final void V6() {
        View view = this.f95038y;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initWaitDownloadStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/detail/FavoriteFileDetailUI", "initWaitDownloadStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f95026o.setVisibility(8);
        if (x8.K0(this.G.A)) {
            this.f95025n.setVisibility(8);
        } else {
            this.f95025n.setVisibility(0);
        }
        this.f95027p.setVisibility(0);
        vz1.s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(this.G.T);
        if (s1VarB8 == null || s1VarB8.field_offset <= 0) {
            this.f95027p.setText(this.F.S0() ? R.string.cbb : R.string.dt0);
        } else {
            this.f95027p.setText(this.F.S0() ? R.string.cba : R.string.cb_);
        }
        this.f95032t.setVisibility(8);
    }

    public final void X6() throws ClassNotFoundException {
        if (this.Q) {
            return;
        }
        this.f95016h.f387317k++;
        this.Q = true;
        Intent intent = new Intent();
        intent.putExtra("key_detail_info_id", this.N);
        intent.putExtra("key_detail_fav_path", vz1.o1.x(this.G));
        intent.putExtra("key_detail_fav_thumb_path", vz1.o1.U(this.G));
        intent.putExtra("key_detail_fav_video_duration", this.G.f416120y);
        intent.putExtra("key_detail_statExtStr", this.G.I1);
        intent.putExtra("key_detail_msg_uuid", this.G.f416086h2);
        vz1.o1.C0(this, ".ui.detail.FavoriteVideoPlayUI", intent, null);
        finish();
    }

    public final void Y6() {
        LinkedList<zk0> linkedList;
        String stringExtra = getIntent().getStringExtra("key_detail_data_id");
        this.P = stringExtra;
        vz1.d2 itemInfo = this.F;
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        kotlin.jvm.internal.o.g(itemInfo, "itemInfo");
        tl0 tl0Var = itemInfo.field_favProto;
        if (tl0Var == null || (linkedList = tl0Var.f410838f) == null) {
            zk0VarA = null;
        } else {
            for (zk0 zk0VarA : linkedList) {
                if (kotlin.jvm.internal.o.b(zk0VarA.T, stringExtra) || (zk0VarA.I == 17 && (zk0VarA = vz1.q1.f387428a.a(zk0VarA.f416102p2, stringExtra)) != null)) {
                    break;
                }
            }
            zk0VarA = null;
        }
        this.G = zk0VarA;
        if (zk0VarA == null) {
            this.G = vz1.o1.G(this.F);
        }
        if (this.G != null) {
            this.H = ((pa0.f2) ((j8) bv4.n0.c(j8.class))).da(this.G.K);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        t02.a aVar = this.U;
        if (aVar != null) {
            aVar.w1();
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aca;
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        ((b12.z) ((x3) bv4.n0.c(x3.class))).getClass();
        ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.f.h(this, i16, i17, intent, true, R.string.h_1, R.string.h_2, 2);
        if (i17 == -1 && i16 == 1) {
            String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
            String stringExtra2 = intent == null ? null : intent.getStringExtra("custom_send_text");
            r3 r3VarP = tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null);
            R6();
            k kVar = new k(this, r3VarP);
            int iR6 = R6();
            if (x8.K0(stringExtra)) {
                return;
            }
            Iterator it = x8.P1(stringExtra.split(",")).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (iR6 == 4 || iR6 == 15) {
                    q5.k(getContext(), str, this.G, kVar);
                    boolean zE4 = d3.E4(str);
                    y2.c(zE4 ? w2.Chatroom : w2.Chat, this.F, x2.Full, zE4 ? nt0.s1.o(str) : 0);
                } else {
                    q5.f(getContext(), str, this.F, this.G, kVar);
                }
                if (!x8.K0(stringExtra2)) {
                    ((u5) p53.s1.a()).Fa(str, stringExtra2, nt0.b2.A(str), 0);
                }
            }
            com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.c9u), null, this, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x035c  */
    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r13) throws android.content.res.Resources.NotFoundException, java.security.NoSuchAlgorithmException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 1276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.detail.FavoriteFileDetailUI.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        contextMenu.add(0, 0, 0, getString(R.string.sr));
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        setResult(0, getIntent().putExtra("key_activity_browse_time", getActivityBrowseTimeMs()));
        w3 w3Var = this.A;
        if (w3Var != null) {
            w3Var.setVideoCallback(null);
            this.A.stop();
            this.A.onDetach();
        }
        t02.a aVar = this.U;
        if (aVar != null) {
            aVar.r2();
        }
        y02.a aVar2 = this.V;
        if (aVar2 != null) {
            aVar2.getClass();
        }
        if (this.T != null) {
            ((mx2.i) bv4.n0.c(mx2.i.class)).j8(this.T);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        t02.a aVar;
        y02.a aVar2;
        m2.j("MicroMsg.FavoriteFileDetailUI", "onKeyDown keyCode %d", Integer.valueOf(i16));
        if (i16 == 4 && (aVar2 = this.V) != null && aVar2.U(2, false)) {
            return true;
        }
        if (i16 == 4 && (aVar = this.U) != null && aVar.p2(2)) {
            return true;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        m2.j("MicroMsg.FavoriteFileDetailUI", "on favitem change, notifyId:%s, curId:%d", str, Long.valueOf(this.F.field_localId));
        vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().v(this.F.field_localId);
        if (d2VarV == null && !this.K) {
            m2.s("MicroMsg.FavoriteFileDetailUI", "error, on notify change, cannot find info", null);
            finish();
            return;
        }
        if (!this.K) {
            this.F = d2VarV;
        }
        Y6();
        vz1.s1 s1VarB8 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(this.G.T);
        boolean z16 = false;
        if (s1VarB8 != null) {
            int i16 = s1VarB8.field_status;
            if (i16 == 1) {
                z16 = true;
            } else if (this.G.I != 8 && !this.S) {
                if (i16 == 4 && ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().B8(this.G.T).field_extFlag != 0) {
                    vz1.o1.p0(this.F, this.G, true);
                    this.S = true;
                }
                m2.j("MicroMsg.FavoriteFileDetailUI", "FavoriteFileDetail download, check retry, return %B", Boolean.valueOf(this.S));
                z16 = this.S;
            }
        }
        if (z16) {
            return;
        }
        this.E.post(new m(this));
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((ht4.q0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta()).remove(this);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().y0(this);
        w3 w3Var = this.A;
        if (w3Var != null) {
            w3Var.stop();
        }
        t02.a aVar = this.U;
        if (aVar != null) {
            aVar.F1();
        }
        y02.a aVar2 = this.V;
        if (aVar2 != null) {
            aVar2.A();
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((ht4.q0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta()).add(this);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().C1(this);
        w3 w3Var = this.A;
        if (w3Var != null) {
            w3Var.start();
        }
        t02.a aVar = this.U;
        if (aVar != null) {
            aVar.E1();
        }
        y02.a aVar2 = this.V;
        if (aVar2 != null) {
            aVar2.z();
        }
    }

    @Override // vz1.g3
    public void r5(vz1.s1 s1Var) {
        String str;
        if (s1Var == null || (str = s1Var.field_dataId) == null) {
            m2.s("MicroMsg.FavoriteFileDetailUI", "on cdn status changed, item is null", null);
            return;
        }
        if (str.equals(this.G.T)) {
            if (this.F.V0() && x8.K0(this.G.f416107s)) {
                this.E.post(new l(this, s1Var.E0(), getString(R.string.cdv, vz1.o1.L(s1Var.field_offset), vz1.o1.L(s1Var.field_totalLen))));
                return;
            }
            this.E.post(new l(this, s1Var.E0(), getString(R.string.ca2, vz1.o1.L(s1Var.field_offset), vz1.o1.L(s1Var.field_totalLen))));
            if (this.K && w6.k(s1Var.field_path)) {
                this.F.field_itemStatus = 10;
                onNotifyChange("", null);
            }
        }
    }
}
