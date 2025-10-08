package op1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import rd5.t0;
import vz1.o1;

/* loaded from: classes13.dex */
public class v implements com.tencent.mm.plugin.component.editor.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qp1.m f321328a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f321329b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f321330c;

    public v(x xVar, qp1.m mVar, Context context) {
        this.f321330c = xVar;
        this.f321328a = mVar;
        this.f321329b = context;
    }

    @Override // com.tencent.mm.plugin.component.editor.e
    public void a(com.tencent.mm.plugin.component.editor.c cVar, com.tencent.mm.plugin.component.editor.b bVar) throws ClassNotFoundException {
        com.tencent.mm.plugin.component.editor.b bVar2 = com.tencent.mm.plugin.component.editor.b.SUCC;
        com.tencent.mm.plugin.component.editor.b bVar3 = com.tencent.mm.plugin.component.editor.b.OUT_OF_DATE;
        com.tencent.mm.plugin.component.editor.b bVar4 = com.tencent.mm.plugin.component.editor.b.ERR;
        if (bVar == bVar2 || bVar == bVar4 || bVar == bVar3) {
            this.f321330c.f321332d.C.dismiss();
            com.tencent.mm.plugin.component.editor.f fVar = com.tencent.mm.plugin.component.editor.f.f91130d;
            ((ArrayList) fVar.f91131a).remove(this.f321330c.f321332d.B);
        }
        if (bVar != bVar2) {
            if (bVar == bVar4 || bVar == bVar3) {
                ((t0) t0.f344539d).B(new u(this));
                return;
            }
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_detail_info_id", 0);
        intent.putExtra("key_detail_fav_path", this.f321328a.f338715r);
        intent.putExtra("key_detail_fav_thumb_path", this.f321328a.f338732s);
        intent.putExtra("key_detail_fav_video_duration", this.f321328a.f338733t);
        intent.putExtra("key_detail_data_id", this.f321328a.f338697a);
        intent.putExtra("key_detail_statExtStr", "");
        intent.putExtra("key_detail_fav_video_show_download_status", false);
        o1.D0((Activity) this.f321330c.f321332d.f321304f.getContext(), ".ui.detail.FavoriteVideoPlayUI", intent, 1, null);
    }
}
