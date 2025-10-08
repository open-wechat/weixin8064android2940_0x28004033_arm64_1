package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.autogen.events.FeedLiveLifeEvent;
import com.tencent.mm.autogen.events.FeedStickyEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderUserPageResponse;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;
import dz0.pa;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import tq4.og;
import tq4.pg;
import wq4.al2;
import wq4.rg2;
import wq4.ts0;
import wq4.vr2;
import wq4.ws3;

@Metadata(d1 = {"\u0000\u00d4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n*\u0004\u00ae\u0001\u00cc\u0001\b\u0016\u0018\u0000 \u00db\u00012\u00020\u0001:\f\u00dc\u0001\u00db\u0001\u00dd\u0001\u00de\u0001\u00df\u0001\u00e0\u0001B\u0097\u0001\u0012\b\u0010\u00d6\u0001\u001a\u00030\u00d5\u0001\u0012\u0006\u0010-\u001a\u00020,\u0012\n\u0010\u00d8\u0001\u001a\u0005\u0018\u00010\u00d7\u0001\u0012\b\b\u0002\u00101\u001a\u00020\u0015\u0012\b\b\u0002\u00104\u001a\u00020\u0015\u0012\b\b\u0002\u00105\u001a\u00020&\u0012\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000109\u0012\b\b\u0002\u0010>\u001a\u00020\u0015\u0012\b\b\u0002\u0010?\u001a\u00020\t\u0012\b\b\u0002\u0010E\u001a\u00020,\u0012\b\b\u0002\u0010G\u001a\u00020&\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010K\u00a2\u0006\u0006\b\u00d9\u0001\u0010\u00da\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016J\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\u0002J\u0016\u0010\u000f\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0014J \u0010\u0012\u001a\u00020\u00022\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u0004\u0012\u00020\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\tJ\b\u0010\u0014\u001a\u00020\u0002H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\u0006\u0010\u0018\u001a\u00020\u0002J\u0006\u0010\u0019\u001a\u00020\u0002J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015H\u0016J\u0014\u0010\u001d\u001a\u00020\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\rJ\u0006\u0010\u001e\u001a\u00020\u0002J\u0016\u0010\u001f\u001a\u00020\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0016J\u001a\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0015H\u0016J\b\u0010$\u001a\u00020\u0002H\u0016J\b\u0010%\u001a\u00020\u0002H\u0016J\b\u0010'\u001a\u00020&H\u0016J\u0016\u0010(\u001a\u00020\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0016J\u0010\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010)\u001a\u00020&R\u0017\u0010-\u001a\u00020,8\u0006\u00a2\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00101\u001a\u00020\u00158\u0006\u00a2\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0017\u00104\u001a\u00020\u00158\u0006\u00a2\u0006\f\n\u0004\b4\u00102\u001a\u0004\b4\u00103R\u0017\u00105\u001a\u00020&8\u0006\u00a2\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001f\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001098\u0006\u00a2\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010>\u001a\u00020\u00158\u0006\u00a2\u0006\f\n\u0004\b>\u00102\u001a\u0004\b>\u00103R\"\u0010?\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0017\u0010E\u001a\u00020,8\u0006\u00a2\u0006\f\n\u0004\bE\u0010.\u001a\u0004\bF\u00100R\u0017\u0010G\u001a\u00020&8\u0006\u00a2\u0006\f\n\u0004\bG\u00106\u001a\u0004\bH\u00108R\u0019\u0010I\u001a\u0004\u0018\u00010,8\u0006\u00a2\u0006\f\n\u0004\bI\u0010.\u001a\u0004\bJ\u00100R$\u0010L\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010R\u001a\u00020,8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bR\u0010.\u001a\u0004\bS\u00100\"\u0004\bT\u0010UR6\u0010V\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R6\u0010\\\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\\\u0010W\u001a\u0004\b]\u0010Y\"\u0004\b^\u0010[R6\u0010a\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020\u0002\u0018\u00010_8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR6\u0010g\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000209\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bg\u0010W\u001a\u0004\bh\u0010Y\"\u0004\bi\u0010[R*\u0010j\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001098\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bj\u0010;\u001a\u0004\bk\u0010=\"\u0004\bl\u0010mR6\u0010n\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0002\u0018\u00010_8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bn\u0010b\u001a\u0004\bo\u0010d\"\u0004\bp\u0010fR\"\u0010q\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bq\u00102\u001a\u0004\br\u00103\"\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R%\u0010}\u001a\u00020|8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R&\u0010\u0083\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0083\u0001\u00102\u001a\u0005\b\u0084\u0001\u00103\"\u0005\b\u0085\u0001\u0010tR:\u0010\u0086\u0001\u001a\u0016\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0018\u00010_8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0086\u0001\u0010b\u001a\u0005\b\u0087\u0001\u0010d\"\u0005\b\u0088\u0001\u0010fR:\u0010\u0089\u0001\u001a\u0016\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0002\u0018\u00010_8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u0089\u0001\u0010b\u001a\u0005\b\u008a\u0001\u0010d\"\u0005\b\u008b\u0001\u0010fR&\u0010\u008c\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u008c\u0001\u00102\u001a\u0005\b\u008d\u0001\u00103\"\u0005\b\u008e\u0001\u0010tR&\u0010\u008f\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u008f\u0001\u00102\u001a\u0005\b\u008f\u0001\u00103\"\u0005\b\u0090\u0001\u0010tR+\u0010\u0091\u0001\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R,\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R+\u0010\u009e\u0001\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u0092\u0001\u001a\u0006\b\u009f\u0001\u0010\u0094\u0001\"\u0006\b\u00a0\u0001\u0010\u0096\u0001R'\u0010\u00a1\u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0016\n\u0005\b\u00a1\u0001\u00106\u001a\u0005\b\u00a2\u0001\u00108\"\u0006\b\u00a3\u0001\u0010\u00a4\u0001R+\u0010\u00a5\u0001\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00a5\u0001\u0010\u00a6\u0001\u001a\u0006\b\u00a7\u0001\u0010\u00a8\u0001\"\u0006\b\u00a9\u0001\u0010\u00aa\u0001R&\u0010\u00ab\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00ab\u0001\u00102\u001a\u0005\b\u00ac\u0001\u00103\"\u0005\b\u00ad\u0001\u0010tR\u0018\u0010\u00af\u0001\u001a\u00030\u00ae\u00018\u0002X\u0082\u0004\u00a2\u0006\b\n\u0006\b\u00af\u0001\u0010\u00b0\u0001R0\u0010\u00b4\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u00b2\u00010\u00b1\u0001j\n\u0012\u0005\u0012\u00030\u00b2\u0001`\u00b3\u00018\u0006\u00a2\u0006\u0010\n\u0006\b\u00b4\u0001\u0010\u00b5\u0001\u001a\u0006\b\u00b6\u0001\u0010\u00b7\u0001R,\u0010\u00b9\u0001\u001a\u0005\u0018\u00010\u00b8\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\b\u00b9\u0001\u0010\u00ba\u0001\u001a\u0006\b\u00bb\u0001\u0010\u00bc\u0001\"\u0006\b\u00bd\u0001\u0010\u00be\u0001R.\u0010\u00bf\u0001\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001098\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00bf\u0001\u0010;\u001a\u0005\b\u00c0\u0001\u0010=\"\u0005\b\u00c1\u0001\u0010mR&\u0010\u00c2\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00c2\u0001\u0010@\u001a\u0005\b\u00c3\u0001\u0010B\"\u0005\b\u00c4\u0001\u0010DR0\u0010\u00c6\u0001\u001a\u001b\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u0004\u0012\u00020\u00020\u00100\u00c5\u00018\u0002X\u0082\u0004\u00a2\u0006\b\n\u0006\b\u00c6\u0001\u0010\u00c7\u0001R\u0018\u0010\u00c8\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\b\u00c8\u0001\u00102R\u0018\u0010\u00c9\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\b\u00c9\u0001\u00102R4\u0010\u00ca\u0001\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00ca\u0001\u0010W\u001a\u0005\b\u00ca\u0001\u0010Y\"\u0005\b\u00cb\u0001\u0010[R\u0018\u0010\u00cd\u0001\u001a\u00030\u00cc\u00018\u0002X\u0082\u0004\u00a2\u0006\b\n\u0006\b\u00cd\u0001\u0010\u00ce\u0001R3\u0010\u00d0\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00cf\u0001\u0012\u0004\u0012\u00020\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0005\b\u00d0\u0001\u0010W\u001a\u0005\b\u00d1\u0001\u0010Y\"\u0005\b\u00d2\u0001\u0010[R\u0016\u0010\u00d4\u0001\u001a\u0004\u0018\u00010\t8F\u00a2\u0006\b\u001a\u0006\b\u00d3\u0001\u0010\u0094\u0001\u00a8\u0006\u00e1\u0001"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderProfileFeedLoader;", "Loh5/f0;", "doJumpRefresh", "Lcom/tencent/mm/plugin/finder/feed/model/internal/p0;", "Lsf2/j5;", "createDataFetch", "Lcom/tencent/mm/plugin/finder/feed/model/internal/a0;", "createDataMerger", "", "topicId", "switchToTopic", "clearStoreCache", "Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "initResponse", "onFetchInitDone", "Lkotlin/Function1;", "callback", "callOnNextFetch", "getLastItem", "onDataChanged", "", "interceptPostStart", "isObservePostEvent", "tryPullTopLoadMore", "slideUpPullTop", "isAuto", "requestLoadMore", "response", "markRead", "clearMarkRead", "onFetchDone", gl.d4.COL_LOCALID, "isFromSns", "Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;", "onPostStart", "onAlive", "onDead", "", "getPageName", "onSaveLastBuffer", "pullType", "Lcom/tencent/mm/protobuf/g;", "getLastBuffer", "", gl.d4.COL_USERNAME, "Ljava/lang/String;", "getUsername", "()Ljava/lang/String;", "isPreLoadMore", "Z", "()Z", "isThreeColumn", "tabType", "I", "getTabType", "()I", "Lkotlin/Function0;", "onLoadMore", "Ldi5/a;", "getOnLoadMore", "()Ldi5/a;", "isFromProfileSearch", "feedId", "J", "getFeedId", "()J", "setFeedId", "(J)V", "nonceId", "getNonceId", "requestScene", "getRequestScene", "sessionId", "getSessionId", "Lwq4/ws3;", "sourceInfo", "Lwq4/ws3;", "getSourceInfo", "()Lwq4/ws3;", "setSourceInfo", "(Lwq4/ws3;)V", "liveNoticeId", "getLiveNoticeId", "setLiveNoticeId", "(Ljava/lang/String;)V", "topFetchEndCallback", "Ldi5/l;", "getTopFetchEndCallback", "()Ldi5/l;", "setTopFetchEndCallback", "(Ldi5/l;)V", "fetchEndCallback", "getFetchEndCallback", "setFetchEndCallback", "Lkotlin/Function2;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$ProfileResponse;", "onFetchCallback", "Ldi5/p;", "getOnFetchCallback", "()Ldi5/p;", "setOnFetchCallback", "(Ldi5/p;)V", "clickToLoadJustWatch", "getClickToLoadJustWatch", "setClickToLoadJustWatch", "cantShowBtn", "getCantShowBtn", "setCantShowBtn", "(Ldi5/a;)V", "refreshPullTopStatusCallback", "getRefreshPullTopStatusCallback", "setRefreshPullTopStatusCallback", "needToFilterLiveData", "getNeedToFilterLiveData", "setNeedToFilterLiveData", "(Z)V", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;", "state", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;", "getState", "()Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;", "setState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;)V", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$CacheState;", "cachedState", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$CacheState;", "getCachedState", "()Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$CacheState;", "setCachedState", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$CacheState;)V", "readExist", "getReadExist", "setReadExist", "justWathcedCallback", "getJustWathcedCallback", "setJustWathcedCallback", "scrollCallback", "getScrollCallback", "setScrollCallback", "hasMore", "getHasMore", "setHasMore", "isLoadingMore", "setLoadingMore", "readFeedId", "Ljava/lang/Long;", "getReadFeedId", "()Ljava/lang/Long;", "setReadFeedId", "(Ljava/lang/Long;)V", "Lwq4/rg2;", "poiInteractionInfo", "Lwq4/rg2;", "getPoiInteractionInfo", "()Lwq4/rg2;", "setPoiInteractionInfo", "(Lwq4/rg2;)V", "collectionId", "getCollectionId", "setCollectionId", "showJustWatchDirectJump", "getShowJustWatchDirectJump", "setShowJustWatchDirectJump", "(I)V", "upLastBuffer", "Lcom/tencent/mm/protobuf/g;", "getUpLastBuffer", "()Lcom/tencent/mm/protobuf/g;", "setUpLastBuffer", "(Lcom/tencent/mm/protobuf/g;)V", "upContinueFlag", "getUpContinueFlag", "setUpContinueFlag", "com/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$liveLifeListener$1", "liveLifeListener", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$liveLifeListener$1;", "Ljava/util/ArrayList;", "Lwq4/vr2;", "Lkotlin/collections/ArrayList;", "topicFilterList", "Ljava/util/ArrayList;", "getTopicFilterList", "()Ljava/util/ArrayList;", "Lwq4/ts0;", "collectionInfoList", "Lwq4/ts0;", "getCollectionInfoList", "()Lwq4/ts0;", "setCollectionInfoList", "(Lwq4/ts0;)V", "onFilterDataChanged", "getOnFilterDataChanged", "setOnFilterDataChanged", "curTopicId", "getCurTopicId", "setCurTopicId", "Ljava/util/LinkedList;", "callOnNextFetchQueue", "Ljava/util/LinkedList;", "isPullTopReq", "isJumpRefreshReq", "isJustWatchingCallback", "setJustWatchingCallback", "com/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$feedStickyListener$1", "feedStickyListener", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$feedStickyListener$1;", "Lcom/tencent/mm/autogen/events/FeedStickyEvent;", "handleStickyEvent", "getHandleStickyEvent", "setHandleStickyEvent", "getFocusFeedId", "focusFeedId", "Lcom/tencent/mm/plugin/finder/feed/model/internal/m0;", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "Lwq4/al2;", "contextObj", "<init>", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/m0;Ljava/lang/String;Lwq4/al2;ZZILdi5/a;ZJLjava/lang/String;ILjava/lang/String;Lwq4/ws3;)V", "Companion", "CacheState", "ProfileDataFetcher", "ProfileResponse", "ProfileSelfSearchFetcher", "State", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderProfileFeedLoader extends BaseFinderProfileFeedLoader {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private CacheState cachedState;
    private final LinkedList<di5.l> callOnNextFetchQueue;
    private di5.a cantShowBtn;
    private di5.l clickToLoadJustWatch;
    private Long collectionId;
    private ts0 collectionInfoList;
    private long curTopicId;
    private long feedId;
    private final FinderProfileFeedLoader$feedStickyListener$1 feedStickyListener;
    private di5.l fetchEndCallback;
    private di5.l handleStickyEvent;
    private boolean hasMore;
    private final boolean isFromProfileSearch;
    private boolean isJumpRefreshReq;
    private di5.l isJustWatchingCallback;
    private boolean isLoadingMore;
    private final boolean isPreLoadMore;
    private boolean isPullTopReq;
    private final boolean isThreeColumn;
    private di5.p justWathcedCallback;
    private final FinderProfileFeedLoader$liveLifeListener$1 liveLifeListener;
    private String liveNoticeId;
    private boolean needToFilterLiveData;
    private final String nonceId;
    private di5.p onFetchCallback;
    private di5.a onFilterDataChanged;
    private final di5.a onLoadMore;
    private rg2 poiInteractionInfo;
    private boolean readExist;
    private Long readFeedId;
    private di5.p refreshPullTopStatusCallback;
    private final int requestScene;
    private di5.p scrollCallback;
    private final String sessionId;
    private int showJustWatchDirectJump;
    private ws3 sourceInfo;
    private State state;
    private final int tabType;
    private di5.l topFetchEndCallback;
    private final ArrayList<vr2> topicFilterList;
    private boolean upContinueFlag;
    private com.tencent.mm.protobuf.g upLastBuffer;
    private final String username;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$CacheState;", "", "(Ljava/lang/String;I)V", TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, "NO_CACHE", "WITH_CACHED", "plugin-finder_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class CacheState extends Enum<CacheState> {
        private static final /* synthetic */ wh5.a $ENTRIES;
        private static final /* synthetic */ CacheState[] $VALUES;
        public static final CacheState INIT = new CacheState(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        public static final CacheState NO_CACHE = new CacheState("NO_CACHE", 1);
        public static final CacheState WITH_CACHED = new CacheState("WITH_CACHED", 2);

        private static final /* synthetic */ CacheState[] $values() {
            return new CacheState[]{INIT, NO_CACHE, WITH_CACHED};
        }

        static {
            CacheState[] cacheStateArr$values = $values();
            $VALUES = cacheStateArr$values;
            $ENTRIES = wh5.b.a(cacheStateArr$values);
        }

        private CacheState(String str, int i16) {
            super(str, i16);
        }

        public static wh5.a getEntries() {
            return $ENTRIES;
        }

        public static CacheState valueOf(String str) {
            return (CacheState) Enum.valueOf(CacheState.class, str);
        }

        public static CacheState[] values() {
            return (CacheState[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$Companion;", "", "()V", "getPostingItems", "", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", gl.d4.COL_USERNAME, "", "startTime", "", "endTime", "supportMemberFeedType", "plugin-finder_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.i iVar) {
            this();
        }

        public final List<FinderItem> getPostingItems(String str, int startTime, int endTime, int supportMemberFeedType) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            kotlin.jvm.internal.o.g(str, "username");
            LinkedList linkedListH = dl2.t.f214868a.h(str, startTime, endTime);
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedListH) {
                FinderItem finderItem = (FinderItem) obj;
                if (finderItem.getFinderObject().getObjectType() != 2 && (!finderItem.isMemberFeed() || (finderItem.getLocalMemberFeedType() & supportMemberFeedType) > 0) && !finderItem.isNewLifeConnectFeed()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
    }

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b!\u0010\"J4\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J(\u0010\u0013\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J2\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001d2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u0017H\u0016J\b\u0010 \u001a\u00020\u001fH\u0016\u00a8\u0006#"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$ProfileDataFetcher;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/y;", "", "Lcom/tencent/mm/plugin/finder/storage/FinderItem;", "nowList", "", gl.d4.COL_USERNAME, "", "start", "end", "mergeLocalData", "", "netscene", "Lcom/tencent/mm/plugin/finder/feed/model/internal/n0;", "Lsf2/j5;", "callback", "", "isAuto", "Loh5/f0;", "fetch", "getCmdIds", "Lg32/r6;", "genRefreshNetScene", "Lcom/tencent/mm/modelbase/n1;", "genLoadMoreNetScene", "errType", "errCode", "errMsg", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "dealOnSceneEnd", "Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$ProfileResponse;", "callInit", "<init>", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public final class ProfileDataFetcher extends com.tencent.mm.plugin.finder.feed.model.internal.y {
        public ProfileDataFetcher() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final List<FinderItem> mergeLocalData(List<? extends FinderItem> nowList, String str, int start, int end) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            if ((str.length() == 0) || !kotlin.jvm.internal.o.b(str, np2.c.f(FinderProfileFeedLoader.this.getContextObj()))) {
                return nowList;
            }
            com.tencent.mm.plugin.finder.feed.model.internal.o0 o0Var = com.tencent.mm.plugin.finder.feed.model.internal.p0.Companion;
            o0Var.getClass();
            if (com.tencent.mm.plugin.finder.feed.model.internal.p0.DEBUG) {
                j42.d0.a(nowList, "nowList");
            }
            com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "mergeLocalData start " + start + " end " + end, null);
            LinkedList linkedList = new LinkedList();
            List<FinderItem> postingItems = FinderProfileFeedLoader.INSTANCE.getPostingItems(str, start, end, FinderProfileFeedLoader.this.supportMemberFeedType());
            linkedList.addAll(nowList);
            ArrayList arrayList = postingItems instanceof ArrayList ? (ArrayList) postingItems : null;
            if (arrayList != null) {
                ah0.v.a0(arrayList, new FinderProfileFeedLoader$ProfileDataFetcher$mergeLocalData$1(nowList));
            }
            linkedList.addAll(0, postingItems);
            o0Var.getClass();
            if (com.tencent.mm.plugin.finder.feed.model.internal.p0.DEBUG) {
                j42.d0.a(linkedList, "newList");
            }
            com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "dblist size:" + postingItems.size(), null);
            for (FinderItem finderItem : postingItems) {
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "dblist item, localId:" + finderItem.getLocalId() + ", id:" + finderItem.getId(), null);
            }
            return linkedList;
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
        public IResponse<sf2.j5> dealOnSceneEnd(int errType, int errCode, String errMsg, com.tencent.mm.modelbase.n1 n1Var) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            List<FinderItem> list;
            ts0 collection_list_info;
            boolean z16;
            ArrayList arrayList;
            pg respObj;
            pg respObj2;
            og reqObj;
            Object next;
            kotlin.jvm.internal.o.g(n1Var, "scene");
            g32.r6 r6Var = (g32.r6) n1Var;
            com.tencent.mm.protobuf.f fVar = r6Var.f235684o.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageResponse");
            boolean z17 = ((FinderUserPageResponse) fVar).getPrivateLock() == 1;
            ph5.p0 p0Var = ph5.p0.f327427d;
            int i16 = r6Var.f235689t;
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "dealOnSceneEnd private lock", null);
                ProfileResponse profileResponse = new ProfileResponse(errType, errCode, errMsg, new ArrayList(), true);
                profileResponse.setIncrementList(p0Var);
                profileResponse.setPullType(i16);
                profileResponse.setMaxid(r6Var.R());
                profileResponse.setHasMore(false);
                if (i16 == 98) {
                    profileResponse.setLastBuffer(r6Var.Q());
                    profileResponse.setUpLastBuffer(r6Var.U());
                } else if (i16 == 99) {
                    profileResponse.setUpLastBuffer(r6Var.U());
                } else {
                    profileResponse.setLastBuffer(r6Var.Q());
                }
                FinderProfileFeedLoader.this.setState((errType == 0 && errCode == 0) ? State.PRIVATE_LOCK : State.FAILURE);
                return profileResponse;
            }
            b32.g gVar = b32.h.f11556a;
            b32.s1 s1VarB = gVar.b(FinderProfileFeedLoader.this.getUsername());
            if (((s1VarB != null ? s1VarB.field_extFlag : 0) & 32768) != 0) {
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "dealOnSceneEnd isUserBlocked", null);
                ProfileResponse profileResponse2 = new ProfileResponse(errType, errCode, errMsg, new ArrayList(), true);
                profileResponse2.setIncrementList(p0Var);
                profileResponse2.setPullType(i16);
                profileResponse2.setMaxid(r6Var.R());
                profileResponse2.setHasMore(false);
                if (i16 == 98) {
                    profileResponse2.setLastBuffer(r6Var.Q());
                    profileResponse2.setUpLastBuffer(r6Var.U());
                } else if (i16 == 99) {
                    profileResponse2.setUpLastBuffer(r6Var.U());
                } else {
                    profileResponse2.setLastBuffer(r6Var.Q());
                }
                FinderProfileFeedLoader.this.setState((errType == 0 && errCode == 0) ? State.BLOCKED : State.FAILURE);
                return profileResponse2;
            }
            b32.s1 s1VarB2 = gVar.b(FinderProfileFeedLoader.this.getUsername());
            if (((s1VarB2 != null ? s1VarB2.field_extFlag : 0) & 65536) != 0) {
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "dealOnSceneEnd isUser deleting", null);
                ProfileResponse profileResponse3 = new ProfileResponse(errType, errCode, errMsg, new ArrayList(), true);
                profileResponse3.setIncrementList(p0Var);
                profileResponse3.setPullType(i16);
                profileResponse3.setMaxid(r6Var.R());
                profileResponse3.setHasMore(false);
                if (i16 == 98) {
                    profileResponse3.setLastBuffer(r6Var.Q());
                    profileResponse3.setUpLastBuffer(r6Var.U());
                } else if (i16 == 99) {
                    profileResponse3.setUpLastBuffer(r6Var.U());
                } else {
                    profileResponse3.setLastBuffer(r6Var.Q());
                }
                FinderProfileFeedLoader.this.setState((errType == 0 && errCode == 0) ? State.DELETING : State.FAILURE);
                return profileResponse3;
            }
            long curTopicId = FinderProfileFeedLoader.this.getCurTopicId();
            long j16 = r6Var.f235680h;
            if (j16 != curTopicId) {
                return null;
            }
            FinderProfileFeedLoader.this.setState((errType == 0 && errCode == 0) ? State.LOADED : State.FAILURE);
            boolean z18 = (errType == 0 && errCode == 0) ? r6Var.f235687r : true;
            boolean z19 = (errType == 0 && errCode == 0) ? r6Var.f235688s : false;
            List<FinderItem> listMergeLocalData = r6Var.f235686q;
            if (listMergeLocalData == null) {
                listMergeLocalData = new LinkedList<>();
            }
            ArrayList arrayList2 = new ArrayList();
            com.tencent.mm.modelbase.o oVar = r6Var.f235684o;
            if (i16 == 1) {
                if (j16 == 0) {
                    listMergeLocalData = mergeLocalData(listMergeLocalData, r6Var.f235679g, 0, Integer.MAX_VALUE);
                    arrayList2.addAll(r6Var.T());
                }
                FinderProfileFeedLoader.this.setShowJustWatchDirectJump(r6Var.A);
                com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageResponse");
                collection_list_info = ((FinderUserPageResponse) fVar2).getCollection_list_info();
                list = listMergeLocalData;
            } else {
                list = listMergeLocalData;
                collection_list_info = null;
            }
            pa paVar = (pa) bv4.n0.c(pa.class);
            String username = FinderProfileFeedLoader.this.getUsername();
            String strF = np2.c.f(FinderProfileFeedLoader.this.getContextObj());
            List list2 = r6Var.f235686q;
            ts0 ts0Var = collection_list_info;
            if (list2 != null) {
                z16 = z19;
                arrayList = new ArrayList(ph5.d0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((FinderItem) it.next()).getFeedObject().getId()));
                }
            } else {
                z16 = z19;
                arrayList = null;
            }
            ((dz0.d2) paVar).Vc(username, strF, arrayList);
            boolean z26 = z16;
            ProfileResponse profileResponse4 = new ProfileResponse(errType, errCode, errMsg, arrayList2, j16 == 0);
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
            Iterator<T> it5 = list.iterator();
            while (it5.hasNext()) {
                arrayList3.add(dl2.t.f214868a.p((FinderItem) it5.next()));
            }
            FinderProfileFeedLoader finderProfileFeedLoader = FinderProfileFeedLoader.this;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : arrayList3) {
                if (!(finderProfileFeedLoader.getNeedToFilterLiveData() && ((BaseFinderFeed) obj).getFeedObject().getMediaType() == 9)) {
                    arrayList4.add(obj);
                }
            }
            if (i16 == 1) {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : arrayList4) {
                    if (((BaseFinderFeed) obj2).A0()) {
                        arrayList5.add(obj2);
                    }
                }
                Iterator it6 = arrayList5.iterator();
                if (it6.hasNext()) {
                    next = it6.next();
                    if (it6.hasNext()) {
                        int createTime = ((BaseFinderFeed) next).getFeedObject().getCreateTime();
                        do {
                            Object next2 = it6.next();
                            int createTime2 = ((BaseFinderFeed) next2).getFeedObject().getCreateTime();
                            if (createTime < createTime2) {
                                next = next2;
                                createTime = createTime2;
                            }
                        } while (it6.hasNext());
                    }
                } else {
                    next = null;
                }
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) next;
                if (baseFinderFeed != null) {
                    baseFinderFeed.y1(true);
                }
            }
            profileResponse4.setIncrementList(arrayList4);
            profileResponse4.setPullType(i16);
            profileResponse4.setMaxid(r6Var.R());
            profileResponse4.setHasMore(z18);
            profileResponse4.setUpHasMore(z26);
            if (i16 == 98) {
                profileResponse4.setLastBuffer(r6Var.Q());
                profileResponse4.setUpLastBuffer(r6Var.U());
            } else if (i16 == 99) {
                profileResponse4.setUpLastBuffer(r6Var.U());
            } else {
                profileResponse4.setLastBuffer(r6Var.Q());
            }
            com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageResponse");
            profileResponse4.setAdFeedInfo(((FinderUserPageResponse) fVar3).getAd_info());
            profileResponse4.setCollectionInfoList(ts0Var);
            com.tencent.mm.network.v0 reqResp = r6Var.getReqResp();
            Integer numValueOf = (reqResp == null || (reqObj = reqResp.getReqObj()) == null) ? null : Integer.valueOf((int) reqObj.getBufferSize());
            com.tencent.mm.network.v0 reqResp2 = r6Var.getReqResp();
            Integer numValueOf2 = (reqResp2 == null || (respObj2 = reqResp2.getRespObj()) == null) ? null : Integer.valueOf((int) respObj2.getBufferSize());
            com.tencent.mm.network.v0 reqResp3 = r6Var.getReqResp();
            profileResponse4.setCgiProfile(new qp2.g(numValueOf, numValueOf2, (reqResp3 == null || (respObj = reqResp3.getRespObj()) == null) ? null : respObj.getProfile()));
            return profileResponse4;
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.y, com.tencent.mm.plugin.finder.feed.model.internal.p0
        public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
            kotlin.jvm.internal.o.g(callback, "callback");
            super.fetch(obj, callback, z16);
            FinderProfileFeedLoader.this.setState(State.LOADING);
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
        public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
            int i16;
            if (FinderProfileFeedLoader.this.isPullTopReq) {
                FinderProfileFeedLoader.this.isPullTopReq = false;
                i16 = 99;
            } else {
                i16 = 2;
            }
            int i17 = i16;
            long lastItem = FinderProfileFeedLoader.this.getLastItem();
            String username = FinderProfileFeedLoader.this.getUsername();
            com.tencent.mm.protobuf.g lastBuffer = FinderProfileFeedLoader.this.getLastBuffer(i17);
            al2 contextObj = FinderProfileFeedLoader.this.getContextObj();
            long curTopicId = FinderProfileFeedLoader.this.getCurTopicId();
            Long focusFeedId = FinderProfileFeedLoader.this.getFocusFeedId();
            return new g32.r6(username, lastItem, lastBuffer, i17, contextObj, FinderProfileFeedLoader.this.getTabType(), curTopicId, false, null, focusFeedId != null ? focusFeedId.longValue() : 0L, null, null, null, FinderProfileFeedLoader.this.getIsThreeColumn(), false, null, true, FinderProfileFeedLoader.this.getSourceInfo(), 56704, null);
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
        public List<Integer> getCmdIds() {
            return ph5.b0.c(3736);
        }

        /* JADX WARN: Removed duplicated region for block: B:92:0x007d  */
        @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader.ProfileResponse callInit() throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            /*
                Method dump skipped, instructions count: 281
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader.ProfileDataFetcher.callInit():com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader$ProfileResponse");
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
        public g32.r6 genRefreshNetScene() {
            int i16;
            String username = FinderProfileFeedLoader.this.getUsername();
            com.tencent.mm.protobuf.g lastBuffer = FinderProfileFeedLoader.this.isJumpRefreshReq ? FinderProfileFeedLoader.this.getLastBuffer() : null;
            if (FinderProfileFeedLoader.this.isJumpRefreshReq) {
                FinderProfileFeedLoader.this.isJumpRefreshReq = false;
                i16 = 98;
            } else {
                i16 = 1;
            }
            int i17 = i16;
            al2 contextObj = FinderProfileFeedLoader.this.getContextObj();
            long curTopicId = FinderProfileFeedLoader.this.getCurTopicId();
            Long focusFeedId = FinderProfileFeedLoader.this.getFocusFeedId();
            return new g32.r6(username, 0L, lastBuffer, i17, contextObj, FinderProfileFeedLoader.this.getTabType(), curTopicId, false, null, focusFeedId != null ? focusFeedId.longValue() : 0L, null, null, FinderProfileFeedLoader.this.getLiveNoticeId(), FinderProfileFeedLoader.this.getIsThreeColumn(), false, FinderProfileFeedLoader.this.getCollectionId(), true, FinderProfileFeedLoader.this.getSourceInfo(), 19840, null);
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010)\u001a\u00020'\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b,\u0010-R'\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006\u00a2\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&\u00a8\u0006."}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$ProfileResponse;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "Lsf2/j5;", "Ljava/util/ArrayList;", "Lwq4/vr2;", "Lkotlin/collections/ArrayList;", "filterList", "Ljava/util/ArrayList;", "getFilterList", "()Ljava/util/ArrayList;", "", "isRequestAll", "Z", "()Z", "", "maxid", "J", "getMaxid", "()J", "setMaxid", "(J)V", "upHasMore", "getUpHasMore", "setUpHasMore", "(Z)V", "Lcom/tencent/mm/protobuf/g;", "upLastBuffer", "Lcom/tencent/mm/protobuf/g;", "getUpLastBuffer", "()Lcom/tencent/mm/protobuf/g;", "setUpLastBuffer", "(Lcom/tencent/mm/protobuf/g;)V", "Lwq4/ts0;", "collectionInfoList", "Lwq4/ts0;", "getCollectionInfoList", "()Lwq4/ts0;", "setCollectionInfoList", "(Lwq4/ts0;)V", "", "errType", "errCode", "", "errMsg", "<init>", "(IILjava/lang/String;Ljava/util/ArrayList;Z)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class ProfileResponse extends IResponse<sf2.j5> {
        private ts0 collectionInfoList;
        private final ArrayList<vr2> filterList;
        private final boolean isRequestAll;
        private long maxid;
        private boolean upHasMore;
        private com.tencent.mm.protobuf.g upLastBuffer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileResponse(int i16, int i17, String str, ArrayList<vr2> filterList, boolean z16) {
            super(i16, i17, str);
            kotlin.jvm.internal.o.g(filterList, "filterList");
            this.filterList = filterList;
            this.isRequestAll = z16;
        }

        public final ts0 getCollectionInfoList() {
            return this.collectionInfoList;
        }

        public final ArrayList<vr2> getFilterList() {
            return this.filterList;
        }

        public final long getMaxid() {
            return this.maxid;
        }

        public final boolean getUpHasMore() {
            return this.upHasMore;
        }

        public final com.tencent.mm.protobuf.g getUpLastBuffer() {
            return this.upLastBuffer;
        }

        /* renamed from: isRequestAll, reason: from getter */
        public final boolean getIsRequestAll() {
            return this.isRequestAll;
        }

        public final void setCollectionInfoList(ts0 ts0Var) {
            this.collectionInfoList = ts0Var;
        }

        public final void setMaxid(long j16) {
            this.maxid = j16;
        }

        public final void setUpHasMore(boolean z16) {
            this.upHasMore = z16;
        }

        public final void setUpLastBuffer(com.tencent.mm.protobuf.g gVar) {
            this.upLastBuffer = gVar;
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000bH\u0016J\u0010\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000bH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0016JF\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\u0010\u0016\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0016\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$ProfileSelfSearchFetcher;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/x;", "", "request", "Lcom/tencent/mm/plugin/finder/feed/model/internal/n0;", "Lsf2/j5;", "callback", "", "isAuto", "Loh5/f0;", "fetch", "Lcom/tencent/mm/modelbase/i;", "Lcom/tencent/mm/protobuf/f;", "genRefreshCgi", "genLoadMoreCgi", "Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "callInit", "", "errType", "errCode", "", "errMsg", "requestCgi", "resp", "dealOnSceneEnd", "<init>", "(Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public final class ProfileSelfSearchFetcher extends com.tencent.mm.plugin.finder.feed.model.internal.x {
        public ProfileSelfSearchFetcher() {
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
        public IResponse<sf2.j5> callInit() {
            z1 z1Var = new z1(0, 0, "", "", null, null, 0, null, null, 480, null);
            z1Var.setPullType(1000);
            s9 cache = FinderProfileFeedLoader.this.getCache();
            if (cache != null) {
                ArrayList arrayList = cache.f102466a;
                if (!(true ^ (arrayList == null || arrayList.isEmpty()))) {
                    cache = null;
                }
                if (cache != null) {
                    FinderProfileFeedLoader finderProfileFeedLoader = FinderProfileFeedLoader.this;
                    String tag = getTAG();
                    StringBuilder sb6 = new StringBuilder("FeedShareRelDataFetcher callInit: use old data list, size: ");
                    ArrayList arrayList2 = cache.f102466a;
                    sb6.append(arrayList2.size());
                    com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
                    z1Var.setIncrementList(arrayList2);
                    s9 cache2 = finderProfileFeedLoader.getCache();
                    z1Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
                }
            }
            return z1Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:66:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x00ae A[LOOP:1: B:71:0x00a8->B:73:0x00ae, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:76:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x00f4  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0128  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x015c  */
        @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.tencent.mm.plugin.finder.feed.model.internal.IResponse<sf2.j5> dealOnSceneEnd(int r23, int r24, java.lang.String r25, com.tencent.mm.modelbase.i r26, com.tencent.mm.protobuf.f r27) {
            /*
                Method dump skipped, instructions count: 385
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader.ProfileSelfSearchFetcher.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.i, com.tencent.mm.protobuf.f):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
        public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
            kotlin.jvm.internal.o.g(callback, "callback");
            super.fetch(obj, callback, z16);
            FinderProfileFeedLoader.this.setState(State.LOADING);
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
        public com.tencent.mm.modelbase.i genLoadMoreCgi() {
            return new g32.n0(FinderProfileFeedLoader.this.getFeedId(), FinderProfileFeedLoader.this.getNonceId(), 0, FinderProfileFeedLoader.this.getLastBuffer(), null, FinderProfileFeedLoader.this.getRequestScene(), null, null, FinderProfileFeedLoader.this.getSessionId(), null, FinderProfileFeedLoader.this.getContextObj(), 0.0f, 0.0f, 0, 0, 2, null, null, null, 0, null, null, null, null, FinderProfileFeedLoader.this.getSourceInfo(), null, null, 117406400, null);
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
        public com.tencent.mm.modelbase.i genRefreshCgi() {
            oh5.l lVar;
            if (FinderProfileFeedLoader.this.isPullTopReq) {
                FinderProfileFeedLoader.this.isPullTopReq = false;
                lVar = new oh5.l(19, FinderProfileFeedLoader.this.getUpLastBuffer());
            } else {
                lVar = new oh5.l(0, null);
            }
            int iIntValue = ((Number) lVar.f319907d).intValue();
            com.tencent.mm.protobuf.g gVar = (com.tencent.mm.protobuf.g) lVar.f319908e;
            return new g32.n0(FinderProfileFeedLoader.this.getFeedId(), FinderProfileFeedLoader.this.getNonceId(), 0, gVar, null, FinderProfileFeedLoader.this.getRequestScene(), null, null, FinderProfileFeedLoader.this.getSessionId(), null, FinderProfileFeedLoader.this.getContextObj(), 0.0f, 0.0f, 0, 0, Integer.valueOf(iIntValue), null, null, null, 0, null, null, null, null, FinderProfileFeedLoader.this.getSourceInfo(), null, null, 117406400, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$State;", "", "(Ljava/lang/String;I)V", TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, "LOADING", "LOADED", "FAILURE", "PRIVATE_LOCK", "BLOCKED", "DELETING", "EMPTY", "plugin-finder_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class State extends Enum<State> {
        private static final /* synthetic */ wh5.a $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State INIT = new State(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        public static final State LOADING = new State("LOADING", 1);
        public static final State LOADED = new State("LOADED", 2);
        public static final State FAILURE = new State("FAILURE", 3);
        public static final State PRIVATE_LOCK = new State("PRIVATE_LOCK", 4);
        public static final State BLOCKED = new State("BLOCKED", 5);
        public static final State DELETING = new State("DELETING", 6);
        public static final State EMPTY = new State("EMPTY", 7);

        private static final /* synthetic */ State[] $values() {
            return new State[]{INIT, LOADING, LOADED, FAILURE, PRIVATE_LOCK, BLOCKED, DELETING, EMPTY};
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = wh5.b.a(stateArr$values);
        }

        private State(String str, int i16) {
            super(str, i16);
        }

        public static wh5.a getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader$onFetchDone$2 */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.q implements di5.a {
        public AnonymousClass2() {
            super(0);
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m113invoke();
            return oh5.f0.f319900a;
        }

        /* renamed from: invoke */
        public final void m113invoke() {
            FinderProfileFeedLoader.this.setLoadingMore(true);
            FinderProfileFeedLoader.this.doJumpRefresh();
        }
    }

    public /* synthetic */ FinderProfileFeedLoader(com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var, String str, al2 al2Var, boolean z16, boolean z17, int i16, di5.a aVar, boolean z18, long j16, String str2, int i17, String str3, ws3 ws3Var, int i18, kotlin.jvm.internal.i iVar) {
        this(m0Var, str, al2Var, (i18 & 8) != 0 ? false : z16, (i18 & 16) != 0 ? false : z17, (i18 & 32) != 0 ? 0 : i16, (i18 & 64) != 0 ? null : aVar, (i18 & 128) != 0 ? false : z18, (i18 & 256) != 0 ? 0L : j16, (i18 & 512) != 0 ? "" : str2, (i18 & 1024) != 0 ? 0 : i17, (i18 & 2048) != 0 ? "" : str3, (i18 & 4096) != 0 ? null : ws3Var);
    }

    public final void doJumpRefresh() {
        this.isJumpRefreshReq = true;
        requestRefresh();
    }

    public final void callOnNextFetch(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.callOnNextFetchQueue.add(callback);
    }

    public final void clearMarkRead() {
        if (getFocusFeedId() != null) {
            Long focusFeedId = getFocusFeedId();
            if (focusFeedId != null && focusFeedId.longValue() == -1) {
                return;
            }
            this.readFeedId = null;
            this.poiInteractionInfo = null;
            this.readExist = false;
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
                    if (baseFinderFeed.getMarkRead()) {
                        baseFinderFeed.i1(false);
                        baseFinderFeed.r1(null);
                        getDispatcher().c(i16, 1, 2001);
                    }
                }
                i16 = i17;
            }
        }
    }

    public final void clearStoreCache() {
        getStore().f102649f.clear();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return this.isFromProfileSearch ? new ProfileSelfSearchFetcher() : new ProfileDataFetcher();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new com.tencent.mm.plugin.finder.feed.model.internal.h() { // from class: com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader.createDataMerger.1
            public AnonymousClass1() {
                super(FinderProfileFeedLoader.this, false, 1, null);
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
            public com.tencent.mm.plugin.finder.feed.model.internal.x0 mergeDataAndNotify(int cmd, List<? extends sf2.j5> insList, boolean isNeedClear, Object request) {
                if (cmd == 12) {
                    if (insList == null) {
                        insList = new ArrayList<>();
                    }
                    return mergeRefresh(cmd, insList, isNeedClear, request);
                }
                if (cmd == 14) {
                    if (insList == null) {
                        insList = new ArrayList<>();
                    }
                    return mergePullTop(insList, cmd, request);
                }
                if (cmd != 15) {
                    return super.mergeDataAndNotify(cmd, insList, isNeedClear, request);
                }
                if (insList == null) {
                    insList = new ArrayList<>();
                }
                return mergeSlideUpPullTop(insList, cmd, request);
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
            public void mergeLoadMore(IResponse<sf2.j5> response, di5.l lVar) {
                com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var;
                kotlin.jvm.internal.o.g(response, "response");
                boolean z16 = response.getPullType() == 99;
                s65.q3 q3Var = new s65.q3(1);
                List<T> incrementList = response.getIncrementList();
                q3Var.f352594g = incrementList != 0 ? incrementList.isEmpty() : true;
                q3Var.f352593f = response.getHasMore();
                if (z16) {
                    b1Var = new com.tencent.mm.plugin.finder.feed.model.internal.b1(14, response.getIncrementList(), false, null, 12, null);
                } else {
                    b1Var = new com.tencent.mm.plugin.finder.feed.model.internal.b1(response.getHasMore() ? 1 : 5, response.getIncrementList(), false, null, 12, null);
                }
                ah0.v.V(new FinderProfileFeedLoader$createDataMerger$1$mergeLoadMore$1(this, b1Var, q3Var, z16, FinderProfileFeedLoader.this, lVar, response));
            }

            public final com.tencent.mm.plugin.finder.feed.model.internal.x0 mergePullTop(List<? extends sf2.j5> newList, int cmd, Object request) {
                kotlin.jvm.internal.o.g(newList, "newList");
                com.tencent.mm.plugin.finder.feed.model.internal.x0 x0Var = new com.tencent.mm.plugin.finder.feed.model.internal.x0(0, newList.size(), new LinkedList(), false, false, 24, null);
                FinderProfileFeedLoader.this.getDataList().addAll(0, newList);
                FinderProfileFeedLoader.this.getDispatcher().b(0, FinderProfileFeedLoader.this.getDataList().size());
                di5.p scrollCallback = FinderProfileFeedLoader.this.getScrollCallback();
                if (scrollCallback != null) {
                    scrollCallback.invoke(Integer.valueOf(newList.size()), Integer.valueOf(FinderProfileFeedLoader.this.getDataList().size()));
                }
                return x0Var;
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
            public void mergeRefresh(IResponse<sf2.j5> response, di5.l lVar) {
                oh5.l lVar2;
                kotlin.jvm.internal.o.g(response, "response");
                if (response.getPullType() == 19) {
                    s65.q3 q3Var = new s65.q3(1);
                    List<T> incrementList = response.getIncrementList();
                    q3Var.f352594g = incrementList != 0 ? incrementList.isEmpty() : true;
                    q3Var.f352593f = response.getHasMore();
                    lVar2 = new oh5.l(q3Var, new com.tencent.mm.plugin.finder.feed.model.internal.b1(15, response.getIncrementList(), false, null, 12, null));
                } else {
                    lVar2 = response instanceof z1 ? new oh5.l(new s65.q3(0), new com.tencent.mm.plugin.finder.feed.model.internal.b1(12, response.getIncrementList(), false, null, 12, null)) : new oh5.l(new s65.q3(0), new com.tencent.mm.plugin.finder.feed.model.internal.b1(7, response.getIncrementList(), false, null, 12, null));
                }
                ah0.v.V(new FinderProfileFeedLoader$createDataMerger$1$mergeRefresh$1(this, (com.tencent.mm.plugin.finder.feed.model.internal.b1) lVar2.f319908e, (s65.q3) lVar2.f319907d, FinderProfileFeedLoader.this, lVar, response));
            }

            public final com.tencent.mm.plugin.finder.feed.model.internal.x0 mergeSlideUpPullTop(List<? extends sf2.j5> newList, int cmd, Object request) {
                kotlin.jvm.internal.o.g(newList, "newList");
                com.tencent.mm.plugin.finder.feed.model.internal.x0 x0Var = new com.tencent.mm.plugin.finder.feed.model.internal.x0(0, newList.size(), new LinkedList(), false, false, 24, null);
                FinderProfileFeedLoader.this.getDataList().addAll(0, newList);
                FinderProfileFeedLoader.this.getDispatcher().d(0, newList.size());
                di5.p scrollCallback = FinderProfileFeedLoader.this.getScrollCallback();
                if (scrollCallback != null) {
                    scrollCallback.invoke(Integer.valueOf(newList.size()), Integer.valueOf(FinderProfileFeedLoader.this.getDataList().size()));
                }
                return x0Var;
            }

            public final com.tencent.mm.plugin.finder.feed.model.internal.x0 mergeRefresh(int cmd, List<? extends sf2.j5> newList, boolean isNeedClear, Object request) {
                kotlin.jvm.internal.o.g(newList, "newList");
                com.tencent.mm.plugin.finder.feed.model.internal.x0 x0Var = new com.tencent.mm.plugin.finder.feed.model.internal.x0(0, newList.size(), new LinkedList(), false, false, 24, null);
                FinderProfileFeedLoader finderProfileFeedLoader = FinderProfileFeedLoader.this;
                Iterator<? extends sf2.j5> it = newList.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    if (it.next().getItemId() == finderProfileFeedLoader.getFeedId()) {
                        break;
                    }
                    i16++;
                }
                int i17 = i16 + 1;
                FinderProfileFeedLoader.this.getDataList().clear();
                FinderProfileFeedLoader.this.getDataList().addAll(newList);
                if (i16 != -1) {
                    FinderProfileFeedLoader.this.getDispatcher().d(0, i16);
                    FinderProfileFeedLoader.this.getDispatcher().d(i17, FinderProfileFeedLoader.this.getDataList().size() - i17);
                } else {
                    FinderProfileFeedLoader.this.getDispatcher().a();
                }
                return x0Var;
            }
        };
    }

    public final CacheState getCachedState() {
        return this.cachedState;
    }

    public final di5.a getCantShowBtn() {
        return this.cantShowBtn;
    }

    public final di5.l getClickToLoadJustWatch() {
        return this.clickToLoadJustWatch;
    }

    public final Long getCollectionId() {
        return this.collectionId;
    }

    public final ts0 getCollectionInfoList() {
        return this.collectionInfoList;
    }

    public final long getCurTopicId() {
        return this.curTopicId;
    }

    public final long getFeedId() {
        return this.feedId;
    }

    public final di5.l getFetchEndCallback() {
        return this.fetchEndCallback;
    }

    public final Long getFocusFeedId() {
        rg2 rg2Var = this.poiInteractionInfo;
        return rg2Var != null ? Long.valueOf(rg2Var.getLong(1)) : this.readFeedId;
    }

    public final di5.l getHandleStickyEvent() {
        return this.handleStickyEvent;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final di5.p getJustWathcedCallback() {
        return this.justWathcedCallback;
    }

    public final com.tencent.mm.protobuf.g getLastBuffer(int pullType) {
        return pullType == 99 ? this.upLastBuffer : getLastBuffer();
    }

    public final long getLastItem() {
        int size = getDataList().size();
        while (true) {
            size--;
            if (-1 >= size) {
                return 0L;
            }
            sf2.j5 j5Var = (sf2.j5) getDataList().get(size);
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                if (baseFinderFeed.getFeedObject().getId() != 0) {
                    return baseFinderFeed.getFeedObject().getId();
                }
            }
        }
    }

    public final String getLiveNoticeId() {
        return this.liveNoticeId;
    }

    public final boolean getNeedToFilterLiveData() {
        return this.needToFilterLiveData;
    }

    public final String getNonceId() {
        return this.nonceId;
    }

    public final di5.p getOnFetchCallback() {
        return this.onFetchCallback;
    }

    public final di5.a getOnFilterDataChanged() {
        return this.onFilterDataChanged;
    }

    public final di5.a getOnLoadMore() {
        return this.onLoadMore;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int getPageName() {
        return ((this.username.length() == 0) || kotlin.jvm.internal.o.b(this.username, np2.c.f(getContextObj()))) ? 1 : 3;
    }

    public final rg2 getPoiInteractionInfo() {
        return this.poiInteractionInfo;
    }

    public final boolean getReadExist() {
        return this.readExist;
    }

    public final Long getReadFeedId() {
        return this.readFeedId;
    }

    public final di5.p getRefreshPullTopStatusCallback() {
        return this.refreshPullTopStatusCallback;
    }

    public final int getRequestScene() {
        return this.requestScene;
    }

    public final di5.p getScrollCallback() {
        return this.scrollCallback;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final int getShowJustWatchDirectJump() {
        return this.showJustWatchDirectJump;
    }

    public final ws3 getSourceInfo() {
        return this.sourceInfo;
    }

    public final State getState() {
        return this.state;
    }

    public final int getTabType() {
        return this.tabType;
    }

    public final di5.l getTopFetchEndCallback() {
        return this.topFetchEndCallback;
    }

    public final ArrayList<vr2> getTopicFilterList() {
        return this.topicFilterList;
    }

    public final boolean getUpContinueFlag() {
        return this.upContinueFlag;
    }

    public final com.tencent.mm.protobuf.g getUpLastBuffer() {
        return this.upLastBuffer;
    }

    public final String getUsername() {
        return this.username;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean interceptPostStart() {
        return (this.curTopicId == 0 && kotlin.jvm.internal.o.b(this.username, np2.c.f(getContextObj()))) ? false : true;
    }

    /* renamed from: isFromProfileSearch, reason: from getter */
    public final boolean getIsFromProfileSearch() {
        return this.isFromProfileSearch;
    }

    /* renamed from: isJustWatchingCallback, reason: from getter */
    public final di5.l getIsJustWatchingCallback() {
        return this.isJustWatchingCallback;
    }

    /* renamed from: isLoadingMore, reason: from getter */
    public final boolean getIsLoadingMore() {
        return this.isLoadingMore;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean isObservePostEvent() {
        return true;
    }

    /* renamed from: isPreLoadMore, reason: from getter */
    public final boolean getIsPreLoadMore() {
        return this.isPreLoadMore;
    }

    /* renamed from: isThreeColumn, reason: from getter */
    public final boolean getIsThreeColumn() {
        return this.isThreeColumn;
    }

    public final void markRead(IResponse<sf2.j5> response) {
        Collection<sf2.j5> incrementList;
        kotlin.jvm.internal.o.g(response, "response");
        Long focusFeedId = getFocusFeedId();
        if (focusFeedId == null || focusFeedId.longValue() == -1 || (incrementList = response.getIncrementList()) == null) {
            return;
        }
        for (sf2.j5 j5Var : incrementList) {
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                if (baseFinderFeed.getFeedObject().getId() == focusFeedId.longValue() && !baseFinderFeed.getFeedObject().isLiveFeed()) {
                    baseFinderFeed.i1(true);
                    baseFinderFeed.r1(this.poiInteractionInfo);
                    this.readExist = true;
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onAlive() {
        super.onAlive();
        alive();
        alive();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public void onDataChanged() {
        clearStoreCache();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        dead();
        dead();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse<sf2.j5> response) {
        di5.p pVar;
        boolean z16;
        di5.a aVar;
        LinkedList list;
        AbstractCollection dataList;
        di5.p pVar2;
        di5.p pVar3;
        di5.l lVar;
        di5.p pVar4;
        di5.l lVar2;
        di5.l lVar3;
        di5.p pVar5;
        kotlin.jvm.internal.o.g(response, "response");
        markRead(response);
        int i16 = 0;
        boolean z17 = 2 == response.getPullType() || 99 == response.getPullType() || 98 == response.getPullType();
        if (!isInitOperation(response) && (response instanceof ProfileResponse) && (pVar5 = this.onFetchCallback) != null) {
            pVar5.invoke(Boolean.valueOf(z17), response);
        }
        if ((response.getPullType() == 99 || response.getPullType() == 98) && (response instanceof ProfileResponse) && (pVar = this.refreshPullTopStatusCallback) != null) {
            pVar.invoke(Boolean.valueOf(((ProfileResponse) response).getUpHasMore()), Integer.valueOf(response.getPullType()));
        }
        if (z17) {
            this.isLoadingMore = false;
        } else if (response instanceof ProfileResponse) {
            ProfileResponse profileResponse = (ProfileResponse) response;
            if (profileResponse.getIsRequestAll()) {
                if (!profileResponse.getFilterList().isEmpty()) {
                    this.topicFilterList.clear();
                    this.topicFilterList.addAll(profileResponse.getFilterList());
                    z16 = true;
                } else {
                    z16 = false;
                }
                com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "topicFilterList refresh, size:" + this.topicFilterList.size(), null);
                ts0 collectionInfoList = profileResponse.getCollectionInfoList();
                this.collectionInfoList = collectionInfoList;
                if (collectionInfoList != null) {
                    z16 = true;
                }
                String tag = getF113903f();
                StringBuilder sb6 = new StringBuilder("collectionInfoList refresh, size:");
                ts0 ts0Var = this.collectionInfoList;
                sb6.append((ts0Var == null || (list = ts0Var.getList(0)) == null) ? null : Integer.valueOf(list.size()));
                sb6.append(", lastBuff:");
                ts0 ts0Var2 = this.collectionInfoList;
                sb6.append(ts0Var2 != null ? ts0Var2.getByteString(2) : null);
                com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
                if (z16 && (aVar = this.onFilterDataChanged) != null) {
                    aVar.invoke();
                }
            }
        }
        super.onFetchDone(response);
        this.hasMore = response.getHasMore();
        if (response.getPullType() != 99 && response.getPullType() != 19 && !this.hasMore && (lVar3 = this.fetchEndCallback) != null) {
            lVar3.invoke(response);
        }
        if (response.getPullType() == 19 && !response.getHasMore() && (lVar2 = this.topFetchEndCallback) != null) {
            lVar2.invoke(response);
        }
        this.cachedState = getDataListJustForAdapter().size() > 0 ? CacheState.WITH_CACHED : CacheState.NO_CACHE;
        if (1 == response.getPullType()) {
            if (this.readExist) {
                AbstractCollection dataList2 = getDataList();
                if (dataList2 != null) {
                    for (Object obj : dataList2) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        sf2.j5 j5Var = (sf2.j5) obj;
                        if (j5Var instanceof BaseFinderFeed) {
                            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                            long id6 = baseFinderFeed.getFeedObject().getId();
                            Long focusFeedId = getFocusFeedId();
                            if (focusFeedId != null && id6 == focusFeedId.longValue() && !baseFinderFeed.getFeedObject().isLiveFeed() && (pVar4 = this.justWathcedCallback) != null) {
                                Integer numValueOf = Integer.valueOf(i16);
                                Long focusFeedId2 = getFocusFeedId();
                                pVar4.invoke(numValueOf, Long.valueOf(focusFeedId2 != null ? focusFeedId2.longValue() : 0L));
                            }
                        }
                        i16 = i17;
                    }
                }
            } else if (this.showJustWatchDirectJump == 1 && (lVar = this.clickToLoadJustWatch) != null) {
                lVar.invoke(new AnonymousClass2());
            }
        } else if (98 == response.getPullType()) {
            for (Object obj2 : getDataList()) {
                int i18 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                sf2.j5 j5Var2 = (sf2.j5) obj2;
                if (j5Var2 instanceof BaseFinderFeed) {
                    BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) j5Var2;
                    long id7 = baseFinderFeed2.getFeedObject().getId();
                    Long focusFeedId3 = getFocusFeedId();
                    if (focusFeedId3 != null && id7 == focusFeedId3.longValue() && !baseFinderFeed2.getFeedObject().isLiveFeed() && (pVar3 = this.justWathcedCallback) != null) {
                        Integer numValueOf2 = Integer.valueOf(i16);
                        Long focusFeedId4 = getFocusFeedId();
                        pVar3.invoke(numValueOf2, Long.valueOf(focusFeedId4 != null ? focusFeedId4.longValue() : 0L));
                    }
                }
                i16 = i18;
            }
        } else if (z17 && this.readExist && (dataList = getDataList()) != null) {
            for (Object obj3 : dataList) {
                int i19 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                sf2.j5 j5Var3 = (sf2.j5) obj3;
                if (j5Var3 instanceof BaseFinderFeed) {
                    BaseFinderFeed baseFinderFeed3 = (BaseFinderFeed) j5Var3;
                    long id8 = baseFinderFeed3.getFeedObject().getId();
                    Long focusFeedId5 = getFocusFeedId();
                    if (focusFeedId5 != null && id8 == focusFeedId5.longValue() && !baseFinderFeed3.getFeedObject().isLiveFeed() && (pVar2 = this.justWathcedCallback) != null) {
                        Integer numValueOf3 = Integer.valueOf(i16);
                        Long focusFeedId6 = getFocusFeedId();
                        pVar2.invoke(numValueOf3, Long.valueOf(focusFeedId6 != null ? focusFeedId6.longValue() : 0L));
                    }
                }
                i16 = i19;
            }
        }
        LinkedList linkedList = new LinkedList(this.callOnNextFetchQueue);
        this.callOnNextFetchQueue.clear();
        Iterator it = linkedList.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            ((di5.l) it.next()).invoke(response);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchInitDone(IResponse<sf2.j5> initResponse) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(initResponse, "initResponse");
        dl2.s sVar = dl2.t.f214868a;
        Collection incrementList = initResponse.getIncrementList();
        if (incrementList != null) {
            List listG = ph5.j0.G(incrementList, BaseFinderFeed.class);
            arrayList = new ArrayList(ph5.d0.q(listG, 10));
            Iterator it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseFinderFeed) it.next()).getFeedObject());
            }
        } else {
            arrayList = null;
        }
        sVar.a(arrayList, getContextObj());
        super.onFetchInitDone(initResponse);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public BaseFinderFeed onPostStart(long j16, boolean isFromSns) {
        dl2.t.f214868a.f(j16);
        BaseFinderFeed baseFinderFeedOnPostStart = super.onPostStart(j16, isFromSns);
        this.cachedState = getDataListJustForAdapter().size() > 0 ? CacheState.WITH_CACHED : CacheState.NO_CACHE;
        return baseFinderFeedOnPostStart;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onSaveLastBuffer(IResponse<sf2.j5> response) {
        kotlin.jvm.internal.o.g(response, "response");
        int pullType = response.getPullType();
        if (pullType == 19) {
            z1 z1Var = response instanceof z1 ? (z1) response : null;
            this.upLastBuffer = z1Var != null ? z1Var.f102629d : null;
            return;
        }
        if (pullType == 98) {
            ProfileResponse profileResponse = response instanceof ProfileResponse ? (ProfileResponse) response : null;
            this.upLastBuffer = profileResponse != null ? profileResponse.getUpLastBuffer() : null;
            setLastBuffer(response.getLastBuffer());
        } else {
            if (pullType == 99) {
                ProfileResponse profileResponse2 = response instanceof ProfileResponse ? (ProfileResponse) response : null;
                this.upLastBuffer = profileResponse2 != null ? profileResponse2.getUpLastBuffer() : null;
                return;
            }
            setLastBuffer(response.getLastBuffer());
            if ((response instanceof z1) && this.upLastBuffer == null) {
                this.upLastBuffer = ((z1) response).f102629d;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public boolean requestLoadMore(boolean isAuto) {
        if (this.isLoadingMore) {
            com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "isLoadingMore return", null);
            return false;
        }
        this.isLoadingMore = true;
        di5.a aVar = this.onLoadMore;
        if (aVar != null) {
            aVar.invoke();
        }
        return super.requestLoadMore(isAuto);
    }

    public final void setCachedState(CacheState cacheState) {
        kotlin.jvm.internal.o.g(cacheState, "<set-?>");
        this.cachedState = cacheState;
    }

    public final void setCantShowBtn(di5.a aVar) {
        this.cantShowBtn = aVar;
    }

    public final void setClickToLoadJustWatch(di5.l lVar) {
        this.clickToLoadJustWatch = lVar;
    }

    public final void setCollectionId(Long l16) {
        this.collectionId = l16;
    }

    public final void setCollectionInfoList(ts0 ts0Var) {
        this.collectionInfoList = ts0Var;
    }

    public final void setCurTopicId(long j16) {
        this.curTopicId = j16;
    }

    public final void setFeedId(long j16) {
        this.feedId = j16;
    }

    public final void setFetchEndCallback(di5.l lVar) {
        this.fetchEndCallback = lVar;
    }

    public final void setHandleStickyEvent(di5.l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<set-?>");
        this.handleStickyEvent = lVar;
    }

    public final void setHasMore(boolean z16) {
        this.hasMore = z16;
    }

    public final void setJustWatchingCallback(di5.l lVar) {
        this.isJustWatchingCallback = lVar;
    }

    public final void setJustWathcedCallback(di5.p pVar) {
        this.justWathcedCallback = pVar;
    }

    public final void setLiveNoticeId(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.liveNoticeId = str;
    }

    public final void setLoadingMore(boolean z16) {
        this.isLoadingMore = z16;
    }

    public final void setNeedToFilterLiveData(boolean z16) {
        this.needToFilterLiveData = z16;
    }

    public final void setOnFetchCallback(di5.p pVar) {
        this.onFetchCallback = pVar;
    }

    public final void setOnFilterDataChanged(di5.a aVar) {
        this.onFilterDataChanged = aVar;
    }

    public final void setPoiInteractionInfo(rg2 rg2Var) {
        this.poiInteractionInfo = rg2Var;
    }

    public final void setReadExist(boolean z16) {
        this.readExist = z16;
    }

    public final void setReadFeedId(Long l16) {
        this.readFeedId = l16;
    }

    public final void setRefreshPullTopStatusCallback(di5.p pVar) {
        this.refreshPullTopStatusCallback = pVar;
    }

    public final void setScrollCallback(di5.p pVar) {
        this.scrollCallback = pVar;
    }

    public final void setShowJustWatchDirectJump(int i16) {
        this.showJustWatchDirectJump = i16;
    }

    public final void setSourceInfo(ws3 ws3Var) {
        this.sourceInfo = ws3Var;
    }

    public final void setState(State state) {
        kotlin.jvm.internal.o.g(state, "<set-?>");
        this.state = state;
    }

    public final void setTopFetchEndCallback(di5.l lVar) {
        this.topFetchEndCallback = lVar;
    }

    public final void setUpContinueFlag(boolean z16) {
        this.upContinueFlag = z16;
    }

    public final void setUpLastBuffer(com.tencent.mm.protobuf.g gVar) {
        this.upLastBuffer = gVar;
    }

    public final void slideUpPullTop() {
        this.isPullTopReq = true;
        requestRefresh();
    }

    public final void switchToTopic(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "switchToTopic " + j16, null);
        if (this.curTopicId != j16) {
            State state = this.state;
            State state2 = State.LOADED;
            if (state == state2) {
                z9 store = getStore();
                String key = String.valueOf(this.curTopicId);
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(getDataList());
                s9 s9Var = new s9(arrayList, getLastBuffer(), 0, null, null, 16, null);
                store.getClass();
                kotlin.jvm.internal.o.g(key, "key");
                store.f102649f.put(key, s9Var);
                com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "save cache of TopicId:" + this.curTopicId + ", size:" + getDataList().size(), null);
            }
            di5.a aVar = this.cantShowBtn;
            if (aVar != null) {
                aVar.invoke();
            }
            getDataList().clear();
            this.state = State.INIT;
            this.cachedState = CacheState.INIT;
            this.curTopicId = j16;
            s9 s9VarA = getStore().a(String.valueOf(j16));
            if (s9VarA == null) {
                this.cachedState = CacheState.NO_CACHE;
                requestRefresh();
                getDispatcher().a();
                return;
            }
            this.state = state2;
            this.cachedState = CacheState.WITH_CACHED;
            AbstractCollection dataList = getDataList();
            ArrayList arrayList2 = s9VarA.f102466a;
            dataList.addAll(arrayList2);
            setLastBuffer(s9VarA.f102467b);
            com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "restore cache, topicId:" + j16 + ", size:" + arrayList2, null);
            getDispatcher().a();
        }
    }

    public final void tryPullTopLoadMore() {
        this.isPullTopReq = true;
        BaseFeedLoader.requestLoadMore$default(this, false, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader$liveLifeListener$1] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader$feedStickyListener$1] */
    public FinderProfileFeedLoader(com.tencent.mm.plugin.finder.feed.model.internal.m0 scene, String username, al2 al2Var, boolean z16, boolean z17, int i16, di5.a aVar, boolean z18, long j16, String nonceId, int i17, String str, ws3 ws3Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        this.username = username;
        this.isPreLoadMore = z16;
        this.isThreeColumn = z17;
        this.tabType = i16;
        this.onLoadMore = aVar;
        this.isFromProfileSearch = z18;
        this.feedId = j16;
        this.nonceId = nonceId;
        this.requestScene = i17;
        this.sessionId = str;
        this.sourceInfo = ws3Var;
        this.liveNoticeId = "";
        this.state = State.INIT;
        this.cachedState = CacheState.INIT;
        this.hasMore = true;
        this.upContinueFlag = true;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.liveLifeListener = new IListener<FeedLiveLifeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader$liveLifeListener$1
            {
                this.__eventId = 1152752708;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(FeedLiveLifeEvent event) {
                kotlin.jvm.internal.o.g(event, "event");
                this.this$0.requestRefresh();
                return false;
            }
        };
        this.topicFilterList = new ArrayList<>();
        this.callOnNextFetchQueue = new LinkedList<>();
        this.feedStickyListener = new IListener<FeedStickyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader$feedStickyListener$1
            {
                this.__eventId = -1128941181;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(FeedStickyEvent event) {
                kotlin.jvm.internal.o.g(event, "event");
                if (event.f51599g.f213265a != 1000) {
                    return false;
                }
                this.this$0.getHandleStickyEvent().invoke(event);
                return false;
            }
        };
        this.handleStickyEvent = FinderProfileFeedLoader$handleStickyEvent$1.INSTANCE;
    }

    @Metadata(d1 = {"\u0000C\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\f0\u0001R\b\u0012\u0004\u0012\u00020\u00030\u0002J2\u0010\t\u001a\u00020\u00072\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00042\u001a\u0010\b\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016J2\u0010\n\u001a\u00020\u00072\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00042\u001a\u0010\b\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016J2\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J&\u0010\u0016\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J&\u0010\u0017\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J.\u0010\t\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a8\u0006\u0018"}, d2 = {"com/tencent/mm/plugin/finder/feed/model/FinderProfileFeedLoader$createDataMerger$1", "Lcom/tencent/mm/plugin/finder/feed/model/internal/h;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lsf2/j5;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "response", "Lkotlin/Function1;", "Loh5/f0;", "next", "mergeRefresh", "mergeLoadMore", "", "cmd", "", "insList", "", "isNeedClear", "", "request", "Lcom/tencent/mm/plugin/finder/feed/model/internal/x0;", "mergeDataAndNotify", "newList", "mergePullTop", "mergeSlideUpPullTop", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader$createDataMerger$1 */
    public static final class AnonymousClass1 extends com.tencent.mm.plugin.finder.feed.model.internal.h {
        public AnonymousClass1() {
            super(FinderProfileFeedLoader.this, false, 1, null);
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
        public com.tencent.mm.plugin.finder.feed.model.internal.x0 mergeDataAndNotify(int cmd, List<? extends sf2.j5> insList, boolean isNeedClear, Object request) {
            if (cmd == 12) {
                if (insList == null) {
                    insList = new ArrayList<>();
                }
                return mergeRefresh(cmd, insList, isNeedClear, request);
            }
            if (cmd == 14) {
                if (insList == null) {
                    insList = new ArrayList<>();
                }
                return mergePullTop(insList, cmd, request);
            }
            if (cmd != 15) {
                return super.mergeDataAndNotify(cmd, insList, isNeedClear, request);
            }
            if (insList == null) {
                insList = new ArrayList<>();
            }
            return mergeSlideUpPullTop(insList, cmd, request);
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
        public void mergeLoadMore(IResponse<sf2.j5> response, di5.l lVar) {
            com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var;
            kotlin.jvm.internal.o.g(response, "response");
            boolean z16 = response.getPullType() == 99;
            s65.q3 q3Var = new s65.q3(1);
            List<T> incrementList = response.getIncrementList();
            q3Var.f352594g = incrementList != 0 ? incrementList.isEmpty() : true;
            q3Var.f352593f = response.getHasMore();
            if (z16) {
                b1Var = new com.tencent.mm.plugin.finder.feed.model.internal.b1(14, response.getIncrementList(), false, null, 12, null);
            } else {
                b1Var = new com.tencent.mm.plugin.finder.feed.model.internal.b1(response.getHasMore() ? 1 : 5, response.getIncrementList(), false, null, 12, null);
            }
            ah0.v.V(new FinderProfileFeedLoader$createDataMerger$1$mergeLoadMore$1(this, b1Var, q3Var, z16, FinderProfileFeedLoader.this, lVar, response));
        }

        public final com.tencent.mm.plugin.finder.feed.model.internal.x0 mergePullTop(List<? extends sf2.j5> newList, int cmd, Object request) {
            kotlin.jvm.internal.o.g(newList, "newList");
            com.tencent.mm.plugin.finder.feed.model.internal.x0 x0Var = new com.tencent.mm.plugin.finder.feed.model.internal.x0(0, newList.size(), new LinkedList(), false, false, 24, null);
            FinderProfileFeedLoader.this.getDataList().addAll(0, newList);
            FinderProfileFeedLoader.this.getDispatcher().b(0, FinderProfileFeedLoader.this.getDataList().size());
            di5.p scrollCallback = FinderProfileFeedLoader.this.getScrollCallback();
            if (scrollCallback != null) {
                scrollCallback.invoke(Integer.valueOf(newList.size()), Integer.valueOf(FinderProfileFeedLoader.this.getDataList().size()));
            }
            return x0Var;
        }

        @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
        public void mergeRefresh(IResponse<sf2.j5> response, di5.l lVar) {
            oh5.l lVar2;
            kotlin.jvm.internal.o.g(response, "response");
            if (response.getPullType() == 19) {
                s65.q3 q3Var = new s65.q3(1);
                List<T> incrementList = response.getIncrementList();
                q3Var.f352594g = incrementList != 0 ? incrementList.isEmpty() : true;
                q3Var.f352593f = response.getHasMore();
                lVar2 = new oh5.l(q3Var, new com.tencent.mm.plugin.finder.feed.model.internal.b1(15, response.getIncrementList(), false, null, 12, null));
            } else {
                lVar2 = response instanceof z1 ? new oh5.l(new s65.q3(0), new com.tencent.mm.plugin.finder.feed.model.internal.b1(12, response.getIncrementList(), false, null, 12, null)) : new oh5.l(new s65.q3(0), new com.tencent.mm.plugin.finder.feed.model.internal.b1(7, response.getIncrementList(), false, null, 12, null));
            }
            ah0.v.V(new FinderProfileFeedLoader$createDataMerger$1$mergeRefresh$1(this, (com.tencent.mm.plugin.finder.feed.model.internal.b1) lVar2.f319908e, (s65.q3) lVar2.f319907d, FinderProfileFeedLoader.this, lVar, response));
        }

        public final com.tencent.mm.plugin.finder.feed.model.internal.x0 mergeSlideUpPullTop(List<? extends sf2.j5> newList, int cmd, Object request) {
            kotlin.jvm.internal.o.g(newList, "newList");
            com.tencent.mm.plugin.finder.feed.model.internal.x0 x0Var = new com.tencent.mm.plugin.finder.feed.model.internal.x0(0, newList.size(), new LinkedList(), false, false, 24, null);
            FinderProfileFeedLoader.this.getDataList().addAll(0, newList);
            FinderProfileFeedLoader.this.getDispatcher().d(0, newList.size());
            di5.p scrollCallback = FinderProfileFeedLoader.this.getScrollCallback();
            if (scrollCallback != null) {
                scrollCallback.invoke(Integer.valueOf(newList.size()), Integer.valueOf(FinderProfileFeedLoader.this.getDataList().size()));
            }
            return x0Var;
        }

        public final com.tencent.mm.plugin.finder.feed.model.internal.x0 mergeRefresh(int cmd, List<? extends sf2.j5> newList, boolean isNeedClear, Object request) {
            kotlin.jvm.internal.o.g(newList, "newList");
            com.tencent.mm.plugin.finder.feed.model.internal.x0 x0Var = new com.tencent.mm.plugin.finder.feed.model.internal.x0(0, newList.size(), new LinkedList(), false, false, 24, null);
            FinderProfileFeedLoader finderProfileFeedLoader = FinderProfileFeedLoader.this;
            Iterator<? extends sf2.j5> it = newList.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (it.next().getItemId() == finderProfileFeedLoader.getFeedId()) {
                    break;
                }
                i16++;
            }
            int i17 = i16 + 1;
            FinderProfileFeedLoader.this.getDataList().clear();
            FinderProfileFeedLoader.this.getDataList().addAll(newList);
            if (i16 != -1) {
                FinderProfileFeedLoader.this.getDispatcher().d(0, i16);
                FinderProfileFeedLoader.this.getDispatcher().d(i17, FinderProfileFeedLoader.this.getDataList().size() - i17);
            } else {
                FinderProfileFeedLoader.this.getDispatcher().a();
            }
            return x0Var;
        }
    }
}
