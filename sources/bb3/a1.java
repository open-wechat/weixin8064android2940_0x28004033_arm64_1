package bb3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerPreviewUI;
import com.tencent.mm.plugin.mv.ui.MusicMvPostUI;
import com.tencent.mm.plugin.mv.ui.free.MusicMvFreeMakerPreviewUI;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.Collections;
import wq4.f72;
import wq4.lh4;

/* loaded from: classes2.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvPostUI f13999d;

    public a1(MusicMvPostUI musicMvPostUI) {
        this.f13999d = musicMvPostUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        f72 mvInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/MusicMvPostUI$onCreate$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMvPostUI musicMvPostUI = this.f13999d;
        lh4 lh4Var = musicMvPostUI.f142068f;
        if ((lh4Var == null || (finderObject = (FinderObject) lh4Var.getCustom(0)) == null || (objectDesc = finderObject.getObjectDesc()) == null || (mvInfo = objectDesc.getMvInfo()) == null || mvInfo.getInteger(6) != 1) ? false : true) {
            musicMvPostUI.getClass();
            Intent intent = new Intent(musicMvPostUI, (Class<?>) MusicMvFreeMakerPreviewUI.class);
            lh4 lh4Var2 = musicMvPostUI.f142068f;
            intent.putExtra("key_track_data", lh4Var2 != null ? lh4Var2.toByteArray() : null);
            intent.putExtra("key_seek_to_start", true);
            intent.putExtra("key_mv_from_scene", 2);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(musicMvPostUI, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvPostUI", "enterFlexPreviewUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            musicMvPostUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(musicMvPostUI, "com/tencent/mm/plugin/mv/ui/MusicMvPostUI", "enterFlexPreviewUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            musicMvPostUI.getClass();
            Intent intent2 = new Intent(musicMvPostUI, (Class<?>) MusicMvMakerPreviewUI.class);
            lh4 lh4Var3 = musicMvPostUI.f142068f;
            intent2.putExtra("key_track_data", lh4Var3 != null ? lh4Var3.toByteArray() : null);
            intent2.putExtra("key_seek_to_start", true);
            ah0.v.g(intent2, musicMvPostUI.getIntent(), "key_mv_from_scene", 0);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent2);
            Collections.reverse(arrayList3);
            ie0.a.d(musicMvPostUI, arrayList3.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvPostUI", "enterFixPreviewUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            musicMvPostUI.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(musicMvPostUI, "com/tencent/mm/plugin/mv/ui/MusicMvPostUI", "enterFixPreviewUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/MusicMvPostUI$onCreate$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
