package com.tencent.mm.mj_publisher.finder.shoot_composing.fragment;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.i2;
import ar0.b;
import ar0.c;
import ar0.d;
import ar0.p;
import ar0.q;
import ar0.r;
import ar0.s;
import ar0.t;
import ar0.v;
import ar0.w;
import ar0.x;
import ar0.y;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import g4.e1;
import g4.o1;
import g4.v2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import jr0.z7;
import js4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.g;
import oh5.h;
import oh5.i;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/shoot_composing/fragment/MaterialImportPreviewFragment;", "Lcom/tencent/mm/mj_publisher/finder/shoot_composing/fragment/BaseRecordFragment;", "<init>", "()V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class MaterialImportPreviewFragment extends BaseRecordFragment {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f65556s = 0;

    /* renamed from: d, reason: collision with root package name */
    public final x0 f65557d;

    /* renamed from: e, reason: collision with root package name */
    public final q0 f65558e;

    /* renamed from: f, reason: collision with root package name */
    public View f65559f;

    /* renamed from: g, reason: collision with root package name */
    public final g f65560g;

    /* renamed from: h, reason: collision with root package name */
    public final g f65561h;

    /* renamed from: i, reason: collision with root package name */
    public final g f65562i;

    /* renamed from: m, reason: collision with root package name */
    public final g f65563m;

    /* renamed from: n, reason: collision with root package name */
    public final g f65564n;

    /* renamed from: o, reason: collision with root package name */
    public final g f65565o;

    /* renamed from: p, reason: collision with root package name */
    public final ShootComposingPluginLayout f65566p;

    /* renamed from: q, reason: collision with root package name */
    public String f65567q;

    /* renamed from: r, reason: collision with root package name */
    public final g f65568r;

    public MaterialImportPreviewFragment() {
        o0 o0Var = p1.f293214a;
        this.f65557d = y0.a(b0.f293133a.plus(r3.a(null, 1, null)));
        int i16 = q0.J0;
        this.f65558e = new v(p0.f293213d);
        i iVar = i.f319905f;
        this.f65560g = h.b(iVar, new c(this));
        this.f65561h = h.b(iVar, new d(this));
        this.f65562i = h.b(iVar, new s(this));
        this.f65563m = h.b(iVar, new y(this));
        this.f65564n = h.b(iVar, new x(this));
        this.f65565o = h.b(iVar, new t(this));
        this.f65567q = "";
        this.f65568r = h.b(iVar, new b(this));
    }

    public static final String N(MaterialImportPreviewFragment materialImportPreviewFragment, int i16, int i17, int i18) throws Resources.NotFoundException {
        materialImportPreviewFragment.getClass();
        if (i16 >= 3600) {
            String string = a3.f181960a.getResources().getString(i18, Integer.valueOf(i16 / 3600));
            o.d(string);
            return string;
        }
        int iCeil = (int) Math.ceil(i16 / 60.0d);
        if (iCeil < 1) {
            iCeil = 1;
        }
        String string2 = a3.f181960a.getResources().getString(i17, Integer.valueOf(iCeil));
        o.d(string2);
        return string2;
    }

    public static final void O(MaterialImportPreviewFragment materialImportPreviewFragment) {
        Context context = materialImportPreviewFragment.getContext();
        if (context != null) {
            Context context2 = a3.f181960a;
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context2);
            b4Var.f198353c = context.getString(R.string.o8p);
            b4Var.c();
        }
    }

    public static final void P(MaterialImportPreviewFragment materialImportPreviewFragment, String str, String str2, boolean z16) {
        if (materialImportPreviewFragment.getContext() != null) {
            TextView textView = (TextView) materialImportPreviewFragment.f65563m.getValue();
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = (TextView) materialImportPreviewFragment.f65564n.getValue();
            if (textView2 != null) {
                textView2.setText(str2);
            }
            TextView textView3 = (TextView) materialImportPreviewFragment.f65565o.getValue();
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(z16 ? 0 : 8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        o.g(context, "context");
        super.onAttach(context);
    }

    @Override // com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.BaseRecordFragment
    public boolean onBackPressed() {
        i2 i2VarBeginTransaction = getParentFragmentManager().beginTransaction();
        i2VarBeginTransaction.j(this);
        i2VarBeginTransaction.g();
        return false;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        o.g(inflater, "inflater");
        this.f65567q = "";
        this.f65559f = LayoutInflater.from(getContext()).inflate(R.layout.ebo, (ViewGroup) null, false);
        g gVar = this.f65561h;
        WeImageView weImageView = (WeImageView) gVar.getValue();
        if (weImageView != null) {
            weImageView.setEnableColorFilter(false);
        }
        WeImageView weImageView2 = (WeImageView) gVar.getValue();
        if (weImageView2 != null) {
            weImageView2.setOnClickListener(new ar0.o(this));
        }
        TextView textView = (TextView) this.f65565o.getValue();
        if (textView != null) {
            textView.setOnClickListener(new p(this));
        }
        View view = this.f65559f;
        ConstraintLayout constraintLayout = view instanceof ConstraintLayout ? (ConstraintLayout) view : null;
        if (constraintLayout != null) {
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.c(constraintLayout);
            cVar.b(R.id.sbv, 4);
            cVar.e(R.id.sbv, 4, 0, 4, 0);
            cVar.a(constraintLayout);
            constraintLayout.setConstraintSet(null);
            int dimensionPixelSize = m.a(getContext()).getDimensionPixelSize(R.dimen.afo);
            WeakHashMap weakHashMap = o1.f235921a;
            v2 v2VarA = e1.a(constraintLayout);
            x3.d dVarA = v2VarA != null ? v2VarA.a(2) : null;
            int iC = dVarA != null ? dVarA.f419671d - dVarA.f419669b : nk.c(constraintLayout.getContext());
            View view2 = (View) this.f65560g.getValue();
            if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.height = dimensionPixelSize + iC;
            }
        }
        return this.f65559f;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        y0.d(this.f65557d, "Fragment view destroyed", null, 2, null);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        z7 f65472v;
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) this.f65564n.getValue();
        if (textView != null) {
            textView.addOnLayoutChangeListener(new q(this));
        }
        View view2 = (View) this.f65560g.getValue();
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/fragment/MaterialImportPreviewFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/fragment/MaterialImportPreviewFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ShootComposingPluginLayout shootComposingPluginLayout = this.f65566p;
        if (shootComposingPluginLayout == null || (f65472v = shootComposingPluginLayout.getF65472v()) == null) {
            return;
        }
        f65472v.f283124y.observe(getViewLifecycleOwner(), new r(this));
    }

    public MaterialImportPreviewFragment(ShootComposingPluginLayout shootComposingViewModel) {
        o.g(shootComposingViewModel, "shootComposingViewModel");
        o0 o0Var = p1.f293214a;
        this.f65557d = y0.a(b0.f293133a.plus(r3.a(null, 1, null)));
        int i16 = q0.J0;
        this.f65558e = new w(p0.f293213d);
        i iVar = i.f319905f;
        this.f65560g = h.b(iVar, new c(this));
        this.f65561h = h.b(iVar, new d(this));
        this.f65562i = h.b(iVar, new s(this));
        this.f65563m = h.b(iVar, new y(this));
        this.f65564n = h.b(iVar, new x(this));
        this.f65565o = h.b(iVar, new t(this));
        this.f65567q = "";
        this.f65568r = h.b(iVar, new b(this));
        this.f65566p = shootComposingViewModel;
    }
}
