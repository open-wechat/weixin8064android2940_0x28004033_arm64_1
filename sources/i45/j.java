package i45;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.OpenIMSelectContactUI;
import d35.j4;
import d35.l2;
import d35.l3;
import d35.w2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import sz2.h1;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n f266909d;

    /* renamed from: e */
    public final /* synthetic */ boolean f266910e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, boolean z16) {
        super(1);
        this.f266909d = nVar;
        this.f266910e = z16;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // di5.l
    public Object invoke(Object obj) {
        LifecycleScope lifecycleScopeB3;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        n nVar = this.f266909d;
        if (dVar != null && (dVar instanceof x25.m)) {
            LifecycleScope lifecycleScopeB32 = nVar.B3();
            if (lifecycleScopeB32 != null) {
                us4.i.d(lifecycleScopeB32, null, new c(nVar, state, null), 1, null);
            }
            boolean z16 = this.f266910e;
            if (z16 && (lifecycleScopeB3 = nVar.B3()) != null) {
                us4.i.d(lifecycleScopeB3, null, new e(nVar, null), 1, null);
            }
            LifecycleScope lifecycleScopeB33 = nVar.B3();
            if (lifecycleScopeB33 != null) {
                us4.i.d(lifecycleScopeB33, null, new g(nVar, z16, null), 1, null);
            }
            LifecycleScope lifecycleScopeB34 = nVar.B3();
            if (lifecycleScopeB34 != null) {
                us4.i.d(lifecycleScopeB34, null, new i(nVar, null), 1, null);
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.g)) {
            x25.g gVar = (x25.g) dVar2;
            m2.j("MicroMsg.CreateChatRoomOtherHeaderStrictDupUIC", "CreateGroupSelectHeaderAction " + gVar.f419589b.f351530f, null);
            String str = gVar.f419589b.f351530f;
            int iHashCode = str.hashCode();
            LinkedList linkedList = state.f419610o;
            switch (iHashCode) {
                case -1140598940:
                    if (str.equals("fake_user_create_chatroom_choose_open_im") && i9.ContactWeCom.k(nVar.getActivity(), null)) {
                        Intent intent = new Intent(nVar.getActivity().getIntent());
                        intent.removeExtra("titile");
                        intent.putExtra("openim_appid", "3552365301");
                        intent.putExtra("open_half_screen", true);
                        ArrayList arrayList = new ArrayList();
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            if (d3.d4(str2)) {
                                arrayList.add(str2);
                            }
                        }
                        intent.putExtra("already_select_contact", ph5.n0.e0(arrayList, ",", null, null, 0, null, null, 62, null));
                        j15.c cVar = new j15.c();
                        cVar.d(intent);
                        cVar.f276078a.f276079a = nVar.getActivity();
                        cVar.a(OpenIMSelectContactUI.class.getName());
                        cVar.g(5);
                        break;
                    }
                    break;
                case -181849474:
                    if (str.equals("fake_user_create_chatroom_select_contact_in_chatroom")) {
                        nVar.getClass();
                        m2.j("MicroMsg.CreateChatRoomOtherHeaderStrictDupUIC", "onImportContactFromChatRoomClick() called", null);
                        Intent intent2 = new Intent();
                        intent2.putExtra("titile", nVar.getActivity().getString(R.string.fo));
                        intent2.putExtra("list_attr", 2097152);
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(state.f419609n);
                        hashSet.addAll(linkedList);
                        String strE0 = ph5.n0.e0(hashSet, ",", null, null, 0, null, null, 62, null);
                        intent2.putExtra("always_select_contact", strE0);
                        m2.j("MicroMsg.CreateChatRoomOtherHeaderStrictDupUIC", "ImportContactFromChatRoom ".concat(strE0), null);
                        intent2.putExtra("key_canSelectOpenIM", true);
                        intent2.putExtra("Intent_key_show_iv_arrow", true);
                        d05.j0.a(intent2, h1.class);
                        d05.j0.a(intent2, j35.d0.class);
                        d05.j0.a(intent2, pz2.j.class);
                        d05.j0.a(intent2, j4.class);
                        d05.j0.a(intent2, j35.c.class);
                        d05.j0.a(intent2, l3.class);
                        d05.j0.a(intent2, w2.class);
                        d05.j0.a(intent2, l2.class);
                        j15.c cVar2 = new j15.c();
                        cVar2.d(intent2);
                        cVar2.f276078a.f276079a = nVar.getActivity();
                        cVar2.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
                        cVar2.g(1);
                        break;
                    }
                    break;
                case 434583587:
                    if (str.equals("fake_user_create_chatroom_select_chatroom")) {
                        nVar.getClass();
                        Intent intent3 = new Intent();
                        intent3.setClassName(nVar.getActivity(), "com.tencent.mm.ui.contact.GroupCardSelectUI");
                        intent3.putExtra("group_select_type", true);
                        intent3.putExtra("grou_order_by_conversation_time", true);
                        if (nVar.getActivity().getIntent().getBooleanExtra("group_select_need_result", false)) {
                            intent3.putExtra("group_select_need_result", true);
                            nVar.getActivity().startActivityForResult(intent3, 0);
                        } else {
                            AppCompatActivity activity = nVar.getActivity();
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(intent3);
                            Collections.reverse(arrayList2);
                            ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/ui/uic/CreateChatRoomOtherHeaderStrictDupUIC", "onGroupCardClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            activity.startActivity((Intent) arrayList2.get(0));
                            ie0.a.f(activity, "com/tencent/mm/ui/uic/CreateChatRoomOtherHeaderStrictDupUIC", "onGroupCardClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        }
                        m2.j("MicroMsg.CreateChatRoomOtherHeaderStrictDupUIC", "onGroupCardClick", null);
                        break;
                    }
                    break;
                case 1914591481:
                    if (str.equals("fake_user_create_chatroom_face_2_face")) {
                        nVar.getClass();
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11140, 0);
                        oq4.l.h(nVar.getActivity(), "pwdgroup", ".ui.FacingCreateChatRoomAllInOneUI");
                        break;
                    }
                    break;
            }
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.r0)) {
            n.I3(nVar, state);
        }
        ft4.d dVar4 = state.f233567d;
        if (dVar4 != null && (dVar4 instanceof x25.v0)) {
            n.I3(nVar, state);
        }
        ft4.d dVar5 = state.f233567d;
        if (dVar5 != null && (dVar5 instanceof x25.h0)) {
            n.I3(nVar, state);
        }
        ft4.d dVar6 = state.f233567d;
        if (dVar6 != null && (dVar6 instanceof x25.i0)) {
            n.I3(nVar, state);
        }
        return oh5.f0.f319900a;
    }
}
