package ti3;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;
import rd5.t0;

/* loaded from: classes12.dex */
public final class g extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f364779d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f364780e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AudioCacheInfo audioCacheInfo, h hVar) {
        super(2);
        this.f364779d = audioCacheInfo;
        this.f364780e = hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        if (iIntValue == 0) {
            this.f364779d.f146501m = true;
        } else {
            m2.s(this.f364780e.f364782b, "onPlayMusicError, ret:" + iIntValue, null);
            if (this.f364779d.f146514z) {
                m2.s(this.f364780e.f364782b, "onPlayMusicError, try switch to video!", null);
                this.f364779d.f146514z = false;
                ((t0) t0.f344539d).B(new f(this.f364780e, this.f364779d));
            }
        }
        return f0.f319900a;
    }
}
