package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public class FavCleanUI extends MMActivity implements w02.h {

    /* renamed from: y */
    public static final /* synthetic */ int f94766y = 0;

    /* renamed from: e */
    public fa f94767e;

    /* renamed from: f */
    public com.tencent.mm.plugin.fav.ui.adapter.c f94768f;

    /* renamed from: h */
    public ListView f94770h;

    /* renamed from: i */
    public TextView f94771i;

    /* renamed from: m */
    public View f94772m;

    /* renamed from: o */
    public com.tencent.mm.sdk.platformtools.q3 f94774o;

    /* renamed from: p */
    public a12.d f94775p;

    /* renamed from: q */
    public View f94776q;

    /* renamed from: g */
    public boolean f94769g = false;

    /* renamed from: n */
    public final com.tencent.mm.sdk.platformtools.q3 f94773n = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: r */
    public boolean f94777r = false;

    /* renamed from: s */
    public int f94778s = 0;

    /* renamed from: t */
    public final vz1.v1 f94779t = new u0(this);

    /* renamed from: u */
    public final com.tencent.mm.modelbase.u0 f94780u = new a1(this);

    /* renamed from: v */
    public final Runnable f94781v = new b1(this);

    /* renamed from: w */
    public long f94782w = 0;

    /* renamed from: x */
    public final Runnable f94783x = new c1(this);

    public static void K6(FavCleanUI favCleanUI) {
        favCleanUI.f94768f.notifyDataSetChanged();
        if (favCleanUI.f94768f.isEmpty()) {
            favCleanUI.L6(true);
            if (8 != favCleanUI.f94770h.getVisibility()) {
                favCleanUI.f94770h.setVisibility(8);
            }
        } else {
            favCleanUI.L6(false);
            a12.d dVar = favCleanUI.f94775p;
            if (dVar != null) {
                dVar.b();
            }
            if (favCleanUI.f94770h.getVisibility() != 0) {
                favCleanUI.f94770h.setVisibility(0);
            }
        }
        favCleanUI.f94770h.removeFooterView(favCleanUI.f94776q);
    }

    @Override // w02.h
    public void H4(long j16, boolean z16) {
        tl0 tl0Var;
        vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(j16);
        if (d2VarV != null && (tl0Var = d2VarV.field_favProto) != null && tl0Var.f410838f.size() != 0) {
            Iterator it = d2VarV.field_favProto.f410838f.iterator();
            while (it.hasNext()) {
                long j17 = ((zk0) it.next()).R;
            }
        }
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f94768f;
        if (cVar.f94928z) {
            a12.d dVar = this.f94775p;
            boolean z17 = cVar.k() > 0;
            if (dVar.f438a) {
                dVar.f441d.setEnabled(z17);
            }
            a12.d dVar2 = this.f94775p;
            List listJ = this.f94768f.j(false);
            long jL = this.f94768f.l();
            dVar2.getClass();
            if (((LinkedList) listJ).size() == 0 || jL <= 0) {
                dVar2.c();
                return;
            }
            TextView textView = dVar2.f440c;
            textView.setText(textView.getContext().getString(R.string.c9i, vz1.o1.S(jL)));
            dVar2.f441d.setEnabled(true);
        }
    }

    public final void L6(boolean z16) {
        if (z16) {
            View view = this.f94772m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavCleanUI", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavCleanUI", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f94771i.setVisibility(0);
            this.f94770h.removeFooterView(this.f94776q);
            a12.d dVar = this.f94775p;
            if (dVar != null) {
                dVar.a();
                return;
            }
            return;
        }
        View view2 = this.f94772m;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavCleanUI", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavCleanUI", "showEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f94771i.setVisibility(8);
        this.f94770h.removeFooterView(this.f94776q);
        a12.d dVar2 = this.f94775p;
        if (dVar2 != null) {
            dVar2.b();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aax;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f94778s = getIntent().getIntExtra("key_enter_fav_cleanui_from", 0);
        this.f94774o = new com.tencent.mm.sdk.platformtools.q3(getClass().getName() + "_handlerThread_" + System.currentTimeMillis());
        this.f94770h = (ListView) findViewById(R.id.dtu);
        setMMTitle(R.string.c9m);
        this.f94777r = true;
        rg0.j1.d().g(new vz1.l4());
        rg0.j1.d().a(438, this.f94780u);
        setBackBtn(new s0(this));
        ViewStub viewStub = (ViewStub) findViewById(R.id.dfm);
        if (viewStub != null) {
            this.f94772m = viewStub.inflate();
        } else {
            this.f94772m = findViewById(R.id.dxv);
        }
        this.f94771i = (TextView) findViewById(R.id.dfd);
        View view = this.f94772m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavCleanUI", "initEmptyLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavCleanUI", "initEmptyLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f94771i.setVisibility(8);
        this.f94770h.removeFooterView(this.f94776q);
        a12.d dVar = this.f94775p;
        if (dVar != null) {
            dVar.a();
        }
        this.f94776q = ad.b(this).inflate(R.layout.abn, (ViewGroup) null);
        this.f94770h.setOnScrollListener(new t0(this));
        if (this.f94777r) {
            a12.d dVar2 = new a12.d();
            this.f94775p = dVar2;
            View viewFindViewById = findViewById(R.id.dtt);
            dVar2.f438a = false;
            dVar2.f439b = viewFindViewById;
            this.f94775p.f443f = new z0(this);
            this.f94777r = false;
        }
        vz1.w1.b().a(this.f94779t);
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        vz1.w1 w1VarB = vz1.w1.b();
        vz1.v1 v1Var = this.f94779t;
        ArrayList arrayList = w1VarB.f387461b;
        if (arrayList.contains(v1Var)) {
            arrayList.remove(v1Var);
        }
        fa faVar = this.f94767e;
        if (faVar != null) {
            faVar.f();
            this.f94767e = null;
        }
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.f94768f;
        if (cVar != null) {
            cVar.getClass();
        }
        this.f94774o.quit();
        rg0.j1.d().s(438, this.f94780u);
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
