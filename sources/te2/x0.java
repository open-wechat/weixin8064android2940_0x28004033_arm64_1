package te2;

import android.content.res.Resources;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.b5;
import pp2.qa;
import qb2.dd;
import qb2.e4;
import qb2.nc;
import wq4.e51;
import wq4.f51;
import wq4.jm1;
import wq4.jo1;
import wq4.jp1;
import wq4.km1;
import wq4.nt1;
import wq4.or1;
import wq4.oy3;
import wq4.pr1;
import wq4.q00;
import wq4.rv1;
import wq4.ur1;
import wq4.v05;
import wq4.x24;
import wq4.xr1;
import wq4.y24;
import x52.nl;
import yc2.i4;

/* loaded from: classes6.dex */
public final class x0 implements f {
    public xr1 A;
    public f51 B;
    public kotlinx.coroutines.q2 C;
    public final kotlinx.coroutines.x0 D;

    /* renamed from: d */
    public final AppCompatActivity f364106d;

    /* renamed from: e */
    public final String f364107e;

    /* renamed from: f */
    public final boolean f364108f;

    /* renamed from: g */
    public g f364109g;

    /* renamed from: h */
    public int f364110h;

    /* renamed from: i */
    public String f364111i;

    /* renamed from: m */
    public String f364112m;

    /* renamed from: n */
    public int f364113n;

    /* renamed from: o */
    public String f364114o;

    /* renamed from: p */
    public String f364115p;

    /* renamed from: q */
    public rv1 f364116q;

    /* renamed from: r */
    public boolean f364117r;

    /* renamed from: s */
    public boolean f364118s;

    /* renamed from: t */
    public final long f364119t;

    /* renamed from: u */
    public final String f364120u;

    /* renamed from: v */
    public final long f364121v;

    /* renamed from: w */
    public final String f364122w;

    /* renamed from: x */
    public final int f364123x;

    /* renamed from: y */
    public final e f364124y;

    /* renamed from: z */
    public xr1 f364125z;

    /* JADX WARN: Multi-variable type inference failed */
    public x0(AppCompatActivity activity) throws Resources.NotFoundException {
        String string;
        androidx.lifecycle.j0 j0Var;
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f364106d = activity;
        this.f364107e = "FinderLiveLotteryCreatePresenter";
        nl nlVar = nl.f420402a;
        boolean zB = false;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) nl.f420566u3).getValue()).p()).intValue() == 1;
        this.f364108f = z16;
        this.f364111i = "";
        this.f364112m = "";
        this.f364114o = "";
        this.f364115p = "";
        this.f364120u = "";
        this.f364122w = "";
        e eVar = new e();
        this.f364124y = eVar;
        kotlinx.coroutines.x0 x0VarB = kotlinx.coroutines.y0.b();
        this.D = x0VarB;
        this.f364119t = activity.getIntent().getLongExtra("KEY_PARAMS_LIVE_ID", 0L);
        this.f364121v = activity.getIntent().getLongExtra("KEY_PARAMS_OBJECT_ID", 0L);
        String stringExtra = activity.getIntent().getStringExtra("KEY_PARAMS_NONCE_ID");
        this.f364120u = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = activity.getIntent().getStringExtra("KEY_PARAMS_ANCHOR_USERNAME");
        String str = stringExtra2 == null ? "" : stringExtra2;
        this.f364122w = str;
        int intExtra = activity.getIntent().getIntExtra("KEY_PARAMS_LOTTERY_SOURCE", 0);
        this.f364123x = intExtra;
        b bVarA = eVar.a();
        if (bVarA != null) {
            bVarA.f363869e = true;
        }
        this.f364110h = bVarA != null ? bVarA.f363867c : 1;
        if (bVarA == null || (string = bVarA.f363865a) == null) {
            string = activity.getResources().getString(R.string.dp5);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        this.f364111i = string;
        tb2.e eVar2 = tb2.e.f363001m;
        if (eVar2 != null && (j0Var = ((qe2.z2) eVar2.a(qe2.z2.class)).f336342p) != null) {
            zB = kotlin.jvm.internal.o.b(j0Var.getValue(), Boolean.TRUE);
        }
        if (zB) {
            c();
        } else {
            kotlinx.coroutines.l.d(x0VarB, null, null, new n0(this, null), 3, null);
        }
        qp2.f fVarA = qp2.c.a(qp2.f.f338740d, activity, null, 0L, null, 14, null);
        fVarA.a();
        jm1 jm1Var = new jm1();
        jm1Var.set(2, str);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 8400;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetlotterypreparedata";
        lVar.f66574a = jm1Var;
        lVar.f66575b = new km1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((b5) bv4.n0.c(b5.class))).aa();
        iVarAa.k(oVarA);
        ma5.g gVarJ = iVarAa.j();
        if (activity instanceof MMActivity) {
            gVarJ.m((c65.b) activity);
        }
        gVarJ.K(new u0(fVarA, this));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreatePresenter", "showAttendTypeCompatibility: " + z16 + ",lotterySource:" + intExtra, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v39, types: [te2.w] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [wq4.xr1] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v51, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v96 */
    public void J(int i16) throws JSONException, Resources.NotFoundException {
        Integer num;
        Editable editable;
        Integer num2;
        String string;
        e eVar = this.f364124y;
        v05 v05Var = eVar.f363905f;
        boolean z16 = v05Var != null && v05Var.getBoolean(1);
        if (i16 == 0 && z16) {
            g gVar = this.f364109g;
            if (gVar != null) {
                v05 v05Var2 = eVar.f363905f;
                if (v05Var2 == null || (string = v05Var2.getString(2)) == null) {
                    string = "";
                }
                MMActivity mMActivity = ((o2) gVar).f363996e;
                com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(mMActivity);
                View viewInflate = LayoutInflater.from(mMActivity).inflate(R.layout.deq, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(R.id.qc8);
                if (string.length() == 0) {
                    string = mMActivity.getString(R.string.lj0);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
                textView.setText(string);
                viewInflate.findViewById(R.id.c9z).setOnClickListener(new g2(v1Var));
                v1Var.k(viewInflate);
                v1Var.q();
            }
            if (eVar.b() == i16) {
                eVar.g(i16);
            }
        } else {
            eVar.g(i16);
        }
        g gVar2 = this.f364109g;
        if (gVar2 != null) {
            int iB = eVar.b();
            o2 o2Var = (o2) gVar2;
            View view = o2Var.f364012s;
            if (view == null) {
                num = 0;
            } else {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                num = 0;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "onSelectPrizeSource", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "onSelectPrizeSource", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            f fVar = o2Var.f363997f;
            if (iB != 0) {
                View view2 = o2Var.f363995d;
                if (iB == 1) {
                    Integer num3 = num;
                    editable = null;
                    View view3 = o2Var.D;
                    if (view3 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(num3);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view4 = o2Var.X;
                    if (view4 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view4, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view5 = o2Var.Y;
                    if (view5 != null) {
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view5, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    ((TextView) view2.findViewById(R.id.l54)).setText(view2.getContext().getString(R.string.dro));
                    View viewFindViewById = view2.findViewById(R.id.bx9);
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(num3);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view6 = o2Var.f364012s;
                    if (view6 != null) {
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(8);
                        Collections.reverse(arrayList6);
                        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                        ie0.a.f(view6, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view7 = o2Var.f364014t;
                    if (view7 != null) {
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add(8);
                        Collections.reverse(arrayList7);
                        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                        ie0.a.f(view7, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view8 = o2Var.V;
                    if (view8 != null) {
                        ArrayList arrayList8 = new ArrayList();
                        arrayList8.add(num3);
                        Collections.reverse(arrayList8);
                        ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
                        ie0.a.f(view8, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view9 = o2Var.f363994J;
                    if (view9 != null) {
                        ArrayList arrayList9 = new ArrayList();
                        arrayList9.add(8);
                        Collections.reverse(arrayList9);
                        ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
                        ie0.a.f(view9, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view10 = o2Var.f364009q1;
                    if (view10 != null) {
                        ArrayList arrayList10 = new ArrayList();
                        arrayList10.add(8);
                        Collections.reverse(arrayList10);
                        ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
                        ie0.a.f(view10, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchProductPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    EditText editText = o2Var.C;
                    if (editText != null) {
                        editText.setText("");
                    }
                    if (fVar != null) {
                        ((x0) fVar).v(new b(null, null, 3, false, false, 0, 0, null, 251, null));
                    }
                    if (((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Xd()) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", 20);
                        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        qa.L6((qa) mVarC, i4.f434010o, jSONObject.toString(), null, 4, null);
                    } else {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type", 9);
                        bv4.m mVarC2 = bv4.n0.c(qa.class);
                        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                        yc2.a1 a1Var = yc2.a1.f433727e;
                        qa.wf((qa) mVarC2, 6L, jSONObject2.toString(), null, 4, null);
                    }
                } else if (iB != 2) {
                    if (iB == 3) {
                        ((TextView) view2.findViewById(R.id.l54)).setText(view2.getContext().getString(R.string.mkr));
                        View view11 = o2Var.D;
                        if (view11 != null) {
                            ArrayList arrayList11 = new ArrayList();
                            ThreadLocal threadLocal6 = je0.c.f279565a;
                            arrayList11.add(8);
                            Collections.reverse(arrayList11);
                            ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
                            ie0.a.f(view11, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        View view12 = o2Var.X;
                        if (view12 != null) {
                            ArrayList arrayList12 = new ArrayList();
                            ThreadLocal threadLocal7 = je0.c.f279565a;
                            arrayList12.add(8);
                            Collections.reverse(arrayList12);
                            ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
                            ie0.a.f(view12, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        View view13 = o2Var.Y;
                        if (view13 == null) {
                            num2 = num;
                        } else {
                            ArrayList arrayList13 = new ArrayList();
                            ThreadLocal threadLocal8 = je0.c.f279565a;
                            num2 = num;
                            arrayList13.add(num2);
                            Collections.reverse(arrayList13);
                            ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
                            ie0.a.f(view13, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        ViewGroup viewGroup = o2Var.Q;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(8);
                        }
                        View view14 = o2Var.V;
                        if (view14 != null) {
                            ArrayList arrayList14 = new ArrayList();
                            ThreadLocal threadLocal9 = je0.c.f279565a;
                            arrayList14.add(8);
                            Collections.reverse(arrayList14);
                            ie0.a.d(view14, arrayList14.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view14.setVisibility(((Integer) arrayList14.get(0)).intValue());
                            ie0.a.f(view14, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        View view15 = o2Var.f363994J;
                        if (view15 != null) {
                            ArrayList arrayList15 = new ArrayList();
                            ThreadLocal threadLocal10 = je0.c.f279565a;
                            arrayList15.add(num2);
                            Collections.reverse(arrayList15);
                            ie0.a.d(view15, arrayList15.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view15.setVisibility(((Integer) arrayList15.get(0)).intValue());
                            ie0.a.f(view15, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        View view16 = o2Var.f364009q1;
                        if (view16 != null) {
                            ArrayList arrayList16 = new ArrayList();
                            ThreadLocal threadLocal11 = je0.c.f279565a;
                            arrayList16.add(8);
                            Collections.reverse(arrayList16);
                            ie0.a.d(view16, arrayList16.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view16.setVisibility(((Integer) arrayList16.get(0)).intValue());
                            ie0.a.f(view16, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        View view17 = o2Var.f364012s;
                        if (view17 != null) {
                            ArrayList arrayList17 = new ArrayList();
                            ThreadLocal threadLocal12 = je0.c.f279565a;
                            arrayList17.add(8);
                            Collections.reverse(arrayList17);
                            ie0.a.d(view17, arrayList17.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view17.setVisibility(((Integer) arrayList17.get(0)).intValue());
                            ie0.a.f(view17, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        View viewFindViewById2 = view2.findViewById(R.id.bx9);
                        ArrayList arrayList18 = new ArrayList();
                        ThreadLocal threadLocal13 = je0.c.f279565a;
                        arrayList18.add(8);
                        Collections.reverse(arrayList18);
                        ie0.a.d(viewFindViewById2, arrayList18.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList18.get(0)).intValue());
                        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        if (fVar != null) {
                            String string2 = view2.getContext().getString(R.string.mkr);
                            kotlin.jvm.internal.o.f(string2, "getString(...)");
                            x0 x0Var = (x0) fVar;
                            x0Var.f364114o = string2;
                            x0Var.f(x0Var.f364110h, false);
                        }
                        EditText editText2 = o2Var.C;
                        if (editText2 != null) {
                            editText2.setText("");
                        }
                        if (fVar != null) {
                            xr1 xr1Var = new xr1();
                            xr1Var.set(0, 3);
                            ((x0) fVar).f364125z = xr1Var;
                        }
                        View view18 = o2Var.f364014t;
                        if (view18 != null) {
                            ArrayList arrayList19 = new ArrayList();
                            arrayList19.add(num2);
                            Collections.reverse(arrayList19);
                            ie0.a.d(view18, arrayList19.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view18.setVisibility(((Integer) arrayList19.get(0)).intValue());
                            ie0.a.f(view18, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGameTeamUpPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        View view19 = o2Var.f364014t;
                        if (view19 != null) {
                            view19.setEnabled(false);
                        }
                        if (fVar != null) {
                            ((x0) fVar).v(new b(null, null, 5, false, false, 0, 0, null, 251, null));
                        }
                    }
                    editable = null;
                } else {
                    Integer num4 = num;
                    if (fVar != null) {
                        x0 x0Var2 = (x0) fVar;
                        if (x0Var2.B == null) {
                            kotlinx.coroutines.q2 q2Var = x0Var2.C;
                            if (!(q2Var != null && ((kotlinx.coroutines.a) q2Var).a())) {
                                x0Var2.C = kotlinx.coroutines.l.d(x0Var2.D, null, null, new w0(x0Var2, null), 3, null);
                            }
                        }
                    }
                    ((TextView) view2.findViewById(R.id.l54)).setText(view2.getContext().getString(R.string.lj2));
                    View view20 = o2Var.D;
                    if (view20 != null) {
                        ArrayList arrayList20 = new ArrayList();
                        ThreadLocal threadLocal14 = je0.c.f279565a;
                        arrayList20.add(8);
                        Collections.reverse(arrayList20);
                        ie0.a.d(view20, arrayList20.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view20.setVisibility(((Integer) arrayList20.get(0)).intValue());
                        ie0.a.f(view20, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view21 = o2Var.Y;
                    if (view21 != null) {
                        ArrayList arrayList21 = new ArrayList();
                        ThreadLocal threadLocal15 = je0.c.f279565a;
                        arrayList21.add(8);
                        Collections.reverse(arrayList21);
                        ie0.a.d(view21, arrayList21.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view21.setVisibility(((Integer) arrayList21.get(0)).intValue());
                        ie0.a.f(view21, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view22 = o2Var.X;
                    if (view22 != null) {
                        ArrayList arrayList22 = new ArrayList();
                        ThreadLocal threadLocal16 = je0.c.f279565a;
                        arrayList22.add(num4);
                        Collections.reverse(arrayList22);
                        ie0.a.d(view22, arrayList22.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view22.setVisibility(((Integer) arrayList22.get(0)).intValue());
                        ie0.a.f(view22, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    ViewGroup viewGroup2 = o2Var.Q;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(8);
                    }
                    View view23 = o2Var.V;
                    if (view23 != null) {
                        ArrayList arrayList23 = new ArrayList();
                        ThreadLocal threadLocal17 = je0.c.f279565a;
                        arrayList23.add(8);
                        Collections.reverse(arrayList23);
                        ie0.a.d(view23, arrayList23.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view23.setVisibility(((Integer) arrayList23.get(0)).intValue());
                        ie0.a.f(view23, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view24 = o2Var.f363994J;
                    if (view24 != null) {
                        ArrayList arrayList24 = new ArrayList();
                        ThreadLocal threadLocal18 = je0.c.f279565a;
                        arrayList24.add(num4);
                        Collections.reverse(arrayList24);
                        ie0.a.d(view24, arrayList24.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view24.setVisibility(((Integer) arrayList24.get(0)).intValue());
                        ie0.a.f(view24, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view25 = o2Var.f364009q1;
                    if (view25 != null) {
                        ArrayList arrayList25 = new ArrayList();
                        ThreadLocal threadLocal19 = je0.c.f279565a;
                        arrayList25.add(num4);
                        Collections.reverse(arrayList25);
                        ie0.a.d(view25, arrayList25.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view25.setVisibility(((Integer) arrayList25.get(0)).intValue());
                        ie0.a.f(view25, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view26 = o2Var.f364012s;
                    if (view26 != null) {
                        ArrayList arrayList26 = new ArrayList();
                        ThreadLocal threadLocal20 = je0.c.f279565a;
                        arrayList26.add(num4);
                        Collections.reverse(arrayList26);
                        ie0.a.d(view26, arrayList26.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view26.setVisibility(((Integer) arrayList26.get(0)).intValue());
                        ie0.a.f(view26, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View viewFindViewById3 = view2.findViewById(R.id.bx9);
                    ArrayList arrayList27 = new ArrayList();
                    ThreadLocal threadLocal21 = je0.c.f279565a;
                    arrayList27.add(8);
                    Collections.reverse(arrayList27);
                    ie0.a.d(viewFindViewById3, arrayList27.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList27.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    EditText editText3 = o2Var.C;
                    if (editText3 != null) {
                        editText3.setText("");
                    }
                    if (fVar != null) {
                        editable = null;
                        ((x0) fVar).L(null, null);
                    } else {
                        editable = null;
                    }
                    ?? r26 = o2Var.W;
                    if (r26 != 0) {
                        r26.b(fVar != null ? ((x0) fVar).A : editable, fVar != null ? ((x0) fVar).n() : editable);
                    }
                    View view27 = o2Var.f364014t;
                    if (view27 != null) {
                        ArrayList arrayList28 = new ArrayList();
                        arrayList28.add(num4);
                        Collections.reverse(arrayList28);
                        ie0.a.d(view27, arrayList28.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view27.setVisibility(((Integer) arrayList28.get(0)).intValue());
                        ie0.a.f(view27, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback", "switchGiftPrize", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view28 = o2Var.f364014t;
                    if (view28 != null) {
                        view28.setEnabled(false);
                    }
                    if (fVar != null) {
                        ((x0) fVar).v(new b(null, null, 0, false, false, 0, 0, null, 251, null));
                    }
                }
            } else {
                editable = null;
                o2Var.p();
            }
            int iC = fVar != null ? ((x0) fVar).f364124y.c() : 3;
            EditText editText4 = o2Var.A;
            Editable text = editText4 != null ? editText4.getText() : editable;
            if (text == null || text.length() == 0) {
                EditText editText5 = o2Var.A;
                if (editText5 == null) {
                    return;
                }
                editText5.setHint(String.valueOf(iC));
                return;
            }
            EditText editText6 = o2Var.A;
            if (editText6 != null) {
                editText6.setText(String.valueOf(iC));
            }
        }
    }

    public void L(Integer num, List list) {
        xr1 xr1Var;
        x24 x24Var;
        if (num == null) {
            xr1Var = this.A;
        } else {
            xr1 xr1Var2 = this.f364124y.f363902c;
            x24 x24Var2 = (x24) xr1Var2.getCustom(2);
            if (x24Var2 != null) {
                x24Var2.set(0, Integer.valueOf(num.intValue()));
            }
            if (list != null && (x24Var = (x24) xr1Var2.getCustom(2)) != null) {
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    t2 t2Var = (t2) it.next();
                    y24 y24Var = new y24();
                    y24Var.set(0, t2Var.f364071c);
                    y24Var.set(1, t2Var.f364072d);
                    arrayList.add(y24Var);
                }
                x24Var.set(1, new LinkedList(arrayList));
            }
            xr1Var = xr1Var2;
        }
        this.f364125z = xr1Var;
        this.A = xr1Var;
    }

    public final void c() {
        AppCompatActivity appCompatActivity = this.f364106d;
        MMActivity mMActivity = appCompatActivity instanceof MMActivity ? (MMActivity) appCompatActivity : null;
        if (mMActivity != null) {
            mMActivity.addTextOptionMenu(0, ((MMActivity) appCompatActivity).getResources().getString(R.string.dxs), new o0(this));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e() {
        /*
            r7 = this;
            boolean r0 = r7.f364117r
            boolean r1 = r7.f364118s
            r0 = r0 & r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isValidClaimPrize lastLotteryClaimPrizeType:"
            r1.<init>(r2)
            te2.e r2 = r7.f364124y
            int r3 = r2.f363913n
            r1.append(r3)
            java.lang.String r3 = ",customClaimPrizeContent:"
            r1.append(r3)
            java.lang.String r3 = r7.f364115p
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = r7.f364107e
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r4)
            int r1 = r2.f363913n
            r2 = 2
            r5 = 0
            r6 = 1
            if (r1 != r2) goto L3e
            java.lang.String r1 = r7.f364115p
            int r1 = r1.length()
            if (r1 <= 0) goto L38
            r1 = r6
            goto L39
        L38:
            r1 = r5
        L39:
            if (r1 == 0) goto L3c
            goto L3e
        L3c:
            r1 = r5
            goto L3f
        L3e:
            r1 = r6
        L3f:
            r0 = r0 & r1
            int r1 = r7.f364110h
            switch(r1) {
                case 1: goto L78;
                case 2: goto L78;
                case 3: goto L5d;
                case 4: goto L78;
                case 5: goto L78;
                case 6: goto L46;
                default: goto L45;
            }
        L45:
            goto L79
        L46:
            wq4.rv1 r1 = r7.f364116q
            if (r1 == 0) goto L79
            r2 = 4
            java.lang.String r1 = r1.getString(r2)
            if (r1 == 0) goto L79
            int r1 = r1.length()
            if (r1 <= 0) goto L59
            r1 = r6
            goto L5a
        L59:
            r1 = r5
        L5a:
            if (r1 != r6) goto L79
            goto L78
        L5d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isValidWording wording:"
            r1.<init>(r2)
            java.lang.String r2 = r7.f364112m
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r4)
            java.lang.String r1 = r7.f364112m
            int r1 = r1.length()
            if (r1 <= 0) goto L79
        L78:
            r5 = r6
        L79:
            r0 = r0 & r5
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "checkLotteryState type:"
            r1.<init>(r2)
            int r2 = r7.f364110h
            r1.append(r2)
            java.lang.String r2 = ",canConfirm:"
            r1.append(r2)
            r1.append(r0)
            r2 = 33
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.x0.e():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(int r12, boolean r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.x0.f(int, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i(ur1 ur1Var, int i16) throws JSONException, NumberFormatException {
        String string;
        rb2.l0 l0Var;
        long j16;
        String string2;
        AppCompatActivity appCompatActivity = this.f364106d;
        r3 r3VarG = r3.g(appCompatActivity, appCompatActivity.getString(R.string.zq), true, 3, null);
        tb2.e eVar = tb2.e.f363001m;
        if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).Q) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).cb(2);
        } else if (this.f364110h == 1) {
            if (this.f364112m.length() > 0) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433885m, this.f364112m);
            }
        }
        if (ur1Var == null) {
            e eVar2 = this.f364124y;
            int iC = eVar2.c();
            com.tencent.mm.sdk.platformtools.m2.j(this.f364107e, "getCreateParamsFromMethodItem, default duration = " + iC, null);
            long j17 = this.f364119t;
            long j18 = this.f364121v;
            String str = this.f364120u;
            int i17 = iC * 60;
            String str2 = this.f364114o;
            int i18 = this.f364110h;
            String str3 = this.f364112m;
            int i19 = rb2.k0.f343987v;
            int i26 = this.f364113n;
            long jD = eVar2.d();
            tb2.e eVar3 = tb2.e.f363001m;
            com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(eVar3 != null ? ((zd2.x0) eVar3.a(zd2.x0.class)).f444314n : null);
            pr1 pr1Var = new pr1();
            pr1Var.set(0, Integer.valueOf(eVar2.f363913n));
            pr1Var.set(1, this.f364115p);
            xr1 xr1Var = this.f364125z;
            rv1 rv1Var = this.f364116q;
            if (rv1Var != null) {
                j16 = j18;
                string2 = rv1Var.getString(4);
            } else {
                j16 = j18;
                string2 = null;
            }
            l0Var = new rb2.l0(j17, j16, str, i17, str2, i18, str3, 0, i26, jD, gVarB, pr1Var, i16, xr1Var, string2);
        } else {
            long j19 = this.f364119t;
            long j26 = this.f364121v;
            String str4 = this.f364120u;
            int integer = ur1Var.getInteger(1);
            String strValueOf = String.valueOf(ur1Var.getString(2));
            or1 or1Var = (or1) ur1Var.getCustom(3);
            int integer2 = or1Var != null ? or1Var.getInteger(0) : 0;
            int i27 = rb2.k0.f343987v;
            or1 or1Var2 = (or1) ur1Var.getCustom(3);
            if (or1Var2 == null || (string = or1Var2.getString(1)) == null) {
                string = "";
            }
            String str5 = string;
            int integer3 = ur1Var.getInteger(4);
            long j27 = ur1Var.getLong(5);
            tb2.e eVar4 = tb2.e.f363001m;
            com.tencent.mm.protobuf.g gVarB2 = com.tencent.mm.protobuf.g.b(eVar4 != null ? ((zd2.x0) eVar4.a(zd2.x0.class)).f444314n : null);
            pr1 pr1Var2 = (pr1) ur1Var.getCustom(6);
            xr1 xr1Var2 = (xr1) ur1Var.getCustom(9);
            or1 or1Var3 = (or1) ur1Var.getCustom(3);
            l0Var = new rb2.l0(j19, j26, str4, integer, strValueOf, integer2, str5, 0, integer3, j27, gVarB2, pr1Var2, i16, xr1Var2, or1Var3 != null ? or1Var3.getString(3) : null);
        }
        ma5.g gVarJ = new rb2.k0(l0Var).j();
        gVarJ.K(new q0(r3VarG, l0Var, this));
        if (appCompatActivity instanceof c65.b) {
            gVarJ.m((c65.b) appCompatActivity);
        }
    }

    public final Object k(boolean z16, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        e51 e51Var = new e51();
        e51Var.set(1, g32.i4.f235504a.a(8970));
        e51Var.set(3, Boolean.TRUE);
        qp2.j jVar = (qp2.j) e51Var.d();
        if (z16) {
            qp2.j.r(jVar, this.f364106d, null, 0L, 6, null);
        }
        e65.d dVarS = ah0.v.S(jVar.j(), new r0(nVar));
        AppCompatActivity appCompatActivity = this.f364106d;
        MMActivity mMActivity = appCompatActivity instanceof MMActivity ? (MMActivity) appCompatActivity : null;
        if (mMActivity != null) {
            dVarS.m(mMActivity);
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public LinkedList n() {
        xr1 xr1Var;
        x24 x24Var;
        LinkedList<y24> list;
        Object next;
        x24 x24Var2;
        x24 x24Var3;
        if (this.B == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        f51 f51Var = this.B;
        if (f51Var != null) {
            linkedList.clear();
            LinkedList<jo1> list2 = f51Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getProduct_meta_list(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
            for (jo1 jo1Var : list2) {
                int i16 = (int) f51Var.getLong(6);
                q00 q00Var = new q00();
                q00Var.set(0, jo1Var.getString(0));
                arrayList.add(new t2(false, i16, q00Var, jo1Var));
            }
            linkedList.addAll(arrayList);
            xr1 xr1Var2 = this.f364125z;
            Integer numValueOf = (xr1Var2 == null || (x24Var3 = (x24) xr1Var2.getCustom(2)) == null) ? null : Integer.valueOf(x24Var3.getInteger(0));
            xr1 xr1Var3 = this.A;
            if (kotlin.jvm.internal.o.b(numValueOf, (xr1Var3 == null || (x24Var2 = (x24) xr1Var3.getCustom(2)) == null) ? null : Integer.valueOf(x24Var2.getInteger(0))) && (xr1Var = this.A) != null && (x24Var = (x24) xr1Var.getCustom(2)) != null && (list = x24Var.getList(1)) != null) {
                for (y24 y24Var : list) {
                    Iterator it = linkedList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        String string = ((t2) next).f364072d.getString(0);
                        q00 q00Var2 = (q00) y24Var.getCustom(0);
                        if (kotlin.jvm.internal.o.b(string, q00Var2 != null ? q00Var2.getString(0) : null)) {
                            break;
                        }
                    }
                    t2 t2Var = (t2) next;
                    if (t2Var != null) {
                        t2Var.f364069a = true;
                    }
                    q00 q00Var3 = t2Var != null ? t2Var.f364071c : null;
                    if (q00Var3 != null) {
                        q00 q00Var4 = (q00) y24Var.getCustom(0);
                        q00Var3.set(1, Integer.valueOf(q00Var4 != null ? q00Var4.getInteger(1) : 0));
                    }
                }
            }
        }
        return linkedList;
    }

    public int o() {
        Object next;
        e eVar = this.f364124y;
        Iterator it = eVar.f363904e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((b) next).f363867c == eVar.b()) {
                break;
            }
        }
        b bVar = (b) next;
        int i16 = bVar != null ? bVar.f363870f : 0;
        return i16 > 0 ? i16 / 60 : e.f363897s;
    }

    @Override // gj2.a
    public void onDetach() {
        int i16;
        oh5.f0 f0Var;
        int i17;
        jp1 jp1Var;
        g gVar = this.f364109g;
        if (gVar != null) {
            ((o2) gVar).destroy();
        }
        this.f364109g = null;
        e eVar = this.f364124y;
        eVar.getClass();
        tb2.e eVar2 = tb2.e.f363001m;
        dd ddVarK = eVar2 != null ? nc.f334681a.k(eVar2) : null;
        tb2.e eVar3 = tb2.e.f363001m;
        oy3 oy3Var = eVar3 != null ? ((qe2.z2) eVar3.a(qe2.z2.class)).f336344r : null;
        tb2.e eVar4 = tb2.e.f363001m;
        Long lValueOf = (eVar4 == null || (jp1Var = ((zd2.x0) eVar4.a(zd2.x0.class)).f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0));
        tb2.e eVar5 = tb2.e.f363001m;
        Long lValueOf2 = eVar5 != null ? Long.valueOf(((zd2.x0) eVar5.a(zd2.x0.class)).f444313m) : null;
        tb2.e eVar6 = tb2.e.f363001m;
        Integer numValueOf = eVar6 != null ? Integer.valueOf(((zd2.v0) eVar6.a(zd2.v0.class)).f444195p) : null;
        if (ddVarK == null || oy3Var == null || lValueOf == null || lValueOf2 == null || numValueOf == null) {
            i16 = 1;
            f0Var = null;
        } else {
            numValueOf.intValue();
            long jLongValue = lValueOf2.longValue();
            long jLongValue2 = lValueOf.longValue();
            oy3Var.f406886e = eVar.f363912m;
            if (eVar.f363916q) {
                int i18 = (int) oy3Var.f406885d;
                Pattern pattern = ah0.v.f3296a;
                i17 = i18 | 1;
            } else {
                int i19 = (int) oy3Var.f406885d;
                Pattern pattern2 = ah0.v.f3296a;
                i17 = i19 & (-2);
            }
            oy3Var.f406885d = i17;
            d dVar = new d(oy3Var);
            e4 e4Var = (e4) ddVarK;
            com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "setMicSetting liveId:" + jLongValue2 + " objectId:" + jLongValue + " lotterySetting:" + oy3Var.f406885d + ", " + oy3Var.f406886e, null);
            i16 = 1;
            ma5.g gVarJ = new i62.g(jLongValue2, jLongValue, ((zd2.v0) e4Var.l(zd2.v0.class)).f444195p, np2.c.f(e4Var.f334292c), 0, null, null, oy3Var, null, 0L, dVar, null, 2416, null).j();
            Object objJ = e4Var.J();
            if (objJ != null && (objJ instanceof MMActivity)) {
                gVarJ.m((c65.b) objJ);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveLotteryCreateConfig", "setLiveLotterySetting error!", null);
        }
        kotlinx.coroutines.y0.e(this.D, null, i16, null);
    }

    public ur1 r() {
        e eVar = this.f364124y;
        int iC = eVar.c();
        com.tencent.mm.sdk.platformtools.m2.j(this.f364107e, "getMethodItem, duration = " + iC, null);
        ur1 ur1Var = new ur1();
        ur1Var.set(1, Integer.valueOf(iC * 60));
        ur1Var.set(2, this.f364114o);
        or1 or1Var = new or1();
        or1Var.set(0, Integer.valueOf(this.f364110h));
        or1Var.set(1, this.f364112m);
        or1Var.set(2, this.f364111i);
        rv1 rv1Var = this.f364116q;
        or1Var.set(3, rv1Var != null ? rv1Var.getString(4) : null);
        ur1Var.set(3, or1Var);
        ur1Var.set(4, Integer.valueOf(this.f364113n));
        ur1Var.set(5, Long.valueOf(eVar.d()));
        pr1 pr1Var = new pr1();
        pr1Var.set(0, Integer.valueOf(eVar.f363913n));
        pr1Var.set(1, this.f364115p);
        ur1Var.set(6, pr1Var);
        ur1Var.set(9, this.f364125z);
        return ur1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object s(kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.x0.s(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void t() {
        ur1 ur1VarR = r();
        xr1 xr1Var = (xr1) ur1VarR.getCustom(9);
        boolean z16 = xr1Var != null && xr1Var.getInteger(0) == 2;
        AppCompatActivity appCompatActivity = this.f364106d;
        if (z16) {
            g gVar = this.f364109g;
            if (gVar != null) {
                ((o2) gVar).destroy();
            }
            appCompatActivity.setResult(-1, appCompatActivity.getIntent());
            appCompatActivity.finish();
            return;
        }
        nt1 nt1Var = new nt1();
        nt1Var.set(2, this.f364122w);
        nt1Var.set(3, 0);
        nt1Var.set(4, ur1VarR);
        qp2.j jVar = (qp2.j) nt1Var.d();
        qp2.j.r(jVar, this.f364106d, null, 0L, 6, null);
        ma5.g gVarJ = jVar.j();
        if (gVarJ != null) {
            if (appCompatActivity instanceof MMActivity) {
                gVarJ.m((c65.b) appCompatActivity);
            }
            gVarJ.K(new v0(this));
        }
    }

    public void v(b type) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f364124y.f(type.f363867c);
        f(this.f364110h, false);
    }

    public void x(int i16) throws Resources.NotFoundException {
        Object next;
        e eVar = this.f364124y;
        if (i16 > 0) {
            Iterator it = eVar.f363904e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((b) next).f363867c == eVar.b()) {
                        break;
                    }
                }
            }
            b bVar = (b) next;
            if (bVar != null) {
                bVar.f363871g = i16 * 60;
            }
        } else {
            eVar.getClass();
        }
        f(this.f364110h, false);
    }
}
