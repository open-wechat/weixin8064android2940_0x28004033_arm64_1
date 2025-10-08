package tn;

import oh5.f0;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f365945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f365946e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(a aVar, di5.p pVar) {
        super(1);
        this.f365945d = aVar;
        this.f365946e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a aVar = this.f365945d;
        if (zBooleanValue) {
            n.f365950a.f(null);
        } else {
            n.f365950a.h(aVar, this.f365946e);
        }
        String[] strArr = new String[4];
        strArr[0] = String.valueOf(aVar.f365930d);
        strArr[1] = zBooleanValue ? "1" : "0";
        strArr[2] = String.valueOf(aVar.f365929c);
        strArr[3] = String.valueOf(aVar.f365931e);
        zn.a.a(1, "openCameraRetry", null, null, strArr);
        return f0.f319900a;
    }
}
