package ko1;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OpenNoteFromSessionEvent;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import dl.un;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class x2 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f292542d;

    public x2(w2 w2Var) {
        this.f292542d = w2Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Integer numValueOf = Integer.valueOf(i16);
        w2 w2Var = this.f292542d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingDetailAdapter", "Click Item position=%d, count=%d", numValueOf, Integer.valueOf(w2Var.getCount()));
        if (i16 < 0 || i16 >= w2Var.getCount()) {
            ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        jo1.l item = w2Var.getItem(i16);
        i8 i8VarCh = sn0.g0.ch(item.f281574e, item.f281575f);
        if (i8VarCh != null) {
            if (((fn.e) ((iz4.e) bv4.n0.c(iz4.e.class))).Ia(view.getContext(), i8VarCh.G, null)) {
                ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
        }
        Intent intent = new Intent();
        int i17 = item.f281571b;
        if (i17 == 1) {
            intent.putExtra("key_title", w2Var.f292512e.getString(R.string.a_4));
            intent.putExtra("show_menu", false);
            intent.putExtra("key_image_path", w6.k(item.f281573d) ? item.f281573d : item.f281572c);
            oq4.l.u(w2Var.f292512e, ".ui.tools.ShowImageUI", intent, null);
        } else if (i17 == 3) {
            intent.putExtra("img_gallery_msg_id", item.f281575f).putExtra("img_gallery_talker", item.f281574e).putExtra("img_gallery_enter_from_chatting_ui", false).putExtra("msg_type", 0).putExtra("show_enter_grid", false);
            oq4.l.u(w2Var.f292512e, ".ui.chatting.gallery.ImageGalleryUI", intent, null);
        } else if (i17 == 4) {
            intent.putExtra("app_msg_id", item.f281575f);
            intent.putExtra("msg_talker", item.f281574e);
            oq4.l.u(w2Var.f292512e, ".ui.chatting.AppAttachNewDownloadUI", intent, null);
        } else if (i17 == 5) {
            intent.putExtra("message_id", item.f281575f);
            intent.putExtra("message_talker", item.f281574e);
            intent.putExtra("record_xml", item.f281579j);
            intent.putExtra("record_show_share", false);
            intent.putExtra("from_scene", 2);
            oq4.l.j(w2Var.f292512e, "record", ".ui.RecordMsgDetailUI", intent, null);
        } else if (i17 == 6) {
            OpenNoteFromSessionEvent openNoteFromSessionEvent = new OpenNoteFromSessionEvent();
            un unVar = openNoteFromSessionEvent.f51947g;
            unVar.f214266c = w2Var.f292512e;
            unVar.f214264a = item.f281575f;
            unVar.f214269f = item.f281574e;
            unVar.f214267d = false;
            unVar.f214270g = 6;
            unVar.f214265b = item.f281579j;
            openNoteFromSessionEvent.e();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingDetailAdapter$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
