package ew0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.component.bi;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f224330d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(0);
        this.f224330d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f224330d;
        l.d(lVar, true, false, 2, null);
        e eVar = lVar.f224338g;
        if (eVar != null) {
            bi biVar = (bi) eVar;
            m2.j("MicroMsg.TextToSpeechComponent", "MicroMsg.MSP onPlayInterrupt", null);
            biVar.f187054b.p0(biVar.f187056d);
        }
        return f0.f319900a;
    }
}
