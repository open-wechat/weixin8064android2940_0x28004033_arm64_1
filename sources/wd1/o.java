package wd1;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.ui.MaxHeightRecyclerView;
import com.tencent.mm.plugin.appbrand.ui.sd;
import com.tencent.mm.plugin.appbrand.widget.dialog.AppBrandDialogContentView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public class o extends Dialog implements b2, kb1.z {
    public final List A;
    public i1 B;
    public int C;

    /* renamed from: d */
    public final nb1.g f390698d;

    /* renamed from: e */
    public final View f390699e;

    /* renamed from: f */
    public final ImageView f390700f;

    /* renamed from: g */
    public final TextView f390701g;

    /* renamed from: h */
    public final Button f390702h;

    /* renamed from: i */
    public final Button f390703i;

    /* renamed from: m */
    public final TextView f390704m;

    /* renamed from: n */
    public final TextView f390705n;

    /* renamed from: o */
    public final ImageView f390706o;

    /* renamed from: p */
    public final TextView f390707p;

    /* renamed from: q */
    public final LinearLayout f390708q;

    /* renamed from: r */
    public final MaxHeightRecyclerView f390709r;

    /* renamed from: s */
    public final TextView f390710s;

    /* renamed from: t */
    public final View f390711t;

    /* renamed from: u */
    public final s f390712u;

    /* renamed from: v */
    public final View f390713v;

    /* renamed from: w */
    public g2 f390714w;

    /* renamed from: x */
    public final kb1.y f390715x;

    /* renamed from: y */
    public final r1 f390716y;

    /* renamed from: z */
    public String f390717z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, nb1.g windowAndroid, kb1.y listener) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(windowAndroid, "windowAndroid");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f390698d = windowAndroid;
        View viewInflate = View.inflate(context, R.layout.gu, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f390699e = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.oud);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390712u = new s(context, viewFindViewById);
        this.f390715x = listener;
        this.f390717z = "";
        ArrayList arrayList = new ArrayList();
        this.A = arrayList;
        View viewFindViewById2 = viewInflate.findViewById(R.id.lzs);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f390700f = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.lzw);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f390701g = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.lzn);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        Button button = (Button) viewFindViewById4;
        this.f390703i = button;
        button.setOnClickListener(new l(this));
        View viewFindViewById5 = viewInflate.findViewById(R.id.lzx);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        Button button2 = (Button) viewFindViewById5;
        this.f390702h = button2;
        TextPaint paint = button2.getPaint();
        ue.z zVar = ue.y.f372556b;
        if (zVar != null) {
            zVar.g(paint);
        } else {
            if (paint != null) {
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            if (paint != null) {
                paint.setStrokeWidth(0.8f);
            }
        }
        button2.setOnClickListener(new m(this));
        View viewFindViewById6 = viewInflate.findViewById(R.id.lzq);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById6;
        this.f390704m = textView;
        View viewFindViewById7 = viewInflate.findViewById(R.id.mwy);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f390705n = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.lzp);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f390708q = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.lzz);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById9;
        this.f390706o = imageView;
        qd1.j jVar = qd1.m.f335553l;
        jVar.a(imageView, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : Integer.valueOf(R.string.r9), (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? Integer.valueOf(R.dimen.c9) : null);
        View viewFindViewById10 = viewInflate.findViewById(R.id.lzm);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById10;
        this.f390707p = textView2;
        TextPaint paint2 = textView2.getPaint();
        ue.z zVar2 = ue.y.f372556b;
        if (zVar2 != null) {
            zVar2.g(paint2);
        } else {
            if (paint2 != null) {
                paint2.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            if (paint2 != null) {
                paint2.setStrokeWidth(0.8f);
            }
        }
        View viewFindViewById11 = viewInflate.findViewById(R.id.lzy);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) viewFindViewById11;
        this.f390709r = maxHeightRecyclerView;
        jVar.a(maxHeightRecyclerView, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : true, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? null : null);
        maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        r1 r1Var = new r1(arrayList);
        this.f390716y = r1Var;
        r1Var.f390734e = this.B;
        maxHeightRecyclerView.setAdapter(r1Var);
        maxHeightRecyclerView.setItemAnimator(null);
        View viewFindViewById12 = viewInflate.findViewById(R.id.lzt);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f390713v = viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R.id.b3v);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f390711t = viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R.id.lzr);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById14;
        this.f390710s = textView3;
        jVar.a(textView3, (4090 & 2) != 0 ? null : Button.class, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? Integer.valueOf(R.dimen.c9) : null);
        textView2.setAccessibilityTraversalAfter(R.id.lzw);
        textView2.setAccessibilityTraversalBefore(R.id.lzz);
        textView.setAccessibilityTraversalAfter(R.id.lzm);
        textView.setAccessibilityTraversalBefore(R.id.lzy);
        textView3.setAccessibilityTraversalAfter(R.id.lzy);
        textView3.setAccessibilityTraversalBefore(R.id.lzn);
        this.C = 2;
    }

    public static final ArrayList b(o oVar, boolean z16) {
        String str;
        String str2;
        oVar.getClass();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(oVar.f390717z)) {
            List<h1> list = oVar.f390716y.f390733d;
            if (list.size() == 1) {
                h1 h1Var = (h1) list.get(0);
                if (h1Var != null && (str2 = h1Var.f390664d) != null) {
                    arrayList.add(str2);
                }
            } else {
                for (h1 h1Var2 : list) {
                    if ((h1Var2 != null && h1Var2.f390666f == z16) && (str = h1Var2.f390664d) != null) {
                        arrayList.add(str);
                    }
                }
            }
        } else {
            arrayList.add(oVar.f390717z);
        }
        return arrayList;
    }

    @Override // wd1.b2
    public boolean a() {
        return false;
    }

    @Override // wd1.b2
    public boolean c() {
        return false;
    }

    public final void d(int i16) {
        double d16 = (i16 == 1 || i16 == 3) ? 1.5d : 2.5d;
        MaxHeightRecyclerView maxHeightRecyclerView = this.f390709r;
        maxHeightRecyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new n(d16, this));
        maxHeightRecyclerView.invalidate();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    public final boolean e() {
        s sVar = this.f390712u;
        if (sVar.b()) {
            return sVar.a();
        }
        return true;
    }

    @Override // wd1.b2
    public boolean f() {
        return true;
    }

    public final void g(int i16) {
        this.C = i16;
        View view = this.f390699e;
        if (i16 == 1) {
            Context context = getContext();
            Object obj = u3.j.f369215a;
            view.setBackground(u3.e.b(context, R.drawable.ea));
        } else {
            if (i16 != 2) {
                return;
            }
            Context context2 = getContext();
            Object obj2 = u3.j.f369215a;
            view.setBackground(u3.e.b(context2, R.drawable.e_));
        }
    }

    @Override // wd1.b2
    public View getContentView() {
        return this.f390699e;
    }

    @Override // kb1.z
    public MotionEvent getLastPointerDownTouchEvent() {
        View view = this.f390699e;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.widget.dialog.AppBrandDialogContentView");
        return ((AppBrandDialogContentView) view).getLastPointerDownTouchEvent();
    }

    @Override // wd1.b2
    public int getPosition() {
        return this.C;
    }

    @Override // ib1.k0
    public ib1.j0 k(com.tencent.mm.plugin.appbrand.y component, String str, com.tencent.mm.plugin.appbrand.jsapi.q1 q1Var) {
        nb1.g gVarE0;
        kotlin.jvm.internal.o.g(component, "component");
        AppBrandRuntime runtime = component.getRuntime();
        if (runtime == null || (gVarE0 = runtime.k0()) == null) {
            gVarE0 = component.e0();
            kotlin.jvm.internal.o.d(gVarE0);
        }
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        z1 z1Var = new z1(q1Var, str, context, this.f390699e.getMeasuredHeight(), gVarE0);
        z1Var.e(this.C);
        return z1Var;
    }

    @Override // ib1.i0
    public void l(com.tencent.mm.plugin.appbrand.y component) {
        kotlin.jvm.internal.o.g(component, "component");
        g(this.C);
        ((c0) u(component)).b(this);
    }

    @Override // wd1.b2
    public void m() {
        qd1.a.a(this.f390699e);
    }

    @Override // wd1.b2
    public void n(g2 g2Var) {
        g(this.C);
        this.f390714w = g2Var;
        Object systemService = getContext().getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null) {
            i2 i2Var = i2.f390674a;
            Context context = this.f390699e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            i2Var.a(context, this.f390699e, this.f390711t, windowManager.getDefaultDisplay().getRotation(), this.f390698d, this.f390712u.b());
            d(windowManager.getDefaultDisplay().getRotation());
        }
    }

    @Override // ib1.i0
    public void o(com.tencent.mm.plugin.appbrand.y component) {
        kotlin.jvm.internal.o.g(component, "component");
        ((c0) u(component)).c(this);
    }

    @Override // wd1.b2
    public void onCancel() {
        kb1.y.b(this.f390715x, 3, new ArrayList(), 0, false, 12, null);
    }

    @Override // wd1.b2
    public void r(int i16) {
        i2 i2Var = i2.f390674a;
        Context context = this.f390699e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        i2Var.a(context, this.f390699e, this.f390711t, i16, this.f390698d, this.f390712u.b());
        d(i16);
    }

    @Override // kb1.z
    public void s(boolean z16) {
        this.f390706o.setVisibility(z16 ? 0 : 8);
    }

    @Override // kb1.z
    public void setAppBrandName(String str) {
        if (str == null) {
            str = "";
        }
        this.f390701g.setText(str);
    }

    @Override // kb1.z
    public void setApplyWording(String str) {
        this.f390707p.setText(str);
    }

    @Override // kb1.z
    public void setExplainOnClickListener(View.OnClickListener onClickListener) {
        this.f390706o.setOnClickListener(onClickListener);
    }

    @Override // kb1.z
    public void setFunctionButtonOnClickListener(View.OnClickListener onClickListener) {
        this.f390710s.setOnClickListener(onClickListener);
    }

    @Override // kb1.z
    public void setFunctionButtonText(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.f390710s;
        if (zIsEmpty) {
            textView.setText("");
            textView.setVisibility(4);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    @Override // kb1.z
    public void setFunctionButtonTextColor(int i16) {
        this.f390710s.setTextColor(i16);
    }

    @Override // kb1.z
    public void setFunctionButtonVisibility(int i16) {
        this.f390710s.setVisibility(i16);
    }

    @Override // wd1.e2
    public void setIExternalToolsHelper(com.tencent.mm.plugin.appbrand.jsapi.q1 q1Var) {
        this.f390712u.f390742m = q1Var;
    }

    @Override // kb1.z
    public void setIconUrl(String str) {
        wt0.d0.f417016a.b(this.f390700f, str, sd.a(), wt0.q0.f417042d);
    }

    @Override // kb1.z
    public void setItemCheckedListener(i1 i1Var) {
        this.B = i1Var;
        this.f390716y.f390734e = i1Var;
    }

    @Override // kb1.z
    public void setNegativeButtonText(String str) {
        if (str != null) {
            this.f390703i.setText(str);
        }
    }

    @Override // kb1.z
    public void setOnListItemLongClickListener(j1 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f390716y.f390735f = listener;
    }

    @Override // kb1.z
    public void setPositiveButtonText(String str) {
        if (str != null) {
            this.f390702h.setText(str);
        }
    }

    @Override // kb1.z
    public void setRequestDesc(String str) {
        this.f390704m.setText(str);
    }

    @Override // kb1.z
    public void setScope(String scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f390717z = scope;
    }

    public void setSelectListItem(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        List list2 = this.A;
        ((ArrayList) list2).clear();
        ((ArrayList) list2).addAll(list);
        this.f390716y.notifyDataSetChanged();
        this.f390708q.setVisibility(0);
        View view = this.f390713v;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeRequestDialog", "setSelectListItem", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/dialog/AppBrandAuthorizeRequestDialog", "setSelectListItem", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // kb1.z
    public void setSimpleDetailDesc(String str) {
        if (str != null) {
            TextView textView = this.f390705n;
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    @Override // wd1.e2
    public void setUserAgreementCheckBoxWording(String wording) {
        kotlin.jvm.internal.o.g(wording, "wording");
        this.f390712u.setUserAgreementCheckBoxWording(wording);
    }

    @Override // wd1.e2
    public void setUserAgreementCheckedAlertListener(j2 j2Var) {
        this.f390712u.f390744o = j2Var;
    }
}
