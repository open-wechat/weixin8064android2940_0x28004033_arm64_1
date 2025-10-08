package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class q2 extends fs2.c {

    /* renamed from: n */
    public final List f129396n;

    /* renamed from: o */
    public final StringBuffer f129397o;

    /* renamed from: p */
    public final String f129398p;

    /* renamed from: q */
    public final /* synthetic */ x2 f129399q;

    public q2(x2 x2Var, List list, String str) {
        this.f129399q = x2Var;
        ArrayList arrayList = new ArrayList();
        this.f129396n = arrayList;
        arrayList.addAll(list);
        this.f129397o = new StringBuffer();
        this.f129398p = str;
    }

    @Override // fs2.c
    public String getName() {
        return "InsertServiceNotifyMsgTask";
    }

    @Override // fs2.c
    public boolean i() {
        x2 x2Var;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f129396n).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            x2Var = this.f129399q;
            if (!zHasNext) {
                break;
            }
            i8 i8Var = (i8) it.next();
            r2 r2Var = new r2(x2Var, null);
            r2Var.f129405a = i8Var.getMsgId();
            r2Var.f129407c = i8Var.getCreateTime();
            r2Var.f129408d = i8Var.j();
            String str = this.f129398p;
            if (x8.K0(str)) {
                r2Var.f129406b = i8Var.V0();
            } else {
                r2Var.f129406b = str;
            }
            r2Var.a();
            if (!x8.K0(r2Var.f129410f)) {
                arrayList.add(r2Var);
            }
        }
        StringBuffer stringBuffer = this.f129397o;
        stringBuffer.append("{MsgId: ");
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            r2 r2Var2 = (r2) it5.next();
            stringBuffer.append(r2Var2.f129405a);
            stringBuffer.append(",");
            stringBuffer.append(r2Var2.f129406b);
            stringBuffer.append(",");
            stringBuffer.append(r2Var2.f129407c);
            stringBuffer.append(" ");
        }
        stringBuffer.append("count: ");
        stringBuffer.append(arrayList.size());
        stringBuffer.append("}");
        if (arrayList.size() > 0) {
            x2Var.f129498h.h();
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                r2 r2Var3 = (r2) it6.next();
                x2Var.f129498h.J(524288, r2Var3.f129409e, r2Var3.f129405a, r2Var3.f129406b, r2Var3.f129407c, r2Var3.f129410f, r2Var3.f129411g);
            }
            x2Var.f129498h.j();
        }
        return true;
    }

    @Override // fs2.c
    public String j() {
        return this.f129397o.toString();
    }
}
