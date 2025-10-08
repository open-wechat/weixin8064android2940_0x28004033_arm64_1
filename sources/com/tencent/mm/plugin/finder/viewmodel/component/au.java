package com.tencent.mm.plugin.finder.viewmodel.component;

import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.LinkedList;
import wq4.al2;
import wq4.bl2;
import wq4.cl2;
import wq4.vc2;
import wq4.wc2;
import wq4.xc2;

/* loaded from: classes2.dex */
public final class au extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ bu f125782d;

    /* renamed from: e */
    public final /* synthetic */ wc2 f125783e;

    /* renamed from: f */
    public final /* synthetic */ js f125784f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au(bu buVar, wc2 wc2Var, js jsVar) {
        super(1);
        this.f125782d = buVar;
        this.f125783e = wc2Var;
        this.f125784f = jsVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        BaseFinderFeed it = (BaseFinderFeed) obj;
        kotlin.jvm.internal.o.g(it, "it");
        long itemId = it.getItemId();
        xc2 xc2Var = (xc2) bu.C.get(Long.valueOf(itemId));
        vc2 vc2Var = (vc2) bu.B.get(Long.valueOf(itemId));
        long j16 = vc2Var != null ? vc2Var.getLong(0) : 0L;
        int integer = xc2Var != null ? xc2Var.getInteger(1) : 0;
        long j17 = xc2Var != null ? xc2Var.getLong(0) : 0L;
        bu buVar = this.f125782d;
        buVar.getClass();
        Object isVar = bu.D.get(Long.valueOf(itemId));
        if (isVar == null) {
            isVar = new is(ks.f126921d, 0L, 0, buVar.f125897n, null, null, null, null, null, null, null, null, 4086, null);
        }
        is isVar2 = (is) isVar;
        long j18 = isVar2.f126691b;
        Long l16 = (Long) isVar2.f126698i.get(Long.valueOf(this.f125783e.getLong(0)));
        long jLongValue = l16 != null ? l16.longValue() : 0L;
        js jsVar = js.f126802e;
        js jsVar2 = this.f125784f;
        long jCurrentTimeMillis = jsVar2 == jsVar ? System.currentTimeMillis() : 0L;
        long jCurrentTimeMillis2 = jsVar2 == js.f126803f ? System.currentTimeMillis() : 0L;
        bl2 bl2Var = new bl2();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(0, fx1.b.s(itemId));
        bl2Var.set(1, Integer.valueOf(isVar2.f126693d + 1));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(2, fx1.b.s(j17));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(3, fx1.b.s(j16));
        bl2Var.set(4, Integer.valueOf(isVar2.f126692c));
        LinkedList linkedList = new LinkedList();
        int i17 = 0;
        for (Object obj2 : isVar2.f126694e) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            long jLongValue2 = ((Number) obj2).longValue();
            Long l17 = (Long) ph5.n0.Y(isVar2.f126695f, i17);
            long jLongValue3 = l17 != null ? l17.longValue() : 0L;
            cl2 cl2Var = new cl2();
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            cl2Var.set(0, fx1.b.s(jLongValue2));
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            cl2Var.set(1, fx1.b.s(jLongValue3));
            byte[] bytes = isVar2.f126697h.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            cl2Var.set(2, Base64.encodeToString(bytes, 0));
            cl2Var.getList(3).addAll(isVar2.f126696g);
            linkedList.add(cl2Var);
            i17 = i18;
        }
        bl2Var.set(5, linkedList);
        bl2Var.set(6, Integer.valueOf(integer));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(7, fx1.b.s(jLongValue));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(8, fx1.b.s(jCurrentTimeMillis));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(9, fx1.b.s(j18));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(10, fx1.b.s(jCurrentTimeMillis2));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(11, fx1.b.c());
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(12, fx1.b.d());
        String string = bl2Var.toJSON().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        AppCompatActivity context = buVar.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        int iOrdinal = jsVar2.ordinal();
        if (iOrdinal == 0) {
            i16 = 47;
        } else if (iOrdinal == 1) {
            i16 = 48;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            i16 = 118;
        }
        fk2.i0.f(fk2.i0.f230361a, al2VarJ3, it, i16, string, null, null, 48, null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "report NPS: ".concat(string), null);
        return oh5.f0.f319900a;
    }
}
