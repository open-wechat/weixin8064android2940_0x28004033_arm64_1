package b35;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import d35.l2;
import d35.v4;
import d35.w2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r f11767d;

    /* renamed from: e */
    public final /* synthetic */ boolean f11768e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r rVar, boolean z16) {
        super(1);
        this.f11767d = rVar;
        this.f11768e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        r rVar = this.f11767d;
        boolean z16 = this.f11768e;
        if (dVar != null && (dVar instanceof x25.f0)) {
            r.J3(rVar, state);
            if (z16) {
                r.I3(rVar, state);
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.r0)) {
            if (((x25.r0) dVar2).f419632b.f351529e == s25.j.S) {
                r.J3(rVar, state);
            }
            if (z16) {
                r.I3(rVar, state);
            }
        }
        ft4.d dVar3 = state.f233567d;
        if (dVar3 != null && (dVar3 instanceof x25.v0)) {
            ((ArrayList) rVar.f11802f).clear();
            r.J3(rVar, state);
            if (z16) {
                r.I3(rVar, state);
            }
        }
        ft4.d dVar4 = state.f233567d;
        if (dVar4 != null && (dVar4 instanceof x25.h0)) {
            if (z16) {
                r.I3(rVar, state);
            }
        }
        ft4.d dVar5 = state.f233567d;
        if (dVar5 != null && (dVar5 instanceof x25.i0)) {
            if (z16) {
                r.I3(rVar, state);
            }
        }
        ft4.d dVar6 = state.f233567d;
        if (dVar6 != null && (dVar6 instanceof x25.f)) {
            int visibility = rVar.K3().k().getVisibility();
            List list = rVar.f11802f;
            if (visibility == 0) {
                StringBuilder sb6 = new StringBuilder("select More Button by recommend, relatedChatroomList: ");
                ArrayList arrayList = (ArrayList) list;
                sb6.append(arrayList.size());
                m2.j("MicroMsg.SelectContactAddressBookRecommendStrictDupUIC", sb6.toString(), null);
                if (!arrayList.isEmpty()) {
                    List listB = x25.n0.f419624a.b(state.f419610o, state.f419609n, false);
                    Intent intent = new Intent(rVar.getActivity(), (Class<?>) MvvmContactListUI.class);
                    intent.putExtra("titile", rVar.getActivity().getString(R.string.mdw));
                    d05.j0.a(intent, d35.b.class);
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    arrayList2.addAll(arrayList);
                    intent.putStringArrayListExtra("chatroomlist", arrayList2);
                    ArrayList<String> arrayList3 = new ArrayList<>();
                    arrayList3.addAll(listB);
                    intent.putStringArrayListExtra("chatroommemberlist", arrayList3);
                    d05.j0.a(intent, v4.class);
                    d05.j0.a(intent, w2.class);
                    d05.j0.a(intent, l2.class);
                    d05.j0.a(intent, i1.class);
                    d05.j0.a(intent, e.class);
                    if (rVar.getActivity().getIntent().getBooleanExtra("group_select_need_result", false)) {
                        intent.putExtra("group_select_need_result", true);
                        rVar.getActivity().startActivityForResult(intent, 0);
                    } else {
                        AppCompatActivity activity = rVar.getActivity();
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(intent);
                        Collections.reverse(arrayList4);
                        ie0.a.d(activity, arrayList4.toArray(), "com/tencent/mm/ui/mvvm/uic/addressbook/SelectContactAddressBookRecommendStrictDupUIC", "showMoreRelatedChatroom", "(Ljava/util/List;Ljava/util/List;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        activity.startActivity((Intent) arrayList4.get(0));
                        ie0.a.f(activity, "com/tencent/mm/ui/mvvm/uic/addressbook/SelectContactAddressBookRecommendStrictDupUIC", "showMoreRelatedChatroom", "(Ljava/util/List;Ljava/util/List;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    }
                }
            } else {
                ((ArrayList) list).clear();
            }
        }
        return oh5.f0.f319900a;
    }
}
