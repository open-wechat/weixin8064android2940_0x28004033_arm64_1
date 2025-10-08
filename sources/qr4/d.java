package qr4;

import android.os.SystemClock;
import com.tencent.mm.plugin.mediabasic.data.MediaErrorInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.p;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.q;
import l65.w;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f339412d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f339413e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f339414f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f339415g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(long j16, c0 c0Var, w wVar, Continuation continuation) {
        super(2);
        this.f339412d = j16;
        this.f339413e = c0Var;
        this.f339414f = wVar;
        this.f339415g = continuation;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f339412d;
        StringBuilder sb6 = new StringBuilder("export finished, success:");
        sb6.append(zBooleanValue);
        sb6.append(", errCode:");
        sb6.append(iIntValue);
        sb6.append(", cost:");
        sb6.append(jElapsedRealtime);
        sb6.append(", isCallbackInvoked:");
        c0 c0Var = this.f339413e;
        sb6.append(c0Var.f292771d);
        m2.j("MicroMsg.VideoCompositionRemuxChain", sb6.toString(), null);
        if (!c0Var.f292771d) {
            if (!zBooleanValue) {
                this.f339414f.d();
            }
            if (zBooleanValue && iIntValue == 0) {
                iIntValue = 0;
            } else if (iIntValue == 0) {
                iIntValue = -1;
            }
            int i16 = iIntValue;
            Result.Companion companion = Result.INSTANCE;
            this.f339415g.resumeWith(Result.m311constructorimpl(new MediaErrorInfo(i16 == 0 ? l53.h.f296036e : l53.h.f296035d, i16, null, null, 8, null)));
        }
        return f0.f319900a;
    }
}
