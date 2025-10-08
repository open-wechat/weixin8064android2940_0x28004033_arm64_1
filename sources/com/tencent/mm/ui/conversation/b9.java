package com.tencent.mm.ui.conversation;

import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class b9 implements p5 {

    /* renamed from: a, reason: collision with root package name */
    public static final b9 f194586a = new b9();

    /* renamed from: b, reason: collision with root package name */
    public static final List f194587b = ph5.c0.i(a9.f194538a, f9.f194796a);

    @Override // com.tencent.mm.ui.conversation.p5
    public boolean a(x8 context, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(context, "context");
        Iterator it = f194587b.iterator();
        while (it.hasNext()) {
            if (((p5) it.next()).a(context, jSONObject)) {
                return true;
            }
        }
        return false;
    }
}
