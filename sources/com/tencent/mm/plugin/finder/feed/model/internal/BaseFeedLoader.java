package com.tencent.mm.plugin.finder.feed.model.internal;

import android.content.Intent;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.feed.model.y9;
import com.tencent.mm.plugin.finder.feed.model.z9;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import sf2.j5;
import wq4.al2;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001]J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005J\"\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010J:\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0016\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u000bJ\u0014\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aJ\u0014\u0010\u001e\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aJ\u0014\u0010\u001f\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aJ\u0014\u0010 \u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aJ\"\u0010\"\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004J\u0012\u0010%\u001a\u00020\u00072\b\b\u0002\u0010$\u001a\u00020\u001cH\u0016J\u0006\u0010&\u001a\u00020\u0007J\u001a\u0010&\u001a\u00020\u00072\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H\u0016J\b\u0010'\u001a\u00020\u0007H\u0016J\u0010\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u001cH\u0004J\u0010\u0010*\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016J\u0014\u0010-\u001a\u00020\u00072\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+J\u001c\u00101\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u001c2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070/R\u001a\u00103\u001a\u0002028\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R$\u00108\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b>\u0010?R!\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000@8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001e\u0010F\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\bF\u0010GR(\u0010N\u001a\u0004\u0018\u00010H2\b\u0010I\u001a\u0004\u0018\u00010H8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR(\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010I\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0011\u0010U\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\bS\u0010TR\u0013\u0010X\u001a\u0004\u0018\u00010\u000e8F\u00a2\u0006\u0006\u001a\u0004\bV\u0010WR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u000b8F\u00a2\u0006\u0006\u001a\u0004\bY\u0010ZR\u0013\u0010\\\u001a\u0004\u0018\u00010\u000b8F\u00a2\u0006\u0006\u001a\u0004\b[\u0010Z\u00a8\u0006^"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/r0;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tencent/mm/plugin/finder/feed/model/internal/Dispatcher;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/n0;", "Landroid/content/Intent;", "intent", "Loh5/f0;", "initFromCache", "clearFromCache", "initBackCache", "Lcom/tencent/mm/plugin/finder/feed/model/s9;", "toCache", "passTo", "", "position", "Lcom/tencent/mm/plugin/finder/feed/model/d;", d4.COL_CUSTOMDATA, "saveCache", "", "Lsf2/j5;", "feedList", "Lcom/tencent/mm/protobuf/g;", "lastBuffer", "saveCacheToIntent", "cache", "Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "response", "", "isRefreshOperation", "isInsertOperation", "isInitOperation", "isInsertSpecifyOperation", "", "request", "callback", "isSyncLoad", "requestInit", "requestPreload", "requestRefresh", "isLoading", "setInnerLoadingMore", "requestInsert", "Lcom/tencent/mm/plugin/finder/feed/model/internal/s0;", "preloader", "setPreload", "isNeed", "Lkotlin/Function0;", "block", "checkIsNeedUiThread", "Lcom/tencent/mm/plugin/finder/feed/model/z9;", "store", "Lcom/tencent/mm/plugin/finder/feed/model/z9;", "getStore", "()Lcom/tencent/mm/plugin/finder/feed/model/z9;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/q0;", "initDone", "Lcom/tencent/mm/plugin/finder/feed/model/internal/q0;", "getInitDone", "()Lcom/tencent/mm/plugin/finder/feed/model/internal/q0;", "setInitDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/q0;)V", "isLoadingMore", "Z", "Lcom/tencent/mm/plugin/finder/feed/model/internal/p0;", "dataFetch$delegate", "Loh5/g;", "a", "()Lcom/tencent/mm/plugin/finder/feed/model/internal/p0;", "dataFetch", "preload", "Lcom/tencent/mm/plugin/finder/feed/model/internal/s0;", "Lwq4/al2;", "value", "getContextObj", "()Lwq4/al2;", "setContextObj", "(Lwq4/al2;)V", "contextObj", "getLastBuffer", "()Lcom/tencent/mm/protobuf/g;", "setLastBuffer", "(Lcom/tencent/mm/protobuf/g;)V", "getInitPos", "()I", "initPos", "getRawInitPos", "()Ljava/lang/Integer;", "rawInitPos", "getCache", "()Lcom/tencent/mm/plugin/finder/feed/model/s9;", "getBackCache", "backCache", "com/tencent/mm/plugin/finder/feed/model/internal/h", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class BaseFeedLoader<T extends r0> extends Dispatcher<T> implements n0 {

    /* renamed from: dataFetch$delegate, reason: from kotlin metadata */
    private final oh5.g dataFetch;
    private q0 initDone;
    private boolean isLoadingMore;
    private s0 preload;
    private final z9 store;

    public BaseFeedLoader() {
        this(null, 1, null);
    }

    public static /* synthetic */ void request$default(BaseFeedLoader baseFeedLoader, Object obj, n0 n0Var, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: request");
        }
        if ((i16 & 2) != 0) {
            n0Var = null;
        }
        baseFeedLoader.request(obj, n0Var);
    }

    public static /* synthetic */ void requestInit$default(BaseFeedLoader baseFeedLoader, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestInit");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        baseFeedLoader.requestInit(z16);
    }

    public static /* synthetic */ boolean requestLoadMore$default(BaseFeedLoader baseFeedLoader, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestLoadMore");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        return baseFeedLoader.requestLoadMore(z16);
    }

    public static /* synthetic */ void requestPreload$default(BaseFeedLoader baseFeedLoader, n0 n0Var, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestPreload");
        }
        if ((i16 & 1) != 0) {
            n0Var = null;
        }
        baseFeedLoader.requestPreload(n0Var);
    }

    public static /* synthetic */ void saveCache$default(BaseFeedLoader baseFeedLoader, Intent intent, int i16, com.tencent.mm.plugin.finder.feed.model.d dVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveCache");
        }
        if ((i17 & 4) != 0) {
            dVar = null;
        }
        baseFeedLoader.saveCache(intent, i16, dVar);
    }

    public static /* synthetic */ void saveCacheToIntent$default(BaseFeedLoader baseFeedLoader, Intent intent, List list, com.tencent.mm.protobuf.g gVar, int i16, com.tencent.mm.plugin.finder.feed.model.d dVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveCacheToIntent");
        }
        if ((i17 & 16) != 0) {
            dVar = null;
        }
        baseFeedLoader.saveCacheToIntent(intent, list, gVar, i16, dVar);
    }

    public final p0 a() {
        return (p0) this.dataFetch.getValue();
    }

    public final void checkIsNeedUiThread(boolean z16, di5.a block) {
        kotlin.jvm.internal.o.g(block, "block");
        if (z16) {
            ah0.v.V(block);
        } else {
            block.invoke();
        }
    }

    public final void clearFromCache() {
        this.store.f102646c = null;
    }

    public abstract p0 createDataFetch();

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public a0 createDataMerger() {
        return new h(this, false, 1, null);
    }

    public final s9 getBackCache() {
        return this.store.f102647d;
    }

    public final s9 getCache() {
        return this.store.f102646c;
    }

    public final al2 getContextObj() {
        return this.store.f102645b;
    }

    public final q0 getInitDone() {
        return this.initDone;
    }

    public final int getInitPos() {
        s9 s9Var = this.store.f102646c;
        return Math.max(s9Var != null ? s9Var.f102468c : 0, 0);
    }

    public final com.tencent.mm.protobuf.g getLastBuffer() {
        return this.store.f102644a;
    }

    public final Integer getRawInitPos() {
        s9 s9Var = this.store.f102646c;
        if (s9Var != null) {
            return Integer.valueOf(s9Var.f102468c);
        }
        return null;
    }

    public final z9 getStore() {
        return this.store;
    }

    public final void initBackCache(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        z9 z9Var = this.store;
        z9Var.getClass();
        y9 y9Var = z9.f102640g;
        long longExtra = intent.getLongExtra("LoaderCacheStoreIntentKey", 0L);
        z9Var.f102647d = longExtra == 0 ? null : y9Var.c(longExtra);
    }

    public final void initFromCache(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        z9 z9Var = this.store;
        y9 y9Var = z9.f102640g;
        z9Var.getClass();
        y9 y9Var2 = z9.f102640g;
        long longExtra = intent.getLongExtra("LoaderCacheStoreIntentKey", 0L);
        z9Var.f102646c = longExtra == 0 ? null : y9Var2.c(longExtra);
    }

    public final boolean isInitOperation(IResponse<T> response) {
        kotlin.jvm.internal.o.g(response, "response");
        return 1000 == response.getPullType();
    }

    public final boolean isInsertOperation(IResponse<T> response) {
        kotlin.jvm.internal.o.g(response, "response");
        return -1 == response.getPullType();
    }

    public final boolean isInsertSpecifyOperation(IResponse<T> response) {
        kotlin.jvm.internal.o.g(response, "response");
        return 16 == response.getPullType();
    }

    public final boolean isRefreshOperation(IResponse<T> response) {
        kotlin.jvm.internal.o.g(response, "response");
        return 1 == response.getPullType() || response.getPullType() == 0 || 4 == response.getPullType() || 3 == response.getPullType() || 10 == response.getPullType() || 9 == response.getPullType() || 11 == response.getPullType() || 12 == response.getPullType() || 14 == response.getPullType() || 15 == response.getPullType() || 18 == response.getPullType() || 19 == response.getPullType() || 98 == response.getPullType();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onAlive() {
        m2.j(getTAG(), "onAlive", null);
        a().alive();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        m2.j(getTAG(), "onDead", null);
        a().dead();
        this.initDone = null;
    }

    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        if (isInitOperation(response)) {
            getMerger().mergeInit(response, new j(this));
        } else if (isRefreshOperation(response)) {
            getMerger().mergeRefresh(response, new k(this, response));
        } else if (isInsertOperation(response)) {
            getMerger().mergeInsert(response, new l(this, response));
        } else if (!isInsertSpecifyOperation(response)) {
            this.isLoadingMore = false;
            getMerger().mergeLoadMore(response, new m(this, response));
        }
        onSaveLastBuffer(response);
    }

    public void onFetchInitDone(IResponse initResponse) {
        kotlin.jvm.internal.o.g(initResponse, "initResponse");
        q0 q0Var = this.initDone;
        if (q0Var != null) {
            List<T> incrementList = initResponse.getIncrementList();
            q0Var.call(incrementList != null ? incrementList.size() : 0);
        }
        this.initDone = null;
    }

    public void onFetchInsertedDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
    }

    public void onFetchLoadMoreDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
    }

    public void onFetchRefreshDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
    }

    public void onSaveLastBuffer(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        setLastBuffer(response.getLastBuffer());
    }

    public final void passTo(s9 toCache, Intent intent) {
        kotlin.jvm.internal.o.g(toCache, "toCache");
        kotlin.jvm.internal.o.g(intent, "intent");
        this.store.b(toCache, intent);
    }

    public final void request(Object obj, n0 n0Var) {
        oh5.f0 f0Var = null;
        m2.j(getTAG(), "request", null);
        n0 n0Var2 = n0Var == null ? this : n0Var;
        s0 s0Var = this.preload;
        if (s0Var != null) {
            ((z0) s0Var).b(new n(this, obj, n0Var2));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            p0.fetch$default(a(), obj, n0Var2, false, 4, null);
        }
    }

    public void requestInit(boolean z16) {
        String f116508d = getTAG();
        StringBuilder sb6 = new StringBuilder("initData from ");
        boolean z17 = x8.f182599a;
        sb6.append(new c4());
        m2.j(f116508d, sb6.toString(), null);
        if (z16) {
            a().fetchInit(this);
        } else {
            sh5.b.a(false, false, null, null, 0, new o(this), 31, null);
        }
    }

    public void requestInsert(Object request) {
        kotlin.jvm.internal.o.g(request, "request");
        m2.j(getTAG(), "requestInsert " + request, null);
        request$default(this, request, null, 2, null);
    }

    public boolean requestLoadMore(boolean z16) {
        oh5.f0 f0Var = null;
        m2.j(getTAG(), "requestLoadMore: isLoadingMore=" + this.isLoadingMore, null);
        if (this.isLoadingMore) {
            return false;
        }
        this.isLoadingMore = true;
        s0 s0Var = this.preload;
        if (s0Var != null) {
            ((z0) s0Var).b(new p(this, z16));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            a().fetchLoadMore(this, z16);
        }
        return true;
    }

    public final void requestPreload() {
        requestPreload(this);
    }

    public void requestRefresh() {
        oh5.f0 f0Var = null;
        m2.j(getTAG(), "requestRefresh", null);
        s0 s0Var = this.preload;
        if (s0Var != null) {
            ((z0) s0Var).b(new s(this));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            a().fetchRefresh(this);
        }
    }

    public final void saveCache(Intent intent, int i16, com.tencent.mm.plugin.finder.feed.model.d dVar) {
        kotlin.jvm.internal.o.g(intent, "intent");
        ArrayList arrayList = new ArrayList();
        DataBuffer<T> dataList = getDataList();
        if (!(dataList instanceof DataBuffer)) {
            dataList = null;
        }
        if (dataList != null) {
            for (T t16 : getDataList()) {
                if (t16 instanceof BaseFinderFeed) {
                    ((BaseFinderFeed) t16).getFeedObject().setCommentScene(0);
                }
            }
            arrayList.addAll(dataList);
        }
        this.store.b(new s9(arrayList, getLastBuffer(), i16, dVar, null, 16, null), intent);
    }

    public final void saveCacheToIntent(Intent intent, s9 cache) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(cache, "cache");
        this.store.b(cache, intent);
    }

    public final void setContextObj(al2 al2Var) {
        this.store.f102645b = al2Var;
    }

    public final void setInitDone(q0 q0Var) {
        this.initDone = q0Var;
    }

    public final void setInnerLoadingMore(boolean z16) {
        this.isLoadingMore = z16;
    }

    public final void setLastBuffer(com.tencent.mm.protobuf.g gVar) {
        this.store.f102644a = gVar;
    }

    public final void setPreload(s0 preloader) {
        kotlin.jvm.internal.o.g(preloader, "preloader");
        this.preload = preloader;
    }

    public BaseFeedLoader(al2 al2Var) {
        z9 z9Var = new z9();
        this.store = z9Var;
        z9Var.f102645b = al2Var;
        this.dataFetch = oh5.h.a(new i(this));
    }

    public void requestPreload(n0 n0Var) {
        s0 s0Var = this.preload;
        if (s0Var != null) {
            ((z0) s0Var).c(new r(this, n0Var));
        }
    }

    public final void saveCacheToIntent(Intent intent, List<? extends j5> feedList, com.tencent.mm.protobuf.g gVar, int i16, com.tencent.mm.plugin.finder.feed.model.d dVar) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(feedList, "feedList");
        for (j5 j5Var : feedList) {
            if (j5Var instanceof BaseFinderFeed) {
                ((BaseFinderFeed) j5Var).getFeedObject().setCommentScene(0);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(feedList);
        this.store.b(new s9(arrayList, gVar, i16, dVar, null, 16, null), intent);
    }

    public /* synthetic */ BaseFeedLoader(al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? null : al2Var);
    }
}
