package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.plugin.fav.ui.xb;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.vfs.w6;
import dl.d4;
import dl.dq;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.xml.sax.SAXException;
import tw4.o4;
import tw4.t4;
import v80.q2;
import vz1.f4;
import w80.n2;
import wq4.ql0;
import wq4.rl0;
import wq4.s95;
import wq4.zk0;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes13.dex */
public class RecordMsgImageUI extends MMActivity implements mh3.t, io3.g, f4, com.tencent.mm.plugin.fav.ui.g1 {
    public static final /* synthetic */ int K = 0;

    /* renamed from: h */
    public com.tencent.mm.plugin.fav.ui.h1 f146092h;

    /* renamed from: i */
    public MMGestureGallery f146093i;

    /* renamed from: m */
    public e2 f146094m;

    /* renamed from: r */
    public oh3.b2 f146099r;

    /* renamed from: s */
    public com.tencent.mm.ui.widget.dialog.i1 f146100s;

    /* renamed from: u */
    public boolean f146102u;

    /* renamed from: w */
    public xb f146104w;

    /* renamed from: x */
    public w80.g2 f146105x;

    /* renamed from: e */
    public final List f146089e = new LinkedList();

    /* renamed from: f */
    public final List f146090f = new ArrayList();

    /* renamed from: g */
    public final HashMap f146091g = new HashMap();

    /* renamed from: n */
    public int f146095n = 0;

    /* renamed from: o */
    public long f146096o = -1;

    /* renamed from: p */
    public String f146097p = "";

    /* renamed from: q */
    public String f146098q = null;

    /* renamed from: t */
    public final Map f146101t = new HashMap();

    /* renamed from: v */
    public final boolean f146103v = com.tencent.mm.plugin.scanner.j1.f149416c;

    /* renamed from: y */
    public int f146106y = -1;

    /* renamed from: z */
    public int f146107z = -1;
    public boolean A = false;
    public int B = 0;
    public FavVideoView C = null;
    public final AdapterView.OnItemSelectedListener D = new y1(this);
    public final t4 E = new m1(this);
    public final t4 F = new n1(this);
    public final Runnable G = new s1(this);
    public final IListener H = new IListener<RecogQBarOfImageFileResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.record.ui.RecordMsgImageUI.17
        public AnonymousClass17(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            String str = recogQBarOfImageFileResultEvent.f52010g.f212846a;
            f2 f2Var = new f2(null);
            f2Var.f146165a = recogQBarOfImageFileResultEvent;
            RecordMsgImageUI recordMsgImageUI = RecordMsgImageUI.this;
            ((HashMap) recordMsgImageUI.f146101t).put(str, f2Var);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = recordMsgImageUI.f146100s;
            if (i1Var == null || !i1Var.i()) {
                return true;
            }
            recordMsgImageUI.P6(false);
            return true;
        }
    };
    public final hu0.d1 I = new hu0.d1() { // from class: com.tencent.mm.plugin.record.ui.RecordMsgImageUI$$a
        @Override // hu0.d1
        public final void a(int i16, hu0.e1 e1Var) {
            RecordMsgImageUI recordMsgImageUI = this.f146108d;
            m2.j("MicroMsg.ShowImageUI", "CdnMediaListener %s %s %s", Long.valueOf(recordMsgImageUI.f146096o), Integer.valueOf(i16), e1Var.f264901d);
            if (recordMsgImageUI.f146096o == e1Var.f264912o && i16 == 1) {
                Iterator it = recordMsgImageUI.f146089e.iterator();
                while (it.hasNext()) {
                    if (((com.tencent.mm.plugin.fav.ui.gallery.c) it.next()).i().equals(e1Var.f264900c)) {
                        x3.h(recordMsgImageUI.G);
                        return;
                    }
                }
            }
        }
    };

    /* renamed from: J */
    public int f146088J = -1;

    /* renamed from: com.tencent.mm.plugin.record.ui.RecordMsgImageUI$17 */
    public class AnonymousClass17 extends IListener<RecogQBarOfImageFileResultEvent> {
        public AnonymousClass17(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            String str = recogQBarOfImageFileResultEvent.f52010g.f212846a;
            f2 f2Var = new f2(null);
            f2Var.f146165a = recogQBarOfImageFileResultEvent;
            RecordMsgImageUI recordMsgImageUI = RecordMsgImageUI.this;
            ((HashMap) recordMsgImageUI.f146101t).put(str, f2Var);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = recordMsgImageUI.f146100s;
            if (i1Var == null || !i1Var.i()) {
                return true;
            }
            recordMsgImageUI.P6(false);
            return true;
        }
    }

    public void K6() {
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        com.tencent.mm.pluginsdk.model.x1.g(doFavoriteEvent, getIntent().getIntExtra("key_favorite_source_type", 1), N6());
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212569m = 10;
        d4Var.f212565i = this;
        doFavoriteEvent.e();
    }

    @Override // vz1.f4
    public void L0() {
    }

    public final void L6() {
        if (this.f146092h == null || !O6()) {
            finish();
        } else {
            this.f146092h.a(false);
        }
    }

    public com.tencent.mm.plugin.fav.ui.gallery.c M6() {
        return this.f146094m.getItem(this.f146093i.getSelectedItemPosition());
    }

    public final String N6() {
        int selectedItemPosition = this.f146093i.getSelectedItemPosition();
        if (-1 != selectedItemPosition) {
            return oh3.g2.t(this.f146094m.getItem(selectedItemPosition).n(), this.f146097p, this.f146096o, 1);
        }
        m2.s("MicroMsg.ShowImageUI", "error position", null);
        return null;
    }

    public final boolean O6() {
        com.tencent.mm.plugin.fav.ui.gallery.c item = this.f146094m.getItem(this.f146093i.getSelectedItemPosition());
        return item != null && item.k() == 2;
    }

    public final void P6(boolean z16) {
        o4 a2Var;
        t4 t4Var;
        f2 f2Var;
        RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (O6()) {
            arrayList.add(0);
            arrayList2.add(getString(R.string.i29));
            arrayList.add(1);
            arrayList2.add(getString(R.string.hjg));
            arrayList.add(2);
            arrayList2.add(getString(R.string.i89));
            String strN6 = N6();
            boolean z17 = this.f146103v;
            if ((z17 || this.f146102u) && !x8.K0(strN6)) {
                arrayList.add(4);
                arrayList2.add(getString(R.string.b2e));
            }
            arrayList.add(5);
            arrayList2.add(getString(R.string.b2d));
            f2Var = (f2) ((HashMap) this.f146101t).get(strN6);
            if (f2Var == null || (recogQBarOfImageFileResultEvent = f2Var.f146165a) == null) {
                RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
                long jCurrentTimeMillis = System.currentTimeMillis();
                dq dqVar = recogQBarOfImageFileEvent.f52008g;
                dqVar.f212627a = jCurrentTimeMillis;
                dqVar.f212628b = strN6;
                recogQBarOfImageFileEvent.e();
            } else if (!x8.L0(recogQBarOfImageFileResultEvent.f52010g.f212847b)) {
                arrayList.add(3);
                arrayList2.add("");
            }
            if (!x8.K0(strN6)) {
                rg0.j1.i();
                if (rg0.j1.n().f345592b.o() != 0 && z16 && !z17) {
                    this.f146104w.d(strN6);
                }
            }
            a2Var = new z1(this, arrayList, f2Var, arrayList2);
            t4Var = this.E;
        } else {
            if (w6.k(M6().j())) {
                if (M6().b()) {
                    arrayList.add(0);
                    arrayList2.add(getString(R.string.ccw));
                }
                arrayList.add(2);
                arrayList2.add(getString(R.string.i8d));
            }
            a2Var = new a2(this, arrayList, arrayList2);
            t4Var = this.F;
            f2Var = null;
        }
        if (isFinishing()) {
            return;
        }
        if (this.f146100s == null) {
            this.f146100s = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 1, false);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f146100s;
        i1Var.f198461i = a2Var;
        i1Var.f198469q = t4Var;
        i1Var.p(new b2(this, f2Var));
        if (getContext().isFinishing()) {
            return;
        }
        this.f146100s.u();
    }

    @Override // com.tencent.mm.plugin.fav.ui.g1
    public String R5() {
        return this.f146094m.getItem(this.f146093i.getSelectedItemPosition()).i();
    }

    @Override // com.tencent.mm.plugin.fav.ui.g1
    public MultiTouchImageView W() {
        int selectedItemPosition = this.f146093i.getSelectedItemPosition();
        MMGestureGallery mMGestureGallery = this.f146093i;
        View childAt = mMGestureGallery.getChildAt(selectedItemPosition - mMGestureGallery.getFirstVisiblePosition());
        if (childAt == null) {
            m2.j("MicroMsg.ShowImageUI", "getCurView() pos:%s firstPos:%s", Integer.valueOf(selectedItemPosition), Integer.valueOf(this.f146093i.getFirstVisiblePosition()));
            return null;
        }
        if (childAt instanceof MultiTouchImageView) {
            return (MultiTouchImageView) childAt;
        }
        View viewFindViewById = childAt.findViewById(R.id.h9o);
        if (viewFindViewById instanceof MultiTouchImageView) {
            return (MultiTouchImageView) viewFindViewById;
        }
        return null;
    }

    @Override // mh3.t
    public void b1(int i16, mh3.y yVar) {
        int iK = M6().k();
        if (iK == 15 || iK == 4) {
            return;
        }
        Iterator it = this.f146089e.iterator();
        while (it.hasNext()) {
            if (((com.tencent.mm.plugin.fav.ui.gallery.c) it.next()).i().equals(yVar.field_dataId)) {
                x3.h(this.G);
                return;
            }
        }
    }

    @Override // io3.g
    public void c5(Object obj, Object obj2) {
        io3.j jVar = (io3.j) obj2;
        String strN6 = N6();
        int iB = com.tencent.mm.plugin.scanner.j1.b(jVar.f271767a);
        m2.j("MicroMsg.ShowImageUI", "local translate, img %s, result %s, ratio %d", strN6, jVar.f271767a, Integer.valueOf(iB));
        if (((String) obj).equals(strN6) && com.tencent.mm.plugin.scanner.j1.h(iB)) {
            this.f146102u = true;
            GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
            galleryTranslateReportStruct.f55481e = 2L;
            galleryTranslateReportStruct.f55482f = 5L;
            int selectedItemPosition = this.f146093i.getSelectedItemPosition();
            if (-1 != selectedItemPosition) {
                com.tencent.mm.plugin.fav.ui.gallery.c item = this.f146094m.getItem(selectedItemPosition);
                galleryTranslateReportStruct.q(item.f());
                galleryTranslateReportStruct.p(item.e());
            }
            galleryTranslateReportStruct.k();
            P6(false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void dealContentView(View view) {
        oj.i0(oj.b(getWindow(), null), getBodyView());
        ((ViewGroup) getBodyView().getParent()).removeView(getBodyView());
        ((ViewGroup) getWindow().getDecorView()).addView(getBodyView(), 0);
    }

    @Override // vz1.f4
    public void e5() {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putExtra("KEY_VIEW_PIC_CNT", this.B);
        setResult(0, intent);
        super.finish();
    }

    @Override // vz1.f4
    public String getAesKey() {
        int selectedItemPosition = this.f146093i.getSelectedItemPosition();
        if (-1 != selectedItemPosition) {
            return this.f146094m.getItem(selectedItemPosition).e();
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.eae;
    }

    @Override // vz1.f4
    public String o2() {
        return N6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (1001 == i16 && -1 == i17) {
            String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
            String stringExtra2 = intent == null ? null : intent.getStringExtra("custom_send_text");
            if (x8.K0(stringExtra)) {
                return;
            }
            ArrayList arrayListP1 = x8.P1(stringExtra.split(","));
            if (x8.L0(arrayListP1)) {
                m2.s("MicroMsg.ShowImageUI", "want to send record msg, but toUser is null", null);
                return;
            } else {
                rg0.j1.e().j(new q1(this, arrayListP1, stringExtra2, new p1(this, tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null))));
                return;
            }
        }
        if (1 != i16 || -1 != i17) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        String stringExtra3 = intent == null ? null : intent.getStringExtra("Select_Conv_User");
        String stringExtra4 = intent == null ? null : intent.getStringExtra("custom_send_text");
        r1 r1Var = new r1(this, tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null));
        if (x8.K0(stringExtra3)) {
            return;
        }
        ArrayList arrayListP12 = x8.P1(stringExtra3.split(","));
        com.tencent.mm.plugin.fav.ui.gallery.c cVarM6 = M6();
        String strJ = cVarM6.j();
        String strW = cVarM6.w();
        Iterator it = arrayListP12.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            q5.j(getContext(), str, strJ, strW, cVarM6.m(), "", r1Var, cVarM6.t());
            if (!x8.K0(stringExtra4)) {
                ((u5) p53.s1.a()).Fa(str, stringExtra4, nt0.b2.A(str), 0);
            }
        }
        com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.c9u), null, this, null, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws SAXException, IOException {
        ql0 ql0Var;
        List list;
        rn0.q qVarU;
        super.onCreate(bundle);
        hideTitleView();
        if (eo.h.c(19)) {
            getWindow().setFlags(201327616, 201327616);
        } else {
            getWindow().setFlags(1024, 1024);
        }
        this.f146104w = new xb(this, this, this);
        this.f146099r = new oh3.b2();
        this.f146096o = getIntent().getLongExtra("message_id", -1L);
        this.f146097p = getIntent().getStringExtra("message_talker");
        String stringExtra = getIntent().getStringExtra("record_data_id");
        s95 s95VarA = oh3.g2.A(getIntent().getStringExtra("record_xml"));
        i8 i8VarCh = sn0.g0.ch(this.f146097p, this.f146096o);
        this.f146106y = getIntent().getIntExtra("from_scene", 0);
        this.f146107z = getIntent().getIntExtra("chatTypeForAppbrand", -1);
        if (i8VarCh != null && s95VarA == null && (qVarU = rn0.q.u(i8VarCh.X1())) != null) {
            s95VarA = oh3.g2.o(qVarU.f347428g0, stringExtra);
        }
        if (s95VarA == null) {
            m2.s("MicroMsg.ShowImageUI", "get record msg data error, empty", null);
            finish();
            return;
        }
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_MEDIA_FAV_PREVIEW_DATA");
        if (!tl4.m.f365662a.a() || byteArrayExtra == null) {
            ql0Var = null;
        } else {
            try {
                ql0Var = new ql0();
                ql0Var.parseFrom(byteArrayExtra);
            } catch (Throwable th6) {
                m2.n("MicroMsg.ShowImageUI", th6, "parse err", new Object[0]);
            }
        }
        Iterator it = s95VarA.f409735f.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            list = this.f146089e;
            if (!zHasNext) {
                break;
            }
            zk0 zk0Var = (zk0) it.next();
            if (zk0Var.I == 8) {
                ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
                if (!com.tencent.mm.sdk.platformtools.y1.c(vz1.o1.x(zk0Var))) {
                }
            }
            int i16 = zk0Var.I;
            if (i16 == 4) {
                if (ql0Var != null) {
                    LinkedList linkedList = ql0Var.f408379d;
                    if (linkedList.size() > 0) {
                        ((LinkedList) list).add(new com.tencent.mm.plugin.fav.ui.gallery.b((rl0) linkedList.remove(0)));
                        if (zk0Var.T.equals(stringExtra)) {
                            this.f146095n = ((LinkedList) list).size() - 1;
                        }
                    }
                }
            } else if (i16 == 2) {
                ((LinkedList) list).add(new com.tencent.mm.plugin.fav.ui.gallery.a(null, zk0Var));
                if (zk0Var.T.equals(stringExtra)) {
                    this.f146095n = ((LinkedList) list).size() - 1;
                }
            }
        }
        if (list.isEmpty()) {
            m2.s("MicroMsg.ShowImageUI", "get image data error, empty", null);
            finish();
            return;
        }
        MMGestureGallery mMGestureGallery = (MMGestureGallery) findViewById(R.id.ghs);
        this.f146093i = mMGestureGallery;
        this.f146092h = new com.tencent.mm.plugin.fav.ui.h1(mMGestureGallery, this, this);
        this.f146093i.setVerticalFadingEdgeEnabled(false);
        this.f146093i.setHorizontalFadingEdgeEnabled(false);
        e2 e2Var = new e2(this, null);
        this.f146094m = e2Var;
        e2Var.f146158d = list;
        e2Var.f146159e = this.f146096o;
        e2Var.f146160f = this.f146099r;
        this.f146093i.setAdapter((SpinnerAdapter) e2Var);
        this.f146093i.setSelection(this.f146095n);
        this.f146093i.setOnItemSelectedListener(this.D);
        this.f146093i.setSingleClickOverListener(new u1(this));
        this.f146093i.setLongClickOverListener(new v1(this));
        fullScreenNoTitleBar(true);
        setBackBtn(new w1(this));
        ((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).x0(this);
        ((wv.j) ((xv.y) bv4.n0.c(xv.y.class))).aa(this.I);
        this.H.alive();
        n2 n2Var = (n2) bv4.n0.c(n2.class);
        x1 x1Var = new x1(this);
        ((q2) n2Var).getClass();
        this.f146105x = new ScanCodeSheetItemLogic(this, x1Var);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).d1(this);
        ((wv.j) ((xv.y) bv4.n0.c(xv.y.class))).fa(this.I);
        this.f146099r.g();
        Iterator it = ((ArrayList) this.f146090f).iterator();
        while (it.hasNext()) {
            FavVideoView favVideoView = (FavVideoView) it.next();
            if (favVideoView != null) {
                favVideoView.e();
            }
        }
        xb xbVar = this.f146104w;
        if (xbVar != null) {
            xbVar.c();
        }
        com.tencent.mm.plugin.fav.ui.h1 h1Var = this.f146092h;
        if (h1Var != null) {
            h1Var.f95476b = null;
            h1Var.f95475a = null;
            h1Var.f95479e = null;
        }
        this.H.dead();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        L6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ji1.h0.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ji1.h0.a(true, true, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(e45.t0.class);
    }

    @Override // vz1.f4
    public String u3() {
        int selectedItemPosition = this.f146093i.getSelectedItemPosition();
        if (-1 != selectedItemPosition) {
            return this.f146094m.getItem(selectedItemPosition).f();
        }
        return null;
    }
}
