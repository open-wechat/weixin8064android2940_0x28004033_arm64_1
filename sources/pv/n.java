package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizFinderVideoPlayerPlugin;
import com.tencent.pigeon.biz_base.FinderVideoPlayInfo;
import java.lang.ref.WeakReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f330933d;

    /* renamed from: e */
    public final /* synthetic */ FinderVideoPlayInfo f330934e;

    /* renamed from: f */
    public final /* synthetic */ long f330935f;

    /* renamed from: g */
    public final /* synthetic */ FlutterBizFinderVideoPlayerPlugin f330936g;

    /* renamed from: h */
    public final /* synthetic */ WeakReference f330937h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f330938i;

    /* renamed from: m */
    public final /* synthetic */ boolean f330939m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FinderVideoPlayInfo finderVideoPlayInfo, long j16, FlutterBizFinderVideoPlayerPlugin flutterBizFinderVideoPlayerPlugin, WeakReference weakReference, di5.l lVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f330934e = finderVideoPlayInfo;
        this.f330935f = j16;
        this.f330936g = flutterBizFinderVideoPlayerPlugin;
        this.f330937h = weakReference;
        this.f330938i = lVar;
        this.f330939m = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f330934e, this.f330935f, this.f330936g, this.f330937h, this.f330938i, this.f330939m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0068  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pv.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
