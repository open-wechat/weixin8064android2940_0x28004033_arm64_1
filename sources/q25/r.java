package q25;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigChatroomRecentAt;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import mx0.b0;
import ox0.i2;
import rg0.j1;
import x25.l0;

/* loaded from: classes.dex */
public final class r extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f332785d;

    /* renamed from: e, reason: collision with root package name */
    public final String f332786e;

    /* renamed from: f, reason: collision with root package name */
    public final String f332787f;

    /* renamed from: g, reason: collision with root package name */
    public final String f332788g;

    /* renamed from: h, reason: collision with root package name */
    public e2 f332789h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f332790i;

    public r(AppCompatActivity activity, String chatroom, String quoteMember, String quoteShowHeadDisplay) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(chatroom, "chatroom");
        kotlin.jvm.internal.o.g(quoteMember, "quoteMember");
        kotlin.jvm.internal.o.g(quoteShowHeadDisplay, "quoteShowHeadDisplay");
        this.f332785d = activity;
        this.f332786e = chatroom;
        this.f332787f = quoteMember;
        this.f332788g = quoteShowHeadDisplay;
        oh5.h.a(p.f332781d);
        this.f332790i = new LinkedList();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        int size;
        Iterator it;
        int i16;
        e2 e2Var;
        ft4.f stateCenter;
        l0 l0Var;
        r rVar = this;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        int i17 = 0;
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        LinkedList linkedList = rVar.f332790i;
        e2 e2Var2 = rVar.f332789h;
        int i18 = 1;
        if (linkedList != null && e2Var2 != null) {
            int size2 = linkedList.size();
            int i19 = request.f335199b;
            if (i19 < size2) {
                int size3 = linkedList.size();
                int i26 = request.f335200c;
                if (size3 > i19 + i26) {
                    dVar.f335203b = true;
                    size = i26 + i19;
                } else {
                    size = linkedList.size();
                }
                ArrayList arrayList = new ArrayList();
                while (i19 < size) {
                    arrayList.add(linkedList.get(i19));
                    i19++;
                }
                Iterator it5 = zu4.e.f447591a.f(arrayList).iterator();
                while (it5.hasNext()) {
                    d3 d3Var = (d3) it5.next();
                    if (((int) d3Var.f61774x2) != 0) {
                        e2Var = e2Var2;
                        v25.b bVar = new v25.b(e2Var2, null, null, 0, 0, null, 62, null);
                        s25.h hVar = s25.j.G;
                        int i27 = s25.j.N;
                        String strH1 = d3Var.h1();
                        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                        String id6 = hVar.a(strH1, i27, i17);
                        v25.a aVar = v25.b.f377975g;
                        AppCompatActivity activity = rVar.f332785d;
                        kotlin.jvm.internal.o.g(activity, "activity");
                        kotlin.jvm.internal.o.g(id6, "id");
                        String quoteFromHeadDisplay = rVar.f332788g;
                        kotlin.jvm.internal.o.g(quoteFromHeadDisplay, "quoteFromHeadDisplay");
                        it = it5;
                        t25.e eVarA = t25.b.f360362a.a(activity, d3Var, bVar.f377977b, bVar.f377978c, bVar.f377976a);
                        String strH12 = d3Var.h1();
                        kotlin.jvm.internal.o.f(strH12, "getUsername(...)");
                        CharSequence charSequence = eVarA.f360366a;
                        String str = "";
                        s25.j jVar = new s25.j(id6, i27, strH12, charSequence == null ? "" : charSequence, bVar, 0, 32, null);
                        jVar.k(eVarA.f360367b);
                        b0 b0Var = (b0) n0.c(b0.class);
                        if (b0Var != null) {
                            String strNa = ((i2) b0Var).Na(d3Var.V0(), d3Var.O0());
                            if (strNa != null) {
                                str = strNa;
                            }
                        }
                        jVar.f351534m = str;
                        if (!x8.J0(str) && kotlin.jvm.internal.o.b("3552365301", d3Var.V0())) {
                            jVar.f351534m = "@" + ((Object) jVar.f351534m);
                        }
                        if ((activity instanceof BaseMvvmActivity) && (stateCenter = ((BaseMvvmActivity) activity).getStateCenter()) != null && (l0Var = (l0) stateCenter.getState()) != null) {
                            jVar.f351545x = l0Var.e();
                            String str2 = jVar.f351530f;
                            jVar.f351544w = l0Var.f(str2);
                            jVar.f351543v = l0Var.d(str2);
                        }
                        i16 = 1;
                        jVar.f351536o = true;
                        jVar.f351537p = quoteFromHeadDisplay;
                        jVar.f351538q = activity.getResources().getColor(R.color.f35332c);
                        if (qy1.d.g().c(new RepairerConfigChatroomRecentAt()) == 1) {
                            jVar.f351542u = true;
                        }
                        dVar.f335204c.add(jVar);
                    } else {
                        it = it5;
                        i16 = i18;
                        e2Var = e2Var2;
                    }
                    rVar = this;
                    it5 = it;
                    i18 = i16;
                    e2Var2 = e2Var;
                    i17 = 0;
                }
            }
        }
        us4.i.d(scope, null, new q(h2VarB, dVar, null), i18, null);
        return h2VarB;
    }

    @Override // qb3.f
    public int getPriority() {
        return -1;
    }

    @Override // qb3.f
    public void onCreate() {
        this.f332789h = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(this.f332786e);
        this.f332790i.add(this.f332787f);
    }
}
