package rr2;

import android.util.Size;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import sr2.b0;

/* loaded from: classes12.dex */
public final class d extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ or2.f f348727d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(or2.f fVar) {
        super(2);
        this.f348727d = fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Size size = (Size) obj;
        Integer num = (Integer) obj2;
        b0 b0Var = b0.f358301d;
        or2.f fVar = this.f348727d;
        o.d(fVar);
        int width = size.getWidth();
        int height = size.getHeight();
        o.d(num);
        b0Var.p(fVar, width, height, num.intValue());
        return f0.f319900a;
    }
}
