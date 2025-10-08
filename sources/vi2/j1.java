package vi2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class j1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p2 f382284a;

    public j1(p2 p2Var) {
        this.f382284a = p2Var;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        p2 p2Var = this.f382284a;
        if (i16 != 0 || fVar.f66521b != 0) {
            String str = fVar.f66522c;
            String string = str == null || str.length() == 0 ? p2Var.getActivity().getResources().getString(R.string.eqz) : fVar.f66522c;
            AppCompatActivity activity = p2Var.getActivity();
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activity);
            b4Var.f198353c = string;
            b4Var.b(R.raw.icons_filled_info);
            return b4Var.c();
        }
        String string2 = p2Var.getActivity().getResources().getString(R.string.f47328op);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        AppCompatActivity activity2 = p2Var.getActivity();
        int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(activity2);
        b4Var2.f198353c = string2;
        b4Var2.b(R.raw.check_mark_regular);
        b4Var2.c();
        b32.j1 j1Var = p2Var.f382335d;
        if (j1Var == null) {
            kotlin.jvm.internal.o.o("locationWidget");
            throw null;
        }
        ((um2.b) j1Var).a().setLocationName(p2Var.getActivity().getResources().getString(R.string.m1a));
        b32.j1 j1Var2 = p2Var.f382335d;
        if (j1Var2 != null) {
            ((um2.b) j1Var2).a().setLocationRightTips("");
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("locationWidget");
        throw null;
    }
}
