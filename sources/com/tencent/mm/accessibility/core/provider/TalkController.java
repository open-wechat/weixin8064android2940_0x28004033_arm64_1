package com.tencent.mm.accessibility.core.provider;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import di5.p;
import gl.d4;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ph5.n0;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0016\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J \u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\u000e\u001a\u00020\nH\u0016R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b \u0010\u0013\u00a8\u0006#"}, d2 = {"Lcom/tencent/mm/accessibility/core/provider/TalkController;", "Lcom/tencent/mm/accessibility/core/provider/Provider;", "Loh5/f0;", "recordLongTimeGo", "Landroid/view/View;", "view", "Landroid/view/accessibility/AccessibilityNodeInfo;", "nodeInfo", "dealNodeInfo", "talk", "", d4.COL_ID, "", "talkString", "getAuthority", "longTimeGo", "Z", "", "TAG", "Ljava/lang/String;", "", "viewLastValueMap", "Ljava/util/Map;", "", "LONG_TIME_GO", "J", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "longTimeGoTask", "Ljava/lang/Runnable;", "lastTalkString", "<init>", "()V", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class TalkController extends Provider {
    public static final int $stable;
    public static final TalkController INSTANCE;
    private static final long LONG_TIME_GO = 1000;
    public static final String TAG = "MicroMsg.Acc.TalkController";
    private static final Handler handler;
    private static String lastTalkString;
    private static boolean longTimeGo;
    private static final Runnable longTimeGoTask;
    private static final Map<Integer, Boolean> viewLastValueMap;

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "", "view", "Landroid/view/View;", "config", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.TalkController$1 */
    public static final class AnonymousClass1 extends q implements p {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        @Override // di5.p
        public final List<Integer> invoke(View view, MMBaseAccessibilityConfig config) {
            Set<Integer> setKeySet;
            o.g(view, "view");
            o.g(config, "config");
            Map<Integer, l> map = config.getTalkMap$plugin_autoaccessibility_release().get(Integer.valueOf(view.getId()));
            if (map == null || (setKeySet = map.keySet()) == null) {
                return null;
            }
            return n0.Q0(setKeySet);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;", "invoke", "(Lcom/tencent/mm/accessibility/base/MMBaseAccessibilityConfig;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.mm.accessibility.core.provider.TalkController$dealNodeInfo$1 */
    public static final class C01291 extends q implements l {
        final /* synthetic */ AccessibilityNodeInfo $nodeInfo;
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01291(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super(1);
            this.$view = view;
            this.$nodeInfo = accessibilityNodeInfo;
        }

        @Override // di5.l
        public final Boolean invoke(MMBaseAccessibilityConfig it) {
            View viewFindRoot$plugin_autoaccessibility_release;
            int iIntValue;
            Integer num;
            o.g(it, "it");
            Map<Integer, l> map = it.getTalkMap$plugin_autoaccessibility_release().get(Integer.valueOf(this.$view.getId()));
            if (map != null && (viewFindRoot$plugin_autoaccessibility_release = it.findRoot$plugin_autoaccessibility_release(this.$view, n0.Q0(map.keySet()))) != null) {
                l lVar = map.get(Integer.valueOf(viewFindRoot$plugin_autoaccessibility_release.getId()));
                if (lVar == null && (lVar = map.get(TalkController.INSTANCE.getLayoutId(this.$view))) == null) {
                    return Boolean.FALSE;
                }
                boolean zBooleanValue = ((Boolean) lVar.invoke(this.$view)).booleanValue();
                Map map2 = TalkController.viewLastValueMap;
                Integer numValueOf = Integer.valueOf(this.$view.hashCode());
                Object obj = map2.get(numValueOf);
                if (obj == null) {
                    obj = Boolean.FALSE;
                    map2.put(numValueOf, obj);
                }
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                if (zBooleanValue && (zBooleanValue != zBooleanValue2 || TalkController.longTimeGo)) {
                    Map<Integer, Integer> map3 = it.getTalkStringMap$plugin_autoaccessibility_release().get(Integer.valueOf(this.$view.getId()));
                    if (map3 == null || (num = map3.get(Integer.valueOf(viewFindRoot$plugin_autoaccessibility_release.getId()))) == null) {
                        Integer num2 = map3 != null ? map3.get(TalkController.INSTANCE.getLayoutId(this.$view)) : null;
                        iIntValue = num2 != null ? num2.intValue() : 0;
                    } else {
                        iIntValue = num.intValue();
                    }
                    TalkController talkController = TalkController.INSTANCE;
                    if (!talkController.talkString(this.$view, iIntValue, this.$nodeInfo)) {
                        talkController.talk(this.$view, this.$nodeInfo);
                    }
                    talkController.logMsg(TalkController.TAG, this.$view, "Talk Success");
                    talkController.recordLongTimeGo();
                } else if (zBooleanValue) {
                    CharSequence contentDescription = this.$nodeInfo.getContentDescription();
                    if (contentDescription == null) {
                        contentDescription = this.$nodeInfo.getText();
                    }
                    if (contentDescription == null) {
                        contentDescription = "";
                    }
                    if (!o.b(TalkController.lastTalkString, contentDescription)) {
                        this.$view.announceForAccessibility(contentDescription);
                    }
                    TalkController.lastTalkString = contentDescription.toString();
                    TalkController.INSTANCE.recordLongTimeGo();
                }
                TalkController.viewLastValueMap.put(Integer.valueOf(this.$view.hashCode()), Boolean.valueOf(zBooleanValue));
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
    }

    static {
        TalkController talkController = new TalkController();
        INSTANCE = talkController;
        longTimeGo = true;
        viewLastValueMap = new LinkedHashMap();
        handler = new Handler(Looper.getMainLooper());
        longTimeGoTask = new Runnable() { // from class: com.tencent.mm.accessibility.core.provider.TalkController$longTimeGoTask$1
            @Override // java.lang.Runnable
            public final void run() {
                TalkController.longTimeGo = true;
            }
        };
        lastTalkString = "";
        talkController.addRootIdMapper$plugin_autoaccessibility_release(AnonymousClass1.INSTANCE);
        $stable = 8;
    }

    private TalkController() {
    }

    public final void recordLongTimeGo() {
        longTimeGo = false;
        Handler handler2 = handler;
        Runnable runnable = longTimeGoTask;
        handler2.removeCallbacks(runnable);
        handler2.postDelayed(runnable, 1000L);
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public void dealNodeInfo(View view, AccessibilityNodeInfo nodeInfo) {
        o.g(view, "view");
        o.g(nodeInfo, "nodeInfo");
        getConfig(view, new C01291(view, nodeInfo));
    }

    @Override // com.tencent.mm.accessibility.core.provider.Provider
    public int getAuthority() {
        return 1;
    }

    public final void talk(View view, AccessibilityNodeInfo nodeInfo) {
        o.g(view, "view");
        o.g(nodeInfo, "nodeInfo");
        CharSequence contentDescription = nodeInfo.getContentDescription();
        if (contentDescription == null) {
            contentDescription = nodeInfo.getText();
        }
        if (contentDescription == null) {
            contentDescription = "";
        }
        lastTalkString = contentDescription.toString();
        logMsg(TAG, view, "talk self " + ((Object) contentDescription));
        view.announceForAccessibility(contentDescription);
    }

    public final boolean talkString(View view, int i16, AccessibilityNodeInfo nodeInfo) {
        o.g(view, "view");
        o.g(nodeInfo, "nodeInfo");
        try {
            String string = a3.f181960a.getString(i16);
            o.f(string, "getString(...)");
            CharSequence contentDescription = nodeInfo.getContentDescription();
            if (contentDescription == null) {
                contentDescription = nodeInfo.getText();
            }
            if (contentDescription == null) {
                contentDescription = "";
            }
            if (string.length() == 0) {
                return false;
            }
            view.announceForAccessibility(string);
            logMsg(TAG, view, "talk string ".concat(string));
            lastTalkString = contentDescription.toString();
            return true;
        } catch (Throwable th6) {
            m2.e(TAG, "talkString throw " + th6.getClass().getClass().getName() + ' ' + th6.getMessage() + " viewid:" + view.getId() + " stringid:" + i16 + ' ', null);
            return false;
        }
    }
}
