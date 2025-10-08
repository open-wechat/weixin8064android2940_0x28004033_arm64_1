package am4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f4503d;

    public m(t tVar) {
        this.f4503d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f4503d;
        if (tVar.f4522e.get() != null) {
            NoteEditorUI noteEditorUI = (NoteEditorUI) ((j) tVar.f4522e.get());
            noteEditorUI.getClass();
            m2.j("MicroMsg.Note.NoteEditorUI", "onClickAlbumBtn", null);
            noteEditorUI.C1.B(-1, false, true);
            Intent intent = new Intent();
            intent.putExtra("max_select_count", 9);
            intent.putExtra("query_source_type", 13);
            intent.putExtra("query_media_type", 3);
            intent.putExtra("show_header_view", true);
            intent.putExtra("send_btn_string", noteEditorUI.getString(R.string.c__));
            SightParams sightParams = (SightParams) intent.getParcelableExtra("KEY_SIGHT_PARAMS");
            if (sightParams == null) {
                sightParams = new SightParams(4, 0);
            }
            String str = "micromsg_" + System.currentTimeMillis();
            String str2 = vj0.b.m() + str + ".mp4";
            String str3 = vj0.b.m() + str + ".jpeg";
            int intExtra = intent.getIntExtra("key_pick_local_media_duration", 60);
            SightParams sightParams2 = new SightParams(4, 1);
            sightParams2.f140015e = 2;
            sightParams2.f140014d = 0;
            if (sightParams2.f140016f == null) {
                sightParams2.f140016f = new VideoTransPara();
            }
            sightParams2.f140016f.f66757h = intExtra;
            sightParams2.a(str, str2, str3, mt4.c.d() + String.format("%s%d.%s", "capture", Long.valueOf(System.currentTimeMillis()), "jpg"));
            intent.putExtra("KEY_SIGHT_PARAMS", sightParams);
            intent.putExtra("record_video_force_sys_camera", false);
            intent.putExtra("record_video_is_sight_capture", true);
            intent.addFlags(67108864);
            intent.putExtra("key_can_select_video_and_pic", true);
            oq4.l.n(noteEditorUI, "gallery", ".ui.GalleryEntryUI", intent, 4097);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/toolview/WNToolViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
