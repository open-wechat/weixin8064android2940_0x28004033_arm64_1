package uc1;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import di5.s;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.r;
import wq4.h07;

/* loaded from: classes.dex */
public final class h extends q implements s {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f372052d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(WeakReference weakReference) {
        super(5);
        this.f372052d = weakReference;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = (String) obj3;
        o oVar = (o) obj4;
        m2.j("MicroMsg.CgiWxaAppGetPrivacyUseRecord", "callback, errType: " + iIntValue + ", errCode: " + iIntValue2 + ", errMsg: " + str, null);
        WeakReference weakReference = this.f372052d;
        if (iIntValue == 0 && iIntValue2 == 0) {
            Object obj6 = oVar != null ? oVar.f66621b.f66604a : null;
            h07 h07Var = obj6 instanceof h07 ? (h07) obj6 : null;
            if (h07Var != null) {
                kotlinx.coroutines.q qVar = (kotlinx.coroutines.q) weakReference.get();
                if (qVar != null) {
                    ((r) qVar).resumeWith(Result.m311constructorimpl(h07Var));
                }
                return 0;
            }
            kotlinx.coroutines.q qVar2 = (kotlinx.coroutines.q) weakReference.get();
            if (qVar2 != null) {
                Result.Companion companion = Result.INSTANCE;
                ((r) qVar2).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IOException("Client Framework Error(resp is null)"))));
            }
            return 0;
        }
        kotlinx.coroutines.q qVar3 = (kotlinx.coroutines.q) weakReference.get();
        if (qVar3 != null) {
            Result.Companion companion2 = Result.INSTANCE;
            ((r) qVar3).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IOException("Server Framework Error(errType: " + iIntValue + ", errCode: " + iIntValue2 + ", errMsg: " + str + ')'))));
        }
        return 0;
    }
}
