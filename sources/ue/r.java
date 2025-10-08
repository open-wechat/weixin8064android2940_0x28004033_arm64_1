package ue;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f372539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar) {
        super(0);
        this.f372539d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = this.f372539d;
        String canonicalName = sVar.f372540a;
        if (canonicalName == null) {
            Object obj = sVar.f372543d;
            if (obj == null) {
                kotlin.jvm.internal.o.o("thisRef");
                throw null;
            }
            canonicalName = obj.getClass().getCanonicalName();
            kotlin.jvm.internal.o.d(canonicalName);
        }
        return r4.I(canonicalName, 2, null);
    }
}
