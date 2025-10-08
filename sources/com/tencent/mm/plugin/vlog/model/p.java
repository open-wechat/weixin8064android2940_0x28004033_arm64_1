package com.tencent.mm.plugin.vlog.model;

import android.graphics.Rect;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.b40;
import wq4.c40;
import wq4.d40;
import wq4.fd;
import wq4.im6;
import wq4.l74;
import wq4.t95;

/* loaded from: classes13.dex */
public final class p implements g0 {

    /* renamed from: f */
    public static final o f165630f = new o(null);

    /* renamed from: a */
    public final h1 f165631a;

    /* renamed from: b */
    public final d40 f165632b;

    /* renamed from: c */
    public final b40 f165633c;

    /* renamed from: d */
    public final LinkedList f165634d;

    /* renamed from: e */
    public im6 f165635e;

    public p(h1 composition) {
        kotlin.jvm.internal.o.g(composition, "composition");
        this.f165631a = composition;
        this.f165632b = new d40();
        this.f165633c = new b40();
        this.f165634d = new LinkedList();
    }

    public final void b(Rect drawingRect, float[] validRect, List editItems) {
        kotlin.jvm.internal.o.g(drawingRect, "drawingRect");
        kotlin.jvm.internal.o.g(validRect, "validRect");
        kotlin.jvm.internal.o.g(editItems, "editItems");
        t95 t95Var = new t95();
        b40 b40Var = this.f165633c;
        b40Var.f395296d = t95Var;
        t95 drawingRect2 = b40Var.f395296d;
        kotlin.jvm.internal.o.f(drawingRect2, "drawingRect");
        x.g(drawingRect, drawingRect2);
        b40Var.f395299g = new t95();
        Rect rect = new Rect((int) validRect[0], (int) validRect[1], (int) validRect[2], (int) validRect[3]);
        t95 validRect2 = b40Var.f395299g;
        kotlin.jvm.internal.o.f(validRect2, "validRect");
        x.g(rect, validRect2);
        LinkedList linkedList = b40Var.f395297e;
        ArrayList arrayList = new ArrayList(ph5.d0.q(editItems, 10));
        Iterator it = editItems.iterator();
        while (it.hasNext()) {
            kj3.a aVar = (kj3.a) it.next();
            fd fdVar = new fd();
            fdVar.f398978d = aVar.f290585a.f290632d;
            fdVar.f398979e = yy0.j1.a(aVar.toProtoBuf().toByteArray());
            arrayList.add(fdVar);
        }
        linkedList.addAll(arrayList);
    }

    public final void c(List magicList) {
        kotlin.jvm.internal.o.g(magicList, "magicList");
        Iterator it = magicList.iterator();
        while (it.hasNext()) {
            jb4.b bVar = (jb4.b) it.next();
            LinkedList linkedList = this.f165634d;
            l74 l74Var = new l74();
            l74Var.f403817d = bVar.f279040b.f279038a;
            l74Var.f403818e = bVar.f279042d;
            l74Var.f403819f = bVar.f279043e;
            linkedList.add(l74Var);
        }
    }

    public final void d(kb4.b template) {
        kotlin.jvm.internal.o.g(template, "template");
        List list = x.f165708a;
        im6 im6Var = new im6();
        template.getClass();
        im6Var.f401724d = null;
        String str = vj0.b.e() + System.currentTimeMillis() + ".mp3";
        template.getClass();
        w6.c(null, str);
        im6Var.f401725e = str;
        template.getClass();
        im6Var.f401726f = 0L;
        template.getClass();
        im6Var.f401727g = false;
        this.f165635e = im6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:? A[LOOP:3: B:216:0x0291->B:253:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public wq4.d40 e(java.lang.String r22, com.tencent.mm.modelcontrol.VideoTransPara r23, android.util.Size r24, android.graphics.Rect r25, boolean r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.model.p.e(java.lang.String, com.tencent.mm.modelcontrol.VideoTransPara, android.util.Size, android.graphics.Rect, boolean, boolean):wq4.d40");
    }

    public c40 f() {
        c40 c40VarA = x.a(this.f165631a, this.f165632b);
        c40VarA.f396133n = this.f165633c;
        c40VarA.f396134o.addAll(this.f165634d);
        im6 im6Var = this.f165635e;
        c40VarA.f396135p = im6Var;
        if (im6Var != null) {
            c40VarA.f396129g = false;
        }
        return c40VarA;
    }
}
