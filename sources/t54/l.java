package t54;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class l implements h54.b {
    @Override // h54.b
    public void H3(String event, int i16, String str) {
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("MicroMsg.TextStatus.TextStatusEventCenter", "TextStatusStorage notify " + event + ", " + str, null);
        c0.c(c0.f361611a, event, str, false, 4, null);
    }
}
