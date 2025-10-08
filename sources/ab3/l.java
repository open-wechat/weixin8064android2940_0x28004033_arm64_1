package ab3;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import ft2.h1;
import ft2.p0;
import ft2.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import y10.j0;

/* loaded from: classes10.dex */
public final class l extends r {
    @Override // c75.r
    public int e() {
        return R.layout.c58;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        j item = (j) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.f43475o70);
        TextView textView = (TextView) holder.n(R.id.f40744d55);
        GalleryItem$MediaItem galleryItem$MediaItem = item.f2167m;
        if (i17 == 1) {
            j0 j0Var = (j0) n0.c(j0.class);
            o.d(imageView);
            int type = galleryItem$MediaItem != null ? galleryItem$MediaItem.getType() : 0;
            String strN = galleryItem$MediaItem != null ? galleryItem$MediaItem.n() : null;
            String str = strN == null ? "" : strN;
            String str2 = galleryItem$MediaItem != null ? galleryItem$MediaItem.f130043d : null;
            if (str2 == null) {
                str2 = "";
            }
            ((at2.i) j0Var).da(imageView, type, str, str2, galleryItem$MediaItem != null ? galleryItem$MediaItem.f130047h : 0L, galleryItem$MediaItem != null ? galleryItem$MediaItem.f130048i : 0L);
            textView.setVisibility(8);
        } else if (i17 == 2) {
            h1 h1Var = (h1) n0.c(h1.class);
            String strN2 = galleryItem$MediaItem != null ? galleryItem$MediaItem.n() : null;
            String str3 = galleryItem$MediaItem != null ? galleryItem$MediaItem.f130043d : null;
            long j16 = galleryItem$MediaItem != null ? galleryItem$MediaItem.f130047h : 0L;
            long j17 = galleryItem$MediaItem != null ? galleryItem$MediaItem.f130048i : 0L;
            ((q0) h1Var).getClass();
            Bitmap bitmapF = p0.g().f(strN2, str3, j16, null, j17);
            o.f(bitmapF, "getGalleryBitmapFromMemory(...)");
            if (bitmapF.isRecycled()) {
                imageView.setImageResource(R.drawable.ccy);
            } else {
                imageView.setImageBitmap(bitmapF);
            }
            if (galleryItem$MediaItem instanceof GalleryItem$VideoMediaItem) {
                o.e(galleryItem$MediaItem, "null cannot be cast to non-null type com.tencent.mm.plugin.gallery.model.GalleryItem.VideoMediaItem");
                textView.setText(n(((GalleryItem$VideoMediaItem) galleryItem$MediaItem).f130059w / 1000));
                textView.setVisibility(0);
            }
        } else if (i17 == 3 && (finderObject = item.f2163f.f400446f) != null && (objectDesc = finderObject.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null) {
            String str4 = finderMedia.getThumbUrl() + finderMedia.getThumb_url_token();
            wu0.f fVar = new wu0.f();
            fVar.f417280a = true;
            fVar.f417282c = true;
            fVar.f417294o = R.drawable.ccy;
            vu0.a.b().h(str4, imageView, fVar.a());
            textView.setText(n(finderMedia.getVideoDuration()));
            textView.setVisibility(0);
        }
        if (item.f2166i) {
            View viewN = holder.n(R.id.mib);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/mv/model/preview/MvPreviewSelectedItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/preview/MvPreviewLiveItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/mv/model/preview/MvPreviewSelectedItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/preview/MvPreviewLiveItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN2 = holder.n(R.id.mib);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/mv/model/preview/MvPreviewSelectedItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/preview/MvPreviewLiveItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/mv/model/preview/MvPreviewSelectedItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/preview/MvPreviewLiveItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }

    public final String n(int i16) {
        String strValueOf = String.valueOf(i16 % 60);
        if (strValueOf.length() < 2) {
            strValueOf = "0".concat(strValueOf);
        }
        return (i16 / 60) + ':' + strValueOf;
    }
}
