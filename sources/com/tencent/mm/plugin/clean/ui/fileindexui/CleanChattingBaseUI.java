package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingNewUI;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.widget.dialog.MMFilterDialog;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.u2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.support.CancellationSignal;
import ho1.k0;
import ho1.l0;
import ht4.b1;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import je0.c;
import ko1.l2;
import ko1.m2;
import ko1.n2;
import ko1.p2;
import lq1.v;
import tw4.g4;
import vz0.s$$a;
import xl1.h;

/* loaded from: classes7.dex */
public abstract class CleanChattingBaseUI extends VASActivity {
    public static final long[] H = {-2, 31536000000L, 7862400000L, -1};
    public static final int[][] I;

    /* renamed from: J */
    public static final int[][] f90305J;
    public static final int[][] K;
    public static final int[][] L;
    public Runnable F;

    /* renamed from: e */
    public int f90306e;

    /* renamed from: g */
    public Button f90308g;

    /* renamed from: h */
    public Button f90309h;

    /* renamed from: i */
    public TextView f90310i;

    /* renamed from: m */
    public Button f90311m;

    /* renamed from: n */
    public View f90312n;

    /* renamed from: o */
    public View f90313o;

    /* renamed from: p */
    public View f90314p;

    /* renamed from: q */
    public View f90315q;

    /* renamed from: r */
    public Drawable f90316r;

    /* renamed from: s */
    public long f90317s;

    /* renamed from: t */
    public long f90318t;

    /* renamed from: u */
    public k0 f90319u;

    /* renamed from: v */
    public int f90320v;

    /* renamed from: x */
    public long[] f90322x;

    /* renamed from: f */
    public final long f90307f = System.currentTimeMillis();

    /* renamed from: w */
    public long f90321w = -2;

    /* renamed from: y */
    public int f90323y = 0;

    /* renamed from: z */
    public Boolean f90324z = null;
    public int A = 0;
    public boolean B = false;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public final int[] G = new int[5];

    static {
        int[] iArr = h.R;
        int[] iArr2 = h.X;
        I = new int[][]{h.M, iArr, iArr2, h.f424668l1, iArr, iArr2};
        int[] iArr3 = h.V;
        int[] iArr4 = h.f424673x0;
        f90305J = new int[][]{null, iArr3, iArr4, h.f424671q1, iArr3, iArr4};
        int[] iArr5 = h.S;
        int[] iArr6 = h.Y;
        K = new int[][]{h.N, iArr5, iArr6, iArr5, iArr6};
        int[] iArr7 = h.T;
        int[] iArr8 = h.Z;
        L = new int[][]{h.P, iArr7, iArr8, iArr7, iArr8};
    }

    public abstract void L6(boolean z16, p2 p2Var, CancellationSignal cancellationSignal);

    public abstract void M6();

    public final void N6(int i16, int i17) {
        this.G[i16] = i17;
        U6(new int[]{i16});
    }

    public void O6() {
        X6(0L, 0, 0);
        View view = this.f90312n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "enterLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "enterLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f90313o;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "enterLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "enterLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f90314p;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "enterLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(view3, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "enterLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public int[] P6(boolean z16) {
        return (T6() ? z16 ? L : K : z16 ? f90305J : I)[this.f90320v];
    }

    public long[] Q6() {
        long[] jArr;
        long j16 = this.f90321w;
        return (j16 != -1 || (jArr = this.f90322x) == null) ? j16 > 0 ? new long[]{0, this.f90307f - j16} : new long[]{0, Database.DictDefaultMatchValue} : jArr;
    }

    public void R6(boolean z16, boolean z17) throws Resources.NotFoundException {
        Resources resources = getResources();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new l2(this, resources.getStringArray(R.array.f), 0));
        if (z16) {
            String[] stringArray = resources.getStringArray(R.array.g);
            arrayList.add(new m2(this, stringArray, 0, stringArray));
        }
        if (z17) {
            arrayList.add(new n2(this, T6() ? resources.getStringArray(R.array.b9) : resources.getStringArray(R.array.h), 0));
        }
        MMFilterDialog mMFilterDialog = (MMFilterDialog) findViewById(R.id.e4f);
        mMFilterDialog.setFilterItemList(arrayList);
        if (arrayList.size() == 1) {
            mMFilterDialog.setLayoutStyle(u2.AlignLeft);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v5 ko1.b5, still in use, count: 2, list:
          (r13v5 ko1.b5) from 0x009e: MOVE (r7v8 ko1.b5) = (r13v5 ko1.b5)
          (r13v5 ko1.b5) from 0x0098: MOVE (r7v11 ko1.b5) = (r13v5 ko1.b5)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public void S6(boolean r25, boolean r26, boolean r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI.S6(boolean, boolean, boolean):void");
    }

    public final boolean T6() {
        int i16 = this.f90306e;
        return i16 == 3 || i16 == 4;
    }

    public abstract void U6(int[] iArr);

    public abstract void V6(boolean z16);

    public final void W6(final int i16, final long j16, final long j17) {
        String str;
        int i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingBaseUI", "showDeleteConfirm, getDiskFull = " + b1.f264818a, null);
        final Resources resources = getResources();
        final o3 o3Var = new o3(this, 1, 0, true);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.yo, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.bxh);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.bxg);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.sl_);
        o3Var.m(getString(R.string.apj), getString(R.string.c5q, l0.b(j17 == 0 ? j16 : j17)));
        o3Var.o(2);
        s$$a s__a = new s$$a(o3Var);
        l3 l3Var = new l3() { // from class: ko1.k2$$p
            @Override // com.tencent.mm.ui.widget.dialog.l3
            public final void a() {
                int i18;
                final int i19;
                final int i26 = i16;
                final long j18 = j16;
                long[] jArr = CleanChattingBaseUI.H;
                final CleanChattingBaseUI cleanChattingBaseUI = this.f292157a;
                cleanChattingBaseUI.getClass();
                o3Var.z();
                boolean z16 = j17 == 0;
                final boolean z17 = z16;
                tw4.t4 t4Var = new tw4.t4() { // from class: ko1.k2$$b
                    @Override // tw4.t4
                    public final void onMMMenuItemSelected(MenuItem menuItem, int i27) {
                        int i28 = i26;
                        long j19 = j18;
                        long[] jArr2 = CleanChattingBaseUI.H;
                        CleanChattingBaseUI cleanChattingBaseUI2 = cleanChattingBaseUI;
                        cleanChattingBaseUI2.getClass();
                        final CancellationSignal cancellationSignal = new CancellationSignal();
                        com.tencent.mm.ui.widget.dialog.o3 o3Var2 = new com.tencent.mm.ui.widget.dialog.o3(cleanChattingBaseUI2, 2, 0, false);
                        View viewInflate2 = LayoutInflater.from(cleanChattingBaseUI2).inflate(R.layout.b6y, (ViewGroup) null);
                        View viewFindViewById = viewInflate2.findViewById(R.id.ilt);
                        View viewFindViewById2 = viewInflate2.findViewById(R.id.d2a);
                        View viewFindViewById3 = viewInflate2.findViewById(R.id.dsh);
                        final TextView textView4 = (TextView) viewInflate2.findViewById(R.id.fxu);
                        final TextView textView5 = (TextView) viewInflate2.findViewById(R.id.enk);
                        textView4.setText(cleanChattingBaseUI2.getString(R.string.b8w, 0));
                        textView5.setText("");
                        final TextView textView6 = (TextView) o3Var2.f198538g.findViewById(R.id.b1e);
                        textView6.setBackgroundColor(cleanChattingBaseUI2.getColor(R.color.a9e));
                        textView6.setTextColor(cleanChattingBaseUI2.getColor(R.color.vs));
                        o3Var2.w(cleanChattingBaseUI2.getString(R.string.b8d));
                        o3Var2.F = new com.tencent.mm.ui.widget.dialog.l3() { // from class: ko1.k2$$j
                            @Override // com.tencent.mm.ui.widget.dialog.l3
                            public final void a() {
                                long[] jArr3 = CleanChattingBaseUI.H;
                                cancellationSignal.cancel();
                                textView6.setVisibility(8);
                                textView4.setText(R.string.b8h);
                                textView5.setText("");
                            }
                        };
                        o3Var2.j(viewInflate2);
                        o3Var2.A();
                        o2 o2Var = new o2(cleanChattingBaseUI2, textView6, viewFindViewById, j19, viewFindViewById3, textView4, textView5, o3Var2, viewFindViewById2, i28);
                        HashMap map = new HashMap();
                        map.put("storage_manage_sessionid", cleanChattingBaseUI2.f90319u.f263675b);
                        map.put("chat_history_remove_scene", Integer.valueOf(cleanChattingBaseUI2 instanceof CleanChattingNewUI ? 2 : cleanChattingBaseUI2.f90306e == 0 ? 3 : 1));
                        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                        boolean z18 = z17;
                        ((kq1.a) vVar).yc(z18 ? "chat_history_text_remove_ack" : "chat_history_remove_ack", "view_clk", map, 32903);
                        cleanChattingBaseUI2.L6(z18, o2Var, cancellationSignal);
                    }
                };
                if (z16) {
                    i18 = R.string.n7s;
                    i19 = R.string.n7q;
                } else {
                    i18 = R.string.n7r;
                    i19 = R.string.n7p;
                }
                int iB = is4.a.b(cleanChattingBaseUI, 14);
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cleanChattingBaseUI, 1, true);
                i1Var.q(cleanChattingBaseUI.getString(i18), 17, iB);
                final Resources resources2 = resources;
                i1Var.f198461i = new tw4.o4() { // from class: ko1.k2$$c
                    @Override // tw4.o4
                    public final void onCreateMMMenu(g4 g4Var) throws Resources.NotFoundException {
                        long[] jArr2 = CleanChattingBaseUI.H;
                        g4Var.x(1, i19, resources2.getColor(R.color.a31));
                    }
                };
                i1Var.f198469q = t4Var;
                i1Var.u();
            }
        };
        o3Var.D = s__a;
        o3Var.E = l3Var;
        if (j17 == 0) {
            textView.setText(R.string.n7x);
            textView2.setText(R.string.n7v);
            str = "chat_history_text_confirm_float";
        } else {
            textView.setText(R.string.n7w);
            textView2.setText(R.string.n7t);
            if (j17 < j16) {
                textView3.setText(getString(R.string.n7u, l0.b(j16 - j17)));
                textView3.setVisibility(0);
            }
            str = "chat_history_remove_confirm_float";
        }
        o3Var.j(viewInflate);
        o3Var.A();
        HashMap map = new HashMap();
        map.put("storage_manage_sessionid", this.f90319u.f263675b);
        if (this instanceof CleanChattingNewUI) {
            i17 = 2;
        } else {
            i17 = this.f90306e == 0 ? 3 : 1;
        }
        map.put("chat_history_remove_scene", Integer.valueOf(i17));
        ((kq1.a) ((v) n0.c(v.class))).yc(str, "view_exp", map, 32903);
    }

    public void X6(long j16, int i16, int i17) {
        Y6(j16, j16, i16, i17, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Y6(long j16, long j17, int i16, int i17, boolean z16) {
        String string;
        boolean zT6 = T6();
        boolean z17 = true;
        this.f90308g.setEnabled(i17 < i16 && i16 > 0);
        this.f90309h.setEnabled(i17 > 0);
        this.f90311m.setEnabled(zT6 || i17 > 0);
        if (zT6 || j16 <= 0) {
            this.f90310i.setText("");
            this.f90315q.setEnabled(false);
        } else {
            if (z16) {
                String string2 = getString(R.string.d7_, l0.b(j16));
                SpannableString spannableString = new SpannableString(string2 + "  ");
                spannableString.setSpan(new ImageSpan(this.f90316r, 0), string2.length() + 1, string2.length() + 2, 33);
                string = spannableString;
            } else {
                z17 = false;
                string = getString(R.string.bom, l0.b(j16));
            }
            this.f90310i.setText(string);
            this.f90315q.setEnabled(z17);
        }
        this.f90317s = j16;
        this.f90318t = j17;
        View view = this.f90312n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "updateSelection", "(JJIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "updateSelection", "(JJIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f90313o;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "updateSelection", "(JJIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "updateSelection", "(JJIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f90314p;
        int i18 = i16 == 0 ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i18));
        Collections.reverse(arrayList3);
        a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "updateSelection", "(JJIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(view3, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "updateSelection", "(JJIIZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f90306e = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingBaseUI", "Enter CleanChattingUI, scene = " + this.f90306e, null);
        this.f90319u = k0.f263672p.a(getIntent().getIntExtra("session", -1));
        if (isFragmentMode()) {
            getSupportActionBar().o();
        }
        hideActionbarLine();
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: ko1.k2$$a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                long[] jArr = CleanChattingBaseUI.H;
                this.f292120d.finish();
                return false;
            }
        });
        setNavigationbarColor(getColor(R.color.agj));
        LayoutInflater.from(this).inflate(is4.a.D(this) ? R.layout.e0n : R.layout.yq, (ViewGroup) findViewById(R.id.sgw), true);
        this.f90310i = (TextView) findViewById(R.id.ctb);
        Button button = (Button) findViewById(R.id.mi1);
        this.f90308g = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: ko1.k2$$k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                long[] jArr = CleanChattingBaseUI.H;
                CleanChattingBaseUI cleanChattingBaseUI = this.f292152d;
                cleanChattingBaseUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingBaseUI, array);
                cleanChattingBaseUI.V6(true);
                ie0.a.h(cleanChattingBaseUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        Button button2 = (Button) findViewById(R.id.u3d);
        this.f90309h = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: ko1.k2$$l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                long[] jArr = CleanChattingBaseUI.H;
                CleanChattingBaseUI cleanChattingBaseUI = this.f292153d;
                cleanChattingBaseUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingBaseUI, array);
                cleanChattingBaseUI.V6(false);
                ie0.a.h(cleanChattingBaseUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        if (T6()) {
            Button button3 = (Button) findViewById(R.id.d2_);
            this.f90311m = button3;
            button3.setOnClickListener(new View.OnClickListener() { // from class: ko1.k2$$m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    long[] jArr = CleanChattingBaseUI.H;
                    CleanChattingBaseUI cleanChattingBaseUI = this.f292154d;
                    cleanChattingBaseUI.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingBaseUI, array);
                    cleanChattingBaseUI.M6();
                    ie0.a.h(cleanChattingBaseUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        } else {
            Button button4 = (Button) findViewById(R.id.crz);
            this.f90311m = button4;
            button4.setOnClickListener(new View.OnClickListener() { // from class: ko1.k2$$n
                /* JADX WARN: Removed duplicated region for block: B:10:0x00f7  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void onClick(android.view.View r19) {
                    /*
                        Method dump skipped, instructions count: 267
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ko1.k2$$n.onClick(android.view.View):void");
                }
            });
        }
        this.f90311m.setEnabled(false);
        this.f90311m.setVisibility(0);
        this.f90312n = findViewById(R.id.i3p);
        this.f90313o = findViewById(R.id.iml);
        this.f90314p = findViewById(R.id.dg2);
        this.f90315q = findViewById(R.id.saq);
        this.f90316r = gk.e(this, R.raw.info_circle_regular, getColor(R.color.tk));
        int dimension = (int) (getResources().getDimension(R.dimen.aii) * is4.a.m(this));
        this.f90316r.setBounds(0, 0, dimension, dimension);
        this.f90315q.setOnClickListener(new View.OnClickListener() { // from class: ko1.k2$$o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                long[] jArr = CleanChattingBaseUI.H;
                CleanChattingBaseUI cleanChattingBaseUI = this.f292156d;
                cleanChattingBaseUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", cleanChattingBaseUI, array);
                long j16 = cleanChattingBaseUI.f90317s;
                com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(cleanChattingBaseUI, 2, 0, true);
                View viewInflate = LayoutInflater.from(cleanChattingBaseUI).inflate(R.layout.yo, (ViewGroup) null);
                String strB = ho1.l0.b(j16);
                ((TextView) viewInflate.findViewById(R.id.bxh)).setText(cleanChattingBaseUI.getString(R.string.d7_, strB));
                TextView textView = (TextView) viewInflate.findViewById(R.id.bxg);
                textView.setText(cleanChattingBaseUI.getString(R.string.d78, strB));
                textView.setGravity(8388659);
                o3Var.j(viewInflate);
                o3Var.v(1);
                o3Var.w(cleanChattingBaseUI.getString(R.string.b8n));
                o3Var.F = new s$$a(o3Var);
                o3Var.A();
                ie0.a.h(cleanChattingBaseUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingBaseUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        boolean zT6 = T6();
        Intent intent = getIntent();
        v vVar = (v) n0.c(v.class);
        int i16 = 2;
        if (!zT6) {
            kq1.a aVar = (kq1.a) vVar;
            aVar.pe(this.f90311m, "chat_history_remove");
            aVar.Wd(this.f90311m, "storage_manage_sessionid", this.f90319u.f263675b);
            Button button5 = this.f90311m;
            if (!(this instanceof CleanChattingNewUI)) {
                i16 = this.f90306e == 0 ? 3 : 1;
            }
            aVar.Wd(button5, "chat_history_remove_scene", Integer.valueOf(i16));
            aVar.ae(this.f90311m, 8, 32903);
            return;
        }
        String stringExtra = intent.getStringExtra("cleanSessionID");
        long longExtra = intent.getLongExtra("totalSize", 0L);
        kq1.a aVar2 = (kq1.a) vVar;
        aVar2.Ld(this, qq1.c.VisualContentSelectionPage);
        aVar2.Wd(this, "cache_remove_sessionid", stringExtra);
        aVar2.Wd(this, "storage_manage_sessionid", this.f90319u.f263675b);
        aVar2.pe(this.f90311m, "visual_content_ack");
        aVar2.Wd(this.f90311m, "cache_remove_sessionid", stringExtra);
        aVar2.Wd(this.f90311m, "storage_manage_sessionid", this.f90319u.f263675b);
        aVar2.Wd(this.f90311m, "cache_visual_type", Integer.valueOf(intent.getBooleanExtra("isSent", false) ? 1 : 2));
        aVar2.Wd(this.f90311m, "visual_view_type", Integer.valueOf(this instanceof CleanChattingNewUI ? 1 : 2));
        aVar2.Wd(this.f90311m, "visual_total_size", Long.valueOf(longExtra));
        aVar2.da(this.f90311m, new tq1.a() { // from class: ko1.k2$$r
            @Override // tq1.a
            public final Map b(String str) {
                long[] jArr = CleanChattingBaseUI.H;
                CleanChattingBaseUI cleanChattingBaseUI = this.f292164a;
                cleanChattingBaseUI.getClass();
                return "view_clk".equals(str) ? Collections.singletonMap("visual_selected_size", Long.valueOf(cleanChattingBaseUI.f90317s)) : Collections.emptyMap();
            }
        });
        aVar2.ae(this.f90311m, 8, 32903);
    }
}
