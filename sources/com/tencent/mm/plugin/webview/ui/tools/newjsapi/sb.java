package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ui.widget.picker.CustomOptionPickNew;
import java.util.HashMap;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public final class sb implements com.tencent.mm.ui.widget.picker.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f176393a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176394b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176395c;

    public sb(com.tencent.mm.ui.widget.picker.b0 b0Var, gj4.j jVar, gj4.y2 y2Var) {
        this.f176393a = b0Var;
        this.f176394b = jVar;
        this.f176395c = y2Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.y
    public final void a(boolean z16, Object obj, Object obj2, Object obj3) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f176393a;
        b0Var.d();
        gj4.j jVar = this.f176394b;
        gj4.y2 y2Var = this.f176395c;
        if (!z16) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail, cancel", null);
            return;
        }
        boolean z17 = obj instanceof String;
        if ((!z17 && !(obj2 instanceof String) && !b0Var.f()) || (!z17 && !(obj2 instanceof String) && !(obj3 instanceof String) && b0Var.f())) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail, result unknown error", null);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        jSONArray.put((String) obj);
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
        jSONArray.put((String) obj2);
        if (b0Var.f()) {
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            jSONArray.put((String) obj3);
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(b0Var.b());
        CustomOptionPickNew customOptionPickNew = b0Var.f198848r;
        jSONArray2.put(customOptionPickNew != null ? customOptionPickNew.getValue() : 0);
        if (b0Var.f()) {
            CustomOptionPickNew customOptionPickNew2 = b0Var.f198849s;
            jSONArray2.put(customOptionPickNew2 != null ? customOptionPickNew2.getValue() : 0);
        }
        HashMap map = new HashMap(2);
        map.put("current", jSONArray);
        map.put("currentIndex", jSONArray2);
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
    }
}
