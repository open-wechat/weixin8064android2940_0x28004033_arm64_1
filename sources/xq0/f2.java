package xq0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f426346d;

    /* renamed from: e, reason: collision with root package name */
    public int f426347e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f426348f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q2 f426349g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f426350h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(q2 q2Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426349g = q2Var;
        this.f426350h = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f2 f2Var = new f2(this.f426349g, this.f426350h, continuation);
        f2Var.f426348f = obj;
        return f2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f2) create((AudioCacheInfo) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.f2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
