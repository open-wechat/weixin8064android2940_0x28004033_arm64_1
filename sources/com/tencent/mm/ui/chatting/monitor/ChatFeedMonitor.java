package com.tencent.mm.ui.chatting.monitor;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.AbsListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;
import com.tencent.mm.ui.chatting.viewitems.a0;
import com.tencent.mm.ui.chatting.viewitems.n;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import h65.b;
import h65.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import jy1.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mz.m;
import nz.r;
import pp2.c;
import px1.h;
import px1.l;
import rg0.j1;
import rn0.q;
import s00.x0;
import s65.x;
import wq4.s12;
import wq4.xv5;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b7\u00108J,\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0007J6\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0005H\u0002J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J\"\u0010\u0015\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J$\u0010\u0016\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002J\u0012\u0010\u001b\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u001aH\u0002J\u0012\u0010\u001c\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u001aH\u0002J\u0012\u0010\u001d\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u001aH\u0002J\u0012\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007J\u0012\u0010!\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007J\b\u0010\"\u001a\u00020\bH\u0002R\u0014\u0010$\u001a\u00020#8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b$\u0010%R$\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u001e0&j\b\u0012\u0004\u0012\u00020\u001e`'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b(\u0010)R0\u0010,\u001a\u001e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000e0*j\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000e`+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b0\u0010/R\u0016\u00101\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00102\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b2\u0010/R\u0016\u00103\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b3\u0010/R\u0016\u00104\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b4\u0010/R\u0016\u00105\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b5\u0010/R\u0016\u00106\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b6\u0010/\u00a8\u00069"}, d2 = {"Lcom/tencent/mm/ui/chatting/monitor/ChatFeedMonitor;", "", "Landroid/view/View;", "listView", "adapter", "", "firstPostion", "visibleItemCount", "Loh5/f0;", "monitor", "feedView", "position", "firstPos", "Lh65/b;", "Lpx1/h;", "", "_getHellFeed", "view", "_getLiveFeedUIParams", "getY", "feed", "onFeedAppear", "onFeedDisappear", "Landroidx/appcompat/app/AppCompatActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "Landroid/app/Activity;", "initStatusBarHeight", "initActionBarHeight", "initScreenHeight", "Ljy1/e;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "registerListener", "unregisterListener", "resetCache", "", "TAG", "Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "listeners", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mChatFeedCache", "Ljava/util/HashMap;", "mFirstPostion", "I", "mVisibleItemCount", "mScreenRealHeight", "mScreenHeight", "mStatusBarHeight", "mActionBarHeight", "virtualKeyHeight", "chatFooterHeight", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ChatFeedMonitor {
    private static final String TAG = "HABBYGE-MALI.ChatFeedMonitor";
    private static int chatFooterHeight;
    private static int mActionBarHeight;
    private static int mScreenHeight;
    private static int mScreenRealHeight;
    private static int mStatusBarHeight;
    private static int virtualKeyHeight;
    public static final ChatFeedMonitor INSTANCE = new ChatFeedMonitor();
    private static final ArrayList<e> listeners = new ArrayList<>();
    private static final HashMap<String, h> mChatFeedCache = new HashMap<>();
    private static int mFirstPostion = -1;
    private static int mVisibleItemCount = -1;
    public static final int $stable = 8;

    private ChatFeedMonitor() {
    }

    private final b _getHellFeed(View feedView, int position, View listView, int firstPos) {
        int i16;
        Object objB;
        int integer;
        String strK;
        String string;
        String string2;
        String string3;
        String string4;
        int integer2;
        c2 adapter;
        if (!l.e(listView) || (i16 = firstPos + position) >= l.c(listView) || (objB = l.b(listView, i16)) == null || !(objB instanceof i8) || feedView.getTag() == null || !(feedView.getTag() instanceof ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder)) {
            return null;
        }
        Object tag = feedView.getTag();
        o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ChatingItemAppMsgFinderLiveFeed.AppMsgFinderLiveFeedHolder");
        ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder = (ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder) tag;
        a0 a0Var = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.chattingItem;
        if (a0Var == null) {
            return null;
        }
        String talkerUserName = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getTalkerUserName();
        if (!(a0Var instanceof n) && !(a0Var instanceof com.tencent.mm.ui.chatting.viewitems.l)) {
            return null;
        }
        i8 i8Var = (i8) objB;
        q qVarU = q.u(i8Var.X1());
        if (qVarU != null) {
            c cVar = (c) qVarU.x(c.class);
            if (cVar == null) {
                return null;
            }
            s12 s12Var = cVar.f329411b;
            string = s12Var.getString(2);
            string2 = s12Var.getString(0);
            string3 = s12Var.getString(1);
            string4 = s12Var.getString(3);
            integer = s12Var.getInteger(13);
            strK = qVarU.H;
            integer2 = s12Var.getInteger(44);
            if (x8.K0(strK) && i8Var.J0() == 1) {
                strK = j1.b().k();
            }
        } else {
            integer = -1;
            strK = null;
            string = null;
            string2 = null;
            string3 = null;
            string4 = null;
            integer2 = 0;
        }
        b bVar_getLiveFeedUIParams = _getLiveFeedUIParams(feedView);
        Integer num = (Integer) bVar_getLiveFeedUIParams.a(0);
        Integer num2 = (Integer) bVar_getLiveFeedUIParams.a(1);
        h hVar = new h();
        r rVar = (r) n0.c(r.class);
        long msgId = i8Var.getMsgId();
        ((m) rVar).getClass();
        hVar.f331678f = fx1.b.s(msgId);
        hVar.f331682j = strK;
        xv5 xv5Var = new xv5();
        hVar.f331673a = xv5Var;
        xv5Var.f414667d = string;
        hVar.f331675c = string2;
        hVar.f331676d = integer;
        hVar.f331677e = integer2;
        xv5Var.f414685y = string3;
        xv5Var.A = string4;
        hVar.f331683k = talkerUserName;
        if (TextUtils.isEmpty(string)) {
            hVar.f331673a.f414667d = String.valueOf(listView instanceof AbsListView ? ((AbsListView) listView).getItemIdAtPosition(i16) : (!(listView instanceof RecyclerView) || (adapter = ((RecyclerView) listView).getAdapter()) == null) ? Long.MIN_VALUE : adapter.getItemId(i16));
        }
        xv5 xv5Var2 = hVar.f331673a;
        o.d(num);
        xv5Var2.f414668e = num.intValue();
        xv5 xv5Var3 = hVar.f331673a;
        o.d(num2);
        xv5Var3.f414669f = num2.intValue();
        xv5 xv5Var4 = hVar.f331673a;
        int i17 = mScreenRealHeight;
        xv5Var4.f414670g = i17;
        int i18 = i17 - mScreenHeight;
        xv5Var4.f414671h = i18;
        int i19 = mStatusBarHeight;
        xv5Var4.f414672i = i19;
        int i26 = mActionBarHeight;
        if (i26 <= 0) {
            i26 = 144;
        }
        xv5Var4.f414673m = i26;
        hVar.f331674b = i16;
        int i27 = i19 + i26;
        int i28 = (i17 - i18) - chatFooterHeight;
        int i29 = xv5Var4.f414668e;
        boolean z16 = i29 < i28 && xv5Var4.f414669f + i29 > i27;
        long jP0 = i8Var.P0();
        String strC = zu4.o.c(i8Var);
        String strB = zu4.o.b(i8Var);
        String strIc = ((v4) ((x0) n0.c(x0.class))).ic(jP0, strC, strB, i8Var.getCreateTime());
        m2.j(TAG, "on live feed " + string2 + " exposed, msgId = " + jP0 + ", sender = " + strC + ", receiver = " + strB + ", gmsgId = " + strIc, null);
        hVar.f331684l = strIc;
        return j.c(hVar, Boolean.valueOf(z16));
    }

    private final b _getLiveFeedUIParams(View view) {
        int y16 = getY(view);
        float y17 = view.getY();
        int iA = x.a(view.getContext(), 6.0f);
        int iMax = Math.max(y16, (int) y17) + iA;
        int i16 = 721 - (iA * 2);
        if (view.getHeight() > 721) {
            iMax += 107;
        }
        return j.c(Integer.valueOf(iMax), Integer.valueOf(i16));
    }

    private final int getY(View view) {
        int[] iArr = new int[2];
        for (int i16 = 0; i16 < 2; i16++) {
            iArr[i16] = -1;
        }
        view.getLocationOnScreen(iArr);
        return iArr[1];
    }

    private final void init(AppCompatActivity appCompatActivity) throws Resources.NotFoundException {
        initStatusBarHeight(appCompatActivity);
        initActionBarHeight(appCompatActivity);
        initScreenHeight(appCompatActivity);
        m2.j(TAG, "init: mScreenRealHeight=" + mScreenRealHeight + ", mScreenHeight=" + mScreenHeight + ", mStatusBarHeight=" + mStatusBarHeight + ", mActionBarHeight=" + mActionBarHeight + ", chatFooterHeight=" + chatFooterHeight + ", virtualKeyHeight=" + virtualKeyHeight, null);
    }

    private final void initActionBarHeight(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            if (activity instanceof AppCompatActivity) {
                androidx.appcompat.app.b supportActionBar = ((AppCompatActivity) activity).getSupportActionBar();
                View viewJ = supportActionBar != null ? supportActionBar.j() : null;
                mActionBarHeight = viewJ != null ? viewJ.getHeight() : -1;
            }
        } catch (Exception e16) {
            m2.n(TAG, e16, "initBarHeight", new Object[0]);
        }
    }

    private final void initScreenHeight(Activity activity) {
        if (activity == null) {
            return;
        }
        Display defaultDisplay = null;
        try {
            Object systemService = a3.f181960a.getSystemService("window");
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            if (windowManager != null) {
                defaultDisplay = windowManager.getDefaultDisplay();
            }
        } catch (Exception unused) {
            WindowManager windowManager2 = activity.getWindowManager();
            if (windowManager2 != null) {
                defaultDisplay = windowManager2.getDefaultDisplay();
            }
        }
        if (defaultDisplay == null) {
            return;
        }
        Point point = new Point();
        defaultDisplay.getSize(point);
        Point point2 = new Point();
        defaultDisplay.getRealSize(point2);
        int i16 = point.y;
        mScreenHeight = i16;
        int i17 = point2.y;
        mScreenRealHeight = i17;
        int i18 = i17 - i16;
        if (i18 <= 0) {
            i18 = 0;
        }
        virtualKeyHeight = i18;
        Resources resources = activity.getResources();
        chatFooterHeight = resources != null ? resources.getDimensionPixelSize(R.dimen.dj) : x.a(a3.f181960a, 56.0f);
    }

    private final void initStatusBarHeight(Activity activity) throws Resources.NotFoundException {
        if (activity == null) {
            return;
        }
        Resources resources = activity.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", Platform.ANDROID));
        mStatusBarHeight = dimensionPixelSize;
        if (dimensionPixelSize <= 0) {
            mStatusBarHeight = resources.getDimensionPixelSize(R.dimen.wp);
        }
    }

    public static final void monitor(View view, Object obj, int i16, int i17) throws Resources.NotFoundException {
        ChatFeedMonitor chatFeedMonitor;
        b bVar_getHellFeed;
        if (view == null || obj == null) {
            return;
        }
        if (mScreenHeight <= 0) {
            ChatFeedMonitor chatFeedMonitor2 = INSTANCE;
            Context context = view.getContext();
            chatFeedMonitor2.init(context instanceof AppCompatActivity ? (AppCompatActivity) context : null);
        }
        if (i16 >= 0 && i17 > 0) {
            mFirstPostion = i16;
            mVisibleItemCount = i17;
        }
        int i18 = mVisibleItemCount;
        for (int i19 = 0; i19 < i18; i19++) {
            View viewA = l.a(view, i19);
            if (viewA != null && (bVar_getHellFeed = (chatFeedMonitor = INSTANCE)._getHellFeed(viewA, i19, view, mFirstPostion)) != null) {
                h hVar = (h) bVar_getHellFeed.a(0);
                Boolean bool = (Boolean) bVar_getHellFeed.a(1);
                o.d(bool);
                if (bool.booleanValue()) {
                    HashMap<String, h> map = mChatFeedCache;
                    if (!map.containsKey(hVar.f331678f)) {
                        String msgId = hVar.f331678f;
                        o.f(msgId, "msgId");
                        map.put(msgId, hVar);
                        chatFeedMonitor.onFeedAppear(obj, hVar, viewA);
                    }
                } else {
                    HashMap<String, h> map2 = mChatFeedCache;
                    if (map2.containsKey(hVar.f331678f)) {
                        map2.remove(hVar.f331678f);
                        chatFeedMonitor.onFeedDisappear(obj, hVar, viewA);
                    }
                }
            }
        }
    }

    private final void onFeedAppear(Object obj, h hVar, View view) {
        Iterator<e> it = listeners.iterator();
        while (it.hasNext()) {
            it.next().b(obj, hVar, view);
        }
    }

    private final void onFeedDisappear(Object obj, h hVar, View view) {
        Iterator<e> it = listeners.iterator();
        while (it.hasNext()) {
            it.next().a(obj, hVar, view);
        }
    }

    public static final void registerListener(e eVar) {
        if (eVar == null) {
            return;
        }
        ArrayList<e> arrayList = listeners;
        if (arrayList.contains(eVar)) {
            return;
        }
        arrayList.add(eVar);
    }

    private final void resetCache() {
        mFirstPostion = -1;
        mVisibleItemCount = -1;
        mChatFeedCache.clear();
    }

    public static final void unregisterListener(e eVar) {
        INSTANCE.resetCache();
        if (eVar == null) {
            return;
        }
        listeners.remove(eVar);
    }
}
