package ab3;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes4.dex */
public final class i extends r {

    /* renamed from: e, reason: collision with root package name */
    public final e74.b f2160e;

    public i(e74.b videoLayoutRecycler) {
        o.g(videoLayoutRecycler, "videoLayoutRecycler");
        this.f2160e = videoLayoutRecycler;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c4l;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        j item = (j) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.f43475o70);
        FinderObject finderObject = item.f2163f.f400446f;
        if (finderObject != null && (objectDesc = finderObject.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) n0.X(media)) != null) {
            String str = finderMedia.getThumbUrl() + finderMedia.getThumb_url_token();
            wu0.f fVar = new wu0.f();
            fVar.f417280a = true;
            fVar.f417282c = true;
            fVar.f417294o = R.drawable.ccy;
            vu0.a.b().h(str, imageView, fVar.a());
        }
        FrameLayout frameLayout = (FrameLayout) holder.n(R.id.oy7);
        frameLayout.setVisibility(0);
        View viewN = holder.n(R.id.kwj);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/mv/model/preview/MvPreviewFinderVideoItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/preview/MvPreviewLiveItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/mv/model/preview/MvPreviewFinderVideoItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/preview/MvPreviewLiveItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setOnClickListener(new h(this, frameLayout, item, viewN));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
