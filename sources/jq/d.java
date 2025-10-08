package jq;

import com.tencent.mm.autogen.events.RefreshSmileyPanelEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h4;
import com.tencent.mm.storage.i4;
import com.tencent.mm.storage.r4;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a */
    public final int f281917a;

    /* renamed from: b */
    public final di5.l f281918b;

    /* renamed from: c */
    public byte[] f281919c;

    /* renamed from: d */
    public final LinkedList f281920d = new LinkedList();

    /* renamed from: e */
    public final i4 f281921e;

    public d(int i16, di5.l lVar) {
        this.f281917a = i16;
        this.f281918b = lVar;
        this.f281921e = h4.f183430a.a(i16);
    }

    public static final void a(d dVar) {
        uu4.b bVar;
        Object next;
        dVar.getClass();
        i4 i4Var = new i4();
        int iI1 = (int) x8.i1();
        int i16 = dVar.f281917a;
        i4Var.f183481a = i16;
        StringBuilder sb6 = new StringBuilder("finish: ");
        sb6.append(i16);
        sb6.append(", ");
        LinkedList<String> linkedList = dVar.f281920d;
        sb6.append(linkedList.size());
        sb6.append(", oldSize ");
        i4 i4Var2 = dVar.f281921e;
        sb6.append(i4Var2.f183482b.size());
        m2.j("MicroMsg.EmojiDesignerTask", sb6.toString(), null);
        boolean z16 = false;
        for (String str : linkedList) {
            uu4.a aVar = new uu4.a();
            aVar.field_designerUin = i16;
            aVar.field_productId = str;
            aVar.field_syncTime = 0;
            LinkedList linkedList2 = i4Var2.f183482b;
            if (linkedList2.isEmpty()) {
                z16 = true;
            } else {
                Iterator it = linkedList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (kotlin.jvm.internal.o.b(((uu4.a) next).field_productId, str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                uu4.a aVar2 = (uu4.a) next;
                if (aVar2 == null) {
                    aVar.field_syncTime = iI1;
                    z16 = true;
                } else {
                    aVar.field_syncTime = aVar2.field_syncTime;
                }
            }
            i4Var.f183482b.add(aVar);
        }
        if (z16) {
            r4 r4VarF = r4.f();
            synchronized (r4VarF.f183736a) {
                bVar = r4VarF.f183750o;
            }
            bVar.x0(i4Var);
            h4.f183431b.put(Integer.valueOf(i16), i4Var);
            new RefreshSmileyPanelEvent().e();
        }
        di5.l lVar = dVar.f281918b;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }

    public final void b() {
        new bq.f(this.f281917a, this.f281919c, false, 4, null).j().K(new c(this));
    }
}
