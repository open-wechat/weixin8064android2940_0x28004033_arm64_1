package qe2;

import android.content.Context;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.sr1;
import wq4.ya4;

/* loaded from: classes.dex */
public final class h3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f336177a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f336178b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f336179c;

    public h3(String str, Continuation continuation, Context context) {
        this.f336177a = str;
        this.f336178b = continuation;
        this.f336179c = context;
    }

    @Override // a65.a
    public Object call(Object obj) {
        oh5.f0 f0Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean zD = m82.g.d(fVar);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        String str = this.f336177a;
        Continuation continuation = this.f336178b;
        if (zD) {
            ya4 ya4Var = (ya4) ((sr1) fVar.f66523d).getCustom(2);
            if (ya4Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("LotteryUtil", str + " success!", null);
                continuation.resumeWith(Result.m311constructorimpl(ya4Var));
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("LotteryUtil", "postClaim suc but after_status is null!", null);
                continuation.resumeWith(Result.m311constructorimpl(null));
            }
        } else {
            String str2 = fVar.f66522c;
            if (!(str2 == null || str2.length() == 0)) {
                ah0.v.V(new g3(this.f336179c, str2));
            }
            com.tencent.mm.sdk.platformtools.m2.j("LotteryUtil", str + " fail,errMsg:" + str2 + '!', null);
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        return f0Var2;
    }
}
