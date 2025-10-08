package ke2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.bv;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import md2.k4;
import od2.b8;
import od2.d7;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import s65.a1;
import wq4.ar1;
import wq4.p4;
import yc2.i4;
import yc2.q3;
import zd2.f5;

/* loaded from: classes9.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final View f288928d;

    /* renamed from: e */
    public final x0 f288929e;

    /* renamed from: f */
    public final k72.r0 f288930f;

    /* renamed from: g */
    public final di5.a f288931g;

    /* renamed from: h */
    public final di5.a f288932h;

    /* renamed from: i */
    public EditText f288933i;

    /* renamed from: m */
    public WeImageView f288934m;

    /* renamed from: n */
    public TextView f288935n;

    /* renamed from: o */
    public final b8 f288936o;

    /* renamed from: p */
    public final d7 f288937p;

    /* renamed from: q */
    public final Set f288938q;

    /* renamed from: r */
    public final bv f288939r;

    /* renamed from: s */
    public final bv f288940s;

    /* renamed from: t */
    public boolean f288941t;

    /* renamed from: u */
    public q2 f288942u;

    /* renamed from: v */
    public ar1 f288943v;

    /* renamed from: w */
    public final f5 f288944w;

    public x(View root, x0 x0Var, k72.r0 controller, int i16, di5.a onShowSearch, di5.a onEndSearch) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(onShowSearch, "onShowSearch");
        kotlin.jvm.internal.o.g(onEndSearch, "onEndSearch");
        this.f288928d = root;
        this.f288929e = x0Var;
        this.f288930f = controller;
        this.f288931g = onShowSearch;
        this.f288932h = onEndSearch;
        this.f288938q = new LinkedHashSet();
        this.f288944w = (f5) controller.business(f5.class);
        ConstraintLayout constraintLayout = (ConstraintLayout) root.findViewById(R.id.rft);
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new q(this));
        }
        this.f288933i = (EditText) root.findViewById(R.id.rju);
        this.f288935n = (TextView) root.findViewById(R.id.ole);
        WeImageView weImageView = (WeImageView) root.findViewById(R.id.rs6);
        this.f288934m = weImageView;
        if (weImageView != null) {
            weImageView.setOnClickListener(this);
        }
        TextView textView = this.f288935n;
        if (textView != null) {
            textView.setOnClickListener(new r(this));
        }
        k4.f304092a.Y2(this.f288933i, null, 200, 100, (48 & 16) != 0, (48 & 32) != 0 ? o3.MODE_CHINESE_AS_2 : null, new t(this));
        EditText editText = this.f288933i;
        if (editText != null) {
            editText.setOnEditorActionListener(new w(this));
        }
        Context contextC = c();
        kotlin.jvm.internal.o.f(contextC, "<get-context>(...)");
        b8 b8Var = new b8(contextC, controller, x0Var);
        this.f288936o = b8Var;
        Context contextC2 = c();
        kotlin.jvm.internal.o.f(contextC2, "<get-context>(...)");
        d7 d7Var = new d7(contextC2, controller, i16);
        this.f288937p = d7Var;
        d7Var.f318085n = p4.AddSongSourceType_Search;
        View viewFindViewById = root.findViewById(R.id.s3c);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        bv bvVar = new bv((ViewGroup) viewFindViewById, controller, x0Var, null);
        this.f288939r = bvVar;
        RecyclerView recyclerView = bvVar.f111369e;
        if (recyclerView != null) {
            recyclerView.setAdapter(b8Var);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
        View viewFindViewById2 = root.findViewById(R.id.s3d);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        bv bvVar2 = new bv((ViewGroup) viewFindViewById2, controller, x0Var, null);
        this.f288940s = bvVar2;
        RecyclerView recyclerView2 = bvVar2.f111369e;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(d7Var);
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
            a1.g(recyclerView2, new k(this));
        }
        l lVar = new l(this, null);
        m mVar = new m(this);
        bvVar2.f111376l = lVar;
        bvVar2.f111377m = mVar;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new p(this, null), 3, null);
        }
    }

    public static final void a(x xVar, List list) {
        bv bvVar = xVar.f288939r;
        if (bvVar != null) {
            bvVar.b();
        }
        bv bvVar2 = xVar.f288940s;
        if (bvVar2 != null) {
            String string = xVar.c().getString(R.string.lqo);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            bvVar2.c(list, string);
        }
    }

    public static final void b(x xVar) throws JSONException {
        xVar.getClass();
        if (k4.f304092a.B1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            i4 i4Var = i4.R1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 2);
            jSONObject.put("element", 1);
            qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        q3 q3Var = q3.f434358i2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", 2);
        jSONObject2.put("element", 1);
        yc2.p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final Context c() {
        return this.f288928d.getContext();
    }

    public final void d() {
        q2 q2Var = this.f288942u;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        EditText editText = this.f288933i;
        InputMethodManager inputMethodManager = (InputMethodManager) c().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(editText != null ? editText.getWindowToken() : null, 0);
        }
        EditText editText2 = this.f288933i;
        if (editText2 != null) {
            editText2.clearComposingText();
            editText2.clearFocus();
            editText2.setText("");
        }
        bv bvVar = this.f288939r;
        if (bvVar != null) {
            bvVar.b();
        }
        bv bvVar2 = this.f288940s;
        if (bvVar2 != null) {
            bvVar2.b();
        }
        b8 b8Var = this.f288936o;
        ((ArrayList) b8Var.f318027d).clear();
        b8Var.notifyDataSetChanged();
        d7 d7Var = this.f288937p;
        ((ArrayList) d7Var.f318090s).clear();
        d7Var.notifyDataSetChanged();
        TextView textView = this.f288935n;
        if (textView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(textView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f288943v = null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.rs6) {
            EditText editText = this.f288933i;
            if (editText != null) {
                editText.setText("");
            }
            d();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
