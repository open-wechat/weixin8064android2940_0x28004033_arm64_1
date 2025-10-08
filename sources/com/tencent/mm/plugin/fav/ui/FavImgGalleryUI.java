package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.tools.MMGestureGallery;
import dl.dq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.tl0;
import wq4.zk0;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes13.dex */
public class FavImgGalleryUI extends MMActivity implements AdapterView.OnItemSelectedListener, vz1.g3, io3.g, vz1.f4, g1 {

    /* renamed from: w */
    public static final /* synthetic */ int f94812w = 0;

    /* renamed from: f */
    public MMGestureGallery f94814f;

    /* renamed from: g */
    public r3 f94815g;

    /* renamed from: h */
    public ArrayList f94816h;

    /* renamed from: i */
    public com.tencent.mm.ui.widget.dialog.i1 f94817i;

    /* renamed from: n */
    public h1 f94819n;

    /* renamed from: p */
    public boolean f94821p;

    /* renamed from: r */
    public xb f94823r;

    /* renamed from: s */
    public w80.g2 f94824s;

    /* renamed from: u */
    public long f94826u;

    /* renamed from: e */
    public int f94813e = 0;

    /* renamed from: m */
    public boolean f94818m = true;

    /* renamed from: o */
    public final Map f94820o = new HashMap();

    /* renamed from: q */
    public final boolean f94822q = com.tencent.mm.plugin.scanner.j1.f149416c;

    /* renamed from: t */
    public final tw4.t4 f94825t = new n3(this);

    /* renamed from: v */
    public final IListener f94827v = new IListener<RecogQBarOfImageFileResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.fav.ui.FavImgGalleryUI.13
        public AnonymousClass13(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            String str = recogQBarOfImageFileResultEvent.f52010g.f212846a;
            s3 s3Var = new s3(null);
            s3Var.f95746a = recogQBarOfImageFileResultEvent;
            FavImgGalleryUI favImgGalleryUI = FavImgGalleryUI.this;
            ((HashMap) favImgGalleryUI.f94820o).put(str, s3Var);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = favImgGalleryUI.f94817i;
            if (i1Var == null || !i1Var.i()) {
                return true;
            }
            favImgGalleryUI.L6(false);
            return true;
        }
    };

    /* renamed from: com.tencent.mm.plugin.fav.ui.FavImgGalleryUI$13 */
    public class AnonymousClass13 extends IListener<RecogQBarOfImageFileResultEvent> {
        public AnonymousClass13(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            String str = recogQBarOfImageFileResultEvent.f52010g.f212846a;
            s3 s3Var = new s3(null);
            s3Var.f95746a = recogQBarOfImageFileResultEvent;
            FavImgGalleryUI favImgGalleryUI = FavImgGalleryUI.this;
            ((HashMap) favImgGalleryUI.f94820o).put(str, s3Var);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = favImgGalleryUI.f94817i;
            if (i1Var == null || !i1Var.i()) {
                return true;
            }
            favImgGalleryUI.L6(false);
            return true;
        }
    }

    public final List K6(tl0 tl0Var, String str) {
        LinkedList linkedList;
        List listK6;
        if (tl0Var == null || (linkedList = tl0Var.f410838f) == null) {
            return null;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            if (zk0Var.T.equals(str)) {
                return tl0Var.f410838f;
            }
            if (vz1.o1.c0(zk0Var.I) && (listK6 = K6(zk0Var.f416102p2, str)) != null) {
                return listK6;
            }
        }
        return null;
    }

    @Override // vz1.f4
    public void L0() {
    }

    public final void L6(boolean z16) {
        RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        com.tencent.mm.plugin.fav.ui.gallery.c item = this.f94815g.getItem(this.f94813e);
        if (item != null && item.l() == 0) {
            if (item.b()) {
                arrayList.add(0);
                arrayList2.add(getString(R.string.ccw));
            }
            if (item.c()) {
                arrayList.add(1);
                arrayList2.add(getString(R.string.cbx));
            }
            arrayList.add(2);
            arrayList2.add(getString(R.string.i89));
            String strJ = item.j();
            boolean z17 = this.f94822q;
            if ((z17 || this.f94821p) && !com.tencent.mm.sdk.platformtools.x8.K0(strJ)) {
                arrayList.add(4);
                arrayList2.add(getString(R.string.b2e));
            }
            arrayList.add(5);
            arrayList2.add(getString(R.string.b2d));
            s3 s3Var = (s3) ((HashMap) this.f94820o).get(strJ);
            if (s3Var == null || (recogQBarOfImageFileResultEvent = s3Var.f95746a) == null) {
                RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
                long jCurrentTimeMillis = System.currentTimeMillis();
                dq dqVar = recogQBarOfImageFileEvent.f52008g;
                dqVar.f212627a = jCurrentTimeMillis;
                dqVar.f212628b = strJ;
                recogQBarOfImageFileEvent.e();
            } else {
                com.tencent.mm.pluginsdk.ui.tools.i6 i6Var = com.tencent.mm.pluginsdk.ui.tools.i6.f181266a;
                String strD = i6Var.d(recogQBarOfImageFileResultEvent);
                int iB = i6Var.b(recogQBarOfImageFileResultEvent);
                arrayList.add(3);
                arrayList2.add(((ScanCodeSheetItemLogic) this.f94824s).l(iB, strD));
            }
            if (this.f94817i == null) {
                this.f94817i = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 1, false);
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f94817i;
            i1Var.f198461i = new l3(this, arrayList, s3Var, arrayList2);
            i1Var.f198469q = this.f94825t;
            i1Var.p(new m3(this));
            if (!getContext().isFinishing()) {
                this.f94817i.u();
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strJ)) {
                return;
            }
            rg0.j1.i();
            if (rg0.j1.n().f345592b.o() == 0 || !z16 || z17) {
                return;
            }
            this.f94823r.d(strJ);
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.g1
    public String R5() {
        return this.f94815g.getItem(this.f94814f.getSelectedItemPosition()).i();
    }

    @Override // com.tencent.mm.plugin.fav.ui.g1
    public MultiTouchImageView W() {
        int selectedItemPosition = this.f94814f.getSelectedItemPosition();
        MMGestureGallery mMGestureGallery = this.f94814f;
        View childAt = mMGestureGallery.getChildAt(selectedItemPosition - mMGestureGallery.getFirstVisiblePosition());
        if (childAt != null) {
            return childAt instanceof MultiTouchImageView ? (MultiTouchImageView) childAt : (MultiTouchImageView) childAt.findViewById(R.id.h88);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavImgGalleryUI", "getCurView() pos:%s firstPos:%s", Integer.valueOf(selectedItemPosition), Integer.valueOf(this.f94814f.getFirstVisiblePosition()));
        return null;
    }

    @Override // io3.g
    public void c5(Object obj, Object obj2) {
        io3.j jVar = (io3.j) obj2;
        String strO2 = o2();
        int iB = com.tencent.mm.plugin.scanner.j1.b(jVar.f271767a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavImgGalleryUI", "local translate, img %s, result %s, ratio %d", strO2, jVar.f271767a, Integer.valueOf(iB));
        if (((String) obj).equals(strO2) && com.tencent.mm.plugin.scanner.j1.h(iB)) {
            this.f94821p = true;
            L6(false);
        }
    }

    @Override // vz1.f4
    public void e5() {
    }

    @Override // vz1.f4
    public String getAesKey() {
        com.tencent.mm.plugin.fav.ui.gallery.c item = this.f94815g.getItem(this.f94813e);
        if (item == null) {
            return null;
        }
        return item.e();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ab9;
    }

    @Override // vz1.f4
    public String o2() {
        com.tencent.mm.plugin.fav.ui.gallery.c item = this.f94815g.getItem(this.f94813e);
        return item == null ? "" : item.j();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (1 == i16) {
            if (-1 != i17) {
                return;
            }
            com.tencent.mm.plugin.fav.ui.gallery.c item = this.f94815g.getItem(this.f94813e);
            if (item == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavImgGalleryUI", "dataItem is null.", null);
                return;
            } else if (item.a(new vz1.l2())) {
                tw4.e1.S(getContext(), getString(R.string.e));
                return;
            } else {
                q5.f(getContext(), intent.getStringExtra("Select_Conv_User"), item.p(), item.n(), new g3(this, tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null)));
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i16;
        super.onCreate(bundle);
        hideTitleView();
        if (eo.h.c(19)) {
            getWindow().setFlags(201327616, 201327616);
        } else {
            getWindow().setFlags(1024, 1024);
        }
        this.f94823r = new xb(this, this, this);
        this.f94818m = getIntent().getBooleanExtra("show_share", true);
        MMGestureGallery mMGestureGallery = (MMGestureGallery) findViewById(R.id.ghs);
        this.f94814f = mMGestureGallery;
        this.f94819n = new h1(mMGestureGallery, this, this);
        int i17 = 0;
        this.f94814f.setVerticalFadingEdgeEnabled(false);
        this.f94814f.setHorizontalFadingEdgeEnabled(false);
        this.f94814f.setOnItemSelectedListener(this);
        this.f94814f.setSingleClickOverListener(new h3(this));
        if (this.f94818m) {
            this.f94814f.setLongClickOverListener(new i3(this));
        }
        fullScreenNoTitleBar(true);
        this.f94816h = new ArrayList();
        r3 r3Var = new r3(this, null);
        this.f94815g = r3Var;
        this.f94814f.setAdapter((SpinnerAdapter) r3Var);
        this.f94826u = getIntent().getLongExtra("key_detail_info_id", -1L);
        String stringExtra = getIntent().getStringExtra("key_detail_data_id");
        boolean booleanExtra = getIntent().getBooleanExtra("fav_open_from_wnnote", false);
        String stringExtra2 = getIntent().getStringExtra("fav_note_xml");
        ArrayList arrayList = new ArrayList();
        vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(this.f94826u);
        Object[] objArr = new Object[2];
        objArr[0] = Long.valueOf(this.f94826u);
        objArr[1] = Boolean.valueOf(d2VarV != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavImgGalleryUI", "show one fav info, local id is %d, get from db ok ? %B", objArr);
        if (booleanExtra && !com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            d2VarV = vz1.o1.A(stringExtra2, 18);
        }
        if (d2VarV != null) {
            arrayList.add(d2VarV);
        }
        this.f94816h.clear();
        List listK6 = arrayList.size() == 1 ? K6(((vz1.d2) arrayList.get(0)).field_favProto, stringExtra) : null;
        int size = arrayList.size();
        int size2 = -1;
        int i18 = 0;
        while (i18 < size) {
            vz1.d2 d2Var = (vz1.d2) arrayList.get(i18);
            if (listK6 == null) {
                listK6 = d2Var.field_favProto.f410838f;
            }
            int size3 = listK6.size();
            for (int i19 = i17; i19 < size3; i19++) {
                zk0 zk0Var = (zk0) listK6.get(i19);
                if ((zk0Var.I != 8 || com.tencent.mm.sdk.platformtools.y1.c(vz1.o1.x(zk0Var))) && ((i16 = zk0Var.I) == 2 || i16 == 8)) {
                    this.f94816h.add(new com.tencent.mm.plugin.fav.ui.gallery.a(d2Var, zk0Var));
                    if (stringExtra != null && stringExtra.equals(zk0Var.T)) {
                        size2 = this.f94816h.size() - 1;
                    }
                }
            }
            if (stringExtra == null && d2Var.field_localId == this.f94826u) {
                size2 = this.f94816h.size() - 1;
            }
            i18++;
            i17 = 0;
        }
        getIntent().removeExtra("key_detail_info_id");
        getIntent().removeExtra("key_detail_data_id");
        this.f94815g.notifyDataSetChanged();
        this.f94814f.post(new e3(this, size2));
        setBackBtn(new j3(this));
        w80.n2 n2Var = (w80.n2) bv4.n0.c(w80.n2.class);
        k3 k3Var = new k3(this);
        ((v80.q2) n2Var).getClass();
        this.f94824s = new ScanCodeSheetItemLogic(this, k3Var);
        this.f94827v.alive();
        setResult(0, getIntent());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        getIntent().putExtra("key_activity_browse_time", getActivityBrowseTimeMs());
        this.f94827v.dead();
        h1 h1Var = this.f94819n;
        if (h1Var != null) {
            h1Var.f95476b = null;
            h1Var.f95475a = null;
            h1Var.f95479e = null;
        }
        xb xbVar = this.f94823r;
        if (xbVar != null) {
            xbVar.c();
        }
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavImgGalleryUI", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        this.f94813e = i16;
        if (view instanceof MultiTouchImageView) {
            ((MultiTouchImageView) view).i();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavImgGalleryUI", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        this.f94819n.a(true);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ma().y0(this);
        ji1.h0.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ma().C1(this);
        ji1.h0.a(true, true, true);
    }

    @Override // vz1.g3
    public void r5(vz1.s1 s1Var) {
        if (s1Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavImgGalleryUI", "on cdn status changed, status:%d", Integer.valueOf(s1Var.field_status));
            com.tencent.mm.plugin.fav.ui.gallery.c item = this.f94815g.getItem(this.f94813e);
            if (item != null) {
                String str = s1Var.field_dataId;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str == null) {
                    str = "";
                }
                if (str.equals(item.i())) {
                    com.tencent.mm.sdk.platformtools.x3.h(new f3(this, s1Var));
                }
            }
        }
    }

    @Override // vz1.f4
    public String u3() {
        com.tencent.mm.plugin.fav.ui.gallery.c item = this.f94815g.getItem(this.f94813e);
        if (item == null) {
            return null;
        }
        return item.f();
    }
}
