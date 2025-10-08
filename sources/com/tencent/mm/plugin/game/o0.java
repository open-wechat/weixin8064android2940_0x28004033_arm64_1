package com.tencent.mm.plugin.game;

import com.tencent.mm.autogen.events.GameCenterOperationEvent;
import com.tencent.mm.autogen.events.GameCommOperationEvent;
import com.tencent.mm.autogen.events.GameDebugSettingEvent;
import com.tencent.mm.autogen.events.GameDownloadReport4WebViewEvent;
import com.tencent.mm.autogen.events.GameJsApiCommandEvent;
import com.tencent.mm.autogen.events.GameMsgDownloadImgEvent;
import com.tencent.mm.autogen.events.GamePBCacheEvent;
import com.tencent.mm.autogen.events.GameWatchReportEvent;
import com.tencent.mm.autogen.events.GetGameDebugDownloaderTypeEvent;
import com.tencent.mm.autogen.events.ManualAuthEvent;
import com.tencent.mm.autogen.events.NotifyGameWebviewOperationEvent;
import com.tencent.mm.autogen.events.OpenGameCenterEvent;
import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import com.tencent.mm.autogen.events.QueryGameLifeMsgEvent;
import com.tencent.mm.autogen.events.QueryGameMessageEvent;
import com.tencent.mm.autogen.events.ReportGameCenterEvent;
import com.tencent.mm.autogen.events.ReportMsgClickEvent;
import com.tencent.mm.autogen.events.SetEntranceMsgExposureEvent;
import com.tencent.mm.autogen.events.ShowGameCenterEntranceEvent;
import com.tencent.mm.autogen.events.SwitcherEvent;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes9.dex */
public enum o0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f132162d = null;

    o0() {
    }

    @Override // zq.q
    public Object get() {
        Object n0Var = this.f132162d;
        if (n0Var == null) {
            synchronized (this) {
                n0Var = this.f132162d;
                if (n0Var == null) {
                    n0Var = new n0();
                    this.f132162d = n0Var;
                }
            }
        }
        return (n0) n0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, NotifyGameWebviewOperationEvent.class) || Objects.equals(obj, GameDownloadReport4WebViewEvent.class) || Objects.equals(obj, QueryGameMessageEvent.class) || Objects.equals(obj, SwitcherEvent.class) || Objects.equals(obj, GameCenterOperationEvent.class) || Objects.equals(obj, GameJsApiCommandEvent.class) || Objects.equals(obj, OpenGameCenterEvent.class) || Objects.equals(obj, ReportGameCenterEvent.class) || Objects.equals(obj, ReportMsgClickEvent.class) || Objects.equals(obj, GameDebugSettingEvent.class) || Objects.equals(obj, GetGameDebugDownloaderTypeEvent.class) || Objects.equals(obj, GameCommOperationEvent.class) || Objects.equals(obj, GameWatchReportEvent.class) || Objects.equals(obj, PostSyncTaskEvent.class) || Objects.equals(obj, ManualAuthEvent.class) || Objects.equals(obj, GameMsgDownloadImgEvent.class) || Objects.equals(obj, QueryGameLifeMsgEvent.class) || Objects.equals(obj, ShowGameCenterEntranceEvent.class) || Objects.equals(obj, GamePBCacheEvent.class) || Objects.equals(obj, SetEntranceMsgExposureEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n0.class.getName());
    }
}
