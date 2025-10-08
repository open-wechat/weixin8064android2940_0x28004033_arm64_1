package cq;

import kotlin.jvm.internal.o;
import wq4.u53;
import wq4.v53;

/* loaded from: classes4.dex */
public final class c extends com.tencent.mm.ipcinvoker.wx_extension.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(u53 request) {
        super(request, new v53());
        o.g(request, "request");
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public int a() {
        return 411;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String b() {
        return "MicroMsg.CgiGetEmotionList";
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String c() {
        return "/cgi-bin/micromsg-bin/getemotionlist";
    }
}
