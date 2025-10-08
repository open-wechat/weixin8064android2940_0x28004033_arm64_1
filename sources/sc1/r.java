package sc1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.f07;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f354727d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(WeakReference weakReference) {
        super(5);
        this.f354727d = weakReference;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = (String) obj3;
        com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) obj4;
        m2.j("MicroMsg.CgiWxaAppGetUserAuthorizeScopeList", "callback, errType: " + iIntValue + ", errCode: " + iIntValue2 + ", errMsg: " + str, null);
        WeakReference weakReference = this.f354727d;
        if (iIntValue == 0 && iIntValue2 == 0) {
            Object obj6 = oVar != null ? oVar.f66621b.f66604a : null;
            f07 f07Var = obj6 instanceof f07 ? (f07) obj6 : null;
            if (f07Var != null) {
                kotlinx.coroutines.q qVar = (kotlinx.coroutines.q) weakReference.get();
                if (qVar != null) {
                    ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(f07Var));
                }
                return 0;
            }
            kotlinx.coroutines.q qVar2 = (kotlinx.coroutines.q) weakReference.get();
            if (qVar2 != null) {
                Result.Companion companion = Result.INSTANCE;
                ((kotlinx.coroutines.r) qVar2).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IOException("Client Framework Error(resp is null)"))));
            }
            return 0;
        }
        kotlinx.coroutines.q qVar3 = (kotlinx.coroutines.q) weakReference.get();
        if (qVar3 != null) {
            Result.Companion companion2 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar3).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IOException("Server Framework Error(errType: " + iIntValue + ", errCode: " + iIntValue2 + ", errMsg: " + str + ')'))));
        }
        return 0;
    }
}
