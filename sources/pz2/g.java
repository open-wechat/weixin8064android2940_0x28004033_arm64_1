package pz2;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import d05.j0;
import d35.d1;
import d35.l2;
import d35.v4;
import d35.w2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nt0.b2;
import nt0.s1;
import nt0.t1;
import nt0.w1;
import nt0.x1;
import oh5.f0;
import oh5.n;
import p53.u0;
import sz2.j1;
import x25.c0;
import x25.l0;
import x90.x;

/* loaded from: classes.dex */
public final class g extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j f331927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar) {
        super(1);
        this.f331927d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 state = (l0) obj;
        o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof c0)) {
            j jVar = this.f331927d;
            jVar.getClass();
            StringBuilder sb6 = new StringBuilder("goToRoomMember() called with: roomId = ");
            String userName = ((c0) dVar).f419583b;
            sb6.append(userName);
            m2.j(d05.o.TAG, sb6.toString(), null);
            ((t1) ((ao1.e) n0.c(ao1.e.class))).getClass();
            List listM = s1.m(userName);
            if (!x8.L0(listM)) {
                String strS = w1.s();
                o.d(listM);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listM) {
                    if (b2.H((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!((String) next).equals(strS)) {
                        arrayList2.add(next);
                    }
                }
                Intent intent = new Intent();
                Activity context = jVar.getContext();
                o.g(context, "context");
                o.g(userName, "userName");
                ((o53.a) ((u0) n0.c(u0.class))).getClass();
                String string = ((w90.e) ((x) n0.c(x.class))).Ia(context, x1.c(userName), is4.a.h(context, R.dimen.ia)).toString();
                if (string == null) {
                    string = "";
                }
                intent.putExtra("titile", string + ' ' + jVar.getActivity().getString(R.string.n6c, Integer.valueOf(arrayList2.size())));
                intent.putExtra("list_attr", 64);
                intent.putExtra("always_select_contact", (String) ((n) jVar.f331932f).getValue());
                intent.putExtra("need_show_all_selected", true);
                intent.putExtra("all_selected_checked", false);
                intent.putExtra("key_confirm_menu_name", jVar.getActivity().getResources().getString(R.string.sk));
                j0.a(intent, d35.b.class);
                j0.a(intent, v4.class);
                j0.a(intent, d1.class);
                j0.a(intent, j1.class);
                j0.a(intent, w2.class);
                j0.a(intent, l2.class);
                intent.putExtra("KEY_NEED_SEAR_HEADER", false);
                intent.putExtra("custom_contact", x8.c1(arrayList2, ","));
                j15.c cVar = new j15.c();
                cVar.d(intent);
                AppCompatActivity activity = jVar.getActivity();
                j15.d dVar2 = cVar.f276078a;
                dVar2.f276079a = activity;
                dVar2.f276082d.C(true);
                cVar.a("com.tencent.mm.ui.mvvm.MvvmContactListUI");
                cVar.g(1);
                AppCompatActivity activity2 = jVar.getActivity();
                MMActivity mMActivity = activity2 instanceof MMActivity ? (MMActivity) activity2 : null;
                if (mMActivity != null) {
                    mMActivity.hideVKB();
                }
            }
        }
        return f0.f319900a;
    }
}
