package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes7.dex */
public class g2 extends gl.w1 {

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f183403x = gl.w1.initAutoDBInfo(g2.class);

    @Override // gl.w1, ht4.f0
    public ht4.e0 getDBInfo() {
        return f183403x;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("username:");
        sb6.append(this.field_username);
        sb6.append(" lastLocalSeq:");
        sb6.append(this.field_lastLocalSeq);
        sb6.append(" lastPushSeq:");
        sb6.append(this.field_lastPushSeq);
        sb6.append(" ");
        if (this.field_seqBlockInfo != null) {
            sb6.append("block:");
            Iterator it = this.field_seqBlockInfo.f305937d.iterator();
            while (it.hasNext()) {
                mn.c cVar = (mn.c) it.next();
                sb6.append("[");
                sb6.append(cVar.f305933d);
                sb6.append(":");
                sb6.append(cVar.f305934e);
                sb6.append("][");
                sb6.append(cVar.f305935f);
                sb6.append(":");
                sb6.append(cVar.f305936g);
                sb6.append("] | ");
            }
        }
        return sb6.toString();
    }
}
