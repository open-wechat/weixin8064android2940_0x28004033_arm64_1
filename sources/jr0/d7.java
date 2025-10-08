package jr0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f282518d;

    /* renamed from: e, reason: collision with root package name */
    public int f282519e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f282520f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f282521g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJMusicInfo f282522h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f282523i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f282524m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f282525n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ o f282526o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(AudioCacheInfo audioCacheInfo, z7 z7Var, MJMusicInfo mJMusicInfo, kotlin.jvm.internal.h0 h0Var, di5.l lVar, di5.l lVar2, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f282520f = audioCacheInfo;
        this.f282521g = z7Var;
        this.f282522h = mJMusicInfo;
        this.f282523i = h0Var;
        this.f282524m = lVar;
        this.f282525n = lVar2;
        this.f282526o = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d7(this.f282520f, this.f282521g, this.f282522h, this.f282523i, this.f282524m, this.f282525n, this.f282526o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.d7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
