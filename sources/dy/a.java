package dy;

import di5.l;
import jy.c;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f216990d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(1);
        this.f216990d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c cVar = this.f216990d;
        if (zBooleanValue) {
            cVar.c();
        } else {
            cVar.b("user cancel");
        }
        return f0.f319900a;
    }
}
