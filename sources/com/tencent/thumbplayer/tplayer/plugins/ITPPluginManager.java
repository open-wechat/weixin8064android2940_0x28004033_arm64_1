package com.tencent.thumbplayer.tplayer.plugins;

/* loaded from: classes14.dex */
public interface ITPPluginManager extends ITPPluginBase {
    void addPlugin(ITPPluginBase iTPPluginBase);

    void release();

    void removePlugin(ITPPluginBase iTPPluginBase);
}
