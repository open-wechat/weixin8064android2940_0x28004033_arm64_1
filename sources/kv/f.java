package kv;

import di5.p;
import kotlin.jvm.internal.q;
import l23.x;
import oh5.f0;

/* loaded from: classes8.dex */
public final class f extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ g f294183d;

    /* renamed from: e */
    public final /* synthetic */ String f294184e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, String str) {
        super(2);
        this.f294183d = gVar;
        this.f294184e = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        g gVar = this.f294183d;
        if (iIntValue == 0) {
            gVar.r().invoke(gVar.k());
        } else {
            gVar.r().invoke(gVar.j(x.f295369c, "flutter errCode:" + iIntValue + ", errMsg:" + str + ", frameSetName: " + this.f294184e));
        }
        return f0.f319900a;
    }
}
