package sz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.z3;
import oz2.j5;
import tw4.d3;
import tw4.f3;
import wq4.cf6;
import wq4.df6;
import wq4.yu3;

/* loaded from: classes.dex */
public final class s0 implements d3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f359968a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f3 f359969b;

    public s0(v0 v0Var, f3 f3Var) {
        this.f359968a = v0Var;
        this.f359969b = f3Var;
    }

    @Override // tw4.d3
    public final void a(CharSequence charSequence) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReNameLabelDialogUIC", "onTextChange() called with: charSequence = [" + ((Object) charSequence) + ']', null);
        v0 v0Var = this.f359968a;
        AppCompatActivity activity = v0Var.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.hideVKB();
        }
        this.f359969b.z();
        z3 z3Var = v0Var.f359993d;
        if (z3Var != null) {
            z3Var.d();
        }
        String string = charSequence.toString();
        if (j5.f323348a.a(v0Var.getContext(), string)) {
            v0Var.f359996g = string;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReNameLabelDialogUIC", "dealRenameLabel() called", null);
            String stringExtra = v0Var.getIntent().getStringExtra("label_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            AppCompatActivity activity2 = v0Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            v0Var.f359998i = ((d35.o) d05.z.f207384a.a(activity2).a(d35.o.class)).I3();
            cf6 cf6Var = new cf6();
            yu3 yu3Var = new yu3();
            yu3Var.f415538d = string;
            yu3Var.f415539e = Integer.parseInt(stringExtra);
            cf6Var.f396372d = yu3Var;
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 636;
            lVar.f66576c = "/cgi-bin/micromsg-bin/updatecontactlabel";
            lVar.f66574a = cf6Var;
            lVar.f66575b = new df6();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            iVar.k(oVarA);
            iVar.j().K(new p0(v0Var, stringExtra));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReNameLabelDialogUIC", "dealRenameLabel() called with: labelName = " + string + " checkLabelNameValid fail", null);
        }
        kz2.l.a(kz2.l.f294663a, v0Var.getIntent().getIntExtra("key_label_click_source", 0), 15, 0, 0, 0, 28, null);
    }
}
