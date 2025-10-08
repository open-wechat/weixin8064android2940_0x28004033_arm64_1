package rq0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;

/* loaded from: classes6.dex */
public final class h6 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ w6 f347997d;

    /* renamed from: e */
    public final /* synthetic */ po0.l f347998e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(w6 w6Var, po0.l lVar) {
        super(3);
        this.f347997d = w6Var;
        this.f347998e = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        kotlinx.coroutines.l.d(this.f347997d.getMainScope(), null, null, new g6(this.f347997d, this.f347998e, (AudioCacheInfo) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue(), null), 3, null);
        return oh5.f0.f319900a;
    }
}
