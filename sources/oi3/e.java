package oi3;

import android.view.View;
import android.widget.SeekBar;
import com.tencent.mm.plugin.recordvideo.plugin.filter.PhotoFilterPlugin;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class e extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ PhotoFilterPlugin f319987d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(PhotoFilterPlugin photoFilterPlugin) {
        super(1);
        this.f319987d = photoFilterPlugin;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        PhotoFilterPlugin photoFilterPlugin = this.f319987d;
        m2.j(photoFilterPlugin.getTAG(), "onSelect " + iIntValue, null);
        if (iIntValue == 0) {
            photoFilterPlugin.getSeekBarLayout().setVisibility(4);
        } else {
            photoFilterPlugin.getSeekBarLayout().setVisibility(0);
        }
        Float fValueOf = photoFilterPlugin.getWeightMap().containsKey(Integer.valueOf(iIntValue)) ? photoFilterPlugin.getWeightMap().get(Integer.valueOf(iIntValue)) : Float.valueOf(photoFilterPlugin.getDefaultWeight());
        SeekBar seekBar = photoFilterPlugin.getSeekBar();
        o.d(fValueOf);
        seekBar.setProgress((int) (fValueOf.floatValue() * 100));
        PhotoFilterPlugin.a(photoFilterPlugin, iIntValue, fValueOf.floatValue());
        for (d dVar : photoFilterPlugin.getItemViews()) {
            if (dVar.f319982b != iIntValue) {
                View view = dVar.f319985e;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/filter/PhotoFilterPlugin$ViewHolder", "unselected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/filter/PhotoFilterPlugin$ViewHolder", "unselected", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return f0.f319900a;
    }
}
