package sz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.z3;
import java.util.LinkedList;
import oz2.j5;
import tw4.d3;
import tw4.f3;
import wq4.t3;
import wq4.u3;
import wq4.yu3;

/* loaded from: classes.dex */
public final class r implements d3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f359957a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f3 f359958b;

    public r(t tVar, f3 f3Var) {
        this.f359957a = tVar;
        this.f359958b = f3Var;
    }

    @Override // tw4.d3
    public final void a(CharSequence charSequence) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateNewLabelUIC", "onTextChange() called with: charSequence = [" + ((Object) charSequence) + ']', null);
        t tVar = this.f359957a;
        AppCompatActivity activity = tVar.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.hideVKB();
        }
        this.f359958b.z();
        z3 z3Var = tVar.f359972d;
        if (z3Var != null) {
            z3Var.d();
        }
        String string = charSequence.toString();
        if (j5.f323348a.a(tVar.getContext(), string)) {
            AppCompatActivity activity2 = tVar.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            tVar.f359975g = ((d35.o) d05.z.f207384a.a(activity2).a(d35.o.class)).I3();
            t3 t3Var = new t3();
            LinkedList linkedList = new LinkedList();
            yu3 yu3Var = new yu3();
            yu3Var.f415538d = string;
            linkedList.add(yu3Var);
            t3Var.f410431e = linkedList;
            t3Var.f410430d = 1;
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = g61.c.CTRL_INDEX;
            lVar.f66576c = "/cgi-bin/micromsg-bin/addcontactlabel";
            lVar.f66574a = t3Var;
            lVar.f66575b = new u3();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            iVar.k(oVarA);
            iVar.j().K(new o(tVar));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateNewLabelUIC", "dealRenameLabel() called with: labelName = " + string + " checkLabelNameValid fail", null);
        }
        kz2.l.a(kz2.l.f294663a, tVar.getIntent().getIntExtra("key_label_click_source", 0), 10, 1, 0, 0, 16, null);
    }
}
