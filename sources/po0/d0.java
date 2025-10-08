package po0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.MusicPickerVolumePanel;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MusicPickerVolumePanel f329125d;

    public d0(MusicPickerVolumePanel musicPickerVolumePanel) {
        this.f329125d = musicPickerVolumePanel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/music/MusicPickerVolumePanel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f329125d.a();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/music/MusicPickerVolumePanel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
