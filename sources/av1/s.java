package av1;

import bv4.n0;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import oh5.f0;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yu1.b f9583d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(yu1.b bVar) {
        super(0);
        this.f9583d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.feature.sight.api.o oVar = (com.tencent.mm.feature.sight.api.o) n0.c(com.tencent.mm.feature.sight.api.o.class);
        String str = this.f9583d.f439722c;
        ((n90.e) oVar).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC != null) {
            EmojiCaptureReporter.c(34, 1);
            EmojiCaptureReporter.c(35, bVarC.f152630a);
        }
        return f0.f319900a;
    }
}
