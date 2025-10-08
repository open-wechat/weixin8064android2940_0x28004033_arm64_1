package xq0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BaseScopePluginLayout;

/* loaded from: classes6.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f426257d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s3 f426258e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(q2 q2Var, s3 s3Var) {
        super(1);
        this.f426257d = q2Var;
        this.f426258e = s3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        AudioCacheInfo audioCacheInfo = (AudioCacheInfo) obj;
        q2 q2Var = this.f426257d;
        Object obj2 = q2Var.f426641f;
        BaseScopePluginLayout baseScopePluginLayout = obj2 instanceof BaseScopePluginLayout ? (BaseScopePluginLayout) obj2 : null;
        if (baseScopePluginLayout != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            BaseScopePluginLayout.y(baseScopePluginLayout, kotlinx.coroutines.internal.b0.f293133a, null, new b2(q2Var, this.f426258e, audioCacheInfo, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
