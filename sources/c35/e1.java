package c35;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes.dex */
public final class e1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public c4 f19390d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        oh5.h.a(new d1(this));
    }

    public static final void I3(e1 e1Var) {
        e1Var.getClass();
        m2.j("MicroMsg.Mvvm.SelectLabelActionBarUIC", "showListMenu() called", null);
        i1 i1Var = new i1((Context) e1Var.getContext(), 1, true);
        i1Var.f198461i = new y0(1, e1Var, 2);
        i1Var.f198469q = new z0(1, e1Var, 2);
        i1Var.u();
    }

    public final void J3() {
        AppCompatActivity context = getActivity();
        c4 c4Var = this.f19390d;
        String string = getActivity().getString(R.string.f47006bo5);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        kotlin.jvm.internal.o.g(context, "context");
        if (c4Var != null) {
            b4 b4Var = c4Var.f198367d;
            b4Var.getClass();
            b4Var.f198353c = string;
            b4Var.b(R.raw.icons_filled_info);
            b4Var.e();
        } else {
            int i16 = c4.f198366n;
            b4 b4Var2 = new b4(context);
            b4Var2.f198353c = string;
            b4Var2.b(R.raw.icons_filled_info);
            b4Var2.c();
        }
        getActivity().setResult(-1);
        getActivity().finish();
    }

    public final void K3() {
        AppCompatActivity context = getActivity();
        c4 c4Var = this.f19390d;
        String string = getActivity().getString(R.string.mb8);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        kotlin.jvm.internal.o.g(context, "context");
        if (c4Var != null) {
            b4 b4Var = c4Var.f198367d;
            b4Var.getClass();
            b4Var.f198353c = string;
            b4Var.b(R.raw.check_mark_regular);
            b4Var.e();
        } else {
            int i16 = c4.f198366n;
            b4 b4Var2 = new b4(context);
            b4Var2.f198353c = string;
            b4Var2.b(R.raw.check_mark_regular);
            b4Var2.c();
        }
        getActivity().setResult(-1);
        getActivity().finish();
    }

    public final void L3() {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.addIconOptionMenu(0, R.raw.icons_outlined_more, new b1(this));
            baseMvvmActivityC3.setBackBtn(new c1(baseMvvmActivityC3), R.raw.actionbar_icon_dark_back);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setActionbarColor(getResources().getColor(R.color.BW_93));
        }
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new v0(this));
        }
    }
}
