package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wq4.bl5;
import wq4.ni6;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes4.dex */
public class SettingsSearchAuthUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int A = 0;

    /* renamed from: e */
    public FTSSearchView f151226e;

    /* renamed from: f */
    public View f151227f;

    /* renamed from: g */
    public View f151228g;

    /* renamed from: h */
    public TextView f151229h;

    /* renamed from: i */
    public TextView f151230i;

    /* renamed from: m */
    public ProgressBar f151231m;

    /* renamed from: o */
    public uk f151233o;

    /* renamed from: p */
    public ListView f151234p;

    /* renamed from: q */
    public String f151235q;

    /* renamed from: t */
    public byte[] f151238t;

    /* renamed from: n */
    public final List f151232n = new ArrayList();

    /* renamed from: r */
    public Integer f151236r = null;

    /* renamed from: s */
    public boolean f151237s = false;

    /* renamed from: u */
    public View f151239u = null;

    /* renamed from: v */
    public int f151240v = -1;

    /* renamed from: w */
    public View f151241w = null;

    /* renamed from: x */
    public View f151242x = null;

    /* renamed from: y */
    public View f151243y = null;

    /* renamed from: z */
    public boolean f151244z = false;

    public static void K6(SettingsSearchAuthUI settingsSearchAuthUI, String str) {
        if (settingsSearchAuthUI.f151237s) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SettingsSearchAuthUI", "isSearching and ignore", null);
            return;
        }
        lp3.e0 e0Var = new lp3.e0(str, null, true);
        rg0.j1.d().g(e0Var);
        settingsSearchAuthUI.f151235q = str;
        settingsSearchAuthUI.f151237s = true;
        settingsSearchAuthUI.f151236r = Integer.valueOf(e0Var.hashCode());
        View view = settingsSearchAuthUI.f151227f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        settingsSearchAuthUI.f151231m.setVisibility(0);
        settingsSearchAuthUI.f151229h.setVisibility(8);
        settingsSearchAuthUI.f151230i.setVisibility(8);
        settingsSearchAuthUI.f151234p.setVisibility(8);
        ((ArrayList) settingsSearchAuthUI.f151232n).clear();
        settingsSearchAuthUI.removeAllOptionMenu();
        View view2 = settingsSearchAuthUI.f151239u;
        if (view2 != null) {
            settingsSearchAuthUI.f151234p.removeFooterView(view2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSearchAuthUI", "doSearchUserAuth id: %s, keyword: %s", settingsSearchAuthUI.f151236r, str);
    }

    public static void L6(SettingsSearchAuthUI settingsSearchAuthUI, String str, byte[] bArr) {
        if (settingsSearchAuthUI.f151237s) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SettingsSearchAuthUI", "isSearching and ignore", null);
            return;
        }
        lp3.e0 e0Var = new lp3.e0(str, bArr, true);
        rg0.j1.d().g(e0Var);
        settingsSearchAuthUI.f151235q = str;
        settingsSearchAuthUI.f151237s = true;
        Integer numValueOf = Integer.valueOf(e0Var.hashCode());
        settingsSearchAuthUI.f151236r = numValueOf;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSearchAuthUI", "doSearchUserAuth id: %s", numValueOf);
    }

    public static void M6(SettingsSearchAuthUI settingsSearchAuthUI) {
        View view = settingsSearchAuthUI.f151227f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "hideAllView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "hideAllView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        settingsSearchAuthUI.f151229h.setText("");
        ((ArrayList) settingsSearchAuthUI.f151232n).clear();
        settingsSearchAuthUI.f151234p.setVisibility(8);
        settingsSearchAuthUI.f151235q = null;
        settingsSearchAuthUI.removeAllOptionMenu();
    }

    public final void N6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSearchAuthUI", "cancelSearch searchId: %s, searchingKeyWord: %s", this.f151236r, this.f151235q);
        this.f151237s = false;
        this.f151235q = null;
        if (this.f151236r != null) {
            rg0.j1.d().c(this.f151236r.intValue());
            this.f151236r = null;
        }
    }

    public final void O6() {
        View view = this.f151227f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "showNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "showNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f151229h.setVisibility(8);
        this.f151231m.setVisibility(8);
        this.f151230i.setVisibility(0);
        this.f151230i.setText(getResources().getString(R.string.ipq));
        this.f151234p.setVisibility(8);
        ((ArrayList) this.f151232n).clear();
        removeAllOptionMenu();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.p, R.anim.d6);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cly;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f151226e = new FTSSearchView((Context) this, false);
        this.f151234p = (ListView) findViewById(R.id.a8a);
        uk ukVar = new uk(this);
        this.f151233o = ukVar;
        this.f151234p.setAdapter((ListAdapter) ukVar);
        this.f151227f = findViewById(R.id.mfd);
        this.f151229h = (TextView) findViewById(R.id.mdf);
        this.f151230i = (TextView) findViewById(R.id.mf5);
        this.f151231m = (ProgressBar) findViewById(R.id.met);
        removeAllOptionMenu();
        getSupportActionBar().y(this.f151226e);
        this.f151226e.setSearchViewListener(new nk(this));
        this.f151226e.getFtsEditText().g();
        this.f151226e.getFtsEditText().setFtsEditTextListener(new ok(this));
        this.f151226e.getFtsEditText().m();
        this.f151226e.getFtsEditText().s();
        this.f151229h.setOnClickListener(new pk(this));
        this.f151234p.setOnItemClickListener(new qk(this));
        this.f151234p.setOnScrollListener(new rk(this));
        View viewFindViewById = findViewById(R.id.m7j);
        this.f151228g = viewFindViewById;
        viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(new sk(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        List list;
        int i18;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1000 && i17 == -1 && (list = this.f151232n) != null && this.f151233o != null && (i18 = this.f151240v) >= 0 && i18 < ((ArrayList) list).size()) {
            ((ArrayList) list).remove(this.f151240v);
            this.f151233o.notifyDataSetChanged();
            if (this.f151238t != null || ((ArrayList) list).size() > 1) {
                return;
            }
            O6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        N6();
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.d().s(i31.m.CTRL_INDEX, this);
        rg0.j1.d().s(1127, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rg0.j1.d().a(i31.m.CTRL_INDEX, this);
        rg0.j1.d().a(1127, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = str;
        objArr[3] = Integer.valueOf(n1Var != null ? n1Var.getType() : -1);
        objArr[4] = Integer.valueOf(n1Var != null ? n1Var.hashCode() : -1);
        objArr[5] = this.f151236r;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSearchAuthUI", "errType %d, errCode %d, errMsg %s, type: %s, id: %s, currentSearchId: %s", objArr);
        if (n1Var != null && n1Var.hashCode() == this.f151236r.intValue()) {
            this.f151237s = false;
        }
        List list = this.f151232n;
        if (n1Var == null || i16 != 0 || i17 != 0) {
            if (n1Var != null && n1Var.getType() == 1169 && n1Var.hashCode() == this.f151236r.intValue()) {
                ArrayList arrayList = (ArrayList) list;
                if (arrayList.isEmpty()) {
                    View view = this.f151227f;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "showErrorView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "showErrorView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.f151229h.setVisibility(8);
                    this.f151231m.setVisibility(8);
                    this.f151230i.setVisibility(0);
                    this.f151230i.setText(getResources().getString(R.string.ipp));
                    this.f151234p.setVisibility(8);
                    arrayList.clear();
                    removeAllOptionMenu();
                    return;
                }
                if (this.f151241w != null) {
                    View view2 = this.f151242x;
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "checkShowErrorView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "checkShowErrorView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view3 = this.f151243y;
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "checkShowErrorView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "checkShowErrorView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                return;
            }
            return;
        }
        if (n1Var.getType() != 1169) {
            if (n1Var.getType() == 1127) {
                String str2 = ((lp3.w) n1Var).f299164e;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    return;
                }
                ArrayList arrayList5 = (ArrayList) list;
                if (!arrayList5.isEmpty()) {
                    Iterator it = arrayList5.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((ni6) it.next()).f405677d.equals(str2)) {
                            it.remove();
                            break;
                        }
                    }
                }
                this.f151233o.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (n1Var.hashCode() != this.f151236r.intValue()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SettingsSearchAuthUI", "search scene is cancelled and ignore, %s", Integer.valueOf(n1Var.hashCode()));
            return;
        }
        lp3.e0 e0Var = (lp3.e0) n1Var;
        bl5 bl5Var = e0Var.f299093f;
        this.f151238t = (bl5Var == null || bl5Var.f395698g != 1) ? null : bl5Var.f395697f.g();
        if (!(e0Var.f299094g != null)) {
            ((ArrayList) list).clear();
        }
        bl5 bl5Var2 = e0Var.f299093f;
        ArrayList arrayList6 = (ArrayList) list;
        arrayList6.addAll(bl5Var2 != null ? bl5Var2.f395696e : Collections.emptyList());
        if (arrayList6.isEmpty()) {
            O6();
            return;
        }
        uk ukVar = this.f151233o;
        ukVar.f152071d = list;
        ukVar.notifyDataSetChanged();
        View view4 = this.f151227f;
        ArrayList arrayList7 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view4, arrayList7.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "showSearchListView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/setting/ui/setting/SettingsSearchAuthUI", "showSearchListView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f151234p.setVisibility(0);
        removeAllOptionMenu();
        if (!arrayList6.isEmpty() && this.f151238t == null) {
            View view5 = this.f151241w;
            if (view5 != null) {
                this.f151244z = false;
                this.f151234p.removeFooterView(view5);
            }
            View view6 = this.f151239u;
            if (view6 != null) {
                this.f151234p.removeFooterView(view6);
            }
            if (this.f151239u == null) {
                this.f151239u = LayoutInflater.from(this).inflate(R.layout.bpa, (ViewGroup) null);
            }
            this.f151234p.addFooterView(this.f151239u);
        }
        if (arrayList6.isEmpty() || this.f151238t == null || this.f151244z) {
            return;
        }
        View view7 = this.f151239u;
        if (view7 != null) {
            this.f151234p.removeFooterView(view7);
        }
        this.f151244z = true;
        if (this.f151241w == null) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.bp8, (ViewGroup) null);
            this.f151241w = viewInflate;
            this.f151242x = viewInflate.findViewById(R.id.imd);
            View viewFindViewById = this.f151241w.findViewById(R.id.ime);
            this.f151243y = viewFindViewById;
            viewFindViewById.setOnClickListener(new mk(this));
        }
        this.f151234p.addFooterView(this.f151241w);
    }
}
