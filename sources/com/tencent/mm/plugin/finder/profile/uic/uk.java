package com.tencent.mm.plugin.finder.profile.uic;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class uk extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ il f117393d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk(il ilVar) {
        super(1);
        this.f117393d = ilVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Iterator it = this.f117393d.B3().iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((sf2.j5) it.next()).getItemId() == jLongValue) {
                break;
            }
            i16++;
        }
        return Integer.valueOf(i16);
    }
}
