package jh4;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.ui;

/* loaded from: classes6.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m f280083d;

    /* renamed from: e */
    public final /* synthetic */ String f280084e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, String str) {
        super(1);
        this.f280083d = mVar;
        this.f280084e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ui uiVar = (ui) obj;
        m mVar = this.f280083d;
        String str = mVar.f280077c;
        StringBuilder sb6 = new StringBuilder("reportCgi resp_json=");
        sb6.append(uiVar != null ? uiVar.f411642f : null);
        m2.j(str, sb6.toString(), null);
        c cVar = (c) mVar.f280076b;
        String str2 = this.f280084e;
        String str3 = uiVar != null ? uiVar.f411642f : null;
        c.v(cVar, str2, str3 == null ? "null" : str3, null, 4, null);
        return f0.f319900a;
    }
}
