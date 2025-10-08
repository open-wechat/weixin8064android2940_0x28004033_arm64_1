package xq2;

import com.tencent.pigeon.mega_video.MegaVideoPlayItem;
import java.lang.ref.WeakReference;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f427028d;

    /* renamed from: e */
    public final /* synthetic */ MegaVideoPlayItem f427029e;

    /* renamed from: f */
    public final /* synthetic */ long f427030f;

    /* renamed from: g */
    public final /* synthetic */ WeakReference f427031g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f427032h;

    /* renamed from: i */
    public final /* synthetic */ boolean f427033i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(MegaVideoPlayItem megaVideoPlayItem, long j16, WeakReference weakReference, di5.l lVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f427029e = megaVideoPlayItem;
        this.f427030f = j16;
        this.f427031g = weakReference;
        this.f427032h = lVar;
        this.f427033i = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f427029e, this.f427030f, this.f427031g, this.f427032h, this.f427033i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0176  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq2.o0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
