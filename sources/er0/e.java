package er0;

import di5.l;
import kotlin.Result;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.r;
import oh5.f0;

/* loaded from: classes.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f223255d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(kotlinx.coroutines.q qVar) {
        super(1);
        this.f223255d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((r) this.f223255d).resumeWith(((Result) obj).getValue());
        return f0.f319900a;
    }
}
