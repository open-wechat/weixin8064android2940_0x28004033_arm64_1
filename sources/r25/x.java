package r25;

import android.database.Cursor;
import android.text.SpannableString;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import gl.b2;
import gl.f2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
import ph5.p0;
import rg0.j1;
import x25.l0;
import xu4.a0;

/* loaded from: classes.dex */
public final class x extends qb3.a {

    /* renamed from: d */
    public final AppCompatActivity f341734d;

    /* renamed from: e */
    public final Set f341735e;

    /* renamed from: f */
    public final List f341736f;

    /* renamed from: g */
    public final String f341737g;

    /* renamed from: h */
    public final String f341738h;

    /* renamed from: i */
    public final boolean f341739i;

    /* renamed from: m */
    public final oh5.g f341740m;

    /* renamed from: n */
    public List f341741n;

    /* renamed from: o */
    public final oh5.g f341742o;

    /* renamed from: p */
    public final oh5.g f341743p;

    public x(AppCompatActivity activity, Set blockList, List showChatroomList, String selectShowHeadDisplay, String unSelectShowHeadDisplay, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(blockList, "blockList");
        kotlin.jvm.internal.o.g(showChatroomList, "showChatroomList");
        kotlin.jvm.internal.o.g(selectShowHeadDisplay, "selectShowHeadDisplay");
        kotlin.jvm.internal.o.g(unSelectShowHeadDisplay, "unSelectShowHeadDisplay");
        this.f341734d = activity;
        this.f341735e = blockList;
        this.f341736f = showChatroomList;
        this.f341737g = selectShowHeadDisplay;
        this.f341738h = unSelectShowHeadDisplay;
        this.f341739i = z16;
        this.f341740m = oh5.h.a(t.f341728d);
        this.f341742o = oh5.h.a(new w(this));
        this.f341743p = oh5.h.a(new v(this));
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        int iM;
        ft4.f stateCenter;
        l0 l0Var;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        int i16 = 0;
        List list = null;
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        List list2 = this.f341741n;
        int i17 = 1;
        if (list2 != null) {
            int size = list2.size();
            int i18 = request.f335199b;
            if (i18 < size) {
                int size2 = list2.size();
                int size3 = request.f335200c + i18;
                if (size2 > size3) {
                    dVar.f335203b = true;
                } else {
                    size3 = list2.size();
                }
                ArrayList arrayList = new ArrayList();
                while (i18 < size3) {
                    arrayList.add(list2.get(i18));
                    i18++;
                }
                zu4.g gVar = zu4.h.f447592a;
                p0 p0Var = p0.f327427d;
                Iterator it = ((ArrayList) gVar.c(p0Var, arrayList)).iterator();
                while (it.hasNext()) {
                    p3 p3Var = (p3) it.next();
                    List listM = ((iw.i) n0.c(iw.i.class)) != null ? s1.m(p3Var.l1()) : list;
                    if (listM == null) {
                        listM = p0Var;
                    }
                    String strS = w1.s();
                    if (((listM.isEmpty() ? 1 : 0) ^ i17) != 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : listM) {
                            if (!kotlin.jvm.internal.o.b((String) obj, strS)) {
                                arrayList2.add(obj);
                            }
                        }
                        listM = arrayList2;
                    }
                    if (listM.isEmpty()) {
                        iM = i16;
                    } else {
                        Iterator it5 = ((ArrayList) zs4.b.c(listM, 100)).iterator();
                        iM = i16;
                        while (it5.hasNext()) {
                            List list3 = (List) it5.next();
                            i0 i0Var = b2.G1;
                            lt4.a aVar = b2.I1;
                            d0 d0VarH = i0Var.h(aVar.h());
                            d0VarH.f300465d = aVar.l(list3).d(b2.M1.g(i17, i17));
                            iM += d0VarH.a().m(j1.u().f345459f);
                        }
                    }
                    w25.g gVar2 = new w25.g(p3Var.F0(), null, null, 0, 14, null);
                    s25.h hVar = s25.j.G;
                    int i19 = s25.j.V;
                    String strL1 = p3Var.l1();
                    kotlin.jvm.internal.o.f(strL1, "getUsername(...)");
                    String id6 = hVar.a(strL1, i19, i16);
                    AppCompatActivity activity = this.f341734d;
                    kotlin.jvm.internal.o.g(activity, "activity");
                    kotlin.jvm.internal.o.g(id6, "id");
                    String selectShowHeadDisplay = this.f341737g;
                    kotlin.jvm.internal.o.g(selectShowHeadDisplay, "selectShowHeadDisplay");
                    String unSelectShowHeadDisplay = this.f341738h;
                    kotlin.jvm.internal.o.g(unSelectShowHeadDisplay, "unSelectShowHeadDisplay");
                    u0 u0Var = (u0) n0.c(u0.class);
                    String strL12 = p3Var.l1();
                    ((o53.a) u0Var).getClass();
                    Iterator it6 = it;
                    p0 p0Var2 = p0Var;
                    SpannableString spannableStringIa = ((w90.e) ((x90.x) n0.c(x90.x.class))).Ia(activity, x1.c(strL12), is4.a.h(activity, R.dimen.ia));
                    String strL13 = p3Var.l1();
                    kotlin.jvm.internal.o.f(strL13, "getUsername(...)");
                    s25.j jVar = new s25.j(id6, i19, strL13, spannableStringIa, gVar2, 0, 32, null);
                    jVar.k(null);
                    if ((activity instanceof BaseMvvmActivity) && (stateCenter = ((BaseMvvmActivity) activity).getStateCenter()) != null && (l0Var = (l0) stateCenter.getState()) != null) {
                        jVar.f351545x = l0Var.e();
                        String str = jVar.f351530f;
                        jVar.f351544w = l0Var.f(str);
                        jVar.f351543v = l0Var.d(str);
                    }
                    if (jVar.f351544w) {
                        jVar.f351537p = selectShowHeadDisplay;
                    } else {
                        jVar.f351537p = unSelectShowHeadDisplay;
                    }
                    jVar.f351538q = activity.getResources().getColor(R.color.c);
                    jVar.B = d3.h4(p3Var.l1()) || nt0.b2.C(p3Var.l1());
                    jVar.C = ((Boolean) ((oh5.n) this.f341742o).getValue()).booleanValue();
                    jVar.A = ((Boolean) ((oh5.n) this.f341743p).getValue()).booleanValue();
                    jVar.F = iM;
                    dVar.f335204c.add(jVar);
                    it = it6;
                    p0Var = p0Var2;
                    i16 = 0;
                    list = null;
                    i17 = 1;
                }
            }
        }
        us4.i.d(scope, null, new u(h2VarB, dVar, null), 1, null);
        return h2VarB;
    }

    @Override // qb3.f
    public int getPriority() {
        return -1;
    }

    @Override // qb3.f
    public void onCreate() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Cursor cursorA;
        List list = this.f341736f;
        if (list.isEmpty()) {
            lt4.a aVar = f2.L;
            lt4.i iVarD = aVar.s(ph5.n0.Q0(this.f341735e)).d(aVar.p("'%@chatroom'"));
            d0 d0VarG = f2.K.g(b0.c(aVar));
            d0VarG.f300465d = iVarD;
            d0VarG.f300467f = b0.c(new zu4.f());
            g0 g0VarA = d0VarG.a();
            ArrayList arrayList = new ArrayList();
            ht4.i0 i0VarL2 = ((ug0.l) ((oh5.n) this.f341740m).getValue()).L2();
            if (i0VarL2 != null && (cursorA = ((a0) i0VarL2).a(g0VarA.f300524a, g0VarA.f300525b, 0)) != null) {
                while (cursorA.moveToNext()) {
                    try {
                        String string = cursorA.getString(0);
                        if (this.f341739i || !nt0.b2.P(string)) {
                            arrayList.add(string);
                        }
                    } finally {
                    }
                }
                ai5.b.a(cursorA, null);
            }
            list = arrayList;
        }
        this.f341741n = list;
    }
}
