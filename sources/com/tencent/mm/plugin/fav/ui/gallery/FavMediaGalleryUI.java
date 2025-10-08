package com.tencent.mm.plugin.fav.ui.gallery;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.plugin.fav.ui.xb;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import dl.dq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import tw4.t4;
import v80.z1;
import vz1.f4;
import vz1.g3;
import vz1.g4;
import vz1.l2;
import vz1.s1;
import w80.c2;
import wq4.vl0;

@tw4.a(3)
/* loaded from: classes13.dex */
public class FavMediaGalleryUI extends MMActivity implements AdapterView.OnItemSelectedListener, g3, io3.g, f4, com.tencent.mm.plugin.fav.ui.g1 {
    public static final /* synthetic */ int D = 0;
    public long B;

    /* renamed from: g, reason: collision with root package name */
    public MMGestureGallery f95311g;

    /* renamed from: h, reason: collision with root package name */
    public q f95312h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f95313i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f95314m;

    /* renamed from: t, reason: collision with root package name */
    public boolean f95321t;

    /* renamed from: v, reason: collision with root package name */
    public xb f95323v;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.plugin.fav.ui.h1 f95325x;

    /* renamed from: e, reason: collision with root package name */
    public int f95309e = 0;

    /* renamed from: f, reason: collision with root package name */
    public FavVideoView f95310f = null;

    /* renamed from: n, reason: collision with root package name */
    public boolean f95315n = true;

    /* renamed from: o, reason: collision with root package name */
    public final List f95316o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f95317p = new HashMap();

    /* renamed from: q, reason: collision with root package name */
    public boolean f95318q = false;

    /* renamed from: r, reason: collision with root package name */
    public int f95319r = 0;

    /* renamed from: s, reason: collision with root package name */
    public final vl0 f95320s = new vl0();

    /* renamed from: u, reason: collision with root package name */
    public final boolean f95322u = com.tencent.mm.plugin.scanner.j1.f149416c;

    /* renamed from: w, reason: collision with root package name */
    public final Map f95324w = new HashMap();

    /* renamed from: y, reason: collision with root package name */
    public boolean f95326y = false;

    /* renamed from: z, reason: collision with root package name */
    public int f95327z = 0;
    public final t4 A = new l(this);
    public final IListener C = new IListener<RecogQBarOfImageFileResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.fav.ui.gallery.FavMediaGalleryUI.13
        {
            this.__eventId = 812146647;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
            String str = recogQBarOfImageFileResultEvent.f52010g.f212846a;
            FavMediaGalleryUI favMediaGalleryUI = FavMediaGalleryUI.this;
            ((HashMap) favMediaGalleryUI.f95324w).put(str, recogQBarOfImageFileResultEvent);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = favMediaGalleryUI.f95314m;
            if (i1Var == null || !i1Var.i()) {
                return true;
            }
            favMediaGalleryUI.M6(false);
            return true;
        }
    };

    public final void K6() {
        if (this.f95325x == null || !L6()) {
            finish();
        } else {
            this.f95325x.a(true);
        }
    }

    @Override // vz1.f4
    public void L0() {
    }

    public final boolean L6() {
        c cVarC = this.f95312h.getItem(this.f95309e);
        return cVarC != null && cVarC.k() == 2;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public final void M6(boolean z16) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c cVarC = this.f95312h.getItem(this.f95309e);
        if (cVarC == null) {
            return;
        }
        if (cVarC.l() != 0) {
            m2.j("MicroMsg.FavMediaGalleryUI", "showMenu, illegalType", null);
        } else if (cVarC.k() == 2) {
            if (cVarC.b()) {
                arrayList.add(0);
                arrayList2.add(getString(R.string.ccw));
            }
            if (cVarC.c()) {
                arrayList.add(1);
                arrayList2.add(getString(R.string.cbx));
            }
            arrayList.add(2);
            arrayList2.add(getString(R.string.ccr));
            String strJ = cVarC.j();
            RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) ((HashMap) this.f95324w).get(strJ);
            if (recogQBarOfImageFileResultEvent != null) {
                i6 i6Var = i6.f181266a;
                String strD = i6Var.d(recogQBarOfImageFileResultEvent);
                arrayList.add(3);
                int iB = i6Var.b(recogQBarOfImageFileResultEvent);
                ((z1) ((c2) bv4.n0.c(c2.class))).getClass();
                if (com.tencent.mm.plugin.scanner.y0.o(iB, strD)) {
                    arrayList2.add(getString(R.string.f47148cc4));
                } else {
                    ((z1) ((c2) bv4.n0.c(c2.class))).getClass();
                    if (com.tencent.mm.plugin.scanner.y0.d(iB, strD)) {
                        arrayList2.add(getString(R.string.f47146cc2));
                    } else {
                        arrayList2.add(getString(R.string.f47147cc3));
                    }
                }
            } else {
                RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
                long jCurrentTimeMillis = System.currentTimeMillis();
                dq dqVar = recogQBarOfImageFileEvent.f52008g;
                dqVar.f212627a = jCurrentTimeMillis;
                dqVar.f212628b = strJ;
                recogQBarOfImageFileEvent.e();
            }
            boolean z17 = this.f95322u;
            if ((z17 || this.f95321t) && !x8.K0(strJ)) {
                arrayList.add(5);
                arrayList2.add(getString(R.string.b2e));
            }
            arrayList.add(6);
            arrayList2.add(getString(R.string.b2d));
            if (!x8.K0(strJ)) {
                rg0.j1.i();
                if (rg0.j1.n().f345592b.o() != 0 && z16 && !z17) {
                    this.f95323v.d(strJ);
                }
            }
        } else if (w6.k(cVarC.j())) {
            if (cVarC.b()) {
                arrayList.add(0);
                arrayList2.add(getString(R.string.ccw));
            }
            arrayList.add(2);
            arrayList2.add(getString(R.string.i8d));
        }
        if (!this.f95326y) {
            arrayList.add(4);
            arrayList2.add(getString(R.string.caz));
        }
        if (this.f95314m == null) {
            this.f95314m = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 1, false);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f95314m;
        i1Var.f198461i = new j(this, arrayList, arrayList2);
        i1Var.f198469q = this.A;
        i1Var.p(new k(this));
        this.f95314m.u();
    }

    @Override // com.tencent.mm.plugin.fav.ui.g1
    public String R5() {
        return this.f95312h.getItem(this.f95311g.getSelectedItemPosition()).i();
    }

    @Override // com.tencent.mm.plugin.fav.ui.g1
    public MultiTouchImageView W() {
        int selectedItemPosition = this.f95311g.getSelectedItemPosition();
        MMGestureGallery mMGestureGallery = this.f95311g;
        View childAt = mMGestureGallery.getChildAt(selectedItemPosition - mMGestureGallery.getFirstVisiblePosition());
        if (childAt == null) {
            m2.j("MicroMsg.FavMediaGalleryUI", "getCurView() pos:%s firstPos:%s", Integer.valueOf(selectedItemPosition), Integer.valueOf(this.f95311g.getFirstVisiblePosition()));
            return null;
        }
        if (childAt instanceof MultiTouchImageView) {
            return (MultiTouchImageView) childAt;
        }
        View viewFindViewById = childAt.findViewById(R.id.h88);
        if (viewFindViewById instanceof MultiTouchImageView) {
            return (MultiTouchImageView) viewFindViewById;
        }
        return null;
    }

    @Override // io3.g
    public void c5(Object obj, Object obj2) {
        io3.j jVar = (io3.j) obj2;
        String strO2 = o2();
        int iB = com.tencent.mm.plugin.scanner.j1.b(jVar.f271767a);
        m2.j("MicroMsg.FavMediaGalleryUI", "local translate, img %s, result %s, ratio %d", strO2, jVar.f271767a, Integer.valueOf(iB));
        if (((String) obj).equals(strO2) && com.tencent.mm.plugin.scanner.j1.h(iB)) {
            this.f95321t = true;
            M6(false);
        }
    }

    @Override // vz1.f4
    public void e5() {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        setResult(0, getIntent().putExtra("KEY_VIEW_PIC_CNT", this.f95327z));
        super.finish();
    }

    @Override // vz1.f4
    public String getAesKey() {
        c cVarC = this.f95312h.getItem(this.f95309e);
        if (cVarC == null) {
            return null;
        }
        return cVarC.e();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ab9;
    }

    @Override // vz1.f4
    public String o2() {
        c cVarC = this.f95312h.getItem(this.f95309e);
        return (cVarC != null && cVarC.k() == 2) ? cVarC.j() : "";
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (1 == i16) {
            if (-1 != i17) {
                return;
            }
            c cVarC = this.f95312h.getItem(this.f95309e);
            if (cVarC == null) {
                m2.j("MicroMsg.FavMediaGalleryUI", "dataItem is null.", null);
                return;
            }
            String strJ = cVarC.j();
            if (cVarC.a(new l2())) {
                tw4.e1.S(getContext(), getString(R.string.f45678e));
                return;
            }
            ArrayList arrayListP1 = x8.P1(intent.getStringExtra("Select_Conv_User").split(","));
            r3 r3VarP = tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null);
            if (y1.c(strJ)) {
                Iterator it = arrayListP1.iterator();
                while (it.hasNext()) {
                    q5.f(getContext(), (String) it.next(), cVarC.p(), cVarC.n(), new e(this, r3VarP));
                }
            } else {
                f fVar = new f(this, r3VarP);
                Iterator it5 = arrayListP1.iterator();
                while (it5.hasNext()) {
                    q5.k(this, (String) it5.next(), cVarC.n(), fVar);
                }
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01be  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 703
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.gallery.FavMediaGalleryUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        getIntent().putExtra("key_activity_browse_time", getActivityBrowseTimeMs());
        this.C.dead();
        com.tencent.mm.plugin.fav.ui.h1 h1Var = this.f95325x;
        if (h1Var != null) {
            h1Var.f95476b = null;
            h1Var.f95475a = null;
            h1Var.f95479e = null;
        }
        Iterator it = ((ArrayList) this.f95316o).iterator();
        while (it.hasNext()) {
            FavVideoView favVideoView = (FavVideoView) it.next();
            if (favVideoView != null) {
                favVideoView.e();
            }
        }
        xb xbVar = this.f95323v;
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
        ie0.a.b("com/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        this.f95327z++;
        this.f95309e = i16;
        if (view instanceof MultiTouchImageView) {
            ((MultiTouchImageView) view).i();
        }
        FavVideoView favVideoView = this.f95310f;
        if (favVideoView != null) {
            favVideoView.e();
        }
        if (view instanceof FavVideoView) {
            FavVideoView favVideoView2 = (FavVideoView) view;
            if ((this.f95312h.getItemViewType(i16) == 15 || this.f95312h.getItemViewType(i16) == 4) && !favVideoView2.d()) {
                if (i16 != this.f95319r || this.f95318q) {
                    favVideoView2.setStartAfterPrepared(false);
                } else {
                    favVideoView2.setStartAfterPrepared(true);
                    this.f95318q = true;
                }
                favVideoView2.f();
                this.f95310f = favVideoView2;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/gallery/FavMediaGalleryUI", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || this.f95325x == null) {
            return super.onKeyDown(i16, keyEvent);
        }
        K6();
        return true;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().y0(this);
        ji1.h0.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().C1(this);
        ji1.h0.a(true, true, true);
    }

    @Override // vz1.g3
    public void r5(s1 s1Var) {
        c cVarC;
        if (s1Var == null || (cVarC = this.f95312h.getItem(this.f95309e)) == null) {
            return;
        }
        String str = s1Var.field_dataId;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals(cVarC.i()) && cVarC.k() == 2) {
            x3.h(new d(this, s1Var));
        }
    }

    @Override // vz1.f4
    public String u3() {
        c cVarC = this.f95312h.getItem(this.f95309e);
        if (cVarC == null) {
            return null;
        }
        return cVarC.f();
    }
}
