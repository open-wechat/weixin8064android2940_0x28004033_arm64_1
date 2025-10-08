package com.tencent.mm.plugin.lite.config;

import com.google.gson.i;

/* loaded from: classes12.dex */
public class LiteAppEngineConfigModel {
    public LiteAppEngineConfigStarTaskModel starTask = new LiteAppEngineConfigStarTaskModel();
    public LiteAppEngineConfigMinimizeTaskModel minimizeTask = new LiteAppEngineConfigMinimizeTaskModel();

    public static class LiteAppEngineConfigMinimizeTaskModel {
        public int aliveCount = 1;
        public int aliveTime = 180;
    }

    public static class LiteAppEngineConfigStarTaskModel {
        public int aliveCount = 1;
        public int aliveTime = 180;
    }

    public String toString() {
        return new i().g(this);
    }
}
