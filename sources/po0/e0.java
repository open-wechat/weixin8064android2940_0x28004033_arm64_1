package po0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.music.MusicPickerVolumePanel;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MusicPickerVolumePanel f329127d;

    public e0(MusicPickerVolumePanel musicPickerVolumePanel) {
        this.f329127d = musicPickerVolumePanel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/music/MusicPickerVolumePanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f329127d.a();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/music/MusicPickerVolumePanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
