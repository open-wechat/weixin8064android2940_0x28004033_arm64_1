package lx4;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.i9;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oq4.l;
import ph5.b0;
import wk5.n0;
import x25.a0;
import x25.i0;
import x25.l0;

/* loaded from: classes.dex */
public final class i extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public static final void I3(i iVar, int i16) {
        if (i9.ContactOa.k(iVar.getActivity(), null)) {
            Intent intent = new Intent();
            intent.putExtra("list_attr", 16384);
            intent.putExtra("intent_service_type", i16);
            l.n(iVar.getActivity(), "brandservice", ".ui.BrandServiceIndexUI", intent, 2);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        l0 l0Var;
        super.onActivityResult(i16, i17, intent);
        if (intent != null) {
            if (i16 == 2) {
                String stringExtra = intent.getStringExtra("Select_Contact");
                o.d(stringExtra);
                ft4.f fVarD3 = D3();
                if (fVarD3 != null) {
                    fVarD3.v(new a0(b0.c(stringExtra), i16));
                    return;
                }
                return;
            }
            if (i16 != 5) {
                return;
            }
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            String stringExtra2 = intent.getStringExtra("Select_Contact");
            if (stringExtra2 != null) {
                List listB0 = n0.b0(stringExtra2, new String[]{","}, false, 0, 6, null);
                if (!(!listB0.isEmpty())) {
                    listB0 = null;
                }
                if (listB0 != null) {
                    linkedList.addAll(listB0);
                }
            }
            String stringExtra3 = intent.getStringExtra("Cancel_Select_Contact");
            if (stringExtra3 != null) {
                List listB02 = n0.b0(stringExtra3, new String[]{","}, false, 0, 6, null);
                List list = listB02.isEmpty() ^ true ? listB02 : null;
                if (list != null) {
                    linkedList2.addAll(list);
                }
            }
            ft4.f fVarD32 = D3();
            if (fVarD32 == null || (l0Var = (l0) fVarD32.getState()) == null) {
                return;
            }
            if (l0Var.e()) {
                ft4.f fVarD33 = D3();
                if (fVarD33 != null) {
                    fVarD33.v(new i0(linkedList, linkedList2));
                    return;
                }
                return;
            }
            ft4.f fVarD34 = D3();
            if (fVarD34 != null) {
                fVarD34.v(new a0(linkedList, i16));
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new h(this));
        }
    }
}
