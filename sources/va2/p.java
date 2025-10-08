package va2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLiveVisitorLinkConvertFactory;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import nt0.kc;
import ph5.n0;
import qb2.c7;
import wq4.m21;
import wq4.na4;
import wq4.pq3;
import wq4.th1;
import zd2.d4;
import zd2.p2;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a */
    public final View f380595a;

    /* renamed from: b */
    public final tb2.e f380596b;

    /* renamed from: c */
    public final ab2.b f380597c;

    /* renamed from: d */
    public final ab2.a f380598d;

    /* renamed from: e */
    public final TextView f380599e;

    /* renamed from: f */
    public final ArrayList f380600f;

    /* renamed from: g */
    public q2 f380601g;

    /* renamed from: h */
    public final ArrayList f380602h;

    /* renamed from: i */
    public final WxRecyclerAdapter f380603i;

    /* renamed from: j */
    public m21 f380604j;

    public p(View root, tb2.e liveData, ab2.b server, m2 m2Var, ab2.a pluginCallback) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(server, "server");
        kotlin.jvm.internal.o.g(pluginCallback, "pluginCallback");
        this.f380595a = root;
        this.f380596b = liveData;
        this.f380597c = server;
        this.f380598d = pluginCallback;
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.n_k);
        this.f380599e = (TextView) root.findViewById(R.id.jjj);
        this.f380600f = new ArrayList();
        FinderLiveVisitorLinkConvertFactory finderLiveVisitorLinkConvertFactory = new FinderLiveVisitorLinkConvertFactory(liveData, new b(this));
        ArrayList arrayList = new ArrayList();
        this.f380602h = arrayList;
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(finderLiveVisitorLinkConvertFactory, arrayList, false);
        this.f380603i = wxRecyclerAdapter;
        if (m2Var != null) {
            recyclerView.N(m2Var);
        }
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));
        recyclerView.setAdapter(wxRecyclerAdapter);
    }

    public static final void a(p pVar, ArrayList arrayList, m21 m21Var) {
        ArrayList arrayList2;
        na4 na4Var;
        String username;
        String username2;
        ga2.h hVar;
        com.tencent.mm.protobuf.g byteString;
        String username3;
        pVar.f380604j = m21Var;
        HashMap map = new HashMap();
        List list = ((d4) pVar.f380596b.a(d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (true ^ kotlin.jvm.internal.o.b(((xd2.p) obj).f422738t, Boolean.TRUE)) {
                    arrayList2.add(obj);
                }
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            xd2.p pVar2 = (xd2.p) it.next();
            String str = pVar2.f422721c;
            if (str == null) {
                str = "";
            }
            map.put(str, pVar2);
        }
        List<xd2.p> list2 = ((d4) pVar.f380596b.a(d4.class)).f443698o;
        kotlin.jvm.internal.o.f(list2, "<get-linkMicUserList>(...)");
        synchronized (list2) {
            for (xd2.p pVar3 : list2) {
                String str2 = pVar3.f422721c;
                if (str2 == null) {
                    str2 = "";
                }
                map.put(str2, pVar3);
            }
        }
        List listD0 = n0.D0(arrayList, new a());
        ArrayList<th1> arrayList3 = new ArrayList();
        Iterator it5 = listD0.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            FinderContact finderContact = (FinderContact) ((th1) next).getCustom(0);
            if (finderContact == null || (username3 = finderContact.getUsername()) == null) {
                username3 = "";
            }
            if (map.get(username3) == null) {
                arrayList3.add(next);
            }
        }
        if (arrayList3.size() > 300) {
            List listSubList = arrayList3.subList(0, 300);
            kotlin.jvm.internal.o.e(listSubList, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.protocal.protobuf.FinderLiveContact>");
            arrayList3 = (ArrayList) listSubList;
        }
        if (m21Var == null || (byteString = m21Var.getByteString(20)) == null) {
            na4Var = null;
        } else {
            pq3 pq3Var = new pq3();
            pq3Var.parseFrom(byteString.f181696a);
            na4Var = (na4) pq3Var.getCustom(0);
        }
        pVar.f380598d.c(true, arrayList3.size(), na4Var);
        pVar.e(arrayList3.size() > 0 ? 0 : 8);
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
        for (th1 th1Var : arrayList3) {
            Map map2 = ((p2) pVar.f380596b.a(p2.class)).A;
            FinderContact finderContact2 = (FinderContact) th1Var.getCustom(0);
            if (finderContact2 == null || (username = finderContact2.getUsername()) == null) {
                username = "";
            }
            c7 c7Var = (c7) map2.get(username);
            long j16 = c7Var != null ? c7Var.f334236a : 0L;
            boolean z16 = j16 > 0 && kc.c() > j16;
            if (j16 <= 0 || z16) {
                Map map3 = ((p2) pVar.f380596b.a(p2.class)).A;
                FinderContact finderContact3 = (FinderContact) th1Var.getCustom(0);
                if (finderContact3 == null || (username2 = finderContact3.getUsername()) == null) {
                    username2 = "";
                }
                map3.remove(username2);
                hVar = ga2.h.f236966d;
            } else {
                hVar = ga2.h.f236968f;
            }
            arrayList4.add(new ga2.i(hVar, th1Var));
        }
        androidx.recyclerview.widget.h0.a(new o(pVar, arrayList4), true).a(new n(pVar, arrayList4));
        TextView textView = pVar.f380599e;
        if (textView == null) {
            return;
        }
        textView.setText(pVar.f380595a.getContext().getResources().getString(R.string.lz9, Integer.valueOf(pVar.f380602h.size())));
    }

    public final void b() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveInviteVisitorMicWidget", "hide", null);
        this.f380600f.clear();
        this.f380602h.clear();
        this.f380603i.notifyDataSetChanged();
        e(8);
    }

    public final void c() {
        ah0.v.V(new f(this));
    }

    public final void d() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveInviteVisitorMicWidget", "reload", null);
        ah0.v.V(new g(this));
    }

    public final void e(int i16) {
        View view = this.f380595a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/voiceroom/widget/FinderLiveInviteVisitorMicWidget", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/voiceroom/widget/FinderLiveInviteVisitorMicWidget", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void f() {
        StringBuilder sb6 = new StringBuilder("show isActive: ");
        q2 q2Var = this.f380601g;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveInviteVisitorMicWidget", sb6.toString(), null);
        q2 q2Var2 = this.f380601g;
        boolean z16 = false;
        if (q2Var2 != null && q2Var2.a()) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        x0 x0VarA = this.f380597c.a();
        this.f380601g = x0VarA != null ? kotlinx.coroutines.l.d(x0VarA, null, null, new m(this, null), 3, null) : null;
    }
}
