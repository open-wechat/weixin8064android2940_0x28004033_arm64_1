package jr0;

import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;

/* loaded from: classes.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f282670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f282671e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f282672f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(String str, long j16, kotlinx.coroutines.q qVar) {
        super(1);
        this.f282670d = str;
        this.f282671e = j16;
        this.f282672f = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJError mJError = (MJError) obj;
        if (mJError != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingCorePlugin", "switchTemplate >> but loadTemplate is error " + this.f282670d + ' ' + this.f282671e, null);
        }
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f282672f).resumeWith(Result.m311constructorimpl(Boolean.valueOf(mJError == null)));
        return oh5.f0.f319900a;
    }
}
