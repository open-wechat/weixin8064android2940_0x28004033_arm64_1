package j24;

import com.tencent.mm.plugin.story.ui.view.StoryMsgListView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryItemView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276257d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(StoryGalleryView storyGalleryView) {
        super(2);
        this.f276257d = storyGalleryView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        List arrayList;
        androidx.recyclerview.widget.c2 adapter;
        List arrayList2;
        androidx.recyclerview.widget.c2 adapter2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        StoryGalleryItemView storyGalleryItemView = this.f276257d.f162200n;
        if (storyGalleryItemView != null && s14.f.f351463b.f()) {
            StoryMsgView storyMsgView = storyGalleryItemView.msgView;
            if (!zBooleanValue) {
                storyMsgView.getClass();
            } else if (x8.B0(jLongValue, storyMsgView.f162137w)) {
                ArrayList arrayList3 = storyMsgView.f162130p;
                if (!arrayList3.isEmpty()) {
                    if (storyMsgView.f162132r) {
                        StoryMsgListView storyMsgListView = (StoryMsgListView) arrayList3.get(1);
                        z14.a aVar = storyMsgView.f162131q;
                        if (aVar == null || (arrayList2 = aVar.f441062h) == null) {
                            arrayList2 = new ArrayList();
                        }
                        storyMsgListView.getClass();
                        if (storyMsgListView.f162115f == 1 && (adapter2 = storyMsgListView.f162113d.getAdapter()) != null) {
                            ((g24.w) adapter2).v(storyMsgListView.a(arrayList2));
                        }
                    } else {
                        StoryMsgListView storyMsgListView2 = (StoryMsgListView) arrayList3.get(0);
                        z14.a aVar2 = storyMsgView.f162131q;
                        if (aVar2 == null || (arrayList = aVar2.f441062h) == null) {
                            arrayList = new ArrayList();
                        }
                        storyMsgListView2.getClass();
                        if (storyMsgListView2.f162115f == 1 && (adapter = storyMsgListView2.f162113d.getAdapter()) != null) {
                            ((g24.w) adapter).v(storyMsgListView2.a(arrayList));
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
