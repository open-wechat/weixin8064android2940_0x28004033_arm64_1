package fw0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.component.gi;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f233920d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f233920d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f233920d;
        h.a(hVar, true, false, 2, null);
        a aVar = hVar.f233926e;
        if (aVar != null) {
            gi giVar = (gi) aVar;
            m2.j("MicroMsg.TextToSpeechComponent", "onPlayInterrupt", null);
            giVar.f187444b.p0(giVar.f187445c);
            giVar.f187452j.f260362h = null;
        }
        return f0.f319900a;
    }
}
