package bb3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerPreviewUI;
import com.tencent.mm.plugin.mv.ui.MusicMvPostUI;
import java.util.ArrayList;
import java.util.Collections;
import wq4.lh4;

/* loaded from: classes9.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerPreviewUI f14024d;

    public h(MusicMvMakerPreviewUI musicMvMakerPreviewUI) {
        this.f14024d = musicMvMakerPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/MusicMvMakerPreviewUI$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMvMakerPreviewUI musicMvMakerPreviewUI = this.f14024d;
        Intent intent = new Intent(musicMvMakerPreviewUI, (Class<?>) MusicMvPostUI.class);
        lh4 lh4Var = musicMvMakerPreviewUI.f142051f;
        if (lh4Var != null) {
            intent.putExtra("key_track_data", lh4Var.toByteArray());
        }
        ah0.v.g(intent, musicMvMakerPreviewUI.getIntent(), "key_mv_from_scene", 0);
        musicMvMakerPreviewUI.f142052g = true;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(musicMvMakerPreviewUI, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvMakerPreviewUI$onCreate$8", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        musicMvMakerPreviewUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(musicMvMakerPreviewUI, "com/tencent/mm/plugin/mv/ui/MusicMvMakerPreviewUI$onCreate$8", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        musicMvMakerPreviewUI.finish();
        MvCreateActionStruct mvCreateActionStructC = xa3.g0.f421913a.c();
        mvCreateActionStructC.f56575k = 7L;
        mvCreateActionStructC.G = 0;
        mvCreateActionStructC.k();
        mvCreateActionStructC.o();
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/MusicMvMakerPreviewUI$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
