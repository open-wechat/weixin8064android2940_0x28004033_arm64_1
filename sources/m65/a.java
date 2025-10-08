package m65;

import com.tencent.tavkit.composition.audio.TAVAudioProcessorNode;
import kotlin.jvm.internal.o;
import l65.j;

/* loaded from: classes13.dex */
public final class a implements TAVAudioProcessorNode {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f302905a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f302906b;

    public a(j jVar, b bVar) {
        this.f302905a = jVar;
        this.f302906b = bVar;
    }

    @Override // com.tencent.tavkit.composition.audio.TAVAudioProcessorNode
    public TAVAudioProcessorNode.TAVAudioProcessorEffect createAudioProcessor() {
        pr4.b bVar = (pr4.b) this.f302906b.f302907a;
        bVar.getClass();
        j track = this.f302905a;
        o.g(track, "track");
        return new pr4.a(bVar, track);
    }

    @Override // com.tencent.tavkit.composition.audio.TAVAudioProcessorNode
    public String getIdentifier() {
        return this.f302905a.f296186a;
    }
}
