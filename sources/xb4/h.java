package xb4;

import androidx.recyclerview.widget.RecyclerView;
import cc4.c1;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropSliderSeekBar;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropViewGroup;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TimeCropViewGroup f422239d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f422240e;

    public h(TimeCropViewGroup timeCropViewGroup, LinkedList linkedList, long j16) {
        this.f422239d = timeCropViewGroup;
        this.f422240e = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TimeCropViewGroup timeCropViewGroup = this.f422239d;
        RecyclerView recyclerView = timeCropViewGroup.f165877e;
        if (recyclerView != null) {
            if (recyclerView.getWidth() <= 0) {
                recyclerView.post(timeCropViewGroup.f165892w);
                return;
            }
            timeCropViewGroup.f165887r = is4.a.b(timeCropViewGroup.getContext(), 40);
            timeCropViewGroup.f165886q = ((recyclerView.getWidth() - (timeCropViewGroup.f165887r * 2)) * 1.0f) / timeCropViewGroup.f165883n;
            float height = ((int) (r4 * timeCropViewGroup.f165882m)) / (timeCropViewGroup.f165881i * ((recyclerView.getHeight() * 1.0f) / timeCropViewGroup.f165880h));
            LinkedList<c1> linkedList = this.f422240e;
            for (c1 c1Var : linkedList) {
                c1Var.f22832f = ((height / timeCropViewGroup.f165882m) * (c1Var.f22831e - c1Var.f22830d)) / c1Var.f22853n.f165556l.f296193h;
                c1Var.f();
            }
            c1 c1Var2 = timeCropViewGroup.f165888s;
            int i16 = timeCropViewGroup.f165887r;
            c1Var2.f22829c = i16;
            c1 c1Var3 = timeCropViewGroup.f165889t;
            c1Var3.f22829c = i16;
            linkedList.add(0, c1Var2);
            linkedList.add(c1Var3);
            cc4.r rVar = timeCropViewGroup.f165878f;
            if (rVar != null) {
                rVar.x(linkedList);
            }
            cc4.r rVar2 = timeCropViewGroup.f165878f;
            if (rVar2 != null) {
                rVar2.notifyDataSetChanged();
            }
            TimeCropSliderSeekBar seekSlider = timeCropViewGroup.getSeekSlider();
            if (seekSlider != null) {
                int width = recyclerView.getWidth();
                int i17 = timeCropViewGroup.f165887r;
                seekSlider.post(new a(seekSlider, width - (i17 * 2), i17, (int) (1000 * timeCropViewGroup.f165886q)));
            }
            TimeCropSliderSeekBar seekSlider2 = timeCropViewGroup.getSeekSlider();
            if (seekSlider2 != null) {
                seekSlider2.setCursorPos(0.0f);
            }
            TimeCropSliderSeekBar seekSlider3 = timeCropViewGroup.getSeekSlider();
            if (seekSlider3 != null) {
                seekSlider3.post(new g(timeCropViewGroup));
            }
        }
    }
}
