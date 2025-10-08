package sq2;

import di5.l;
import java.util.Objects;
import kotlin.Result;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ g f357946d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar) {
        super(1);
        this.f357946d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        Objects.toString(this.f357946d.f357962i);
        Result.m318isSuccessimpl(value);
        return f0.f319900a;
    }
}
