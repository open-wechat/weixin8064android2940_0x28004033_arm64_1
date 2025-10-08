package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import android.view.View;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class s8 extends ge.m implements com.tencent.mm.plugin.appbrand.service.n4 {
    static {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            p8 p8Var = new p8();
            AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(p8Var);
            AppDeepBackgroundOwner.INSTANCE.addLifecycleCallback(p8Var);
            ProcessExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(p8Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(Context context) {
        super(context instanceof com.tencent.mm.plugin.appbrand.ui.y6 ? (com.tencent.mm.plugin.appbrand.ui.y6) context : com.tencent.mm.plugin.appbrand.ui.y6.b(context), k6.class);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.appbrand.service.n4
    public View getView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public Context h() {
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.ui.AppBrandRuntimePersistentContextWrapper");
        return com.tencent.mm.plugin.appbrand.ui.y6.b(((com.tencent.mm.plugin.appbrand.ui.y6) context).getBaseContext());
    }

    @Override // android.view.View
    public String toString() {
        Context contextA = mt4.a.a(getContext());
        if (contextA == null) {
            contextA = getContext();
        }
        return "AppBrandRuntimeWidgetImpl@" + hashCode() + '(' + contextA + ')';
    }

    public void u(String str, JSONObject jSONObject) {
        if (str == null) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.f74045m);
        linkedList.addAll(((HashMap) this.f74046n).values());
        Iterator it = linkedList.iterator();
        kotlin.jvm.internal.o.f(it, "traverseAll(...)");
        while (it.hasNext()) {
            ge.n nVar = (ge.n) it.next();
            nVar.e1(new q8(nVar, str, jSONObject));
        }
    }
}
