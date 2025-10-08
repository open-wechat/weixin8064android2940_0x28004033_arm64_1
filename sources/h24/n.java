package h24;

import android.content.Intent;
import com.tencent.mm.plugin.story.ui.StoryBrowseUI;
import com.tencent.mm.plugin.story.ui.album.StoryAlbumUI;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class n extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryAlbumUI f258561d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(StoryAlbumUI storyAlbumUI) {
        super(1);
        this.f258561d = storyAlbumUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e24.h storyHistoryInfo = (e24.h) obj;
        kotlin.jvm.internal.o.g(storyHistoryInfo, "storyHistoryInfo");
        StoryAlbumUI storyAlbumUI = this.f258561d;
        f fVar = storyAlbumUI.f161983g;
        if (fVar == null) {
            kotlin.jvm.internal.o.o("mStoryAlbumAdapter");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = fVar.f258545h;
        int size = arrayList2.size();
        for (int i16 = 0; i16 < size; i16++) {
            Iterator it = ((h) arrayList2.get(i16)).f258552b.iterator();
            while (it.hasNext()) {
                arrayList.add(((e24.h) it.next()).field_date);
            }
        }
        f fVar2 = storyAlbumUI.f161983g;
        if (fVar2 == null) {
            kotlin.jvm.internal.o.o("mStoryAlbumAdapter");
            throw null;
        }
        e24.j storyInfo = storyHistoryInfo.f218047p;
        kotlin.jvm.internal.o.g(storyInfo, "storyInfo");
        ArrayList arrayList3 = fVar2.f258545h;
        int size2 = arrayList3.size();
        int i17 = 0;
        loop2: for (int i18 = 0; i18 < size2; i18++) {
            Iterator it5 = ((h) arrayList3.get(i18)).f258552b.iterator();
            while (it5.hasNext()) {
                if (((int) ((e24.h) it5.next()).f218047p.systemRowid) == ((int) storyInfo.systemRowid)) {
                    break loop2;
                }
                i17++;
            }
        }
        int i19 = StoryAlbumUI.f161979m;
        m2.j("MicroMsg.StoryAlbumUI", "onClickItem position=" + i17 + ", localId=" + ((int) storyHistoryInfo.f218047p.systemRowid) + ", storyId=" + storyHistoryInfo.f218047p.field_storyID + ", date=" + storyHistoryInfo.field_date + ", count=" + storyHistoryInfo.field_count, null);
        Intent intent = new Intent(storyAlbumUI.getActivity(), (Class<?>) StoryBrowseUI.class);
        intent.putExtra(d4.COL_USERNAME, storyAlbumUI.f161985i);
        intent.putExtra("user_date_list", arrayList);
        intent.putExtra("v_position", i17);
        storyAlbumUI.startActivityForResult(intent, 1);
        d24.d.f207630d.f57998e = 2L;
        return f0.f319900a;
    }
}
