package q25;

import android.database.Cursor;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import gl.b2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import lt4.d0;
import lt4.g0;
import lt4.i0;
import mx0.b0;
import nt0.s1;
import nt0.w1;
import nt0.x1;
import ox0.i2;
import p53.u0;
import rg0.j1;
import x25.l0;
import xu4.a0;

/* loaded from: classes.dex */
public final class d extends qb3.a {

    /* renamed from: d */
    public final AppCompatActivity f332740d;

    /* renamed from: e */
    public final String f332741e;

    /* renamed from: f */
    public final List f332742f;

    /* renamed from: g */
    public final oh5.g f332743g;

    /* renamed from: h */
    public e2 f332744h;

    /* renamed from: i */
    public List f332745i;

    public d(AppCompatActivity activity, String chatroom, List showMemberList) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(chatroom, "chatroom");
        kotlin.jvm.internal.o.g(showMemberList, "showMemberList");
        this.f332740d = activity;
        this.f332741e = chatroom;
        this.f332742f = showMemberList;
        this.f332743g = oh5.h.a(a.f332735d);
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        e2 e2Var;
        ft4.f stateCenter;
        l0 l0Var;
        d dVar = this;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar2 = new qb3.d(request);
        int i16 = 0;
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        List list = dVar.f332745i;
        e2 e2Var2 = dVar.f332744h;
        if (list != null && e2Var2 != null) {
            int size = list.size();
            int i17 = request.f335199b;
            if (i17 < size) {
                int size2 = list.size();
                int size3 = request.f335200c + i17;
                if (size2 > size3) {
                    dVar2.f335203b = true;
                } else {
                    size3 = list.size();
                }
                ArrayList arrayList = new ArrayList();
                while (i17 < size3) {
                    arrayList.add(list.get(i17));
                    i17++;
                }
                Iterator it = ((ArrayList) zu4.e.f447591a.f(arrayList)).iterator();
                while (it.hasNext()) {
                    d3 d3Var = (d3) it.next();
                    if (((int) d3Var.f61774x2) != 0) {
                        e2Var = e2Var2;
                        v25.b bVar = new v25.b(e2Var2, null, null, 0, 0, null, 62, null);
                        s25.h hVar = s25.j.G;
                        int i18 = s25.j.V;
                        String strH1 = d3Var.h1();
                        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                        String id6 = hVar.a(strH1, i18, i16);
                        AppCompatActivity activity = dVar.f332740d;
                        kotlin.jvm.internal.o.g(activity, "activity");
                        kotlin.jvm.internal.o.g(id6, "id");
                        t25.a aVar = t25.b.f360362a;
                        t25.e eVarA = aVar.a(activity, d3Var, bVar.f377977b, bVar.f377978c, bVar.f377976a);
                        String strH12 = d3Var.h1();
                        kotlin.jvm.internal.o.f(strH12, "getUsername(...)");
                        CharSequence charSequence = eVarA.f360366a;
                        String str = "";
                        s25.j jVar = new s25.j(id6, i18, strH12, charSequence == null ? "" : charSequence, bVar, 0, 32, null);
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
                        t25.d dVarC = aVar.c(bVar.f377980e, d3Var, bVar.f377976a);
                        bVar.f377980e = dVarC.f360363a;
                        String str3 = dVarC.f360364b;
                        kotlin.jvm.internal.o.g(str3, "<set-?>");
                        bVar.f377981f = str3;
                        jVar.m(dVarC.f360365c);
                        jVar.f351538q = activity.getResources().getColor(R.color.c);
                        dVar2.f335204c.add(jVar);
                    } else {
                        e2Var = e2Var2;
                    }
                    i16 = 0;
                    dVar = this;
                    e2Var2 = e2Var;
                }
            }
        }
        us4.i.d(scope, null, new b(h2VarB, dVar2, null), 1, null);
        return h2VarB;
    }

    @Override // qb3.f
    public int getPriority() {
        return 0;
    }

    @Override // qb3.f
    public void onCreate() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        List listM;
        Cursor cursorA;
        f2 f2VarA = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
        String str = this.f332741e;
        this.f332744h = f2VarA.G0(str);
        List list = this.f332742f;
        if (list.isEmpty()) {
            listM = s1.m(str);
            if (listM != null) {
                LinkedList linkedList = (LinkedList) listM;
                linkedList.remove(w1.s());
                i0 i0Var = b2.G1;
                lt4.a aVar = b2.I1;
                d0 d0VarG = i0Var.g(ph5.b0.c(aVar));
                d0VarG.f300465d = aVar.l(listM);
                g0 g0VarA = d0VarG.a();
                ArrayList arrayList = new ArrayList();
                ht4.i0 i0VarL2 = ((ug0.l) ((oh5.n) this.f332743g).getValue()).L2();
                if (i0VarL2 != null && (cursorA = ((a0) i0VarL2).a(g0VarA.f300524a, g0VarA.f300525b, 0)) != null) {
                    while (cursorA.moveToNext()) {
                        try {
                            arrayList.add(cursorA.getString(0));
                        } finally {
                        }
                    }
                    ai5.b.a(cursorA, null);
                }
                h0 h0Var = new h0();
                h0Var.f292782d = new HashMap();
                for (d3 d3Var : zu4.e.f447591a.d(arrayList)) {
                    if (((int) d3Var.f61774x2) != 0) {
                        String strH1 = d3Var.h1();
                        e2 e2Var = this.f332744h;
                        String strI0 = e2Var != null ? e2Var.I0(strH1) : null;
                        if (strI0 == null || wk5.n0.K(strI0)) {
                            ((o53.a) ((u0) n0.c(u0.class))).getClass();
                            String strA = x1.a(d3Var, strH1);
                            Map map = (Map) h0Var.f292782d;
                            kotlin.jvm.internal.o.d(strH1);
                            ((o10.u) ((q10.q) n0.c(q10.q.class))).getClass();
                            String strJ = es2.n.j(strA);
                            kotlin.jvm.internal.o.f(strJ, "getShowHeadPinYin(...)");
                            map.put(strH1, strJ);
                        } else {
                            Map map2 = (Map) h0Var.f292782d;
                            kotlin.jvm.internal.o.d(strH1);
                            ((o10.u) ((q10.q) n0.c(q10.q.class))).getClass();
                            String strJ2 = es2.n.j(strI0);
                            kotlin.jvm.internal.o.f(strJ2, "getShowHeadPinYin(...)");
                            map2.put(strH1, strJ2);
                        }
                    }
                }
                ph5.g0.t(arrayList, new c(h0Var));
                linkedList.clear();
                linkedList.addAll(arrayList);
            } else {
                listM = null;
            }
        } else {
            listM = list;
        }
        this.f332745i = listM;
        m2.j("MicroMsg.AtSomeOneChatRoomMemberDataSource", "showMemberList: %s", list);
    }
}
