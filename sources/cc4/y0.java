package cc4;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.mmsight.segment.SliderSeekBar;
import com.tencent.mm.plugin.mmsight.segment.i1;
import com.tencent.mm.plugin.vlog.ui.thumb.TrackCropView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TrackCropView f22915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f22916e;

    public y0(TrackCropView trackCropView, LinkedList linkedList, long j16) {
        this.f22915d = trackCropView;
        this.f22916e = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TrackCropView trackCropView = this.f22915d;
        RecyclerView recyclerView = trackCropView.f165998e;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        if (recyclerView.getWidth() <= 0) {
            RecyclerView recyclerView2 = trackCropView.f165998e;
            if (recyclerView2 != null) {
                recyclerView2.post(trackCropView.f166015y);
                return;
            } else {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
        }
        trackCropView.f166009s = is4.a.b(trackCropView.getContext(), 40);
        if (trackCropView.f165998e == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        float height = (r2.getHeight() * 1.0f) / trackCropView.f166002i;
        RecyclerView recyclerView3 = trackCropView.f165998e;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        int width = recyclerView3.getWidth() - (trackCropView.f166009s * 2);
        trackCropView.f166010t = width;
        float f16 = (width * 1.0f) / trackCropView.f166005o;
        trackCropView.f166008r = f16;
        trackCropView.getClass();
        float f17 = ((int) (f16 * trackCropView.f166004n)) / (trackCropView.f166003m * height);
        LinkedList<c1> linkedList = this.f22916e;
        for (c1 c1Var : linkedList) {
            c1Var.f22832f = ((f17 / trackCropView.f166004n) * (c1Var.f22831e - c1Var.f22830d)) / c1Var.f22853n.f165556l.f296193h;
            c1Var.f();
        }
        c1 c1Var2 = trackCropView.f166011u;
        int i16 = trackCropView.f166009s;
        c1Var2.f22829c = i16;
        c1 c1Var3 = trackCropView.f166012v;
        c1Var3.f22829c = i16;
        float f18 = trackCropView.f166006p;
        float f19 = trackCropView.f166008r;
        int iMax = Math.max(0, Math.min((int) (f18 * f19), (int) ((trackCropView.f166007q * f19) - trackCropView.f166010t)));
        LinearLayoutManager linearLayoutManager = trackCropView.f165999f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(-iMax));
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/thumb/TrackCropView$setTrack$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/vlog/ui/thumb/TrackCropView$setTrack$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linkedList.add(0, c1Var2);
        linkedList.add(c1Var3);
        r rVar = trackCropView.f166000g;
        rVar.x(linkedList);
        rVar.notifyDataSetChanged();
        SliderSeekBar seekSlider = trackCropView.getSeekSlider();
        if (seekSlider != null) {
            RecyclerView recyclerView4 = trackCropView.f165998e;
            if (recyclerView4 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            int width2 = recyclerView4.getWidth();
            int i17 = trackCropView.f166009s;
            seekSlider.post(new i1(seekSlider, width2 - (i17 * 2), i17, (int) (1000 * trackCropView.f166008r)));
        }
        SliderSeekBar seekSlider2 = trackCropView.getSeekSlider();
        if (seekSlider2 != null) {
            seekSlider2.setCursorPos(0.0f);
        }
        SliderSeekBar seekSlider3 = trackCropView.getSeekSlider();
        if (seekSlider3 != null) {
            seekSlider3.post(new x0(trackCropView, iMax));
        }
    }
}
