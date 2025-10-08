package uk2;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import md2.k4;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import yc2.u3;

/* loaded from: classes3.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f373827a;

    /* renamed from: b, reason: collision with root package name */
    public final h1 f373828b;

    /* renamed from: c, reason: collision with root package name */
    public final tb2.e f373829c;

    /* renamed from: d, reason: collision with root package name */
    public final String f373830d;

    /* renamed from: e, reason: collision with root package name */
    public final View f373831e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f373832f;

    /* renamed from: g, reason: collision with root package name */
    public final View f373833g;

    /* renamed from: h, reason: collision with root package name */
    public final EditText f373834h;

    /* renamed from: i, reason: collision with root package name */
    public final View f373835i;

    /* renamed from: j, reason: collision with root package name */
    public final View f373836j;

    /* renamed from: k, reason: collision with root package name */
    public final RecyclerView f373837k;

    /* renamed from: l, reason: collision with root package name */
    public final vk2.m1 f373838l;

    /* renamed from: m, reason: collision with root package name */
    public long f373839m;

    /* renamed from: n, reason: collision with root package name */
    public String f373840n;

    public s1(View rootView, h1 internal, tb2.e buContext) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(internal, "internal");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f373827a = rootView;
        this.f373828b = internal;
        this.f373829c = buContext;
        this.f373830d = "FinderLiveShoppingListSearchPage";
        View viewFindViewById = rootView.findViewById(R.id.s3y);
        this.f373831e = viewFindViewById;
        TextView textView = (TextView) rootView.findViewById(R.id.mdg);
        h12.f fVar = h12.f.f257991a;
        Context context = rootView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        h12.f.a(fVar, context, textView, 15.0f, 0.0f, 8, null);
        this.f373832f = textView;
        View viewFindViewById2 = rootView.findViewById(R.id.rfz);
        this.f373833g = viewFindViewById2;
        EditText editText = (EditText) rootView.findViewById(R.id.f43022s40);
        boolean z16 = true;
        editText.setTextSize(1, 17.0f);
        this.f373834h = editText;
        this.f373835i = rootView.findViewById(R.id.rnd);
        this.f373836j = rootView.findViewById(R.id.rna);
        RecyclerView recyclerView = (RecyclerView) rootView.findViewById(R.id.mff);
        this.f373837k = recyclerView;
        if (!k4.f304092a.A1() && !((zd2.v0) buContext.a(zd2.v0.class)).Q) {
            z16 = false;
        }
        Context context2 = rootView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        vk2.m1 m1Var = new vk2.m1(context2, z16, buContext);
        this.f373838l = m1Var;
        viewFindViewById.setOnClickListener(new j1(this));
        viewFindViewById2.setOnClickListener(new k1(this));
        textView.setOnClickListener(new l1(this));
        editText.addTextChangedListener(new r1(this));
        editText.setOnEditorActionListener(new m1(this));
        editText.setOnFocusChangeListener(new n1(this));
        recyclerView.setLayoutManager(new LinearLayoutManager(rootView.getContext()));
        recyclerView.setAdapter(m1Var);
        m1Var.f383836w = internal;
        internal.G(m1Var);
    }

    public static final void a(s1 s1Var) {
        Object systemService = s1Var.f373827a.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(s1Var.f373834h, 1);
        }
    }

    public final void b(boolean z16) throws JSONException {
        View view = this.f373827a;
        if (view.getVisibility() == 0) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            u3 u3Var = u3.f434630y0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("total_duration", kc.c() - this.f373839m);
            yc2.p0.Zb(p0Var, u3Var, null, null, null, null, null, 0, 0L, jSONObject, null, null, null, false, this.f373840n, 7928, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "hideSearchPage " + z16, null);
        if (z16) {
            view.animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationX(this.f373828b.p().getWidth()).setListener(new p1(this)).start();
        } else {
            View view2 = this.f373827a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "hide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "hide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c();
    }

    public final void c() {
        Object systemService = this.f373827a.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.f373834h.getWindowToken(), 0);
        }
    }

    public final void d() {
        this.f373834h.setText("");
        View view = this.f373836j;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f373837k.setVisibility(4);
    }
}
