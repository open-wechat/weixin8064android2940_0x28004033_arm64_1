package rt2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import java.util.Map;

/* loaded from: classes10.dex */
public final class e extends c {

    /* renamed from: f, reason: collision with root package name */
    public final String f349426f;

    /* renamed from: g, reason: collision with root package name */
    public final String f349427g;

    /* renamed from: h, reason: collision with root package name */
    public final int f349428h;

    /* renamed from: i, reason: collision with root package name */
    public final int f349429i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f349430m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349426f = "MicroMsg.AlbumCommonEventSdkReportUIC";
        this.f349427g = String.valueOf(System.currentTimeMillis());
        this.f349428h = 31754;
        this.f349429i = 50098;
    }

    public final int L3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(q.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        if (((q) c1VarA).O3()) {
            return 2;
        }
        AppCompatActivity activity2 = getActivity();
        AlbumPreviewUI albumPreviewUI = activity2 instanceof AlbumPreviewUI ? (AlbumPreviewUI) activity2 : null;
        if (albumPreviewUI != null) {
            return albumPreviewUI.g7() ? 1 : 3;
        }
        return 4;
    }

    public final void M3(String viewId) {
        kotlin.jvm.internal.o.g(viewId, "viewId");
        Map mapJ = ph5.c1.j(new oh5.l("album_session_id", this.f349427g), new oh5.l("view_id", viewId));
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        if (vVar != null) {
            ((kq1.a) vVar).qc(this.f349429i, "view_clk", mapJ, this.f349428h);
        }
        mapJ.toString();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        Map mapJ = ph5.c1.j(new oh5.l("cur_album_purview", String.valueOf(L3())), new oh5.l("album_session_id", this.f349427g));
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        if (vVar != null) {
            ((kq1.a) vVar).lc("in_album", mapJ, this.f349428h);
        }
        mapJ.toString();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f349430m) {
            this.f349430m = false;
            Map mapJ = ph5.c1.j(new oh5.l("purview_result", String.valueOf(L3())), new oh5.l("album_session_id", this.f349427g));
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            if (vVar != null) {
                ((kq1.a) vVar).lc("album_purview_result_cgi_resp", mapJ, this.f349428h);
            }
            mapJ.toString();
        }
    }
}
