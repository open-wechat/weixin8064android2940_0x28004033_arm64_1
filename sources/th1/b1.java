package th1;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hl.r2;

/* loaded from: classes7.dex */
public final class b1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public long f364418d;

    /* renamed from: e, reason: collision with root package name */
    public r2 f364419e;

    /* renamed from: f, reason: collision with root package name */
    public ft4.f f364420f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f364418d = -1L;
    }

    public static final void I3(b1 b1Var, b2 b2Var) {
        b1Var.getClass();
        if (!b2Var.f364427n.isEmpty()) {
            String string = b1Var.getString(R.string.mvr);
            r2 r2Var = b1Var.f364419e;
            if (r2Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r2Var.b().setText(string + '(' + b2Var.f364427n.size() + ')');
            r2 r2Var2 = b1Var.f364419e;
            if (r2Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r2Var2.b().setEnabled(true);
        } else {
            r2 r2Var3 = b1Var.f364419e;
            if (r2Var3 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r2Var3.b().setText(R.string.mvr);
            r2 r2Var4 = b1Var.f364419e;
            if (r2Var4 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r2Var4.b().setEnabled(false);
        }
        if (b2Var.f364428o <= 0) {
            r2 r2Var5 = b1Var.f364419e;
            if (r2Var5 != null) {
                r2Var5.a().setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
        }
        r2 r2Var6 = b1Var.f364419e;
        if (r2Var6 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r2Var6.a().setVisibility(0);
        r2 r2Var7 = b1Var.f364419e;
        if (r2Var7 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        TextView textViewA = r2Var7.a();
        r2 r2Var8 = b1Var.f364419e;
        if (r2Var8 != null) {
            textViewA.setText(r2Var8.a().getContext().getString(R.string.mvi, x8.S1(b2Var.f364428o)));
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final ft4.f J3() {
        ft4.f fVar = this.f364420f;
        if (fVar != null) {
            return fVar;
        }
        ft4.f fVarD3 = D3();
        this.f364420f = fVarD3;
        return fVarD3;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        long longExtra = getIntent().getLongExtra("packageId", -1L);
        this.f364418d = longExtra;
        if (longExtra < 0) {
            m2.e(d05.o.TAG, "Invalid package id = " + this.f364418d, null);
            ft4.f fVarJ3 = J3();
            if (fVarJ3 != null) {
                fVarJ3.v(new c(null, 1, null));
                return;
            }
            return;
        }
        View rootView = getRootView();
        r2 r2Var = new r2(rootView);
        this.f364419e = r2Var;
        if (r2Var.f262912k == null) {
            r2Var.f262912k = (RelativeLayout) rootView.findViewById(R.id.f40151sh3);
        }
        r2Var.f262912k.setVisibility(0);
        r2 r2Var2 = this.f364419e;
        if (r2Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r2Var2.c().setVisibility(8);
        r2 r2Var3 = this.f364419e;
        if (r2Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r2Var3.b().setVisibility(0);
        r2 r2Var4 = this.f364419e;
        if (r2Var4 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r2Var4.b().setOnClickListener(new x0(this));
        ft4.f fVarJ32 = J3();
        if (fVarJ32 != null) {
            fVarJ32.r(getActivity(), new y0(this));
        }
    }
}
