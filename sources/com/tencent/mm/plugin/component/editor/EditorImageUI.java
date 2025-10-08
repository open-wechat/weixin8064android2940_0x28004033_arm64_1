package com.tencent.mm.plugin.component.editor;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import com.tencent.mm.plugin.fav.ui.xb;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.MMGestureGallery;
import dl.dq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import tw4.t4;
import v80.q2;
import vz1.f4;
import w80.g2;
import w80.n2;
import wq4.zk0;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes13.dex */
public class EditorImageUI extends MMActivity implements io3.g, f4, com.tencent.mm.plugin.fav.ui.g1 {

    /* renamed from: y */
    public static final /* synthetic */ int f91056y = 0;

    /* renamed from: e */
    public List f91057e;

    /* renamed from: f */
    public com.tencent.mm.plugin.fav.ui.h1 f91058f;

    /* renamed from: g */
    public MMGestureGallery f91059g;

    /* renamed from: h */
    public m0 f91060h;

    /* renamed from: o */
    public com.tencent.mm.ui.widget.dialog.i1 f91064o;

    /* renamed from: q */
    public boolean f91066q;

    /* renamed from: s */
    public xb f91068s;

    /* renamed from: t */
    public g2 f91069t;

    /* renamed from: i */
    public int f91061i = 0;

    /* renamed from: m */
    public final long f91062m = -1;

    /* renamed from: n */
    public String f91063n = null;

    /* renamed from: p */
    public final Map f91065p = new HashMap();

    /* renamed from: r */
    public final boolean f91067r = com.tencent.mm.plugin.scanner.j1.f149416c;

    /* renamed from: u */
    public final e f91070u = new i0(this);

    /* renamed from: v */
    public final t4 f91071v = new y(this);

    /* renamed from: w */
    public final Runnable f91072w = new c0(this);

    /* renamed from: x */
    public final IListener f91073x = new IListener<RecogQBarOfImageFileResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.component.editor.EditorImageUI.14
        public AnonymousClass14(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            String str = recogQBarOfImageFileResultEvent.f52010g.f212846a;
            n0 n0Var = new n0(null);
            n0Var.f91191a = recogQBarOfImageFileResultEvent;
            EditorImageUI editorImageUI = EditorImageUI.this;
            ((HashMap) editorImageUI.f91065p).put(str, n0Var);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = editorImageUI.f91064o;
            if (i1Var == null || !i1Var.i()) {
                return true;
            }
            editorImageUI.L6(false);
            return true;
        }
    };

    /* renamed from: com.tencent.mm.plugin.component.editor.EditorImageUI$14 */
    public class AnonymousClass14 extends IListener<RecogQBarOfImageFileResultEvent> {
        public AnonymousClass14(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            String str = recogQBarOfImageFileResultEvent.f52010g.f212846a;
            n0 n0Var = new n0(null);
            n0Var.f91191a = recogQBarOfImageFileResultEvent;
            EditorImageUI editorImageUI = EditorImageUI.this;
            ((HashMap) editorImageUI.f91065p).put(str, n0Var);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = editorImageUI.f91064o;
            if (i1Var == null || !i1Var.i()) {
                return true;
            }
            editorImageUI.L6(false);
            return true;
        }
    }

    public final String K6() {
        int selectedItemPosition = this.f91059g.getSelectedItemPosition();
        if (-1 != selectedItemPosition) {
            return ((qp1.c) this.f91060h.getItem(selectedItemPosition)).f338708s;
        }
        m2.s("MicroMsg.Editor.EditorImageUI", "error position", null);
        return null;
    }

    @Override // vz1.f4
    public void L0() {
    }

    public final void L6(boolean z16) {
        RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(0);
        arrayList2.add(getString(R.string.i29));
        arrayList.add(2);
        arrayList2.add(getString(R.string.i89));
        String strK6 = K6();
        boolean z17 = this.f91067r;
        if ((z17 || this.f91066q) && !x8.K0(strK6)) {
            arrayList.add(4);
            arrayList2.add(getString(R.string.b2e));
        }
        arrayList.add(5);
        arrayList2.add(getString(R.string.b2d));
        n0 n0Var = (n0) ((HashMap) this.f91065p).get(strK6);
        if (n0Var == null || (recogQBarOfImageFileResultEvent = n0Var.f91191a) == null) {
            RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
            long jCurrentTimeMillis = System.currentTimeMillis();
            dq dqVar = recogQBarOfImageFileEvent.f52008g;
            dqVar.f212627a = jCurrentTimeMillis;
            dqVar.f212628b = strK6;
            recogQBarOfImageFileEvent.e();
        } else if (!x8.L0(recogQBarOfImageFileResultEvent.f52010g.f212847b)) {
            arrayList.add(3);
            arrayList2.add("");
        }
        if (!isFinishing()) {
            if (this.f91064o == null) {
                this.f91064o = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 1, false);
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f91064o;
            i1Var.f198461i = new j0(this, arrayList, n0Var, arrayList2);
            i1Var.f198469q = this.f91071v;
            i1Var.p(new k0(this));
            if (!getContext().isFinishing()) {
                this.f91064o.u();
            }
        }
        if (x8.K0(strK6)) {
            return;
        }
        rg0.j1.i();
        if (rg0.j1.n().f345592b.o() == 0 || !z16 || z17) {
            return;
        }
        this.f91068s.d(strK6);
    }

    @Override // com.tencent.mm.plugin.fav.ui.g1
    public String R5() {
        return this.f91060h.getItem(this.f91059g.getSelectedItemPosition()).f338697a;
    }

    @Override // com.tencent.mm.plugin.fav.ui.g1
    public MultiTouchImageView W() {
        int selectedItemPosition = this.f91059g.getSelectedItemPosition();
        MMGestureGallery mMGestureGallery = this.f91059g;
        View childAt = mMGestureGallery.getChildAt(selectedItemPosition - mMGestureGallery.getFirstVisiblePosition());
        if (childAt != null) {
            return childAt instanceof MultiTouchImageView ? (MultiTouchImageView) childAt : (MultiTouchImageView) childAt.findViewById(R.id.h9o);
        }
        m2.j("MicroMsg.Editor.EditorImageUI", "getCurView() pos:%s firstPos:%s", Integer.valueOf(selectedItemPosition), Integer.valueOf(this.f91059g.getFirstVisiblePosition()));
        return null;
    }

    @Override // io3.g
    public void c5(Object obj, Object obj2) {
        io3.j jVar = (io3.j) obj2;
        String strK6 = K6();
        int iB = com.tencent.mm.plugin.scanner.j1.b(jVar.f271767a);
        m2.j("MicroMsg.Editor.EditorImageUI", "local translate, img %s, result %s, ratio %d", strK6, jVar.f271767a, Integer.valueOf(iB));
        if (((String) obj).equals(strK6) && com.tencent.mm.plugin.scanner.j1.h(iB)) {
            this.f91066q = true;
            GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
            galleryTranslateReportStruct.f55481e = 2L;
            galleryTranslateReportStruct.f55482f = 5L;
            int selectedItemPosition = this.f91059g.getSelectedItemPosition();
            if (-1 != selectedItemPosition) {
                qp1.c cVar = (qp1.c) this.f91060h.getItem(selectedItemPosition);
                galleryTranslateReportStruct.q(cVar.f338710m.f416107s);
                galleryTranslateReportStruct.p(cVar.f338710m.f416111u);
            }
            galleryTranslateReportStruct.k();
            L6(false);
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

    @Override // vz1.f4
    public String getAesKey() {
        zk0 zk0Var;
        qp1.c cVar = (qp1.c) this.f91059g.getSelectedItem();
        if (cVar == null || (zk0Var = cVar.f338710m) == null) {
            return null;
        }
        return zk0Var.f416111u;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a5h;
    }

    @Override // vz1.f4
    public String o2() {
        return K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (1001 != i16 || -1 != i17) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
        String stringExtra2 = intent == null ? null : intent.getStringExtra("custom_send_text");
        if (x8.K0(stringExtra)) {
            return;
        }
        ArrayList arrayListP1 = x8.P1(stringExtra.split(","));
        if (x8.L0(arrayListP1)) {
            m2.s("MicroMsg.Editor.EditorImageUI", "want to send record msg, but toUser is null", null);
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(new b0(this, arrayListP1, stringExtra2, new z(this, tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null))));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hideTitleView();
        if (eo.h.c(19)) {
            getWindow().setFlags(201327616, 201327616);
        } else {
            getWindow().setFlags(1024, 1024);
        }
        this.f91068s = new xb(this, this, this);
        String stringExtra = getIntent().getStringExtra("key_detail_data_id");
        vp1.d dVarQ = vp1.d.q();
        dVarQ.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = dVarQ.f385312a.iterator();
        while (it.hasNext()) {
            qp1.a aVar = (qp1.a) it.next();
            if (aVar.b() == 2) {
                arrayList.add(aVar);
            }
        }
        this.f91057e = arrayList;
        for (int i16 = 0; i16 < this.f91057e.size(); i16++) {
            if (((qp1.a) this.f91057e.get(i16)).f338697a.equals(stringExtra)) {
                this.f91061i = i16;
            }
        }
        MMGestureGallery mMGestureGallery = (MMGestureGallery) findViewById(R.id.ghs);
        this.f91059g = mMGestureGallery;
        this.f91058f = new com.tencent.mm.plugin.fav.ui.h1(mMGestureGallery, this, this);
        this.f91059g.setVerticalFadingEdgeEnabled(false);
        this.f91059g.setHorizontalFadingEdgeEnabled(false);
        m0 m0Var = new m0(null);
        this.f91060h = m0Var;
        m0Var.f91173d = this.f91057e;
        this.f91059g.setAdapter((SpinnerAdapter) m0Var);
        this.f91059g.setSelection(this.f91061i);
        this.f91059g.setOnItemSelectedListener(new d0(this));
        this.f91059g.setSingleClickOverListener(new e0(this));
        this.f91059g.setLongClickOverListener(new f0(this));
        fullScreenNoTitleBar(true);
        setBackBtn(new g0(this));
        this.f91073x.alive();
        n2 n2Var = (n2) bv4.n0.c(n2.class);
        h0 h0Var = new h0(this);
        ((q2) n2Var).getClass();
        this.f91069t = new ScanCodeSheetItemLogic(this, h0Var);
        f.f91130d.b(this.f91070u);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        f fVar = f.f91130d;
        ((ArrayList) fVar.f91131a).remove(this.f91070u);
        xb xbVar = this.f91068s;
        if (xbVar != null) {
            xbVar.c();
        }
        com.tencent.mm.plugin.fav.ui.h1 h1Var = this.f91058f;
        if (h1Var != null) {
            h1Var.f95476b = null;
            h1Var.f95475a = null;
            h1Var.f95479e = null;
        }
        this.f91073x.dead();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        this.f91058f.a(false);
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

    @Override // vz1.f4
    public String u3() {
        zk0 zk0Var;
        qp1.c cVar = (qp1.c) this.f91059g.getSelectedItem();
        if (cVar == null || (zk0Var = cVar.f338710m) == null) {
            return null;
        }
        return zk0Var.f416107s;
    }
}
