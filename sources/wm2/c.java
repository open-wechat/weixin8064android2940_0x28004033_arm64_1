package wm2;

import android.content.res.Resources;

/* loaded from: classes2.dex */
public final class c extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f393573d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(n nVar) {
        super(2);
        this.f393573d = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        String link = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(link, "link");
        this.f393573d.a(link, zBooleanValue);
        return oh5.f0.f319900a;
    }
}
