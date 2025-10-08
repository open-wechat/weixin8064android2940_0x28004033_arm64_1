package sz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.storage.h3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import java.util.LinkedList;
import oz2.j5;
import wq4.u3;
import wq4.yu3;

/* loaded from: classes.dex */
public final class o implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f359941a;

    public o(t tVar) {
        this.f359941a = tVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.modelbase.n1 n1Var = fVar.f66524e;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            u3 u3Var = (u3) fVar.f66523d;
            LinkedList linkedList = u3Var.f411271e;
            t tVar = this.f359941a;
            if (linkedList == null || linkedList.size() <= 0) {
                AppCompatActivity context = tVar.getActivity();
                c4 c4Var = tVar.f359975g;
                String string = tVar.getActivity().getString(R.string.f45800cv);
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
            } else {
                yu3 yu3Var = (yu3) linkedList.get(0);
                String str = yu3Var.f415538d;
                String strValueOf = String.valueOf(yu3Var.f415539e);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateNewLabelUIC", "[onSceneEnd] add label pair.LabelID:" + strValueOf + " pair.LabelName:" + str, null);
                LinkedList linkedList2 = u3Var.f411271e;
                ArrayList arrayList = new ArrayList();
                int size = linkedList2.size();
                for (int i17 = 0; i17 < size; i17++) {
                    yu3 yu3Var2 = (yu3) linkedList2.get(i17);
                    h3 h3Var = new h3();
                    h3Var.field_labelID = yu3Var2.f415539e;
                    String str2 = yu3Var2.f415538d;
                    h3Var.field_labelName = str2;
                    h3Var.field_labelPYFull = yy0.k.a(str2);
                    h3Var.field_labelPYShort = yy0.k.b(yu3Var2.f415538d);
                    h3Var.field_isTemporary = false;
                    arrayList.add(h3Var);
                }
                kz2.r.aa().d1(arrayList);
                kz2.r.aa().D2(arrayList);
                c4 c4Var2 = tVar.f359975g;
                if (c4Var2 != null) {
                    c4Var2.dismiss();
                }
                j5 j5Var = j5.f323348a;
                AppCompatActivity activity = tVar.getActivity();
                kotlin.jvm.internal.o.d(str);
                j5Var.d(activity, strValueOf, str);
            }
        }
        return oh5.f0.f319900a;
    }
}
