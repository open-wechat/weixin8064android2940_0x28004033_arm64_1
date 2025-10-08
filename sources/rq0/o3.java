package rq0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348209e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f348210f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f348211g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f348212h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f348213i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f348214m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(c5 c5Var, kotlinx.coroutines.q2 q2Var, String str, AudioCacheInfo audioCacheInfo, boolean z16, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f348209e = c5Var;
        this.f348210f = q2Var;
        this.f348211g = str;
        this.f348212h = audioCacheInfo;
        this.f348213i = z16;
        this.f348214m = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o3(this.f348209e, this.f348210f, this.f348211g, this.f348212h, this.f348213i, this.f348214m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.o3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
