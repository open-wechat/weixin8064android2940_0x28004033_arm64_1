package com.tencent.mm.feature.performance;

/* loaded from: classes11.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl0.j f63821d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(fl0.j jVar) {
        super(1);
        this.f63821d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        fl0.r entry = (fl0.r) obj;
        kotlin.jvm.internal.o.g(entry, "entry");
        StringBuilder sb6 = new StringBuilder();
        String str = entry.f231156d;
        int iM = wk5.n0.M(str, ".", 0, false, 6, null) + 1;
        if (iM < 0) {
            iM = 0;
        }
        String strSubstring = str.substring(iM);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        sb6.append(strSubstring);
        sb6.append(':');
        float fFloatValue = entry.f231158f.f436542a.floatValue() * 100.0f;
        kotlin.jvm.internal.o.f(this.f63821d.f231221g.f436542a, "get(...)");
        sb6.append(fi5.d.c(fFloatValue / r1.floatValue()));
        return sb6.toString();
    }
}
