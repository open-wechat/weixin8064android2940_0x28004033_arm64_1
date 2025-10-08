package com.tencent.mm.plugin.lite.config;

import com.google.gson.i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class LiteAppConfigModel {
    public LiteAppConfigStoreModel store = new LiteAppConfigStoreModel();
    public LiteAppConfigShareModel share = new LiteAppConfigShareModel();
    public LiteAppConfigSystemPermissionModel systemPermission = new LiteAppConfigSystemPermissionModel();
    public LiteAppConfigJsApiModel jsapi = new LiteAppConfigJsApiModel();
    public List<LiteAppConfigTriggerAction> triggerActions = new ArrayList();
    public boolean globalUpdate = false;

    public static class LiteAppConfigAction {
        public String name = "";
        public Object payload = new Object();
    }

    public static class LiteAppConfigHandler {
        public String type = "";
        public boolean withEventExtra = false;
        public LiteAppConfigAction action = new LiteAppConfigAction();
    }

    /* loaded from: classes10.dex */
    public static class LiteAppConfigJsApiModel {
        public List<String> allowedJsApiList = new ArrayList();
    }

    /* loaded from: classes6.dex */
    public static class LiteAppConfigShareModel {
        public List<String> allowedShareAppIdList = new ArrayList();
    }

    public static class LiteAppConfigStoreModel {
        public Boolean scheduleWakeUp = Boolean.FALSE;
    }

    /* loaded from: classes10.dex */
    public static class LiteAppConfigSystemPermissionModel {
        public String businessScene = "0";
        public String businessName = "liteapp";
    }

    /* loaded from: classes6.dex */
    public static class LiteAppConfigTriggerAction {
        public List<LiteAppConfigTriggerWhen> when = new ArrayList();
        public List<LiteAppConfigHandler> handlers = new ArrayList();
    }

    /* loaded from: classes6.dex */
    public static class LiteAppConfigTriggerWhen {
        public String eventName = "";
        public Object condition = new Object();
    }

    public String toString() {
        return new i().g(this);
    }
}
