package c24;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.story.ui.album.StoryAlbumUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f19101d;

    /* renamed from: e */
    public final /* synthetic */ List f19102e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, List list) {
        super(0);
        this.f19101d = gVar;
        this.f19102e = list;
    }

    @Override // di5.a
    public Object invoke() {
        StoryAlbumUI storyAlbumUI = (StoryAlbumUI) this.f19101d.f19147d;
        storyAlbumUI.getClass();
        List datas = this.f19102e;
        kotlin.jvm.internal.o.g(datas, "datas");
        m2.j("MicroMsg.StoryAlbumUI", "onLoadFinish datas.size=" + datas.size(), null);
        h24.f fVar = storyAlbumUI.f161983g;
        if (fVar == null) {
            kotlin.jvm.internal.o.o("mStoryAlbumAdapter");
            throw null;
        }
        m2.j("MicroMsg.StoryAlbumAdapter", "updateDatas", null);
        ArrayList arrayList = fVar.f258545h;
        arrayList.clear();
        arrayList.addAll(datas);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            fVar.f258548n += ((h24.h) it.next()).f258552b.size();
        }
        if (!datas.isEmpty()) {
            arrayList.add(new h24.h(fVar.f258541d, new ArrayList()));
        }
        fVar.notifyDataSetChanged();
        if (datas.isEmpty()) {
            TextView textView = storyAlbumUI.f161981e;
            if (textView == null) {
                kotlin.jvm.internal.o.o("mStoryNoDataTv");
                throw null;
            }
            textView.setVisibility(0);
            RecyclerView recyclerView = storyAlbumUI.f161980d;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("mRecyclerView");
                throw null;
            }
            recyclerView.setVisibility(8);
        } else {
            TextView textView2 = storyAlbumUI.f161981e;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("mStoryNoDataTv");
                throw null;
            }
            textView2.setVisibility(8);
            RecyclerView recyclerView2 = storyAlbumUI.f161980d;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("mRecyclerView");
                throw null;
            }
            recyclerView2.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}
