package jc4;

import android.graphics.Rect;
import bv4.n0;
import com.tencent.mm.plugin.recordvideo.jumper.MediaEditReportInfo;
import com.tencent.mm.plugin.vlog.model.b1;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.model.o0;
import com.tencent.mm.plugin.vlog.model.q1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.p0;

/* loaded from: classes10.dex */
public final class x {

    /* renamed from: e */
    public volatile int f279238e;

    /* renamed from: f */
    public volatile int f279239f;

    /* renamed from: l */
    public int f279245l;

    /* renamed from: m */
    public int f279246m;

    /* renamed from: a */
    public final LinkedList f279234a = new LinkedList();

    /* renamed from: b */
    public final LinkedList f279235b = new LinkedList();

    /* renamed from: c */
    public final LinkedList f279236c = new LinkedList();

    /* renamed from: d */
    public final LinkedList f279237d = new LinkedList();

    /* renamed from: g */
    public final Rect f279240g = new Rect();

    /* renamed from: h */
    public final Rect f279241h = new Rect();

    /* renamed from: i */
    public final Rect f279242i = new Rect();

    /* renamed from: j */
    public h1 f279243j = new h1(p0.f327427d);

    /* renamed from: k */
    public final LinkedList f279244k = new LinkedList();

    public final void a() {
        if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_video_enable_hdr_lut, 1) != 1) {
            return;
        }
        LinkedList<i1> linkedList = this.f279244k;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        for (i1 i1Var : linkedList) {
            if (i1Var.f165546b == 2) {
                h1 h1Var = this.f279243j;
                um0.q qVarA = um0.r.f374280a.a(i1Var.f165545a);
                if (qVarA != null) {
                    h1Var.b(qVarA.f374277b, qVarA.f374278c, qVarA.f374279d);
                }
            }
            arrayList.add(oh5.f0.f319900a);
        }
    }

    public final void b() {
        this.f279244k.clear();
        this.f279244k.addAll(this.f279237d);
        h1 h1Var = new h1(this.f279244k);
        this.f279243j = h1Var;
        h1Var.r(0L);
        h1 h1Var2 = this.f279243j;
        kb4.g gVar = kb4.g.f288272a;
        h1Var2.q(kb4.g.f288277f);
        this.f279243j.u(this.f279238e, this.f279239f);
        a();
    }

    public final boolean c() {
        if (this.f279238e != 0 && this.f279239f != 0) {
            return true;
        }
        m2.e("MicroMsg.MediaModel", "isNormalSizeValid maxWidth: " + this.f279238e + ", maxHeight: " + this.f279239f, null);
        return false;
    }

    public final void d(int i16, int i17) {
        m2.j("MicroMsg.MediaModel", "maxWidth: " + i16 + ", maxHeight: " + i17, null);
        this.f279239f = i17;
        this.f279238e = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x029c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02ab A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(jc4.w r17) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jc4.x.e(jc4.w):void");
    }

    public final void f(List paths, List types, List sourceFrom) {
        int i16;
        long j16;
        b1 b1Var;
        kotlin.jvm.internal.o.g(paths, "paths");
        kotlin.jvm.internal.o.g(types, "types");
        kotlin.jvm.internal.o.g(sourceFrom, "sourceFrom");
        LinkedList linkedList = this.f279234a;
        linkedList.clear();
        LinkedList linkedList2 = this.f279235b;
        linkedList2.clear();
        LinkedList sources = this.f279236c;
        sources.clear();
        LinkedList linkedList3 = this.f279237d;
        linkedList3.clear();
        linkedList.addAll(paths);
        linkedList2.addAll(types);
        sources.addAll(b1.f165496d.a(paths, types, sourceFrom));
        kotlin.jvm.internal.o.g(sources, "sources");
        ArrayList arrayList = new ArrayList(ph5.d0.q(sources, 10));
        Iterator it = sources.iterator();
        while (true) {
            i1 i1Var = null;
            i16 = 2;
            if (!it.hasNext()) {
                break;
            }
            b1 b1Var2 = (b1) it.next();
            if (b1Var2 instanceof q1) {
                i1Var = new i1(((q1) b1Var2).f165642e, 2, b1Var2.f165499c);
                i1Var.f165556l.a();
            } else if (b1Var2 instanceof o0) {
                i1Var = new i1(((o0) b1Var2).f165628e, 1, b1Var2.f165499c);
                i1Var.f165556l.a();
            }
            arrayList.add(i1Var);
        }
        List listT = ph5.n0.T(arrayList);
        ArrayList arrayList2 = (ArrayList) listT;
        Iterator it5 = arrayList2.iterator();
        int i17 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            i1 i1Var2 = (i1) next;
            b1 b1Var3 = (b1) sources.get(i17);
            int i19 = i1Var2.f165546b;
            ArrayList arrayList3 = arrayList2;
            MediaEditReportInfo.EditItem editItem = i1Var2.f165555k;
            if (i19 == 1) {
                kotlin.jvm.internal.o.e(b1Var3, "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.model.ImageSource");
                editItem.type = 1;
                j16 = 4000;
                b1Var = (o0) b1Var3;
            } else if (i19 != i16) {
                m2.j("MicroMsg.MediaModel", "unknown track type:" + i1Var2.f165546b, null);
                j16 = 0L;
                b1Var = b1Var3;
            } else {
                kotlin.jvm.internal.o.e(b1Var3, "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.model.VideoSource");
                q1 q1Var = (q1) b1Var3;
                editItem.type = i16;
                j16 = q1Var.f165643f;
                b1Var = q1Var;
            }
            i1Var2.d(0L);
            i1Var2.c(j16);
            editItem.originDuration = j16;
            editItem.targetDuration = j16;
            int i26 = b1Var.f165497a;
            Rect rect = this.f279241h;
            int i27 = b1Var.f165498b;
            rect.set(0, 0, i26, i27);
            int i28 = b1Var.f165497a;
            if (i28 > 1080 || i27 > 1280) {
                float f16 = i28;
                float f17 = i27;
                float fMax = Math.max((f16 * 1.0f) / 1080, (1.0f * f17) / 1280);
                i1Var2.f165550f = (int) (f16 / fMax);
                i1Var2.f165551g = (int) (f17 / fMax);
                i1Var2.f165552h = fMax;
            } else {
                i1Var2.f165550f = i28;
                i1Var2.f165551g = i27;
            }
            arrayList2 = arrayList3;
            i17 = i18;
            i16 = 2;
        }
        ArrayList arrayList4 = arrayList2;
        l65.i iVar = l65.j.f296185v;
        ArrayList arrayList5 = new ArrayList(ph5.d0.q(listT, 10));
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            arrayList5.add(((i1) it6.next()).f165556l);
        }
        iVar.a(arrayList5);
        linkedList3.addAll(listT);
    }
}
