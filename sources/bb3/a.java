package bb3;

import android.view.View;
import com.tencent.mm.plugin.mv.ui.MusicMvAlbumPreviewUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MusicMvAlbumPreviewUI f13994d;

    public a(MusicMvAlbumPreviewUI musicMvAlbumPreviewUI) {
        this.f13994d = musicMvAlbumPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/MusicMvAlbumPreviewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMvAlbumPreviewUI activity = this.f13994d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((com.tencent.mm.plugin.mv.ui.uic.c0) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.mv.ui.uic.c0.class)).D3(0);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/MusicMvAlbumPreviewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
