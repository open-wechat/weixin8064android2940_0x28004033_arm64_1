package q25;

import android.database.Cursor;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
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
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import lt4.d0;
import lt4.g0;
import lt4.i0;
import nt0.s1;
import nt0.w1;
import nt0.x1;
import p53.u0;
import ph5.b0;
import ph5.c0;
import rg0.j1;
import wk5.n0;
import x25.l0;
import xu4.a0;

/* loaded from: classes.dex */
public final class v extends qb3.a {

    /* renamed from: d */
    public final AppCompatActivity f332796d;

    /* renamed from: e */
    public final String f332797e;

    /* renamed from: f */
    public final boolean f332798f;

    /* renamed from: g */
    public final oh5.g f332799g;

    /* renamed from: h */
    public e2 f332800h;

    /* renamed from: i */
    public List f332801i;

    public /* synthetic */ v(AppCompatActivity appCompatActivity, String str, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(appCompatActivity, str, (i16 & 4) != 0 ? false : z16);
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        int size;
        ArrayList arrayList;
        int i16;
        e2 e2Var;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        List list = this.f332801i;
        e2 e2Var2 = this.f332800h;
        int i17 = 1;
        ArrayList arrayList2 = dVar.f335204c;
        if (list != null && e2Var2 != null) {
            int size2 = list.size();
            int i18 = request.f335199b;
            if (i18 < size2) {
                int size3 = list.size();
                int i19 = request.f335200c;
                if (size3 > i18 + i19) {
                    dVar.f335203b = true;
                    size = i19 + i18;
                } else {
                    size = list.size();
                }
                ArrayList arrayList3 = new ArrayList();
                while (i18 < size) {
                    arrayList3.add(list.get(i18));
                    i18++;
                }
                for (d3 d3Var : zu4.e.f447591a.f(arrayList3)) {
                    if (((int) d3Var.f61774x2) != 0) {
                        arrayList = arrayList2;
                        e2Var = e2Var2;
                        v25.b bVar = new v25.b(e2Var2, null, null, 0, 0, null, 62, null);
                        s25.h hVar = s25.j.G;
                        int i26 = s25.j.V;
                        String strH1 = d3Var.h1();
                        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                        s25.j jVarB = v25.b.f377975g.b(this.f332796d, hVar.a(strH1, i26, 0), d3Var, i26, bVar);
                        if (this.f332798f && !x8.J0(jVarB.f351531g) && kotlin.jvm.internal.o.b(w1.s(), d3Var.h1())) {
                            i16 = 1;
                            CharSequence charSequenceConcat = TextUtils.concat(jVarB.f351531g, this.f332796d.getString(R.string.ieq));
                            kotlin.jvm.internal.o.f(charSequenceConcat, "concat(...)");
                            jVarB.f351531g = charSequenceConcat;
                        } else {
                            i16 = 1;
                        }
                        arrayList.add(jVarB);
                    } else {
                        arrayList = arrayList2;
                        i16 = i17;
                        e2Var = e2Var2;
                    }
                    arrayList2 = arrayList;
                    i17 = i16;
                    e2Var2 = e2Var;
                }
            }
        }
        us4.i.d(scope, null, new t(h2VarB, dVar, null), i17, null);
        m2.j("MicroMsg.SelectContactChatRoomMemberDataSource", "dataList add size:%s", Integer.valueOf(arrayList2.size()));
        return h2VarB;
    }

    @Override // qb3.f
    public int getPriority() {
        return -1;
    }

    @Override // qb3.f
    public void onCreate() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        List listM;
        Cursor cursorA;
        ft4.f stateCenter;
        l0 l0Var;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        AppCompatActivity appCompatActivity = this.f332796d;
        if ((appCompatActivity instanceof BaseMvvmActivity) && (stateCenter = ((BaseMvvmActivity) appCompatActivity).getStateCenter()) != null && (l0Var = (l0) stateCenter.getState()) != null) {
            arrayList.addAll(l0Var.B);
            hashSet.addAll(l0Var.f419611p);
        }
        f2 f2VarA = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
        String str = this.f332797e;
        this.f332800h = f2VarA.G0(str);
        if (arrayList.isEmpty()) {
            listM = s1.m(str);
            if (listM != null) {
                listM.removeAll(hashSet);
                i0 i0Var = b2.G1;
                lt4.a aVar = b2.I1;
                d0 d0VarG = i0Var.g(b0.c(aVar));
                d0VarG.f300465d = aVar.l(listM);
                d0VarG.f300467f = c0.i(new lt4.d("showHead", true), new zu4.c());
                g0 g0VarA = d0VarG.a();
                ArrayList arrayList2 = new ArrayList();
                ht4.i0 i0VarL2 = ((ug0.l) ((oh5.n) this.f332799g).getValue()).L2();
                if (i0VarL2 != null && (cursorA = ((a0) i0VarL2).a(g0VarA.f300524a, g0VarA.f300525b, 0)) != null) {
                    while (cursorA.moveToNext()) {
                        try {
                            arrayList2.add(cursorA.getString(0));
                        } finally {
                        }
                    }
                    ai5.b.a(cursorA, null);
                }
                h0 h0Var = new h0();
                h0Var.f292782d = new HashMap();
                for (d3 d3Var : zu4.e.f447591a.d(arrayList2)) {
                    if (((int) d3Var.f61774x2) != 0) {
                        String strH1 = d3Var.h1();
                        e2 e2Var = this.f332800h;
                        String strI0 = e2Var != null ? e2Var.I0(strH1) : null;
                        if (strI0 == null || n0.K(strI0)) {
                            ((o53.a) ((u0) bv4.n0.c(u0.class))).getClass();
                            String strA = x1.a(d3Var, strH1);
                            Map map = (Map) h0Var.f292782d;
                            kotlin.jvm.internal.o.d(strH1);
                            ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
                            String strJ = es2.n.j(strA);
                            kotlin.jvm.internal.o.f(strJ, "getShowHeadPinYin(...)");
                            map.put(strH1, strJ);
                        } else {
                            Map map2 = (Map) h0Var.f292782d;
                            kotlin.jvm.internal.o.d(strH1);
                            ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
                            String strJ2 = es2.n.j(strI0);
                            kotlin.jvm.internal.o.f(strJ2, "getShowHeadPinYin(...)");
                            map2.put(strH1, strJ2);
                        }
                    }
                }
                ph5.g0.t(arrayList2, new u(h0Var));
                LinkedList linkedList = (LinkedList) listM;
                linkedList.clear();
                linkedList.addAll(arrayList2);
            } else {
                listM = null;
            }
        } else {
            listM = arrayList;
        }
        this.f332801i = listM;
        m2.j("MicroMsg.SelectContactChatRoomMemberDataSource", "showMemberList: %s", arrayList);
    }

    public v(AppCompatActivity activity, String chatroom, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(chatroom, "chatroom");
        this.f332796d = activity;
        this.f332797e = chatroom;
        this.f332798f = z16;
        this.f332799g = oh5.h.a(s.f332791d);
    }
}
