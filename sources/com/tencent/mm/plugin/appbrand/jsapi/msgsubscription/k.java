package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import android.text.TextUtils;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import java.util.Iterator;
import java.util.List;
import uw0.q0;

/* loaded from: classes13.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f77487d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(List list) {
        super(1);
        this.f77487d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        SubscribeMsgTmpItem item = (SubscribeMsgTmpItem) obj;
        kotlin.jvm.internal.o.g(item, "item");
        Iterator it = this.f77487d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (TextUtils.equals(item.f67683f, ((q0) next).f376375d)) {
                break;
            }
        }
        q0 q0Var = (q0) next;
        return Boolean.valueOf(q0Var != null ? q0Var.f376372a : false);
    }
}
