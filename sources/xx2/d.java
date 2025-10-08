package xx2;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f428213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f428214e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i16, String str) {
        super(1);
        this.f428213d = i16;
        this.f428214e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b it = (b) obj;
        o.g(it, "it");
        int i16 = this.f428213d;
        return Boolean.valueOf(o.b(i16 != 1 ? i16 != 3 ? it.field_CommHashUserName : it.field_HardCodeHashUserName : it.field_HashUserName, this.f428214e));
    }
}
