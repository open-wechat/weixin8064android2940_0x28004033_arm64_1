package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.textstatus.ui.jf;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nt0.kc;

/* loaded from: classes10.dex */
public final class p0 extends a {

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f163422f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f163423g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final float f163424h = a3.f181960a.getResources().getDimension(R.dimen.f36550dv);

    /* renamed from: i, reason: collision with root package name */
    public final float f163425i = a3.f181960a.getResources().getDimension(R.dimen.f36506cn);

    /* renamed from: m, reason: collision with root package name */
    public final float f163426m;

    /* renamed from: n, reason: collision with root package name */
    public final float f163427n;

    /* renamed from: o, reason: collision with root package name */
    public b64.f f163428o;

    public p0(int i16) throws Resources.NotFoundException {
        a3.f181960a.getResources().getDimension(R.dimen.f36490c9);
        this.f163426m = a3.f181960a.getResources().getDimension(R.dimen.f36518cz);
        this.f163427n = a3.f181960a.getResources().getDimension(R.dimen.f36539dj);
    }

    public static final void o(p0 p0Var, qb3.p pVar, s0 s0Var, c64.c cVar, MvvmList mvvmList, String str) {
        ArrayList arrayList;
        p0Var.getClass();
        if (pVar == qb3.p.f335235f) {
            List listT0 = null;
            m2.j("MicroMsg.TextStatus.SquareItemConvert", "handleListLoadStateChanged: UIRefresh size=" + cVar.f19818d.f341982b.size() + ", curItemTopicId=" + str + ", itemHash=" + cVar.hashCode() + ", holderHash=" + s0Var.hashCode(), null);
            if (mvvmList != null && (arrayList = mvvmList.f143239o) != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    b64.f fVar = ((d) it.next()).f163363g;
                    if (fVar != null) {
                        arrayList2.add(fVar);
                    }
                }
                listT0 = ph5.n0.T0(arrayList2);
            }
            if (listT0 != null) {
                p0Var.q(s0Var, new c64.c(new r44.e(str, listT0)));
            } else {
                p0Var.q(s0Var, cVar);
            }
        }
    }

    @Override // c75.r
    public int e() {
        return R.layout.d07;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x021c  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r25, c75.c r26, int r27, int r28, boolean r29, java.util.List r30) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.convert.topic.p0.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // com.tencent.mm.plugin.textstatus.convert.topic.a
    public void n(Context context, c64.c item) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
    }

    public void p(Context context, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        MvvmList mvvmList = (MvvmList) this.f163422f.get(str);
        List list = (List) this.f163423g.get(str);
        if (list != null && this.f163349e > 0) {
            int size = list.size();
            int i16 = this.f163349e;
            if (size >= i16 + 1) {
                if (mvvmList != null) {
                    mvvmList.t((pb3.d) list.get(i16));
                }
                List listSubList = list.subList(this.f163349e + 1, list.size());
                if (mvvmList != null) {
                    MvvmList.o(mvvmList, listSubList, false, 2, null);
                }
            }
        }
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((HashMap) ((jf) zVar.a((AppCompatActivity) context).a(jf.class)).f164096d).put(str, Boolean.FALSE);
    }

    public final void q(s0 s0Var, c64.c cVar) throws Resources.NotFoundException {
        String strA;
        String string;
        String string2;
        ((ImageView) s0Var.n(R.id.d0v)).setVisibility(0);
        ImageView imageView = (ImageView) s0Var.n(R.id.hnv);
        TextView textView = (TextView) s0Var.n(R.id.om7);
        oj.p0(textView.getPaint());
        imageView.setVisibility(0);
        if (p64.i.a().x()) {
            String strB = b64.c.b((b64.f) cVar.f19818d.f341982b.get(0));
            b64.f fVar = this.f163428o;
            if (!kotlin.jvm.internal.o.b(strB, fVar != null ? b64.c.b(fVar) : null)) {
                HashMap map = new HashMap();
                r44.e eVar = cVar.f19818d;
                Iterator it = eVar.f341982b.iterator();
                while (it.hasNext()) {
                    String str = ((b64.f) it.next()).field_IconID;
                    if (map.containsKey(str)) {
                        Integer num = (Integer) map.get(str);
                        kotlin.jvm.internal.o.d(str);
                        map.put(str, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                    } else {
                        kotlin.jvm.internal.o.d(str);
                        map.put(str, 1);
                    }
                }
                HashSet hashSet = new HashSet();
                int iIntValue = 0;
                for (Map.Entry entry : map.entrySet()) {
                    if (((Number) entry.getValue()).intValue() >= iIntValue) {
                        iIntValue = ((Number) entry.getValue()).intValue();
                        hashSet.add(entry.getKey());
                    }
                }
                if (hashSet.size() != 1) {
                    Iterator it5 = eVar.f341982b.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            strA = b64.c.a((b64.f) eVar.f341982b.get(0));
                            break;
                        }
                        b64.f fVar2 = (b64.f) it5.next();
                        if (hashSet.contains(fVar2.field_IconID)) {
                            strA = fVar2.field_IconID;
                            break;
                        }
                    }
                } else {
                    Iterator it6 = hashSet.iterator();
                    kotlin.jvm.internal.o.f(it6, "iterator(...)");
                    strA = it6.hasNext() ? (String) it6.next() : b64.c.a((b64.f) eVar.f341982b.get(0));
                }
            } else {
                b64.f fVar3 = this.f163428o;
                strA = fVar3 != null ? fVar3.field_IconID : null;
            }
            if (strA == null) {
                strA = b64.c.a((b64.f) cVar.f19818d.f341982b.get(0));
            }
        } else {
            strA = b64.c.a((b64.f) cVar.f19818d.f341982b.get(0));
        }
        p64.f.U(p64.i.a(), imageView, strA, s44.d.OUTLINED, s44.b.FG_0, (b64.f) cVar.f19818d.f341982b.get(0), false, true, 32, null);
        r44.e eVar2 = cVar.f19818d;
        int size = eVar2.f341982b.size();
        if (size > 0) {
            e64.o0 o0VarX = ja0.i0.x((ja0.i0) eVar2.f341982b.get(0), false, 1, null);
            b64.f fVar4 = this.f163428o;
            String strB2 = fVar4 != null ? b64.c.b(fVar4) : null;
            int i16 = kotlin.jvm.internal.o.b(b64.c.c(o0VarX), strB2) ? size == 1 ? 4 : 3 : 2;
            m2.j("MicroMsg.TextStatus.SameOtherTopicItemConvertV2", "initView: type=" + i16 + ", itemSize=" + size + ", topic ClusterId=" + b64.c.c(o0VarX) + ", selfClusterId=" + strB2, null);
            boolean zJ = p64.i.a().J();
            Context context = s0Var.f20431e;
            if (zJ) {
                long jF = kc.f(((b64.f) eVar2.f341982b.get(0)).field_CreateTime) / 3600;
                string = jF < 1 ? context.getResources().getString(R.string.jx8) : context.getResources().getString(R.string.jx6, Long.valueOf(jF));
            } else {
                string = p64.i.a().F() ? context.getResources().getString(R.string.jvq, Integer.valueOf(eVar2.f341982b.size())) : p64.i.a().c(o0VarX, size, p64.i.a().m(o0VarX), i16);
            }
            kotlin.jvm.internal.o.d(string);
            if (string.length() == 0) {
                if (i16 == 1) {
                    string2 = context.getResources().getString(R.string.jvt, Integer.valueOf(eVar2.f341982b.size()), p64.i.a().m(ja0.i0.x((ja0.i0) eVar2.f341982b.get(0), false, 1, null)));
                    kotlin.jvm.internal.o.d(string2);
                } else if (i16 == 3) {
                    string2 = context.getResources().getString(R.string.jvu, Integer.valueOf(eVar2.f341982b.size() - 1), p64.i.a().m(ja0.i0.x((ja0.i0) eVar2.f341982b.get(0), false, 1, null)));
                    kotlin.jvm.internal.o.d(string2);
                } else if (i16 != 4) {
                    string2 = context.getResources().getString(R.string.jvs, Integer.valueOf(eVar2.f341982b.size()), p64.i.a().m(ja0.i0.x((ja0.i0) eVar2.f341982b.get(0), false, 1, null)));
                    kotlin.jvm.internal.o.d(string2);
                } else {
                    string2 = context.getResources().getString(R.string.jvr, p64.i.a().m(ja0.i0.x((ja0.i0) eVar2.f341982b.get(0), false, 1, null)));
                    kotlin.jvm.internal.o.d(string2);
                }
                string = string2;
            }
            textView.setText(string);
        }
    }
}
