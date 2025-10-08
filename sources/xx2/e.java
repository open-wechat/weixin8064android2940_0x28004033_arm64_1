package xx2;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f428215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str) {
        super(1);
        this.f428215d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b it = (b) obj;
        o.g(it, "it");
        return Boolean.valueOf(o.b(it.field_UserName, this.f428215d));
    }
}
