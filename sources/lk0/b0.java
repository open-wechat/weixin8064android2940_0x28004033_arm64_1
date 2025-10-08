package lk0;

import java.lang.ref.WeakReference;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f298538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(WeakReference weakReference) {
        super(1);
        this.f298538d = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Double d16 = (Double) obj;
        WeakReference weakReference = this.f298538d;
        if (d16 != null) {
            di5.l lVar = (di5.l) weakReference.get();
            if (lVar != null) {
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(d16)));
            }
        } else {
            di5.l lVar2 = (di5.l) weakReference.get();
            if (lVar2 != null) {
                Result.Companion companion = Result.INSTANCE;
                lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(Double.valueOf(0.0d))));
            }
        }
        return f0.f319900a;
    }
}
