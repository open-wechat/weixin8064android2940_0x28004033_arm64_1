package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R$\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\f\u0010\r\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherItemLoadHandle;", "", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "snsInfo", "Landroid/view/ViewGroup;", "layout", "Loh5/l;", "", "handle", "Ljava/util/ArrayList;", "Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle;", "Lkotlin/collections/ArrayList;", "handleList", "Ljava/util/ArrayList;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveOtherItemLoadHandle {
    public static final ImproveOtherItemLoadHandle INSTANCE = new ImproveOtherItemLoadHandle();
    private static final ArrayList<ImproveOtherTimelineItemHandle> handleList;

    static {
        ArrayList<ImproveOtherTimelineItemHandle> arrayList = new ArrayList<>();
        handleList = arrayList;
        arrayList.add(ImproveProductHandle.INSTANCE);
        arrayList.add(ImproveEmojiShareHandle.INSTANCE);
        arrayList.add(ImproveEmojiDesignerShareHandle.INSTANCE);
        arrayList.add(ImproveEcsShareHandle.INSTANCE);
        arrayList.add(ImproveEmotionListShareHandle.INSTANCE);
        arrayList.add(ImproveEmojiListShareHandle.INSTANCE);
        arrayList.add(ImproveEmotionSetShareHandle.INSTANCE);
        arrayList.add(ImproveObjectTvHandle.INSTANCE);
        arrayList.add(ImproveMallHandle.INSTANCE);
        arrayList.add(ImproveGeneralCardHandle.INSTANCE);
        arrayList.add(ImproveSinglePageHandle.INSTANCE);
        arrayList.add(ImproveWNNotePageHandle.INSTANCE);
        arrayList.add(ImproveFinderFeedHandle.INSTANCE);
        arrayList.add(ImproveFinderNativeDramaFeedHandle.INSTANCE);
        arrayList.add(ImproveFinderMemberHandle.INSTANCE);
        arrayList.add(ImproveFinderTopicHandle.INSTANCE);
        arrayList.add(ImproveFinderFollowTopicHandle.INSTANCE);
        arrayList.add(ImproveFinderColumnCardHandle.INSTANCE);
        arrayList.add(ImproveFinderLiveThemeHandle.INSTANCE);
        arrayList.add(ImproveFinderLiveHandle.INSTANCE);
        arrayList.add(ImproveFinderPurchaseHandle.INSTANCE);
        arrayList.add(ImproveFinderMegaVideoHandle.INSTANCE);
        arrayList.add(ImproveFinderPoiHandle.INSTANCE);
        arrayList.add(ImproveFinderMusicTopicHandle.INSTANCE);
        arrayList.add(ImproveFinderMusicAudioHandle.INSTANCE);
        arrayList.add(ImproveFinderTemplateHandle.INSTANCE);
        arrayList.add(ImproveLiteAppHandle.INSTANCE);
        arrayList.add(ImproveFinderAggreateHandle.INSTANCE);
        arrayList.add(ImproveObjectMusicHandle.INSTANCE);
        arrayList.add(ImproveObjectFeedHandle.INSTANCE);
        arrayList.add(ImproveObjectVideoHandle.INSTANCE);
        arrayList.add(ImproveGameShareCardHandle.INSTANCE);
        arrayList.add(ImproveTingMusicHandle.INSTANCE);
        arrayList.add(ImproveTingCategoryHandle.INSTANCE);
        arrayList.add(ImproveFinderPaidCollectionHandle.INSTANCE);
        arrayList.add(ImproveFinderCollectionHandle.INSTANCE);
    }

    private ImproveOtherItemLoadHandle() {
    }

    public final l handle(SnsInfo snsInfo, ViewGroup layout) {
        Object next;
        SnsMethodCalculate.markStartTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherItemLoadHandle");
        o.g(snsInfo, "snsInfo");
        o.g(layout, "layout");
        TimeLineObject timeLine = snsInfo.getTimeLine();
        o.f(timeLine, "getTimeLine(...)");
        int i16 = timeLine.ContentObj.f408747e;
        Iterator<T> it = handleList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ImproveOtherTimelineItemHandle) next).getContentStyle() == i16) {
                break;
            }
        }
        ImproveOtherTimelineItemHandle improveOtherTimelineItemHandle = (ImproveOtherTimelineItemHandle) next;
        if (improveOtherTimelineItemHandle == null) {
            improveOtherTimelineItemHandle = ImproveDefaultHandle.INSTANCE;
        }
        l lVarHandle = improveOtherTimelineItemHandle.handle(snsInfo, timeLine, layout);
        SnsMethodCalculate.markEndTimeMs("handle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherItemLoadHandle");
        return lVarHandle;
    }
}
