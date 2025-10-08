package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes3.dex */
public final class sj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kk f188092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj(kk kkVar) {
        super(0);
        this.f188092d = kkVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f188092d.getClass();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : kk.E.entrySet()) {
            arrayList.add(new gd(((Number) entry.getKey()).intValue(), ((Number) entry.getValue()).intValue(), false, 4, null));
        }
        return arrayList;
    }
}
