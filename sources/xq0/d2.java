package xq0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;

/* loaded from: classes6.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f426293d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(q2 q2Var) {
        super(1);
        this.f426293d = q2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        AudioCacheInfo audioCacheInfo = (AudioCacheInfo) obj;
        q2 q2Var = this.f426293d;
        q2Var.getClass();
        String str = audioCacheInfo != null ? audioCacheInfo.f146508t : null;
        if (str == null) {
            x.u(q2Var, false, 1, null);
        } else {
            q2Var.b().setText(str);
            q2Var.b().requestFocus();
            q2Var.e(true);
        }
        return oh5.f0.f319900a;
    }
}
