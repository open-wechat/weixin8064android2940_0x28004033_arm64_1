package com.tencent.mm.plugin.finder.live.view;

import org.json.JSONException;

/* loaded from: classes.dex */
public final class ob extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wb f110196d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob(wb wbVar) {
        super(1);
        this.f110196d = wbVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        tb2.e eVarU2;
        long jLongValue = ((Number) obj).longValue();
        yk2.a aVar = this.f110196d.R;
        if (aVar != null && (eVarU2 = aVar.U2()) != null) {
            w62.c.b(w62.c.f389175a, eVarU2, 3, 10, String.valueOf(jLongValue), 0, 16, null);
        }
        return oh5.f0.f319900a;
    }
}
