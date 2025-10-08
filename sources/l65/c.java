package l65;

import com.tencent.tavkit.composition.TAVClip;
import com.tencent.tavkit.composition.TAVComposition;
import com.tencent.tavkit.composition.TAVSource;
import com.tencent.tavkit.composition.builder.TAVCompositionBuilder;
import com.tencent.tavkit.composition.model.TAVVideoConfiguration;
import ph5.b0;

/* loaded from: classes13.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final h a(j track) {
        kotlin.jvm.internal.o.g(track, "track");
        TAVClip tAVClip = new TAVClip(m.f296207a.c(track));
        tAVClip.getVideoConfiguration().setContentMode(TAVVideoConfiguration.TAVVideoConfigurationContentMode.aspectFill);
        TAVComposition tAVComposition = new TAVComposition();
        tAVComposition.addVideoChannel(b0.c(tAVClip));
        TAVCompositionBuilder tAVCompositionBuilder = new TAVCompositionBuilder(tAVComposition);
        tAVCompositionBuilder.setReloadChannels(false);
        TAVSource tAVSourceBuildSource = tAVCompositionBuilder.buildSource();
        kotlin.jvm.internal.o.f(tAVSourceBuildSource, "buildSource(...)");
        return new h(new a(tAVSourceBuildSource), track.f296186a);
    }

    public final h b(w composition) {
        kotlin.jvm.internal.o.g(composition, "composition");
        return new h(new b(composition), String.valueOf(composition.hashCode()));
    }
}
