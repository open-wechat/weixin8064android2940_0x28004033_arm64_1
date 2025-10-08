package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailOldUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gridviewheaders.GridHeadersGridView;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.wcdb.core.Database;
import ho1.k0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import jo1.k;
import ko1.b3;
import ko1.f4$$d;
import ko1.w2;
import nt0.x1;
import o53.a;
import ot4.d;
import p53.u0;
import rd5.t0;
import rg0.a2;
import tw4.e1;
import vl1.x;

@a2
/* loaded from: classes10.dex */
public class CleanChattingDetailOldUI extends MMActivity implements k {

    /* renamed from: u */
    public static final /* synthetic */ int f90329u = 0;

    /* renamed from: e */
    public w2 f90330e;

    /* renamed from: f */
    public Button f90331f;

    /* renamed from: g */
    public TextView f90332g;

    /* renamed from: h */
    public Button f90333h;

    /* renamed from: i */
    public ProgressDialog f90334i;

    /* renamed from: m */
    public String f90335m;

    /* renamed from: n */
    public k0 f90336n;

    /* renamed from: o */
    public long f90337o;

    /* renamed from: p */
    public long f90338p;

    /* renamed from: q */
    public long f90339q;

    /* renamed from: r */
    public long f90340r;

    /* renamed from: s */
    public long f90341s;

    /* renamed from: t */
    public long f90342t;

    @Override // jo1.k
    public void D2(final int i16, final int i17) {
        ((t0) t0.f344539d).B(new Runnable() { // from class: ko1.f4$$h
            @Override // java.lang.Runnable
            public final void run() {
                int i18;
                int i19 = CleanChattingDetailOldUI.f90329u;
                CleanChattingDetailOldUI cleanChattingDetailOldUI = this.f292006d;
                cleanChattingDetailOldUI.getClass();
                int i26 = i17;
                if (i26 <= 0 || (i18 = i16) > i26) {
                    return;
                }
                cleanChattingDetailOldUI.f90334i.setMessage(cleanChattingDetailOldUI.getString(R.string.b8w, Integer.valueOf((i18 * 100) / i26)));
            }
        });
    }

    @Override // jo1.k
    public void W4() {
    }

    @Override // jo1.k
    public void e6(boolean z16, final long j16) {
        m2.j("MicroMsg.CleanChattingDetailUI", "onDeleteEnd [%d] ", Long.valueOf(j16));
        k0 k0Var = this.f90336n;
        synchronized (k0Var) {
            k0Var.f263676c -= j16;
            k0Var.f263678e -= j16;
        }
        this.f90342t += System.currentTimeMillis() - this.f90341s;
        ((t0) t0.f344539d).B(new Runnable() { // from class: ko1.f4$$e
            @Override // java.lang.Runnable
            public final void run() {
                CleanChattingDetailOldUI cleanChattingDetailOldUI = this.f292003d;
                cleanChattingDetailOldUI.f90334i.dismiss();
                Intent intent = new Intent();
                intent.putExtra("key_username", cleanChattingDetailOldUI.f90335m);
                intent.putExtra("key_delete_image_size", cleanChattingDetailOldUI.f90337o);
                intent.putExtra("key_delete_video_size", cleanChattingDetailOldUI.f90338p);
                intent.putExtra("key_delete_file_size", cleanChattingDetailOldUI.f90339q);
                intent.putExtra("key_delete_misc_size", cleanChattingDetailOldUI.f90340r);
                intent.putExtra("key_delete_time", cleanChattingDetailOldUI.f90342t);
                cleanChattingDetailOldUI.setResult(1000, intent);
                tw4.e1.r(cleanChattingDetailOldUI, cleanChattingDetailOldUI.getString(R.string.b8q, ho1.l0.b(j16)), "");
            }
        });
        x xVar = x.f384279a;
        x.f384288j = true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.any;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f90336n = k0.f263672p.a(intent.getIntExtra("session", -1));
        this.f90335m = intent.getStringExtra("key_username");
        int[] intArrayExtra = intent.getIntArrayExtra("key_subtype");
        long longExtra = intent.getLongExtra("key_min_time", Long.MIN_VALUE);
        long longExtra2 = intent.getLongExtra("key_max_time", Database.DictDefaultMatchValue);
        if (x8.K0(this.f90335m)) {
            m2.s("MicroMsg.CleanChattingDetailUI", "username is null", null);
            finish();
            return;
        }
        this.f90331f = (Button) $(R.id.mi1);
        this.f90332g = (TextView) $(R.id.ctb);
        Button button = (Button) $(R.id.crz);
        this.f90333h = button;
        button.setEnabled(false);
        if (d3.E4(this.f90335m)) {
            u0 u0Var = (u0) n0.c(u0.class);
            String str = this.f90335m;
            ((a) u0Var).getClass();
            setMMTitle(x1.d(str, str));
        } else {
            u0 u0Var2 = (u0) n0.c(u0.class);
            String str2 = this.f90335m;
            ((a) u0Var2).getClass();
            setMMTitle(x1.c(str2));
        }
        GridHeadersGridView gridHeadersGridView = (GridHeadersGridView) findViewById(R.id.te);
        gridHeadersGridView.setNumColumns(3);
        w2 w2Var = new w2(this, this.f90335m, intArrayExtra, longExtra, longExtra2);
        this.f90330e = w2Var;
        gridHeadersGridView.setOnHeaderClickListener(w2Var.f292520p);
        gridHeadersGridView.setOnItemClickListener(this.f90330e.f292521q);
        gridHeadersGridView.setOnScrollListener(this.f90330e.f292523s);
        gridHeadersGridView.setAdapter((ListAdapter) this.f90330e);
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: ko1.f4$$a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int i16 = CleanChattingDetailOldUI.f90329u;
                this.f292000d.finish();
                return false;
            }
        });
        this.f90331f.setOnClickListener(new View.OnClickListener() { // from class: ko1.f4$$b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = CleanChattingDetailOldUI.f90329u;
                CleanChattingDetailOldUI cleanChattingDetailOldUI = this.f292001d;
                cleanChattingDetailOldUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingDetailOldUI, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingDetailOldUI, array2);
                w2 w2Var2 = cleanChattingDetailOldUI.f90330e;
                HashSet hashSet = w2Var2.f292511d;
                int size = hashSet.size();
                ArrayList arrayList3 = w2Var2.f292513f;
                if (size == arrayList3.size()) {
                    hashSet.clear();
                } else {
                    for (int i17 = 0; i17 < arrayList3.size(); i17++) {
                        hashSet.add(Integer.valueOf(i17));
                    }
                }
                w2Var2.c();
                cleanChattingDetailOldUI.f90330e.notifyDataSetChanged();
                ie0.a.h(cleanChattingDetailOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(cleanChattingDetailOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f90333h.setOnClickListener(new View.OnClickListener() { // from class: ko1.f4$$c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i16 = CleanChattingDetailOldUI.f90329u;
                final CleanChattingDetailOldUI cleanChattingDetailOldUI = this.f292002d;
                cleanChattingDetailOldUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingDetailOldUI, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingDetailOldUI, array2);
                tw4.e1.z(cleanChattingDetailOldUI, cleanChattingDetailOldUI.getString(R.string.a_a), "", cleanChattingDetailOldUI.getString(R.string.bod), cleanChattingDetailOldUI.getString(R.string.aq7), new DialogInterface.OnClickListener() { // from class: ko1.f4$$f
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i17) {
                        CleanChattingDetailOldUI cleanChattingDetailOldUI2 = cleanChattingDetailOldUI;
                        int i18 = CleanChattingDetailOldUI.f90329u;
                        cleanChattingDetailOldUI2.getClass();
                        vl1.x xVar = vl1.x.f384279a;
                        vl1.x.f384288j = false;
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.addAll(cleanChattingDetailOldUI2.f90330e.f292511d);
                        Collections.sort(arrayList3);
                        Collections.reverse(arrayList3);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Integer) it.next()).intValue();
                            jo1.l item = cleanChattingDetailOldUI2.f90330e.getItem(iIntValue);
                            if (item != null) {
                                arrayList4.add(item);
                                cleanChattingDetailOldUI2.f90330e.f292513f.remove(iIntValue);
                                int i19 = item.f281571b;
                                if (i19 == 1) {
                                    cleanChattingDetailOldUI2.f90337o += item.f281570a;
                                } else if (i19 == 3) {
                                    cleanChattingDetailOldUI2.f90338p += item.f281570a;
                                } else if (i19 != 4) {
                                    cleanChattingDetailOldUI2.f90340r += item.f281570a;
                                } else {
                                    cleanChattingDetailOldUI2.f90339q += item.f281570a;
                                }
                            }
                        }
                        w2 w2Var2 = cleanChattingDetailOldUI2.f90330e;
                        w2Var2.f292511d.clear();
                        w2Var2.c();
                        cleanChattingDetailOldUI2.f90330e.notifyDataSetChanged();
                        cleanChattingDetailOldUI2.f90331f.setEnabled(!cleanChattingDetailOldUI2.f90330e.f292513f.isEmpty());
                        io1.n0 n0VarB = io1.n0.b(arrayList4, xl1.h.M, Long.MIN_VALUE, Database.DictDefaultMatchValue, true, cleanChattingDetailOldUI2, null);
                        cleanChattingDetailOldUI2.f90341s = System.currentTimeMillis();
                        ((rd5.t0) rd5.t0.f344539d).a(n0VarB);
                        cleanChattingDetailOldUI2.f90334i.show();
                        cleanChattingDetailOldUI2.f90334i.setMessage(cleanChattingDetailOldUI2.getString(R.string.b8w, 0));
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(714L, 31L, 1L, false);
                    }
                }, new f4$$g());
                ie0.a.h(cleanChattingDetailOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(cleanChattingDetailOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        r3 r3VarP = e1.P(this, getString(R.string.yv), getString(R.string.b8o), false, false, new f4$$d());
        this.f90334i = r3VarP;
        r3VarP.dismiss();
        w2 w2Var2 = this.f90330e;
        if (w2Var2 != null) {
            d.b(new b3(w2Var2, null), "load_clean_detail");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ProgressDialog progressDialog = this.f90334i;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f90334i.dismiss();
        }
        w2 w2Var = this.f90330e;
        if (w2Var != null) {
            w2Var.f292519o = true;
        }
        super.onDestroy();
    }
}
