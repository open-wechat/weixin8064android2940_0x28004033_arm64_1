package ni3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.plugin.doodle.PhotoDoodlePlugin;
import java.util.ArrayList;
import ui3.y;
import ui3.z;

/* loaded from: classes7.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PhotoDoodlePlugin f311602d;

    public i(PhotoDoodlePlugin photoDoodlePlugin) {
        this.f311602d = photoDoodlePlugin;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/doodle/PhotoDoodlePlugin$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z mStatus = this.f311602d.getMStatus();
        if (mStatus != null) {
            z.p(mStatus, y.J1, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/doodle/PhotoDoodlePlugin$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
