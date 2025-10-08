package hy4;

import android.util.LruCache;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.nt;
import com.tencent.mm.ui.chatting.viewitems.ot;
import com.tencent.mm.ui.chatting.viewitems.wp;
import ix4.b0;
import ix4.c0;
import ix4.k0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import rd5.t0;

/* loaded from: classes7.dex */
public final class e implements fz4.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fz4.n f265712a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f265713b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f265714c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f265715d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f265716e;

    public e(fz4.n nVar, i iVar, m mVar, p pVar, n nVar2) {
        this.f265712a = nVar;
        this.f265713b = iVar;
        this.f265714c = mVar;
        this.f265715d = pVar;
        this.f265716e = nVar2;
    }

    public final void a() {
        c cVar;
        this.f265712a.close();
        ((c0) ((k0) this.f265713b.f265727c.f315255c.a(k0.class))).i0("preProcessDataList", this.f265714c);
        this.f265715d.f265749f = this.f265712a.a();
        p pVar = this.f265715d;
        pVar.f265747d = ((LinkedList) pVar.f265746c).size();
        this.f265715d.f265751h = this.f265712a.d();
        i iVar = this.f265713b;
        p pVar2 = this.f265715d;
        iVar.getClass();
        List arrayList = pVar2.f265746c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            m2.e("MicroMsg.ChattingLoader.ChattingDataCallbackV2", "[preProcessDataList] list is null!", null);
        }
        m2.j("MicroMsg.ChattingLoader.ChattingDataCallbackV2", "preProcessDataList start", null);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (Object obj : arrayList) {
            i8 i8Var = (i8) obj;
            arrayList2.add(obj);
            if (i8Var == null || !i8Var.a3() || i8Var.j() == null) {
                cVar = null;
            } else if (iVar.f265730f) {
                LruCache lruCache = iVar.f265729e;
                cVar = (c) lruCache.get(i8Var.j());
                if (cVar == null) {
                    Matcher matcher = ((Pattern) ((oh5.n) iVar.f265728d).getValue()).matcher(i8Var.j());
                    boolean zFind = matcher.find();
                    String strReplaceAll = zFind ? matcher.replaceAll("") : i8Var.V1();
                    i8Var.g1(strReplaceAll);
                    boolean z16 = !((Pattern) ((oh5.n) i.f265724h).getValue()).matcher(strReplaceAll).matches();
                    kotlin.jvm.internal.o.d(strReplaceAll);
                    c cVar2 = new c(zFind, strReplaceAll, z16);
                    lruCache.put(i8Var.j(), cVar2);
                    cVar = cVar2;
                } else if (cVar.f265707a) {
                    i8Var.g1(cVar.f265708b);
                }
            } else {
                String strJ = i8Var.j();
                kotlin.jvm.internal.o.f(strJ, "getContent(...)");
                Pattern patternCompile = Pattern.compile("\u202e");
                kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
                String strReplaceAll2 = patternCompile.matcher(strJ).replaceAll("");
                kotlin.jvm.internal.o.f(strReplaceAll2, "replaceAll(...)");
                if (kotlin.jvm.internal.o.b(strReplaceAll2, i8Var.j())) {
                    i8Var.g1(i8Var.V1());
                } else {
                    i8Var.g1(strReplaceAll2);
                }
                cVar = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            nx4.c cVar3 = iVar.f265727c;
            if (i8Var != null) {
                i8Var.W1 = ((nt) ot.a(cVar3)).c(((nt) ot.a(cVar3)).b(i8Var)).g(i8Var, cVar3.g(), iVar.f265725a);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > 500) {
                StringBuilder sb6 = new StringBuilder("fillMsgExtInfo end msg:");
                sb6.append(i8Var != null ? Integer.valueOf(i8Var.getType()) : null);
                sb6.append(" cost:");
                sb6.append(jCurrentTimeMillis2);
                m2.e("MicroMsg.ChattingLoader.ChattingDataCallbackV2", sb6.toString(), null);
            }
            if (cVar != null) {
                d8 d8Var = i8Var != null ? i8Var.W1 : null;
                wp wpVar = d8Var instanceof wp ? (wp) d8Var : null;
                if (wpVar != null) {
                    wpVar.f192991d = Boolean.valueOf(cVar.f265709c);
                }
            }
            if (jCurrentTimeMillis2 > 100) {
                int i16 = (int) jCurrentTimeMillis2;
                ((c0) ((k0) iVar.f265727c.f315255c.a(k0.class))).getClass();
                if (i8Var != null) {
                    ((t0) t0.f344539d).g(new b0(i8Var, i16));
                }
            }
        }
        pVar2.f265753j = arrayList2;
        this.f265713b.a();
        ((c0) ((k0) this.f265713b.f265727c.f315255c.a(k0.class))).i0("handleMsgPreLoad", this.f265714c);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        qy4.k.a("handleMsgPreLoad", new d(this.f265713b, this.f265715d));
        u loader = this.f265715d.f265754k;
        kotlin.jvm.internal.o.f(loader, "loader");
        p pVar3 = this.f265715d;
        i iVar2 = this.f265713b;
        synchronized (loader) {
            if (pVar3.f265752i.get()) {
                m2.s("MicroMsg.ChattingLoader.ChattingDataCallbackV2", "cancel source apply", null);
                return;
            }
            nx4.k kVar = iVar2.f265727c.f315273u;
            List dataListToSet = pVar3.f265753j;
            kotlin.jvm.internal.o.f(dataListToSet, "dataListToSet");
            kVar.getClass();
            kVar.f315287a = dataListToSet;
            m2.j("MicroMsg.ChattingLoader.ChattingDataCallbackV2", "sourceFinish action:" + this.f265714c + " addCount:" + this.f265715d.f265747d + " totalCount:" + this.f265715d.f265749f + " calDuration:" + (System.currentTimeMillis() - jCurrentTimeMillis3) + " queryCreateTime:" + this.f265715d.f265751h, null);
            n nVar = this.f265716e;
            if (nVar != null) {
                nVar.next();
            }
        }
    }
}
