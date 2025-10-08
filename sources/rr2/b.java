package rr2;

import android.util.Size;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import sr2.b0;

/* loaded from: classes12.dex */
public final class b extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f348725d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar) {
        super(2);
        this.f348725d = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Size size = (Size) obj;
        int iIntValue = ((Number) obj2).intValue();
        o.g(size, "size");
        b0.f358301d.q(this.f348725d, size.getWidth(), size.getHeight(), iIntValue);
        return f0.f319900a;
    }
}
