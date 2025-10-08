package com.tencent.thumbplayer.tplayer.plugins;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public class TPPluginManager implements ITPPluginManager {
    private CopyOnWriteArrayList<ITPPluginBase> mPluginList = new CopyOnWriteArrayList<>();

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginManager
    public void addPlugin(ITPPluginBase iTPPluginBase) {
        CopyOnWriteArrayList<ITPPluginBase> copyOnWriteArrayList = this.mPluginList;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.contains(iTPPluginBase)) {
            return;
        }
        iTPPluginBase.onAttach();
        this.mPluginList.add(iTPPluginBase);
    }

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginBase
    public void onAttach() {
    }

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginBase
    public void onDetach() {
    }

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginBase
    public void onEvent(int i16, int i17, int i18, String str, Object obj) {
        CopyOnWriteArrayList<ITPPluginBase> copyOnWriteArrayList = this.mPluginList;
        if (copyOnWriteArrayList != null) {
            Iterator<ITPPluginBase> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ITPPluginBase next = it.next();
                if (next != null) {
                    next.onEvent(i16, i17, i18, str, obj);
                }
            }
        }
    }

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginManager
    public void release() {
        CopyOnWriteArrayList<ITPPluginBase> copyOnWriteArrayList = this.mPluginList;
        if (copyOnWriteArrayList != null) {
            Iterator<ITPPluginBase> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ITPPluginBase next = it.next();
                if (next != null) {
                    next.onDetach();
                }
            }
            this.mPluginList.clear();
        }
        this.mPluginList = null;
    }

    @Override // com.tencent.thumbplayer.tplayer.plugins.ITPPluginManager
    public void removePlugin(ITPPluginBase iTPPluginBase) {
        if (this.mPluginList != null) {
            iTPPluginBase.onDetach();
            this.mPluginList.remove(iTPPluginBase);
        }
    }
}
