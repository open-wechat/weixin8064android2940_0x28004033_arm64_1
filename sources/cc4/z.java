package cc4;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import qt2.g6;

/* loaded from: classes6.dex */
public final class z extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f22917d;

    /* renamed from: e, reason: collision with root package name */
    public final n0 f22918e;

    /* renamed from: f, reason: collision with root package name */
    public final String f22919f;

    /* renamed from: g, reason: collision with root package name */
    public int f22920g;

    public z(List segmentClipDataList, n0 onItemSelectedListener) {
        kotlin.jvm.internal.o.g(segmentClipDataList, "segmentClipDataList");
        kotlin.jvm.internal.o.g(onItemSelectedListener, "onItemSelectedListener");
        this.f22917d = segmentClipDataList;
        this.f22918e = onItemSelectedListener;
        this.f22919f = "MicroMsg.MediaThumb.Adapter";
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f22917d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        Integer num;
        Integer num2;
        String strR;
        b0 holder = (b0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z16 = i16 == this.f22920g;
        jb0.y segmentClipData = (jb0.y) this.f22917d.get(i16);
        kotlin.jvm.internal.o.g(segmentClipData, "segmentClipData");
        holder.getAdapterPosition();
        GalleryItem$MediaItem galleryItem$MediaItem = segmentClipData.f279027e;
        if (galleryItem$MediaItem != null) {
            y10.u0 u0Var = (y10.u0) bv4.n0.c(y10.u0.class);
            ImageView imageView = holder.f22846g;
            int type = galleryItem$MediaItem.getType();
            String strN = galleryItem$MediaItem.n();
            String str = galleryItem$MediaItem.f130043d;
            long j16 = galleryItem$MediaItem.f130047h;
            a0 a0Var = new a0(holder);
            num = 0;
            long j17 = galleryItem$MediaItem.f130048i;
            ((x10.i0) u0Var).getClass();
            g6.b(imageView, type, strN, str, j16, -1, a0Var, j17);
        } else {
            num = 0;
        }
        float f16 = holder.f22850n;
        View view = holder.f22847h;
        if (view != null) {
            view.setOutlineProvider(new t55.a(false, true, f16));
        }
        if (view != null) {
            view.setClipToOutline(true);
        }
        boolean z17 = galleryItem$MediaItem instanceof GalleryItem$VideoMediaItem;
        View view2 = holder.f22843d;
        if (z17) {
            View view3 = holder.f22847h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            Integer num3 = num;
            arrayList.add(num3);
            Collections.reverse(arrayList);
            num2 = num3;
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/thumb/MediaThumbViewHolder", "bind", "(Lcom/tencent/mm/feature/vlog/api/ISegmentClipService$SegmentClipData;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/vlog/ui/thumb/MediaThumbViewHolder", "bind", "(Lcom/tencent/mm/feature/vlog/api/ISegmentClipService$SegmentClipData;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            strR = is4.a.r(view2.getContext(), R.string.f46395ul);
            kotlin.jvm.internal.o.f(strR, "getString(...)");
        } else {
            num2 = num;
            View view4 = holder.f22847h;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/thumb/MediaThumbViewHolder", "bind", "(Lcom/tencent/mm/feature/vlog/api/ISegmentClipService$SegmentClipData;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/vlog/ui/thumb/MediaThumbViewHolder", "bind", "(Lcom/tencent/mm/feature/vlog/api/ISegmentClipService$SegmentClipData;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            strR = is4.a.r(view2.getContext(), R.string.f46382u8);
            kotlin.jvm.internal.o.f(strR, "getString(...)");
        }
        view2.setContentDescription(strR);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadii(new float[]{f16, f16, f16, f16, f16, f16, f16, f16});
        int i17 = holder.f22848i;
        if (i17 > 0) {
            gradientDrawable.setStroke(i17, holder.f22849m);
        }
        holder.f22845f.setBackground(gradientDrawable);
        if (z16) {
            View view5 = holder.f22845f;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(num2);
            Collections.reverse(arrayList3);
            ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/vlog/ui/thumb/MediaThumbViewHolder", "bind", "(Lcom/tencent/mm/feature/vlog/api/ISegmentClipService$SegmentClipData;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/vlog/ui/thumb/MediaThumbViewHolder", "bind", "(Lcom/tencent/mm/feature/vlog/api/ISegmentClipService$SegmentClipData;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view6 = holder.f22845f;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/vlog/ui/thumb/MediaThumbViewHolder", "bind", "(Lcom/tencent/mm/feature/vlog/api/ISegmentClipService$SegmentClipData;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/vlog/ui/thumb/MediaThumbViewHolder", "bind", "(Lcom/tencent/mm/feature/vlog/api/ISegmentClipService$SegmentClipData;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cjc, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        b0 b0Var = new b0(viewInflate);
        viewInflate.setOnClickListener(new y(this, b0Var));
        return b0Var;
    }
}
