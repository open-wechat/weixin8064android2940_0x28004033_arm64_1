package d84;

import com.tencent.mm.plugin.ting.platform.player.tts.extension.TingTPAudioMixTts;
import com.tencent.mm.plugin.ting.platform.player.tts.extension.TingTPHearingAid;
import com.tencent.mm.sdk.platformtools.m2;
import y64.f0;

/* loaded from: classes9.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q f209030d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(q qVar) {
        super(0);
        this.f209030d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        q qVar = this.f209030d;
        TingTPAudioMixTts tingTPAudioMixTts = qVar.f209073v;
        if (tingTPAudioMixTts != null) {
            tingTPAudioMixTts.release();
        }
        TingTPHearingAid tingTPHearingAid = qVar.f209074w;
        if (tingTPHearingAid != null) {
            tingTPHearingAid.release();
        }
        ((f0) qVar.f209053b).release();
        e84.h hVar = qVar.f209072u;
        if (hVar != null) {
            m2.j("MicroMsg.TingTPResourceLoader", "release", null);
            hVar.f219785l = true;
        }
        de5.c cVar = qVar.f209059h;
        if (cVar != null) {
            cVar.cancel(false);
        }
        qVar.f209059h = null;
        m2.j(qVar.f209070s, "call release cost " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return oh5.f0.f319900a;
    }
}
