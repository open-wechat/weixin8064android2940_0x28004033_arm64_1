package d35;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class n1 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f207931d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207931d = oh5.h.a(new m1(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        ArrayList arrayList;
        int i18;
        ft4.f fVarD3;
        ArrayList arrayList2;
        int i19;
        ArrayList arrayList3;
        super.onActivityResult(i16, i17, intent);
        if (intent == null || i16 != 7) {
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        if (stringExtra == null) {
            stringExtra = "";
        }
        oh5.g gVar = this.f207931d;
        WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) gVar).getValue()).k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA == null || (arrayList3 = mvvmListA.f143239o) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((s25.j) it.next()).f351530f);
            }
            arrayList = arrayList4;
        }
        WxRecyclerView wxRecyclerViewK2 = ((hl.i1) ((oh5.n) gVar).getValue()).k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK2, "getSelectContactRv(...)");
        MvvmList mvvmListA2 = pb3.u0.a(wxRecyclerViewK2);
        if (mvvmListA2 == null || (arrayList2 = mvvmListA2.f143239o) == null) {
            i18 = 0;
        } else {
            if (arrayList2.isEmpty()) {
                i19 = 0;
            } else {
                Iterator it5 = arrayList2.iterator();
                i19 = 0;
                while (it5.hasNext()) {
                    if (((s25.j) it5.next()).f351544w && (i19 = i19 + 1) < 0) {
                        ph5.c0.o();
                        throw null;
                    }
                }
            }
            i18 = i19;
        }
        List listB0 = wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null);
        ft4.f fVarD32 = D3();
        if (fVarD32 != null) {
            fVarD32.v(new x25.x0(i18 - listB0.size()));
        }
        if (arrayList != null) {
            for (String str : ph5.n0.E0(arrayList, ph5.n0.V0(wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null)))) {
                MultiSelectContactView multiSelectContactViewC = ((hl.i1) ((oh5.n) gVar).getValue()).c();
                if (str != null) {
                    multiSelectContactViewC.g(str, false, false);
                } else {
                    multiSelectContactViewC.getClass();
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("SelectContactHalfScreenListUIC", "onActivityResult:usernames:" + stringExtra + ' ', null);
        ft4.f fVarD33 = D3();
        if (fVarD33 != null) {
            fVarD33.v(new x25.k0(wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null), -1));
        }
        if (intent.getIntExtra("INTENT_KEY_ACTION", 0) != 1 || (fVarD3 = D3()) == null) {
            return;
        }
        fVarD3.v(new x25.c());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new l1(this));
    }
}
