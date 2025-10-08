package oi4;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsImageDownloadedEvent;
import com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes13.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WebSearchSnsImageLoadingUI f320017d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI) {
        super(0);
        this.f320017d = webSearchSnsImageLoadingUI;
    }

    @Override // di5.a
    public Object invoke() {
        return new IListener<SnsImageDownloadedEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI$snsImageDownloadListener$2$1
            public WebSearchSnsImageLoadingUI$snsImageDownloadListener$2$1(b0 b0Var) {
                super(b0Var);
                this.__eventId = -1231290816;
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x0024  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r7) {
                /*
                    r6 = this;
                    com.tencent.mm.autogen.events.SnsImageDownloadedEvent r7 = (com.tencent.mm.autogen.events.SnsImageDownloadedEvent) r7
                    java.lang.String r0 = "event"
                    kotlin.jvm.internal.o.g(r7, r0)
                    dl.wv r0 = r7.f52156g
                    int r1 = r0.f214502a
                    r2 = 0
                    r3 = 5
                    r4 = 0
                    com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI r5 = r1
                    if (r1 != r3) goto L24
                    java.lang.String r0 = r0.f214504c
                    wq4.q84 r1 = r5.f171665p
                    if (r1 == 0) goto L1b
                    java.lang.String r1 = r1.f408099d
                    goto L1c
                L1b:
                    r1 = r4
                L1c:
                    boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
                    if (r0 == 0) goto L24
                    r0 = 1
                    goto L25
                L24:
                    r0 = r2
                L25:
                    if (r0 == 0) goto L28
                    goto L29
                L28:
                    r7 = r4
                L29:
                    if (r7 == 0) goto L52
                    java.lang.String r0 = r5.f171657e
                    dl.wv r7 = r7.f52156g
                    java.lang.String r7 = r7.f214504c
                    java.lang.String r1 = "[image-flow]"
                    java.lang.Object[] r7 = new java.lang.Object[]{r1, r7}
                    java.lang.String r1 = "[%s][media:%s]snsImageDownloadListener invoke "
                    com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r7)
                    java.lang.String r7 = r5.f171666q
                    boolean r7 = com.tencent.mm.vfs.w6.k(r7)
                    if (r7 == 0) goto L4a
                    java.lang.String r7 = r5.f171666q
                    r5.L6(r7)
                    goto L52
                L4a:
                    oi4.d1 r7 = new oi4.d1
                    r7.<init>(r5)
                    ah0.v.V(r7)
                L52:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI$snsImageDownloadListener$2$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
    }
}
