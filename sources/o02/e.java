package o02;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import oq4.l;
import tw4.t4;
import vz1.o1;
import wq4.lm0;
import wq4.tl0;

/* loaded from: classes9.dex */
public class e implements t4 {

    /* renamed from: d */
    public final /* synthetic */ g f315859d;

    public e(g gVar) {
        this.f315859d = gVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str;
        String str2;
        Intent intent = new Intent();
        int itemId = menuItem.getItemId();
        g gVar = this.f315859d;
        if (itemId == 2) {
            new LinkedList().add(gVar.f315861d.f94719g);
            intent.putExtra("Select_Conv_Type", 3);
            intent.putExtra("scene_from", 1);
            intent.putExtra("mutil_select_is_ret", true);
            intent.putExtra("select_fav_local_id", gVar.f315861d.f94719g.field_localId);
            intent.putExtra("Retr_Msg_Type", 2);
            l.v(gVar.f315861d, ".ui.transmit.SelectConversationUI", intent, 1);
            return;
        }
        if (itemId != 3) {
            return;
        }
        tl0 tl0Var = gVar.f315861d.f94719g.field_favProto;
        lm0 lm0Var = tl0Var.f410842m;
        if (lm0Var != null) {
            str = tl0Var.f410846q;
            if (!x8.K0(lm0Var.f404218d)) {
                str = lm0Var.f404218d;
            }
            str2 = lm0Var.f404224m;
        } else {
            str = "";
            str2 = "";
        }
        intent.putExtra("Ksnsupload_link", gVar.f315861d.f94718f);
        intent.putExtra("Ksnsupload_title", str);
        intent.putExtra("Ksnsupload_imgurl", str2);
        intent.putExtra("Ksnsupload_imgbuf", w6.O(o1.U(o1.G(gVar.f315861d.f94719g)), 0, -1));
        intent.putExtra("Ksnsupload_type", 1);
        intent.putExtra("need_result", true);
        l.o(gVar.f315861d, "sns", ".ui.SnsUploadUI", intent, 2, false);
    }
}
