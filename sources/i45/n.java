package i45;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import hl.i1;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class n extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f266923d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f266923d = oh5.h.a(new k(this));
    }

    public static final void I3(n nVar, x25.l0 l0Var) {
        LifecycleScope lifecycleScopeB3 = nVar.B3();
        if (lifecycleScopeB3 != null) {
            us4.i.d(lifecycleScopeB3, null, new m(nVar, l0Var, null), 1, null);
        }
    }

    public final i1 J3() {
        return (i1) ((oh5.n) this.f266923d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        List list;
        ft4.f fVarD3;
        x25.l0 l0Var;
        super.onActivityResult(i16, i17, intent);
        if (intent != null) {
            if (i16 == 0) {
                String stringExtra = intent.getStringExtra("Select_Conv_User");
                if (stringExtra != null) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("Select_Conv_User", stringExtra);
                    getActivity().setResult(-1, intent2);
                    getActivity().finish();
                    m2.j("MicroMsg.CreateChatRoomOtherHeaderStrictDupUIC", "onResult GET_CHATROOM chatroomUsername ".concat(stringExtra), null);
                    return;
                }
                return;
            }
            if (i16 == 1) {
                String stringExtra2 = intent.getStringExtra("Select_Contact");
                List listB0 = stringExtra2 != null ? wk5.n0.b0(stringExtra2, new String[]{","}, false, 0, 6, null) : null;
                list = listB0 != null && (listB0.isEmpty() ^ true) ? listB0 : null;
                if (list == null || (fVarD3 = D3()) == null) {
                    return;
                }
                fVarD3.v(new x25.h0(list, i16));
                return;
            }
            if (i16 != 5) {
                return;
            }
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            String stringExtra3 = intent.getStringExtra("Select_Contact");
            if (stringExtra3 != null) {
                List listB02 = wk5.n0.b0(stringExtra3, new String[]{","}, false, 0, 6, null);
                if (!(!listB02.isEmpty())) {
                    listB02 = null;
                }
                if (listB02 != null) {
                    linkedList.addAll(listB02);
                }
            }
            String stringExtra4 = intent.getStringExtra("Cancel_Select_Contact");
            if (stringExtra4 != null) {
                List listB03 = wk5.n0.b0(stringExtra4, new String[]{","}, false, 0, 6, null);
                list = listB03.isEmpty() ^ true ? listB03 : null;
                if (list != null) {
                    linkedList2.addAll(list);
                }
            }
            ft4.f fVarD32 = D3();
            if (fVarD32 == null || (l0Var = (x25.l0) fVarD32.getState()) == null) {
                return;
            }
            if (l0Var.e()) {
                ft4.f fVarD33 = D3();
                if (fVarD33 != null) {
                    fVarD33.v(new x25.i0(linkedList, linkedList2));
                    return;
                }
                return;
            }
            ft4.f fVarD34 = D3();
            if (fVarD34 != null) {
                fVarD34.v(new x25.a0(linkedList, i16));
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        boolean booleanExtra = getActivity().getIntent().getBooleanExtra("KShowFaceToFace", false);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new j(this, booleanExtra));
    }
}
