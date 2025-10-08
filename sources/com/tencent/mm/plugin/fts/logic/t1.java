package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class t1 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final List f129429n;

    /* renamed from: o, reason: collision with root package name */
    public final StringBuffer f129430o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ e2 f129431p;

    public t1(e2 e2Var, List list) {
        this.f129431p = e2Var;
        ArrayList arrayList = new ArrayList();
        this.f129429n = arrayList;
        arrayList.addAll(list);
        this.f129430o = new StringBuffer();
    }

    @Override // fs2.c
    public String getName() {
        return "InsertMessageTask";
    }

    @Override // fs2.c
    public boolean i() {
        e2 e2Var;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f129429n).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            e2Var = this.f129431p;
            if (!zHasNext) {
                break;
            }
            i8 i8Var = (i8) it.next();
            u1 u1Var = new u1(e2Var, null);
            u1Var.f129448a = i8Var.getMsgId();
            u1Var.f129449b = i8Var.V0();
            u1Var.f129450c = i8Var.getCreateTime();
            u1Var.f129451d = i8Var.j();
            u1Var.f129452e = i8Var.getType();
            u1Var.f129454g = i8Var.J0();
            if (e2.j(e2Var, u1Var)) {
                u1Var.a();
                if (!x8.K0(u1Var.f129455h)) {
                    arrayList.add(u1Var);
                }
            }
        }
        StringBuffer stringBuffer = this.f129430o;
        stringBuffer.append("{MsgId: ");
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            u1 u1Var2 = (u1) it5.next();
            stringBuffer.append(u1Var2.f129448a);
            stringBuffer.append(",");
            stringBuffer.append(u1Var2.f129449b);
            stringBuffer.append(",");
            stringBuffer.append(u1Var2.f129450c);
            stringBuffer.append(" ");
        }
        stringBuffer.append("count: ");
        stringBuffer.append(arrayList.size());
        stringBuffer.append("}");
        if (arrayList.size() > 0) {
            e2Var.f129296h.h();
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                u1 u1Var3 = (u1) it6.next();
                e2Var.f129296h.J(65536, u1Var3.f129453f, u1Var3.f129448a, u1Var3.f129449b, u1Var3.f129450c, u1Var3.f129455h, u1Var3.f129456i);
            }
            e2Var.f129296h.j();
        }
        return true;
    }

    @Override // fs2.c
    public String j() {
        return this.f129430o.toString();
    }
}
