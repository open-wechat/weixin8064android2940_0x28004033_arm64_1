package sz2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d35.f3;
import d35.j4;
import d35.l3;
import d35.w2;
import d35.z2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import nt0.n8;
import wq4.fj6;
import wq4.he4;

/* loaded from: classes.dex */
public final class n2 extends rb3.b {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f359936d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f359937e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f359938f;

    /* renamed from: g, reason: collision with root package name */
    public c4 f359939g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f359940h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359936d = oh5.h.a(new m2(this));
        this.f359937e = oh5.h.a(new i2(this));
        this.f359938f = oh5.h.a(new l2(this));
    }

    public static final void J3(n2 n2Var) {
        ArrayList arrayList;
        n2Var.getClass();
        Intent intent = new Intent(n2Var.getActivity(), (Class<?>) MvvmContactListUI.class);
        intent.putExtra("titile", n2Var.getContext().getString(R.string.mbj));
        intent.putExtra("list_type", 0);
        intent.putExtra("list_attr", 64);
        intent.putExtra("menu_mode", 2);
        intent.putExtra("key_confirm_menu_name", n2Var.getContext().getString(R.string.mbi));
        intent.putExtra("recommend_chatroom", true);
        intent.putExtra("need_show_expand_btn", true);
        intent.putExtra("need_show_multiSelect_bottom", true);
        intent.putExtra("key_label_click_source", ((Number) ((oh5.n) n2Var.f359938f).getValue()).intValue());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(nt0.w1.s());
        arrayList2.add("weixin");
        arrayList2.add("filehelper");
        arrayList2.addAll(nt0.b2.g());
        arrayList2.addAll(nt0.b2.f());
        arrayList2.addAll(((bw.d0) ((bw.m1) bv4.n0.c(bw.m1.class))).sa());
        WxRecyclerView wxRecyclerViewK = n2Var.L3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null && (arrayList = mvvmListA.f143239o) != null) {
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(((s25.j) it.next()).f351530f);
            }
            arrayList2.addAll(arrayList3);
            intent.putExtra("INTENT_KEY_ORIGIN_USER_COUNT", arrayList3.size());
        }
        if (!x8.L0(arrayList2)) {
            intent.putExtra("block_contact", x8.c1(arrayList2, ","));
        }
        d05.j0.a(intent, d35.d1.class);
        d05.j0.a(intent, b35.g1.class);
        d05.j0.a(intent, b35.i.class);
        d05.j0.a(intent, j4.class);
        d05.j0.a(intent, d35.s.class);
        d05.j0.a(intent, f3.class);
        d05.j0.a(intent, l3.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, d35.l2.class);
        d05.j0.a(intent, z2.class);
        d05.j0.a(intent, t2.class);
        intent.putExtra("key_confirm_menu_name", n2Var.getActivity().getResources().getString(R.string.f48201mb4));
        intent.putExtra("key_confirm_menu_color", 0);
        d05.j0.a(intent, d35.n1.class);
        d05.j0.a(intent, d35.o.class);
        d05.j0.a(intent, o0.class);
        intent.putExtra("INTENT_KEY_PAGE_SESSION_ID", tf1.a.a() + '_' + kc.c());
        intent.putExtra("INTENT_KEY_SELECT_CONTACT_FROM_SCENE", 1);
        intent.putExtra("INTENT_KEY_SELECT_CONTACT_FROM_SCENE_SUB_TYPE", 23);
        d05.j0.a(intent, c35.s0.class);
        n2Var.getActivity().startActivityForResult(intent, 1);
    }

    public static final void K3(n2 n2Var, boolean z16) {
        hl.i1 i1VarL3 = n2Var.L3();
        if (i1VarL3.f262694y == null) {
            i1VarL3.f262694y = (FrameLayout) i1VarL3.f262670a.findViewById(R.id.gbu);
        }
        i1VarL3.f262694y.setVisibility(z16 ? 0 : 8);
    }

    public final hl.i1 L3() {
        return (hl.i1) ((oh5.n) this.f359936d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        oh5.f0 f0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectLabelFooterViewUIC", "onActivityResult() called with: requestCode = " + i16 + ", resultCode = " + i17 + ", data = " + intent, null);
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 && i17 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra("Select_Conv_User") : null;
            if (x8.K0(stringExtra)) {
                return;
            }
            List listO1 = x8.O1(stringExtra, ",");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectLabelFooterViewUIC", "onActivityResult: userNameList:" + listO1.size(), null);
            LinkedList linkedList = new LinkedList();
            if (!x8.L0(listO1)) {
                for (Object obj : listO1) {
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj;
                    if (!kotlin.jvm.internal.o.b(str, nt0.w1.s())) {
                        d3 d3VarN = ((o3) n8.b().r()).n(str, true);
                        if (d3VarN != null) {
                            String strK0 = d3VarN.K0();
                            String strB = kz2.n.b(strK0, (String) ((oh5.n) this.f359937e).getValue());
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectLabelFooterViewUIC", "labels:%s mixLabelIds:%s", strK0, strB);
                            if (!wk5.i0.n(strB, strK0, true)) {
                                fj6 fj6Var = new fj6();
                                fj6Var.f399124d = d3VarN.h1();
                                fj6Var.f399125e = strB;
                                linkedList.add(fj6Var);
                            }
                            f0Var = oh5.f0.f319900a;
                        } else {
                            f0Var = null;
                        }
                        if (f0Var == null) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SelectLabelFooterViewUIC", "doUpdateContactList: contact is null", null);
                        }
                    }
                }
            }
            if (x8.L0(linkedList)) {
                return;
            }
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            this.f359939g = ((d35.o) d05.z.f207384a.a(activity).a(d35.o.class)).I3();
            he4 he4Var = new he4();
            he4Var.f400749e = linkedList;
            he4Var.f400748d = linkedList.size();
            he4Var.b().j().K(new f2(listO1, this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new k2(this));
    }
}
