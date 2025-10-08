package com.tencent.mm.plugin.finder.feed.model;

import android.content.Intent;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderLiveUninterestedEvent;
import com.tencent.mm.autogen.events.FinderPostRefFeedCommentEvent;
import com.tencent.mm.autogen.events.MemberStatusEvent;
import com.tencent.mm.autogen.events.OnExitFinderFullscreenEvent;
import com.tencent.mm.plugin.finder.activity.uic.FinderTopicContentUIC$FinderHottestFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.event.IListener;
import dl.om;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONObject;
import wq4.al2;
import wq4.fw2;
import wq4.i52;
import wq4.zd2;

@Metadata(d1 = {"\u0000\u00aa\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0006QTWZ]`\b&\u0018\u0000 f2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002fgJ\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0016\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016J\u0016\u0010\u0010\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014J\u0016\u0010\u0011\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0016\u0010\u0015\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\"H\u0016J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0018\u0010&\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0019H\u0016J\u0018\u0010'\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0019H\u0016J\u0018\u0010)\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010(\u001a\u00020\tH\u0016J\u0010\u0010*\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0010\u0010+\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001cH\u0016J\u000e\u0010,\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010/\u001a\u00020\"2\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u0019J\u001a\u00101\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u00100\u001a\u00020\tH\u0016J\u0010\u00101\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0012\u00102\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0004J\u0018\u00103\u001a\u00020\"2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0019H\u0016J\u0010\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020\"H\u0016J \u00108\u001a\u00020\"2\u0006\u00106\u001a\u00020\u00022\u0006\u00107\u001a\u00020\"2\u0006\u0010.\u001a\u00020\u0019H\u0016J\u001e\u0010;\u001a\u00020\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0002092\u0006\u00107\u001a\u00020\"H\u0016J\u0018\u0010<\u001a\u00020\u00062\u0006\u00107\u001a\u00020\"2\u0006\u00106\u001a\u00020\u0002H\u0016J\u0018\u0010>\u001a\u00020\"2\u0006\u0010=\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0019H\u0016J\u000e\u0010?\u001a\b\u0012\u0004\u0012\u00020\"09H\u0016J\u0012\u0010B\u001a\u00020\u00062\b\u0010A\u001a\u0004\u0018\u00010@H\u0016J\u000e\u0010D\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\"J\u001c\u0010D\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\"2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\"09J\u000e\u0010F\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\"J\u000e\u0010G\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\"J\u000e\u0010H\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\"J\u000e\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020IJ\b\u0010M\u001a\u00020\u0019H\u0016R\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00040N8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010U\u001a\u00020T8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bd\u0010e\u00a8\u0006h"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lsf2/j5;", "Lim2/u0;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$IFetchDoneListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "registerFetchDoneListener", "unregisterFetchDoneListener", "", "feedId", gl.d4.COL_LOCALID, "onDeleteFeed", "Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "response", "notifyFetchDone", "onFetchRefreshDone", "onFetchInsertedDone", "Lorg/json/JSONObject;", "udfKv", "addUdfKv", "onFetchLoadMoreDone", "Lcom/tencent/mm/autogen/events/FeedUpdateEvent;", "event", "onFeedUpdateEventCallback", "", "interceptMvPostStart", "interceptMvFeed", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "feedObj", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "transformFinderObj", "item", "transformToMusicData", "", "supportMemberFeedType", "onPostStart", "isOk", "onPostErr", "onPostNotify", "svrID", "onPostOk", "onPostFakeOk", "onMvPostStart", "updateProgressByLocalId", "newFeed", "notify", "updateByLocalId", "svrId", "updateItem", "getItem", "remove", "afterIndex", "removeAll", "feed", oa.b.INDEX, "insert", "", "feeds", "insertAll", "addRvFeed", "feedLocalId", "removeByLocalId", "colletExtraPageName", "Lwq4/i52;", "tabInfo", "requestLoadMore", "key", "startObserveFrom", "opList", "stopObserveFrom", "startSyncDataTo", "stopSyncDataTo", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Landroid/content/Intent;", "createIntentWithCache", "ifDelLiveFeed", "", "fetchDoneListeners", "Ljava/util/Set;", "com/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$feedDeleteListener$1", "feedDeleteListener", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$feedDeleteListener$1;", "com/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$memberStatusListener$1", "memberStatusListener", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$memberStatusListener$1;", "com/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$postRefFeedCommentEvent$1", "postRefFeedCommentEvent", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$postRefFeedCommentEvent$1;", "com/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$onExitListener$1", "onExitListener", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$onExitListener$1;", "com/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$liveUninterestedListener$1", "liveUninterestedListener", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$liveUninterestedListener$1;", "com/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$feedChangeListener$1", "feedChangeListener", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$feedChangeListener$1;", "Lcom/tencent/mm/plugin/finder/feed/model/l1;", "syncToGroup", "Lcom/tencent/mm/plugin/finder/feed/model/l1;", "Companion", "IFetchDoneListener", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class BaseFinderFeedLoader extends BaseFeedLoader<sf2.j5> implements im2.u0 {
    private static final HashMap<Integer, l1> loaderGroupMap = new HashMap<>();
    private byte _hellAccFlag_;
    private final BaseFinderFeedLoader$feedChangeListener$1 feedChangeListener;
    private final BaseFinderFeedLoader$feedDeleteListener$1 feedDeleteListener;
    private final Set<IFetchDoneListener> fetchDoneListeners;
    private final BaseFinderFeedLoader$liveUninterestedListener$1 liveUninterestedListener;
    private final BaseFinderFeedLoader$memberStatusListener$1 memberStatusListener;
    private final BaseFinderFeedLoader$onExitListener$1 onExitListener;
    private final BaseFinderFeedLoader$postRefFeedCommentEvent$1 postRefFeedCommentEvent;
    private l1 syncToGroup;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&\u00a8\u0006\u0007\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader$IFetchDoneListener;", "", "Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "Lsf2/j5;", "response", "Loh5/f0;", "onFetchDone", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public interface IFetchDoneListener {
        void onFetchDone(IResponse<sf2.j5> iResponse);
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$updateProgressByLocalId$1 */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements di5.a {
        final /* synthetic */ long $localId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j16) {
            super(0);
            this.$localId = j16;
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m109invoke();
            return oh5.f0.f319900a;
        }

        /* renamed from: invoke */
        public final void m109invoke() {
            AbstractCollection dataList = BaseFinderFeedLoader.this.getDataList();
            long j16 = this.$localId;
            BaseFinderFeedLoader baseFinderFeedLoader = BaseFinderFeedLoader.this;
            int i16 = 0;
            for (Object obj : dataList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                sf2.j5 j5Var = (sf2.j5) obj;
                if (j5Var instanceof BaseFinderFeed) {
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                    if (baseFinderFeed.getFeedObject().getLocalId() == j16 && (!baseFinderFeed.getFeedObject().isMemberFeed() || (baseFinderFeedLoader.supportMemberFeedType() & baseFinderFeed.getFeedObject().getLocalMemberFeedType()) != 0)) {
                        FinderItem finderItemF = dl2.t.f214868a.f(j16);
                        if (finderItemF != null) {
                            AbstractList dataList2 = baseFinderFeedLoader.getDataList();
                            BaseFinderFeed baseFinderFeedTransformFinderObj = baseFinderFeedLoader.transformFinderObj(finderItemF);
                            baseFinderFeedLoader.b(baseFinderFeed, baseFinderFeedTransformFinderObj);
                            dataList2.set(i16, baseFinderFeedTransformFinderObj);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j(baseFinderFeedLoader.getF113903f(), "updateProgressByLoalId " + baseFinderFeed.getFeedObject().getLocalId(), null);
                        baseFinderFeedLoader.getDispatcher().c(i16, 1, new oh5.l(2, 1));
                    }
                }
                i16 = i17;
            }
        }
    }

    public BaseFinderFeedLoader() {
        this(null, 1, null);
    }

    public static final void access$updateCommentRecommend(BaseFinderFeedLoader baseFinderFeedLoader, BaseFinderFeed baseFinderFeed, long j16, boolean z16) {
        LinkedList list;
        baseFinderFeedLoader.getClass();
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        fw2 fw2Var = object_extend != null ? (fw2) object_extend.getCustom(43) : null;
        if (fw2Var != null && (list = fw2Var.getList(3)) != null) {
            ah0.v.c0(list, new BaseFinderFeedLoader$updateCommentRecommend$1(j16));
        }
        if (z16) {
            return;
        }
        if (fw2Var == null) {
            fw2Var = new fw2();
        }
        if (fw2Var.getList(3) == null) {
            fw2Var.set(3, new LinkedList());
        }
        LinkedList list2 = fw2Var.getList(3);
        if (list2 != null) {
            list2.add(0, Long.valueOf(j16));
        }
    }

    public static final void access$updateFinderPageItem(BaseFinderFeedLoader baseFinderFeedLoader, BaseFinderFeed baseFinderFeed) {
        baseFinderFeedLoader.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(baseFinderFeedLoader.getPageName()));
        arrayList.addAll(baseFinderFeedLoader.colletExtraPageName());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue >= 0) {
                cl2.e0.f24667a.m(baseFinderFeed.getItemId(), iIntValue, baseFinderFeed.getFeedObject().getFeedObject());
            }
        }
    }

    public void addRvFeed(int i16, sf2.j5 feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        getDataList().add(i16, feed);
    }

    public void addUdfKv(JSONObject udfKv) {
        kotlin.jvm.internal.o.g(udfKv, "udfKv");
    }

    public final void b(BaseFinderFeed baseFinderFeed, BaseFinderFeed baseFinderFeed2) {
        baseFinderFeed2.D1(baseFinderFeed.getShowLikeTips());
        baseFinderFeed2.F1(baseFinderFeed.getShowShareSns());
        baseFinderFeed2.getFeedObject().setProfileTabIndex(baseFinderFeed.getFeedObject().getProfileTabIndex());
        if (baseFinderFeed2.getFeedObject().getProfileTabScene() == 0) {
            baseFinderFeed2.getFeedObject().setProfileTabScene(baseFinderFeed.getFeedObject().getProfileTabScene());
        }
    }

    public List<Integer> colletExtraPageName() {
        return new ArrayList();
    }

    public final Intent createIntentWithCache(LinearLayoutManager layoutManager) {
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        Intent intent = new Intent();
        List dataListJustForAdapter = getDataListJustForAdapter();
        int initPos = getInitPos();
        int iW = layoutManager.w();
        int iY = layoutManager.y();
        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "fixRVPos posStart:" + iW + ", posEnd " + iY + ", initPos:" + initPos, null);
        BaseFeedLoader.saveCacheToIntent$default(this, intent, dataListJustForAdapter, getLastBuffer(), iW <= initPos && initPos <= iY ? -1 : iW, null, 16, null);
        return intent;
    }

    public final sf2.j5 getItem(long feedId) {
        Iterator it = getDataList().iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((sf2.j5) it.next()).getItemId() == feedId) {
                break;
            }
            i16++;
        }
        if (i16 == -1 || i16 >= getDataList().size()) {
            return null;
        }
        return (sf2.j5) getDataList().get(i16);
    }

    public int getPageName() {
        return -1;
    }

    public boolean ifDelLiveFeed() {
        return true;
    }

    public int insert(sf2.j5 feed, int i16, boolean notify) {
        kotlin.jvm.internal.o.g(feed, "feed");
        int iIndexOf = getDataList().indexOf(feed);
        if (iIndexOf == i16) {
            return i16;
        }
        if (iIndexOf >= 0) {
            getDataList().remove(feed);
        }
        if (i16 >= 0) {
            addRvFeed(i16, feed);
            if (notify) {
                getDispatcher().d(i16, 1);
            }
        }
        return i16;
    }

    public void insertAll(List<? extends sf2.j5> feeds, int i16) {
        kotlin.jvm.internal.o.g(feeds, "feeds");
        if (i16 >= 0) {
            getDataList().addAll(i16, feeds);
            getDispatcher().d(i16, feeds.size());
        }
    }

    public boolean interceptMvFeed() {
        return false;
    }

    public boolean interceptMvPostStart() {
        return true;
    }

    public boolean interceptPostStart() {
        return this instanceof FinderTopicContentUIC$FinderHottestFeedLoader;
    }

    public boolean isObservePostEvent() {
        return this instanceof FinderMemberAllFeedLoader;
    }

    public void notifyFetchDone(IResponse<sf2.j5> response) {
        kotlin.jvm.internal.o.g(response, "response");
        Iterator<T> it = this.fetchDoneListeners.iterator();
        while (it.hasNext()) {
            ((IFetchDoneListener) it.next()).onFetchDone(response);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onAlive() {
        super.onAlive();
        if (isObservePostEvent()) {
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
            im2.e0.f270956a.a(this);
        }
        alive();
        alive();
        alive();
        alive();
        alive();
        com.tencent.mm.plugin.finder.assist.o2 o2Var = com.tencent.mm.plugin.finder.assist.o2.f96953a;
        al2 contextObj = getContextObj();
        int integer = contextObj != null ? contextObj.getInteger(5) : 0;
        RandomAccess list = getDataList();
        kotlin.jvm.internal.o.g(list, "list");
        if (integer > 0 && (integer == 18 || integer == 17 || integer == 25 || integer == 20)) {
            com.tencent.mm.plugin.finder.assist.o2.f96954b.put(Integer.valueOf(integer), list);
        }
        alive();
    }

    public void onDataChanged() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        if (isObservePostEvent()) {
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
            im2.e0.f270956a.r(this);
        }
        dead();
        dead();
        dead();
        dead();
        dead();
        dead();
    }

    public void onDeleteFeed(long j16, long j17) {
        if (j16 != 0) {
            remove(j16, true);
        } else {
            removeByLocalId(j17, true);
        }
    }

    public void onFeedUpdateEventCallback(FeedUpdateEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(response);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", this, array);
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        l1 l1Var = this.syncToGroup;
        if (l1Var != null) {
            for (Map.Entry entry : l1Var.f102265b.entrySet()) {
                BaseFinderFeedLoader baseFinderFeedLoader = (BaseFinderFeedLoader) entry.getKey();
                List list = ((k1) entry.getValue()).f102235a;
                if (!(1000 == response.getPullType())) {
                    if (!(-1 == response.getPullType())) {
                        if (1 == response.getPullType() || response.getPullType() == 0 || 4 == response.getPullType() || 3 == response.getPullType() || 10 == response.getPullType() || 9 == response.getPullType() || 11 == response.getPullType() || 12 == response.getPullType() || 14 == response.getPullType() || 15 == response.getPullType() || 18 == response.getPullType()) {
                            if (list.contains(1)) {
                                baseFinderFeedLoader.onFetchDone(response);
                            }
                        } else if (list.contains(3)) {
                            baseFinderFeedLoader.onFetchDone(response);
                        }
                    } else if (list.contains(2)) {
                        baseFinderFeedLoader.onFetchDone(response);
                    }
                } else if (list.contains(0)) {
                    baseFinderFeedLoader.onFetchDone(response);
                }
            }
        }
        List incrementList = response.getIncrementList();
        if (incrementList != null) {
            Iterator it = ph5.j0.G(incrementList, BaseFinderFeed.class).iterator();
            while (it.hasNext()) {
                addUdfKv(((BaseFinderFeed) it.next()).getUdfKv());
            }
        }
        notifyFetchDone(response);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchInitDone(IResponse initResponse) {
        kotlin.jvm.internal.o.g(initResponse, "initResponse");
        super.onFetchInitDone(initResponse);
        List incrementList = initResponse.getIncrementList();
        if (incrementList != null) {
            List listG = ph5.j0.G(incrementList, BaseFinderFeed.class);
            ArrayList arrayList = new ArrayList(ph5.d0.q(listG, 10));
            Iterator it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseFinderFeed) it.next()).getFeedObject());
            }
            t42.n2.f361110b.a().a(arrayList);
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            y42.i0 i0Var = (y42.i0) c1VarA;
            al2 contextObj = getContextObj();
            y42.i0.Q3(i0Var, arrayList, contextObj != null ? contextObj.getInteger(5) : 0, getContextObj(), 0, null, 24, null);
        }
        List incrementList2 = initResponse.getIncrementList();
        if (incrementList2 != null) {
            Iterator it5 = ph5.j0.G(incrementList2, BaseFinderFeed.class).iterator();
            while (it5.hasNext()) {
                addUdfKv(((BaseFinderFeed) it5.next()).getUdfKv());
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchInsertedDone(IResponse<sf2.j5> response) {
        kotlin.jvm.internal.o.g(response, "response");
        Collection incrementList = response.getIncrementList();
        if (incrementList != null) {
            List listG = ph5.j0.G(incrementList, BaseFinderFeed.class);
            ArrayList arrayList = new ArrayList(ph5.d0.q(listG, 10));
            Iterator it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseFinderFeed) it.next()).getFeedObject());
            }
            t42.n2.f361110b.a().a(arrayList);
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            y42.i0 i0Var = (y42.i0) c1VarA;
            al2 contextObj = getContextObj();
            y42.i0.Q3(i0Var, arrayList, contextObj != null ? contextObj.getInteger(5) : 0, getContextObj(), 0, null, 24, null);
        }
        Collection incrementList2 = response.getIncrementList();
        if (incrementList2 != null) {
            Iterator it5 = ph5.j0.G(incrementList2, BaseFinderFeed.class).iterator();
            while (it5.hasNext()) {
                addUdfKv(((BaseFinderFeed) it5.next()).getUdfKv());
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchLoadMoreDone(IResponse<sf2.j5> response) {
        kotlin.jvm.internal.o.g(response, "response");
        Collection incrementList = response.getIncrementList();
        if (incrementList != null) {
            List listG = ph5.j0.G(incrementList, BaseFinderFeed.class);
            ArrayList arrayList = new ArrayList(ph5.d0.q(listG, 10));
            Iterator it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseFinderFeed) it.next()).getFeedObject());
            }
            t42.n2.f361110b.a().a(arrayList);
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            y42.i0 i0Var = (y42.i0) c1VarA;
            al2 contextObj = getContextObj();
            y42.i0.Q3(i0Var, arrayList, contextObj != null ? contextObj.getInteger(5) : 0, getContextObj(), 0, response.getAsyncLoadInfoBuffer(), 8, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchRefreshDone(IResponse<sf2.j5> response) {
        kotlin.jvm.internal.o.g(response, "response");
        Collection incrementList = response.getIncrementList();
        if (incrementList != null) {
            List listG = ph5.j0.G(incrementList, BaseFinderFeed.class);
            ArrayList arrayList = new ArrayList(ph5.d0.q(listG, 10));
            Iterator it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseFinderFeed) it.next()).getFeedObject());
            }
            t42.n2.f361110b.a().a(arrayList);
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            y42.i0 i0Var = (y42.i0) c1VarA;
            al2 contextObj = getContextObj();
            y42.i0.Q3(i0Var, arrayList, contextObj != null ? contextObj.getInteger(5) : 0, getContextObj(), 0, null, 24, null);
        }
    }

    public void onMvPostStart(FinderItem item) {
        kotlin.jvm.internal.o.g(item, "item");
    }

    @Override // im2.u0
    public void onPostErr(long j16, boolean z16) {
        updateItem(j16);
    }

    @Override // im2.u0
    public void onPostFakeOk(long j16) {
        updateItem(j16);
    }

    @Override // im2.u0
    public void onPostNotify(long j16, boolean z16) {
        updateItem(j16);
    }

    @Override // im2.u0
    public void onPostOk(long j16, long j17) {
        int i16;
        BaseFinderFeed baseFinderFeedUpdateItem = updateItem(j16, j17);
        if (baseFinderFeedUpdateItem != null) {
            baseFinderFeedUpdateItem.X0(true);
        }
        ap.i iVar = (ap.i) bv4.n0.c(ap.i.class);
        al2 contextObj = getContextObj();
        int i17 = 0;
        FinderItem finderItemDa = iVar.da(j17, contextObj != null ? contextObj.getInteger(5) : 0);
        if (finderItemDa != null && finderItemDa.showRedPacketBubble()) {
            i16 = 1;
        } else {
            i16 = finderItemDa != null && finderItemDa.showEmotionBubble() ? 2 : 0;
        }
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "[notifyShowTipsBubble] unknown type", null);
            return;
        }
        if (finderItemDa != null && finderItemDa.isMemberFeed()) {
            if ((finderItemDa.getLocalMemberFeedType() & supportMemberFeedType()) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "[notifyShowTipsBubble] ignore member feed", null);
                return;
            }
        }
        Iterator it = getDataList().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.j5 j5Var = (sf2.j5) next;
            if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getLocalId() == j16) {
                getDispatcher().c(i17, 1, new oh5.l(43, Integer.valueOf(i16)));
                return;
            }
            i17 = i18;
        }
    }

    public BaseFinderFeed onPostStart(long j16, boolean z16) {
        onDataChanged();
        if (interceptPostStart()) {
            com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "interceptPostStart localId " + j16, null);
            return null;
        }
        FinderItem finderItemF = dl2.t.f214868a.f(j16);
        if (((finderItemF != null && finderItemF.isMemberFeed()) && (supportMemberFeedType() & finderItemF.getLocalMemberFeedType()) == 0) || finderItemF == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        BaseFinderFeed baseFinderFeedTransformFinderObj = transformFinderObj(finderItemF);
        if (baseFinderFeedTransformFinderObj.getFeedObject().isMvFeed() && interceptMvPostStart()) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "onPostStart localId " + j16 + " feed " + baseFinderFeedTransformFinderObj, null);
        baseFinderFeedTransformFinderObj.D1(j42.r.b() ^ true);
        baseFinderFeedTransformFinderObj.F1(z16);
        if ((ph5.n0.X(getDataList()) instanceof sf2.g1) || (ph5.n0.X(getDataList()) instanceof kf2.d)) {
            ah0.v.V(new BaseFinderFeedLoader$onPostStart$1$1$1(this, baseFinderFeedTransformFinderObj));
        } else {
            arrayList.add(baseFinderFeedTransformFinderObj);
            com.tencent.mm.plugin.finder.feed.model.internal.a0.mergeDataAndNotify$default(getMerger(), 2, arrayList, true, null, 8, null);
        }
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        y42.i0 i0Var = (y42.i0) c1VarA;
        List listC = ph5.b0.c(finderItemF);
        al2 contextObj = getContextObj();
        y42.i0.Q3(i0Var, listC, contextObj != null ? contextObj.getInteger(5) : 0, getContextObj(), 0, null, 24, null);
        return baseFinderFeedTransformFinderObj;
    }

    public final void registerFetchDoneListener(IFetchDoneListener listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.fetchDoneListeners.add(listener);
    }

    public int remove(long feedId, boolean notify) {
        Iterator it = getDataList().iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((sf2.j5) it.next()).getItemId() == feedId) {
                break;
            }
            i16++;
        }
        if (i16 != -1) {
            Object objRemove = getDataList().remove(i16);
            kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
            if (notify) {
                getDispatcher().e(i16, 1);
                onDataChanged();
            }
        }
        return i16;
    }

    public void removeAll(int i16) {
        int size = getDataList().size();
        if (i16 == -1 || i16 > size) {
            return;
        }
        LinkedList linkedList = new LinkedList(getDataList().subList(0, i16));
        getDataList().clear();
        getDataList().addAll(linkedList);
        int size2 = size - linkedList.size();
        if (size2 > 0) {
            getDispatcher().e(i16, size2);
            onDataChanged();
        }
    }

    public int removeByLocalId(long feedLocalId, boolean notify) {
        Iterator it = getDataList().iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            sf2.j5 j5Var = (sf2.j5) it.next();
            if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getLocalId() == feedLocalId) {
                break;
            }
            i16++;
        }
        if (i16 != -1) {
            Object objRemove = getDataList().remove(i16);
            kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
            if (notify) {
                getDispatcher().e(i16, 1);
            }
        }
        return i16;
    }

    public void requestLoadMore(i52 i52Var) {
    }

    public final void startObserveFrom(int i16) {
        HashMap<Integer, l1> map = loaderGroupMap;
        Integer numValueOf = Integer.valueOf(i16);
        l1 l1Var = map.get(numValueOf);
        if (l1Var == null) {
            l1Var = new l1(i16);
            map.put(numValueOf, l1Var);
        }
        l1Var.f102265b.put(this, new k1(this, ph5.c0.i(0, 2, 3, 1)));
    }

    public final void startSyncDataTo(int i16) {
        HashMap<Integer, l1> map = loaderGroupMap;
        Integer numValueOf = Integer.valueOf(i16);
        l1 l1Var = map.get(numValueOf);
        if (l1Var == null) {
            l1Var = new l1(i16);
            map.put(numValueOf, l1Var);
        }
        this.syncToGroup = l1Var;
    }

    public final void stopObserveFrom(int i16) {
        HashMap<Integer, l1> map = loaderGroupMap;
        Integer numValueOf = Integer.valueOf(i16);
        l1 l1Var = map.get(numValueOf);
        if (l1Var == null) {
            l1Var = new l1(i16);
            map.put(numValueOf, l1Var);
        }
        l1Var.f102265b.remove(this);
    }

    public final void stopSyncDataTo(int i16) {
        l1 l1Var = this.syncToGroup;
        boolean z16 = false;
        if (l1Var != null && l1Var.f102264a == i16) {
            z16 = true;
        }
        if (z16) {
            this.syncToGroup = null;
        }
    }

    public int supportMemberFeedType() {
        return 0;
    }

    public BaseFinderFeed transformFinderObj(FinderItem feedObj) {
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        return dl2.t.f214868a.p(feedObj);
    }

    public BaseFinderFeed transformToMusicData(FinderItem item) {
        kotlin.jvm.internal.o.g(item, "item");
        return transformFinderObj(item);
    }

    public final void unregisterFetchDoneListener(IFetchDoneListener listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.fetchDoneListeners.remove(listener);
    }

    public final int updateByLocalId(BaseFinderFeed newFeed, boolean notify) {
        kotlin.jvm.internal.o.g(newFeed, "newFeed");
        if (newFeed.getFeedObject().getLocalId() <= 0) {
            return -1;
        }
        int i16 = 0;
        for (Object obj : getDataList()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.j5 j5Var = (sf2.j5) obj;
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                if (baseFinderFeed.getFeedObject().getLocalId() == newFeed.getFeedObject().getLocalId()) {
                    b(baseFinderFeed, newFeed);
                    getDataList().set(i16, newFeed);
                    if (notify) {
                        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "updateByLocalId " + newFeed.getFeedObject().getLocalId(), null);
                        if (interceptMvFeed()) {
                            getDispatcher().c(i16, 1, new oh5.l(20, 1));
                        } else if (newFeed.w0()) {
                            getDispatcher().c(i16, 1, new oh5.l(40, 1));
                        } else {
                            getDispatcher().c(i16, 1, 1);
                        }
                    }
                    return i16;
                }
            }
            i16 = i17;
        }
        return -1;
    }

    public BaseFinderFeed updateItem(long j16, long svrId) {
        long j17;
        int integer;
        ap.i iVar = (ap.i) bv4.n0.c(ap.i.class);
        al2 contextObj = getContextObj();
        if (contextObj != null) {
            integer = contextObj.getInteger(5);
            j17 = svrId;
        } else {
            j17 = svrId;
            integer = 0;
        }
        FinderItem finderItemDa = iVar.da(j17, integer);
        if (finderItemDa != null) {
            finderItemDa.setLocalId(j16);
        }
        if (((finderItemDa != null && finderItemDa.isMemberFeed()) && (supportMemberFeedType() & finderItemDa.getLocalMemberFeedType()) == 0) || finderItemDa == null) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "updateItem localId:" + j16 + " itemLoadId:" + finderItemDa.getLocalId() + " itemId:" + finderItemDa.getId(), null);
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        y42.i0 i0Var = (y42.i0) c1VarA;
        List listC = ph5.b0.c(finderItemDa);
        al2 contextObj2 = getContextObj();
        y42.i0.Q3(i0Var, listC, contextObj2 != null ? contextObj2.getInteger(5) : 0, getContextObj(), 0, null, 24, null);
        BaseFinderFeed baseFinderFeedTransformFinderObj = transformFinderObj(finderItemDa);
        updateByLocalId(baseFinderFeedTransformFinderObj, true);
        return baseFinderFeedTransformFinderObj;
    }

    public final void updateProgressByLocalId(long j16) {
        if (j16 <= 0) {
            return;
        }
        ah0.v.V(new AnonymousClass1(j16));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$feedDeleteListener$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$memberStatusListener$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$postRefFeedCommentEvent$1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$onExitListener$1] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$liveUninterestedListener$1] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$feedChangeListener$1] */
    public BaseFinderFeedLoader(final al2 al2Var) {
        super(al2Var);
        this.fetchDoneListeners = new LinkedHashSet();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.feedDeleteListener = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(FeedDeleteEvent event) {
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new BaseFinderFeedLoader$feedDeleteListener$1$callback$1$1(event, this.this$0));
                return false;
            }
        };
        this.memberStatusListener = new IListener<MemberStatusEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$memberStatusListener$1
            {
                this.__eventId = -616994146;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(MemberStatusEvent event) {
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new BaseFinderFeedLoader$memberStatusListener$1$callback$1$1(this.this$0, event));
                return false;
            }
        };
        this.postRefFeedCommentEvent = new IListener<FinderPostRefFeedCommentEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$postRefFeedCommentEvent$1
            {
                this.__eventId = 553954038;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(FinderPostRefFeedCommentEvent event) {
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new BaseFinderFeedLoader$postRefFeedCommentEvent$1$callback$1(this.this$0, event));
                return false;
            }
        };
        this.onExitListener = new IListener<OnExitFinderFullscreenEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$onExitListener$1
            {
                this.__eventId = 1342273228;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(OnExitFinderFullscreenEvent event) {
                kotlin.jvm.internal.o.g(event, "event");
                String f113903f = this.this$0.getF113903f();
                StringBuilder sb6 = new StringBuilder("OnExitFinderFullscreenEvent false ");
                om omVar = event.f51915g;
                omVar.getClass();
                sb6.append(omVar.f213776c);
                sb6.append(' ');
                sb6.append(omVar.f213775b);
                sb6.append(' ');
                sb6.append(omVar.f213777d);
                sb6.append(' ');
                sb6.append(omVar.f213774a);
                sb6.append(' ');
                com.tencent.mm.sdk.platformtools.m2.j(f113903f, sb6.toString(), null);
                return true;
            }
        };
        this.liveUninterestedListener = new IListener<FinderLiveUninterestedEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$liveUninterestedListener$1
            {
                this.__eventId = -1131845930;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(FinderLiveUninterestedEvent event) {
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new BaseFinderFeedLoader$liveUninterestedListener$1$callback$1(this.this$0, event.f51646g.f212696a));
                return true;
            }
        };
        this.feedChangeListener = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader$feedChangeListener$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(FeedUpdateEvent event) {
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.T(0L, new BaseFinderFeedLoader$feedChangeListener$1$callback$1(event, this.this$0, al2Var));
                return false;
            }
        };
    }

    public final void startObserveFrom(int i16, List<Integer> opList) {
        kotlin.jvm.internal.o.g(opList, "opList");
        HashMap<Integer, l1> map = loaderGroupMap;
        Integer numValueOf = Integer.valueOf(i16);
        l1 l1Var = map.get(numValueOf);
        if (l1Var == null) {
            l1Var = new l1(i16);
            map.put(numValueOf, l1Var);
        }
        l1Var.f102265b.put(this, new k1(this, opList));
    }

    public /* synthetic */ BaseFinderFeedLoader(al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? null : al2Var);
    }

    public void updateItem(long j16) {
        FinderItem finderItemF = dl2.t.f214868a.f(j16);
        boolean z16 = false;
        if (finderItemF != null && finderItemF.isMemberFeed()) {
            z16 = true;
        }
        if ((z16 && (supportMemberFeedType() & finderItemF.getLocalMemberFeedType()) == 0) || finderItemF == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "updateItem localId:" + j16 + " itemLoadId:" + finderItemF.getLocalId() + " itemId:" + finderItemF.getId(), null);
        updateByLocalId(transformFinderObj(finderItemF), true);
    }

    public void onPostStart(long j16) {
        onPostStart(j16, false);
    }
}
