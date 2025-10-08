package t65;

import android.os.Bundle;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.d1;
import com.tencent.mm.R;
import com.tencent.mm.mm_compose.MMComposeView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import kotlinx.coroutines.p1;
import v55.f1;

/* loaded from: classes4.dex */
public final class r0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f361893d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f361894e;

    /* renamed from: f, reason: collision with root package name */
    public r3 f361895f;

    /* renamed from: g, reason: collision with root package name */
    public String f361896g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f361897h;

    /* renamed from: i, reason: collision with root package name */
    public f1 f361898i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f361893d = oh5.h.a(new q0(activity));
        this.f361894e = oh5.h.a(new g0(this));
        this.f361896g = "";
    }

    public final z65.n0 B3() {
        return (z65.n0) ((oh5.n) this.f361893d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("KEY_SUG_QUERY_TEXT");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f361896g = stringExtra;
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_IS_INIT", false);
        this.f361897h = booleanExtra;
        yo.o.f438023a = false;
        if (booleanExtra) {
            this.f361895f = r3.g(getActivity(), a3.j(R.string.fzr), false, 0, null);
            kotlinx.coroutines.x0 x0VarA = d1.a(this);
            kotlinx.coroutines.o0 o0Var = p1.f293216c;
            kotlinx.coroutines.l.d(x0VarA, o0Var, null, new i0(this, null), 2, null);
            kotlinx.coroutines.l.d(d1.a(this), o0Var, null, new k0(this, null), 2, null);
        } else {
            yo.n nVar = yo.o.f438025c;
            if (nVar != null) {
                nVar.a(getActivity());
            }
        }
        B3().f442200y = this.f361897h;
        B3().D = true;
        ((MMComposeView) ((oh5.n) this.f361894e).getValue()).setContent(q1.i.c(-923171977, true, new p0(this)));
        fs4.k kVar = fs4.k.f233219a;
        yo.n nVar2 = yo.o.f438025c;
        fs4.k.f233227i = nVar2 != null && (nVar2.f438009a == yo.b.f437939e || yo.r0.f438056n == yo.c.f437948g) ? 1 : 2;
        yo.n nVar3 = yo.o.f438025c;
        fs4.k.f233235q = nVar3 != null && (nVar3.f438009a == yo.b.f437939e || yo.r0.f438056n == yo.c.f437948g) ? 1 : 2;
        if (!(this.f361896g.length() > 0)) {
            B3().C = false;
            return;
        }
        B3().C = true;
        z65.n0 n0VarB3 = B3();
        kotlin.jvm.internal.o.f(n0VarB3, "<get-viewModel>(...)");
        n0VarB3.C3(this.f361896g, null);
        String text = this.f361896g;
        kotlin.jvm.internal.o.g(text, "text");
        fs4.l.f233254o = text;
        fs4.l.f233252m = 1;
        String sessionId = String.valueOf(System.currentTimeMillis());
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        fs4.l.f233251l = sessionId;
        kVar.e(this.f361896g);
        kVar.f();
        kVar.b(4);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        yo.n nVar = yo.o.f438025c;
        if (nVar != null) {
            nVar.d();
        }
        f1 f1Var = this.f361898i;
        if (f1Var != null && (onGlobalLayoutListener = f1Var.f378922b) != null) {
            f1Var.f378921a.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        z65.n0 n0VarB3 = B3();
        ArrayList arrayList = n0VarB3.f442192q;
        int size = arrayList.size();
        fs4.j jVar = fs4.j.f233218a;
        if (size > 0) {
            jVar.d(arrayList.size());
            jVar.g(arrayList.size());
            z65.p0 p0Var = (z65.p0) n0VarB3.f442190o.getValue();
            if (kotlin.jvm.internal.o.b(p0Var != null ? p0Var.name() : null, "PERSON")) {
                jVar.e(n0VarB3.f442193r.size());
            }
        }
        jVar.c(56);
        jVar.c(57);
        m2.j("MicroMsg.ImageQueryReportProvider", "reportTecSearchAction " + yo.o.f438023a, null);
        if (yo.o.f438023a) {
            return;
        }
        fs4.l.f233240a.b(8);
    }
}
