package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailOldUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingOldUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.MMFilterDialog;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.u2;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.support.CancellationSignal;
import dz0.ua;
import ho1.l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ko1.a;
import ko1.l4;
import ko1.n4$$r;
import ko1.p4;
import ko1.q4;
import nt0.g9;
import p55.d;
import rd5.t0;
import rg0.a2;
import tw4.g4;
import tw4.o4;
import tw4.t4;
import vj.a8;
import vz0.s$$a;
import xl1.h;

@a2
@d(0)
/* loaded from: classes7.dex */
public class CleanChattingOldUI extends MMActivity {
    public static final long[] C = {-2, 7862400000L, 31536000000L, -1};
    public static final int[] D = {0, 2, 3, 4};
    public static final int[][] E = {null, h.M, h.Q, h.W, h.f424674y0};
    public static final int[][] F = {null, null, h.U, h.f424669p0, h.f424670p1};

    /* renamed from: e, reason: collision with root package name */
    public l4 f90344e;

    /* renamed from: f, reason: collision with root package name */
    public ListView f90345f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f90346g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f90347h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f90348i;

    /* renamed from: m, reason: collision with root package name */
    public Button f90349m;

    /* renamed from: n, reason: collision with root package name */
    public Button f90350n;

    /* renamed from: o, reason: collision with root package name */
    public long f90351o;

    /* renamed from: p, reason: collision with root package name */
    public long f90352p;

    /* renamed from: q, reason: collision with root package name */
    public ProgressDialog f90353q;

    /* renamed from: s, reason: collision with root package name */
    public Map f90355s;

    /* renamed from: v, reason: collision with root package name */
    public volatile long[] f90358v;

    /* renamed from: r, reason: collision with root package name */
    public final long f90354r = System.currentTimeMillis();

    /* renamed from: t, reason: collision with root package name */
    public volatile int f90356t = 0;

    /* renamed from: u, reason: collision with root package name */
    public volatile long f90357u = -2;

    /* renamed from: w, reason: collision with root package name */
    public volatile int f90359w = 0;

    /* renamed from: x, reason: collision with root package name */
    public volatile boolean f90360x = false;

    /* renamed from: y, reason: collision with root package name */
    public volatile boolean f90361y = false;

    /* renamed from: z, reason: collision with root package name */
    public volatile boolean f90362z = false;
    public long A = 0;
    public final Runnable B = new n4$$r(this);

    public final long[] K6() {
        return (this.f90357u != -1 || this.f90358v == null) ? this.f90357u > 0 ? new long[]{0, this.f90354r - this.f90357u} : new long[]{0, Database.DictDefaultMatchValue} : this.f90358v;
    }

    public final void L6() {
        l4 l4Var = this.f90344e;
        HashSet hashSet = l4Var.f292207e;
        if (l4Var == null) {
            m2.s("MicroMsg.CleanChattingUI", "on click check box but adapter is null", null);
            return;
        }
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        long j16 = 0;
        long j17 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            a item = this.f90344e.getItem(iIntValue);
            if (item != null) {
                j16 += item.f291819b[this.f90356t];
                j17 += this.f90356t == 0 ? item.f291819b[1] : 0L;
            } else {
                hashSet2.add(Integer.valueOf(iIntValue));
            }
        }
        Iterator it5 = hashSet2.iterator();
        while (it5.hasNext()) {
            hashSet.remove((Integer) it5.next());
        }
        int size = hashSet.size();
        int i16 = R.string.f45966hu;
        if (size != 0 || j16 > 0) {
            this.f90346g.setText(getString(R.string.bom, l0.b(j16)));
            this.f90349m.setEnabled(true);
            Button button = this.f90350n;
            if (hashSet.size() == this.f90344e.getCount()) {
                i16 = R.string.aq8;
            }
            button.setText(i16);
        } else {
            this.f90346g.setText("");
            this.f90349m.setEnabled(false);
            this.f90350n.setText(R.string.f45966hu);
        }
        this.f90351o = j16;
        this.f90352p = j17;
    }

    public final void M6(final int i16, long j16, final long j17) {
        final Resources resources = getResources();
        boolean z16 = i16 == 1 && j16 <= 0;
        final o3 o3Var = new o3(this, z16 ? 2 : 1, 0, true);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        if (j17 > 0 && j16 == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.f44730ff, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.bxb)).setText(getString(R.string.a9y));
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: ko1.n4$$s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    long j18 = j17;
                    long[] jArr = CleanChattingOldUI.C;
                    CleanChattingOldUI cleanChattingOldUI = this.f292313d;
                    cleanChattingOldUI.getClass();
                    ArrayList arrayList = new ArrayList();
                    com.tencent.mm.ui.widget.dialog.o3 o3Var2 = o3Var;
                    arrayList.add(o3Var2);
                    arrayList.add(Long.valueOf(j18));
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingOldUI, array);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(o3Var2);
                    arrayList2.add(Long.valueOf(j18));
                    arrayList2.add(view);
                    Object[] array2 = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingOldUI, array2);
                    o3Var2.z();
                    cleanChattingOldUI.M6(0, j18, 0L);
                    ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            o3Var.p(viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.afp, (ViewGroup) null);
        TextView textView = (TextView) viewInflate2.findViewById(R.id.bxh);
        TextView textView2 = (TextView) viewInflate2.findViewById(R.id.bxg);
        if (z16) {
            textView.setText(R.string.a_2);
            textView.setGravity(17);
            textView2.setText(getString(R.string.a_0, l0.b(j17)));
            textView2.setGravity(17);
            o3Var.v(0);
            o3Var.w(getString(R.string.a_1));
            o3Var.F = new s$$a(o3Var);
        } else {
            int iB = is4.a.b(this, 14);
            final i1 i1Var = new i1((Context) this, 1, true);
            i1Var.q(resources.getStringArray(R.array.f34836j)[i16], 17, iB);
            i1Var.f198461i = new o4() { // from class: ko1.n4$$t
                @Override // tw4.o4
                public final void onCreateMMMenu(g4 g4Var) {
                    long[] jArr = CleanChattingOldUI.C;
                    Resources resources2 = resources;
                    g4Var.d(1, resources2.getColor(R.color.f36314a31), resources2.getStringArray(R.array.f34834d)[i16]);
                }
            };
            i1Var.f198469q = new t4() { // from class: ko1.n4$$u
                @Override // tw4.t4
                public final void onMMMenuItemSelected(MenuItem menuItem, int i17) {
                    final CleanChattingOldUI cleanChattingOldUI = this.f292318d;
                    final int i18 = i16;
                    long[] jArr = CleanChattingOldUI.C;
                    final long[] jArrK6 = cleanChattingOldUI.K6();
                    vl1.x xVar = vl1.x.f384279a;
                    vl1.x.f384288j = false;
                    ds1.b.b(true);
                    ArrayList arrayList = new ArrayList(cleanChattingOldUI.f90344e.f292207e);
                    Collections.sort(arrayList);
                    Collections.reverse(arrayList);
                    final ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    long j18 = 0;
                    while (it.hasNext()) {
                        a item = cleanChattingOldUI.f90344e.getItem(((Integer) it.next()).intValue());
                        if (item != null) {
                            arrayList2.add(item.f291818a);
                            j18 += item.f291819b[i18];
                        }
                    }
                    boolean z17 = arrayList.size() == cleanChattingOldUI.f90344e.getCount();
                    boolean z18 = i18 != 0;
                    int size = arrayList2.size();
                    if (i18 == 0) {
                        size *= 2;
                    }
                    final r4 r4Var = new r4(cleanChattingOldUI, j18, z18, z17, size, i18 == 0 && cleanChattingOldUI.f90357u == -2 && z17);
                    final CancellationSignal cancellationSignal = new CancellationSignal();
                    ((rd5.t0) rd5.t0.f344539d).a(io1.n0.b(arrayList2, CleanChattingOldUI.E[i18], jArrK6[0], jArrK6[1], i18 != 0, r4Var, cancellationSignal));
                    ((rd5.t0) rd5.t0.f344539d).a(new Runnable() { // from class: ko1.n4$$i
                        @Override // java.lang.Runnable
                        public final void run() throws InterruptedException {
                            CancellationSignal cancellationSignal2 = cancellationSignal;
                            r4 r4Var2 = r4Var;
                            List list = arrayList2;
                            long[] jArr2 = CleanChattingOldUI.C;
                            cleanChattingOldUI.getClass();
                            jo1.u uVarAa = jo1.u.aa();
                            uVarAa.getClass();
                            if (vs4.c.a()) {
                                long[] jArr3 = uVarAa.f281607e;
                                if (jArr3[3] > 0) {
                                    for (long j19 = 0; j19 < jArr3[3]; j19 += 1000) {
                                        try {
                                            Thread.sleep(1000L);
                                        } catch (InterruptedException unused) {
                                        }
                                        if (cancellationSignal2 != null && cancellationSignal2.isCanceled()) {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                            }
                            if (i18 != 0) {
                                r4Var2.d(cancellationSignal2.isCanceled(), 0);
                            } else {
                                boolean z19 = !((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_clean_sync_delete_message", "1").equals("0");
                                long[] jArr4 = jArrK6;
                                if (z19) {
                                    g9.j(list, r4Var2, jArr4[0], jArr4[1], cancellationSignal2);
                                } else {
                                    g9.i(list, r4Var2, jArr4[1]);
                                }
                                for (int i19 = 0; i19 < list.size(); i19++) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingUI", "deleteImageQueryHistory >> path: %s", list.get(i19));
                                    ((ua) ((a8) bv4.n0.c(a8.class))).da((String) list.get(i19));
                                }
                            }
                            ho1.j0 j0Var = ho1.k0.f263672p;
                        }
                    });
                    com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(cleanChattingOldUI, cleanChattingOldUI.getString(R.string.f46545yv), cleanChattingOldUI.getString(R.string.b8w, 0), false, true, new DialogInterface.OnCancelListener() { // from class: ko1.n4$$j
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            final CleanChattingOldUI cleanChattingOldUI2 = cleanChattingOldUI;
                            final CancellationSignal cancellationSignal2 = cancellationSignal;
                            long[] jArr2 = CleanChattingOldUI.C;
                            cleanChattingOldUI2.getClass();
                            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(cleanChattingOldUI2);
                            r1Var.a(false);
                            r1Var.b(new com.tencent.mm.ui.widget.dialog.t1() { // from class: ko1.n4$$m
                                @Override // com.tencent.mm.ui.widget.dialog.t1
                                public final void a(boolean z19, String str) {
                                    CleanChattingOldUI cleanChattingOldUI3 = cleanChattingOldUI2;
                                    if (!z19) {
                                        long[] jArr3 = CleanChattingOldUI.C;
                                        cleanChattingOldUI3.getClass();
                                        cancellationSignal2.cancel();
                                    }
                                    cleanChattingOldUI3.f90353q.show();
                                }
                            });
                            if (io1.m1.f271606a) {
                                r1Var.g(cleanChattingOldUI2.getString(R.string.a7_));
                                r1Var.n(cleanChattingOldUI2.getString(R.string.a_1));
                            } else {
                                r1Var.g(cleanChattingOldUI2.getString(R.string.b8g));
                                r1Var.n(cleanChattingOldUI2.getString(R.string.a79));
                                r1Var.j(cleanChattingOldUI2.getString(R.string.a78));
                            }
                            r1Var.o();
                        }
                    });
                    cleanChattingOldUI.f90353q = r3VarP;
                    r3VarP.show();
                }
            };
            textView.setText(resources.getStringArray(R.array.f34838l)[i16]);
            textView.setGravity(8388611);
            textView2.setText(String.format(resources.getStringArray(R.array.f34837k)[i16], l0.b(j17 - j16)));
            textView2.setGravity(8388611);
            o3Var.o(2);
            o3Var.u(resources.getColor(R.color.FG_0));
            o3Var.m(resources.getText(R.string.aq7), String.format(resources.getStringArray(R.array.f34835i)[i16], l0.b(j16)));
            s$$a s__a = new s$$a(o3Var);
            l3 l3Var = new l3() { // from class: ko1.n4$$b
                @Override // com.tencent.mm.ui.widget.dialog.l3
                public final void a() {
                    long[] jArr = CleanChattingOldUI.C;
                    i1Var.u();
                    o3Var.z();
                }
            };
            o3Var.D = s__a;
            o3Var.E = l3Var;
        }
        o3Var.j(viewInflate2);
        o3Var.A();
    }

    public final void N6() {
        final ArrayList arrayList = new ArrayList(this.f90355s.size());
        for (a aVar : this.f90355s.values()) {
            if (aVar.f291819b[this.f90356t] > 0) {
                arrayList.add(aVar);
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: ko1.n4$$c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                CleanChattingOldUI cleanChattingOldUI = this.f292274d;
                a aVar2 = (a) obj;
                a aVar3 = (a) obj2;
                return cleanChattingOldUI.f90359w == 0 ? Long.compare(aVar3.f291819b[cleanChattingOldUI.f90356t], aVar2.f291819b[cleanChattingOldUI.f90356t]) : Long.compare(aVar2.f291820c[cleanChattingOldUI.f90356t], aVar3.f291820c[cleanChattingOldUI.f90356t]);
            }
        });
        ((t0) t0.f344539d).B(new Runnable() { // from class: ko1.n4$$d
            @Override // java.lang.Runnable
            public final void run() {
                CleanChattingOldUI cleanChattingOldUI = this.f292275d;
                ArrayList arrayList2 = arrayList;
                l4 l4Var = cleanChattingOldUI.f90344e;
                int i16 = cleanChattingOldUI.f90356t;
                l4Var.f292208f = arrayList2;
                l4Var.f292210h = i16;
                l4Var.notifyDataSetChanged();
                cleanChattingOldUI.f90350n.setEnabled(!arrayList2.isEmpty());
                cleanChattingOldUI.f90347h.setVisibility(8);
                cleanChattingOldUI.f90348i.setVisibility(arrayList2.isEmpty() ? 0 : 8);
                cleanChattingOldUI.f90345f.setVisibility(0);
                l4 l4Var2 = cleanChattingOldUI.f90344e;
                l4Var2.f292207e.clear();
                l4Var2.notifyDataSetChanged();
                cleanChattingOldUI.L6();
            }
        });
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bvk;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, final Intent intent) {
        if (intent != null) {
            ((t0) t0.f344539d).b(new Runnable() { // from class: ko1.n4$$a
                @Override // java.lang.Runnable
                public final void run() {
                    long j16;
                    long[] jArr = CleanChattingOldUI.C;
                    CleanChattingOldUI cleanChattingOldUI = this.f292270d;
                    cleanChattingOldUI.getClass();
                    Intent intent2 = intent;
                    String stringExtra = intent2.getStringExtra("key_username");
                    if (stringExtra == null) {
                        return;
                    }
                    a aVar = (a) cleanChattingOldUI.f90355s.get(stringExtra);
                    if (aVar != null) {
                        long longExtra = intent2.getLongExtra("key_delete_image_size", 0L);
                        long j17 = longExtra + 0;
                        long[] jArr2 = aVar.f291819b;
                        jArr2[0] = jArr2[0] - longExtra;
                        jArr2[1] = jArr2[1] - longExtra;
                        jArr2[2] = jArr2[2] - longExtra;
                        long longExtra2 = intent2.getLongExtra("key_delete_video_size", 0L);
                        long j18 = j17 + longExtra2;
                        jArr2[0] = jArr2[0] - longExtra2;
                        jArr2[1] = jArr2[1] - longExtra2;
                        jArr2[3] = jArr2[3] - longExtra2;
                        long longExtra3 = intent2.getLongExtra("key_delete_file_size", 0L);
                        long j19 = j18 + longExtra3;
                        jArr2[0] = jArr2[0] - longExtra3;
                        jArr2[1] = jArr2[1] - longExtra3;
                        jArr2[4] = jArr2[4] - longExtra3;
                        long longExtra4 = intent2.getLongExtra("key_delete_misc_size", 0L);
                        j16 = j19 + longExtra4;
                        jArr2[0] = jArr2[0] - longExtra4;
                        jArr2[1] = jArr2[1] - longExtra4;
                    } else {
                        j16 = 0;
                    }
                    vl1.x.q(9, intent2.getLongExtra("key_delete_time", 0L), Long.valueOf(j16));
                    cleanChattingOldUI.N6();
                }
            }, "CleanChattingLoad");
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        m2.j("MicroMsg.CleanChattingUI", "Create!!", null);
        setMMTitle(R.string.a_5);
        hideActionbarLine();
        this.f90345f = (ListView) findViewById(R.id.f40418tf);
        l4 l4Var = new l4(this);
        this.f90344e = l4Var;
        this.f90345f.setAdapter((ListAdapter) l4Var);
        this.f90347h = (TextView) findViewById(R.id.iml);
        this.f90348i = (TextView) findViewById(R.id.f40818dg2);
        this.f90346g = (TextView) findViewById(R.id.ctb);
        this.f90350n = (Button) findViewById(R.id.f43055mi1);
        Button button = (Button) findViewById(R.id.crz);
        this.f90349m = button;
        button.setEnabled(false);
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: ko1.n4$$l
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                long[] jArr = CleanChattingOldUI.C;
                this.f292305d.finish();
                return false;
            }
        });
        this.f90345f.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ko1.n4$$n
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
                long[] jArr = CleanChattingOldUI.C;
                CleanChattingOldUI cleanChattingOldUI = this.f292308d;
                cleanChattingOldUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(adapterView);
                arrayList.add(view);
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(Long.valueOf(j16));
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", cleanChattingOldUI, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(adapterView);
                arrayList2.add(view);
                arrayList2.add(Integer.valueOf(i16));
                arrayList2.add(Long.valueOf(j16));
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", cleanChattingOldUI, array2);
                l4 l4Var2 = cleanChattingOldUI.f90344e;
                HashSet hashSet = l4Var2.f292207e;
                if (!hashSet.add(Integer.valueOf(i16))) {
                    hashSet.remove(Integer.valueOf(i16));
                }
                l4Var2.notifyDataSetChanged();
                cleanChattingOldUI.L6();
                ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            }
        });
        this.f90344e.f292209g = new AdapterView.OnItemClickListener() { // from class: ko1.n4$$o
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws ClassNotFoundException {
                CleanChattingOldUI cleanChattingOldUI = this.f292309d;
                long[] jArr = CleanChattingOldUI.C;
                cleanChattingOldUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(adapterView);
                arrayList.add(view);
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(Long.valueOf(j16));
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", cleanChattingOldUI, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(adapterView);
                arrayList2.add(view);
                arrayList2.add(Integer.valueOf(i16));
                arrayList2.add(Long.valueOf(j16));
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", cleanChattingOldUI, array2);
                a item = cleanChattingOldUI.f90344e.getItem(i16);
                if (item == null) {
                    ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                    ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                    return;
                }
                if (item.f291819b[1] > 0) {
                    long[] jArrK6 = cleanChattingOldUI.K6();
                    Intent intent = new Intent(cleanChattingOldUI, (Class<?>) CleanChattingDetailOldUI.class);
                    intent.putExtra("key_username", item.f291818a);
                    intent.putExtra("key_subtype", CleanChattingOldUI.F[cleanChattingOldUI.f90356t]);
                    intent.putExtra("key_min_time", jArrK6[0]);
                    intent.putExtra("key_max_time", jArrK6[1]);
                    cleanChattingOldUI.startActivityForResult(intent, 0);
                    vl1.x.q(8, 0L, new Long[0]);
                } else {
                    tw4.e1.i(cleanChattingOldUI, R.string.b8v, R.string.jz9);
                }
                ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            }
        };
        this.f90349m.setOnClickListener(new View.OnClickListener() { // from class: ko1.n4$$p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CleanChattingOldUI cleanChattingOldUI = this.f292310d;
                long[] jArr = CleanChattingOldUI.C;
                cleanChattingOldUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingOldUI, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingOldUI, array2);
                if (cleanChattingOldUI.f90356t == 0) {
                    cleanChattingOldUI.M6(1, cleanChattingOldUI.f90352p, cleanChattingOldUI.f90351o);
                } else {
                    cleanChattingOldUI.M6(cleanChattingOldUI.f90356t, cleanChattingOldUI.f90351o, 0L);
                }
                ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f90350n.setOnClickListener(new View.OnClickListener() { // from class: ko1.n4$$q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                long[] jArr = CleanChattingOldUI.C;
                CleanChattingOldUI cleanChattingOldUI = this.f292311d;
                cleanChattingOldUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingOldUI, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingOldUI, array2);
                l4 l4Var2 = cleanChattingOldUI.f90344e;
                HashSet hashSet = l4Var2.f292207e;
                if (hashSet.size() == l4Var2.getCount()) {
                    hashSet.clear();
                } else {
                    for (int i16 = 0; i16 < l4Var2.getCount(); i16++) {
                        hashSet.add(Integer.valueOf(i16));
                    }
                }
                l4Var2.notifyDataSetChanged();
                cleanChattingOldUI.L6();
                ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(cleanChattingOldUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingOldUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        Resources resources = getResources();
        ArrayList arrayList = new ArrayList();
        String[] stringArray = resources.getStringArray(R.array.f34829ay);
        arrayList.add(new ko1.o4(this, stringArray, 0, stringArray));
        arrayList.add(new p4(this, resources.getStringArray(R.array.f34832b1), 0));
        arrayList.add(new q4(this, resources.getStringArray(R.array.f34826m), 0));
        MMFilterDialog mMFilterDialog = (MMFilterDialog) findViewById(R.id.e4f);
        mMFilterDialog.setFilterItemList(arrayList);
        if (arrayList.size() == 1) {
            mMFilterDialog.setLayoutStyle(u2.AlignLeft);
        }
        ((t0) t0.f344539d).b(this.B, "CleanChattingLoad");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ProgressDialog progressDialog = this.f90353q;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f90353q.dismiss();
        }
        super.onDestroy();
    }
}
