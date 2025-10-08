package f73;

import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import sf2.d3;

/* loaded from: classes12.dex */
public final class b0 implements s64.a {

    /* renamed from: a */
    public final /* synthetic */ FinderStreamMonitorView f226361a;

    public b0(FinderStreamMonitorView finderStreamMonitorView) {
        this.f226361a = finderStreamMonitorView;
    }

    @Override // s64.a
    public void a(String mediaId, int i16, dm.n nVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        FinderStreamMonitorView finderStreamMonitorView = this.f226361a;
        q qVarA = FinderStreamMonitorView.a(finderStreamMonitorView, FinderStreamMonitorView.d(finderStreamMonitorView, mediaId));
        qVarA.f226515i = r.f226526f;
        qVarA.f226510d = 2;
        if (nVar != null) {
            qVarA.f226512f = nVar.field_requestVideoFormat == 1 ? "H264" : "H265";
            qVarA.f226511e = nVar.O1;
            String field_mediaId = nVar.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            qVarA.f226521o = field_mediaId;
        }
        FinderStreamMonitorView.f(finderStreamMonitorView);
    }

    @Override // s64.a
    public void b(String mediaId, int i16, dm.n task, dm.g gVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        FinderStreamMonitorView finderStreamMonitorView = this.f226361a;
        q qVarA = FinderStreamMonitorView.a(finderStreamMonitorView, FinderStreamMonitorView.d(finderStreamMonitorView, mediaId));
        qVarA.f226515i = r.f226528h;
        qVarA.f226510d = 3;
        d3 d3VarC = dl2.w.c(dl2.w.f214876a, mediaId, false, false, false, 14, null);
        qVarA.f226519m = d3VarC.field_cacheSize;
        qVarA.f226520n = d3VarC.field_totalSize;
        String field_mediaId = d3VarC.field_mediaId;
        kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
        qVarA.f226521o = field_mediaId;
        FinderStreamMonitorView.f(finderStreamMonitorView);
    }

    @Override // s64.a
    public void c(String mediaId, int i16, dm.g gVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        FinderStreamMonitorView finderStreamMonitorView = this.f226361a;
        q qVarA = FinderStreamMonitorView.a(finderStreamMonitorView, FinderStreamMonitorView.d(finderStreamMonitorView, mediaId));
        qVarA.f226510d = 3;
        qVarA.f226515i = r.f226529i;
        d3 d3VarC = dl2.w.c(dl2.w.f214876a, mediaId, false, false, false, 14, null);
        qVarA.f226519m = d3VarC.field_cacheSize;
        qVarA.f226520n = d3VarC.field_totalSize;
        String field_mediaId = d3VarC.field_mediaId;
        kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
        qVarA.f226521o = field_mediaId;
        FinderStreamMonitorView.f(finderStreamMonitorView);
    }

    @Override // s64.a
    public void f(String mediaId, long j16, long j17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        FinderStreamMonitorView finderStreamMonitorView = this.f226361a;
        q qVarA = FinderStreamMonitorView.a(finderStreamMonitorView, FinderStreamMonitorView.d(finderStreamMonitorView, mediaId));
        qVarA.f226515i = r.f226527g;
        qVarA.f226510d = 2;
        d3 d3VarC = dl2.w.c(dl2.w.f214876a, mediaId, false, false, false, 14, null);
        qVarA.f226511e = d3VarC.field_fileFormat;
        qVarA.f226519m = Math.max(j16, d3VarC.field_cacheSize);
        qVarA.f226520n = d3VarC.field_totalSize;
        String field_mediaId = d3VarC.field_mediaId;
        kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
        qVarA.f226521o = field_mediaId;
        FinderStreamMonitorView.f(finderStreamMonitorView);
    }
}
