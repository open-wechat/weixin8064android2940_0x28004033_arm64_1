package com.tencent.mm.ui.chatting.component;

import java.util.List;

/* loaded from: classes7.dex */
public final class e8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f187315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j8 f187316e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8(List list, j8 j8Var) {
        super(0);
        this.f187315d = list;
        this.f187316e = j8Var;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        for (com.tencent.mm.storage.i8 i8Var : this.f187315d) {
            j8 j8Var = this.f187316e;
            Integer num = (Integer) j8Var.f187581n.get(Long.valueOf(i8Var.getMsgId()));
            if (num == null) {
                num = 0;
            }
            kotlin.jvm.internal.o.d(num);
            int iIntValue = num.intValue();
            int iB = j8Var.f187580m.b(i8Var, iIntValue);
            if (iB >= iIntValue) {
                j8Var.f187581n.put(Long.valueOf(i8Var.getMsgId()), Integer.valueOf(iB));
            }
        }
        return oh5.f0.f319900a;
    }
}
