package ab3;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.thumbplayer.view.recycler.MMRecyclerVideoLayout;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.vfs.r6;
import da3.i1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.n0;
import y64.v;

/* loaded from: classes9.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f2156d;

    /* renamed from: e */
    public final /* synthetic */ FrameLayout f2157e;

    /* renamed from: f */
    public final /* synthetic */ j f2158f;

    /* renamed from: g */
    public final /* synthetic */ View f2159g;

    public h(i iVar, FrameLayout frameLayout, j jVar, View view) {
        this.f2156d = iVar;
        this.f2157e = frameLayout;
        this.f2158f = jVar;
        this.f2159g = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        LinkedList<FinderMedia> media2;
        FinderMedia finderMedia2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/model/preview/MvPreviewFinderVideoItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e74.a aVarA = ((e74.f) this.f2156d.f2160e).a();
        FrameLayout frameLayout = this.f2157e;
        frameLayout.removeAllViews();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView((View) aVarA, layoutParams);
        FinderObject finderObject = this.f2158f.f2163f.f400446f;
        if (finderObject != null) {
            String mediaId = "video_" + finderObject.getId();
            o.g(mediaId, "mediaId");
            String strO = new r6(i1.f209471a.c(mediaId)).o();
            o.f(strO, "getAbsolutePath(...)");
            FinderObjectDesc objectDesc = finderObject.getObjectDesc();
            if (objectDesc != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) n0.X(media)) != null) {
                String url = finderMedia.getUrl();
                r64.a aVar = new r64.a(mediaId, strO, url == null ? "" : url, fi5.d.b(finderMedia.getWidth()), fi5.d.b(finderMedia.getHeight()));
                aVar.f342865a = 2;
                aVar.f342866b = "xV2";
                String url_token = finderMedia.getUrl_token();
                if (url_token == null) {
                    url_token = "";
                }
                aVar.f342867c = url_token;
                aVar.f342868d = finderMedia.getDecodeKey();
                String thumbUrl = finderMedia.getThumbUrl();
                if (thumbUrl == null) {
                    thumbUrl = "";
                }
                aVar.f342872h = thumbUrl;
                String thumb_url_token = finderMedia.getThumb_url_token();
                aVar.f342873i = thumb_url_token != null ? thumb_url_token : "";
                FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
                aVar.f342871g = ((objectDesc2 == null || (media2 = objectDesc2.getMedia()) == null || (finderMedia2 = (FinderMedia) n0.V(media2)) == null) ? 0L : finderMedia2.getVideoDuration()) * 1000;
                aVar.f342869e = false;
                aVar.f342881q = finderObject;
                MMRecyclerVideoLayout mMRecyclerVideoLayout = (MMRecyclerVideoLayout) aVarA;
                mMRecyclerVideoLayout.a();
                aVarA.setMediaInfo(aVar);
                mMRecyclerVideoLayout.b();
                v vVar = mMRecyclerVideoLayout.player;
                if (vVar != null) {
                    vVar.f432468k = true;
                }
                if (vVar != null) {
                    vVar.O();
                }
                aVarA.setLoop(true);
                aVarA.setMute(true);
            }
        }
        View view2 = this.f2159g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/mv/model/preview/MvPreviewFinderVideoItemConvert$onBindViewHolder$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/mv/model/preview/MvPreviewFinderVideoItemConvert$onBindViewHolder$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/mv/model/preview/MvPreviewFinderVideoItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
