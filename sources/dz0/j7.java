package dz0;

import android.content.Intent;

/* loaded from: classes.dex */
public final class j7 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f217233d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(di5.p pVar) {
        super(2);
        this.f217233d = pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f217233d.invoke(Boolean.valueOf(zBooleanValue), (Intent) obj2);
        return oh5.f0.f319900a;
    }
}
