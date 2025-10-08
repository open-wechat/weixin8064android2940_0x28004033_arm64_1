package com.tencent.mm.voipmp.support.history;

import di5.l;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class f extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ g f200414d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(1);
        this.f200414d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject it = (JSONObject) obj;
        o.g(it, "it");
        String strOptString = it.optString("talker");
        String strOptString2 = it.optString("invite");
        Long lValueOf = Long.valueOf(it.optLong("roomId"));
        g gVar = this.f200414d;
        gVar.f200417f = lValueOf;
        if (!o.b(strOptString, "")) {
            ArrayList arrayList = gVar.f200415d;
            o.d(strOptString);
            arrayList.add(new b(strOptString, strOptString2));
        }
        return f0.f319900a;
    }
}
