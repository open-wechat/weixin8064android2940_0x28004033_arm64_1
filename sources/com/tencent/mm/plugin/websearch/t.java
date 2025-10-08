package com.tencent.mm.plugin.websearch;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f171609d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f171610e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(List list, kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f171609d = list;
        this.f171610e = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f171609d.add(it);
        if (kotlin.jvm.internal.o.b(it.get("key"), "parentSearchID")) {
            Object obj2 = it.get("textValue");
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str == null) {
                str = "";
            }
            this.f171610e.f292782d = str;
        }
        return oh5.f0.f319900a;
    }
}
