package um;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class f0 extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        x25.l0 l0Var;
        super.onActivityResult(i16, i17, intent);
        if (intent == null || i16 != 5) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        String stringExtra = intent.getStringExtra("Select_Contact");
        if (stringExtra != null) {
            List listB0 = wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null);
            if (!(!listB0.isEmpty())) {
                listB0 = null;
            }
            if (listB0 != null) {
                linkedList.addAll(listB0);
            }
        }
        String stringExtra2 = intent.getStringExtra("Cancel_Select_Contact");
        if (stringExtra2 != null) {
            List listB02 = wk5.n0.b0(stringExtra2, new String[]{","}, false, 0, 6, null);
            List list = listB02.isEmpty() ^ true ? listB02 : null;
            if (list != null) {
                linkedList2.addAll(list);
            }
        }
        ft4.f fVarD3 = D3();
        if (fVarD3 == null || (l0Var = (x25.l0) fVarD3.getState()) == null) {
            return;
        }
        if (l0Var.e()) {
            ft4.f fVarD32 = D3();
            if (fVarD32 != null) {
                fVarD32.v(new x25.i0(linkedList, linkedList2));
                return;
            }
            return;
        }
        ft4.f fVarD33 = D3();
        if (fVarD33 != null) {
            fVarD33.v(new x25.a0(linkedList, i16));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new e0(this));
        }
    }
}
