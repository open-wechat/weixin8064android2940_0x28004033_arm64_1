package po0;

import com.tencent.mm.vfs.w6;
import kotlin.Result;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f329172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(kotlinx.coroutines.q qVar) {
        super(2);
        this.f329172d = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f329172d).resumeWith(Result.m311constructorimpl(w6.i((String) obj2, false)));
        return oh5.f0.f319900a;
    }
}
