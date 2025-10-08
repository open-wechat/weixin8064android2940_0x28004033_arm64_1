package tp0;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import fj0.e;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import lo0.i;

/* loaded from: classes6.dex */
public final class b extends ro0.c {

    /* renamed from: d, reason: collision with root package name */
    public final View f366448d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f366449e;

    /* renamed from: f, reason: collision with root package name */
    public final ProgressBar f366450f;

    /* renamed from: g, reason: collision with root package name */
    public final View f366451g;

    /* renamed from: h, reason: collision with root package name */
    public final View f366452h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f366453i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, View view) {
        super(view);
        o.g(view, "view");
        this.f366453i = cVar;
        this.f366448d = view;
        this.f366449e = (ImageView) view.findViewById(R.id.q7v);
        this.f366450f = (ProgressBar) view.findViewById(R.id.d3u);
        this.f366451g = view.findViewById(R.id.q4i);
        this.f366452h = view.findViewById(R.id.f43084qa1);
    }

    @Override // ro0.c
    public void h(Object obj, int i16) {
        vp0.a data = (vp0.a) obj;
        o.g(data, "data");
        fj0.a aVar = e.f229622b;
        String str = data.f385285a.f29677e;
        o.f(str, "getPreviewImageURL(...)");
        ImageView ivStickerFancyText = this.f366449e;
        o.f(ivStickerFancyText, "ivStickerFancyText");
        c cVar = this.f366453i;
        aVar.c(str, ivStickerFancyText, cVar.f366455i);
        i iVar = i.f298886e;
        i iVar2 = data.f385286b;
        ProgressBar progressBar = this.f366450f;
        if (iVar2 == iVar) {
            progressBar.setVisibility(0);
            View view = this.f366451g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/adapter/StickerStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/models/StickerData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/adapter/StickerStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/models/StickerData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            progressBar.setVisibility(8);
            View view2 = this.f366451g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/adapter/StickerStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/models/StickerData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/adapter/StickerStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/models/StickerData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (cVar.f366454h && data.f385287c) {
            View view3 = this.f366452h;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/adapter/StickerStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/models/StickerData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/adapter/StickerStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/models/StickerData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view4 = this.f366452h;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/adapter/StickerStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/models/StickerData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/adapter/StickerStyleAdapter$Holder", "bind", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/models/StickerData;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
