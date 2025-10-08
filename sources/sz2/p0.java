package sz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.storage.h3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ v0 f359947a;

    /* renamed from: b */
    public final /* synthetic */ String f359948b;

    public p0(v0 v0Var, String str) {
        this.f359947a = v0Var;
        this.f359948b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ArrayList arrayList;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null) {
            return null;
        }
        int i16 = fVar.f66520a;
        v0 v0Var = this.f359947a;
        if (i16 != 0 || fVar.f66521b != 0) {
            AppCompatActivity context = v0Var.getActivity();
            c4 c4Var = v0Var.f359998i;
            String string = v0Var.getActivity().getString(R.string.mba);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            kotlin.jvm.internal.o.g(context, "context");
            if (c4Var != null) {
                b4 b4Var = c4Var.f198367d;
                b4Var.getClass();
                b4Var.f198353c = string;
                b4Var.b(R.raw.icons_filled_info);
                b4Var.e();
                return fVar;
            }
            int i17 = c4.f198366n;
            b4 b4Var2 = new b4(context);
            b4Var2.f198353c = string;
            b4Var2.b(R.raw.icons_filled_info);
            b4Var2.c();
            return fVar;
        }
        AppCompatActivity context2 = v0Var.getActivity();
        c4 c4Var2 = v0Var.f359998i;
        String string2 = v0Var.getActivity().getString(R.string.mb_);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        kotlin.jvm.internal.o.g(context2, "context");
        if (c4Var2 != null) {
            b4 b4Var3 = c4Var2.f198367d;
            b4Var3.getClass();
            b4Var3.f198353c = string2;
            b4Var3.b(R.raw.check_mark_regular);
            b4Var3.e();
        } else {
            int i18 = c4.f198366n;
            b4 b4Var4 = new b4(context2);
            b4Var4.f198353c = string2;
            b4Var4.b(R.raw.check_mark_regular);
            b4Var4.c();
        }
        String str = v0Var.f359996g;
        StringBuilder sb6 = new StringBuilder("doInsertOrUpdateLabel() called with: id = ");
        String str2 = this.f359948b;
        sb6.append(str2);
        sb6.append(", name = ");
        sb6.append(str);
        sb6.append(", isNewLabel = false");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReNameLabelDialogUIC", sb6.toString(), null);
        Integer numG = wk5.h0.g(str2);
        if (numG != null) {
            h3 h3VarG1 = kz2.r.aa().G1(str2);
            if (h3VarG1 == null) {
                h3VarG1 = new h3();
            }
            h3VarG1.field_labelID = numG.intValue();
            h3VarG1.field_labelName = str;
            h3VarG1.field_labelPYFull = yy0.k.a(str);
            h3VarG1.field_labelPYShort = yy0.k.b(str);
            kz2.r.aa().update(h3VarG1, "labelID");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ReNameLabelDialogUIC", "id is not integer type: ".concat(str2), null);
        }
        v0Var.getIntent().putExtra("label_name", v0Var.f359996g);
        WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) v0Var.f359997h).getValue()).k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        String str3 = v0Var.f359996g + '(' + ((mvvmListA == null || (arrayList = mvvmListA.f143239o) == null) ? 0 : arrayList.size()) + ')';
        AppCompatActivity activity = v0Var.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity == null) {
            return fVar;
        }
        mMActivity.setMMTitle(str3);
        return fVar;
    }
}
