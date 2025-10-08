package f73;

import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;

/* loaded from: classes12.dex */
public final class v implements wi2.r {

    /* renamed from: a */
    public final /* synthetic */ FinderStreamMonitorView f226566a;

    public v(FinderStreamMonitorView finderStreamMonitorView) {
        this.f226566a = finderStreamMonitorView;
    }

    @Override // wi2.r
    public void a(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
    }

    @Override // wi2.r
    public void b(String mediaId, dj2.m task) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
    }

    @Override // wi2.r
    public void c(String mediaId, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
    }

    @Override // wi2.r
    public void d(String mediaId, String msg, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(task, "task");
    }

    @Override // wi2.r
    public void e(String mediaId, dj2.m task, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
    }

    @Override // wi2.r
    public void f(String mediaId, int i16, int i17, String fileFormat, String codingFormat, dj2.m task) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(fileFormat, "fileFormat");
        kotlin.jvm.internal.o.g(codingFormat, "codingFormat");
        kotlin.jvm.internal.o.g(task, "task");
        FinderStreamMonitorView finderStreamMonitorView = this.f226566a;
        q qVarA = FinderStreamMonitorView.a(finderStreamMonitorView, FinderStreamMonitorView.d(finderStreamMonitorView, mediaId));
        qVarA.f226509c = i16;
        qVarA.f226510d = 2;
        qVarA.f226512f = codingFormat;
        qVarA.f226511e = fileFormat;
        FinderStreamMonitorView.f(finderStreamMonitorView);
    }

    @Override // wi2.r
    public void g(String mediaId, int i16, long j16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        FinderStreamMonitorView finderStreamMonitorView = this.f226566a;
        q qVarA = FinderStreamMonitorView.a(finderStreamMonitorView, FinderStreamMonitorView.d(finderStreamMonitorView, mediaId));
        qVarA.f226509c = i16;
        qVarA.f226507a = j16;
        qVarA.f226510d = 2;
        FinderStreamMonitorView.f(finderStreamMonitorView);
    }

    @Override // wi2.r
    public void h(String mediaId, boolean z16, int i16, dj2.m task, long j16, int i17, int i18) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        FinderStreamMonitorView finderStreamMonitorView = this.f226566a;
        q qVarA = FinderStreamMonitorView.a(finderStreamMonitorView, FinderStreamMonitorView.d(finderStreamMonitorView, mediaId));
        qVarA.f226507a = j16;
        qVarA.f226509c = i16;
        qVarA.f226510d = 3;
        FinderStreamMonitorView.f(finderStreamMonitorView);
    }
}
