package com.tencent.mm.ui.chatting;

import com.tencent.mm.R;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class c7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingSendDataToDeviceUI f186880d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f186881e;

    public c7(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI, List list) {
        this.f186880d = chattingSendDataToDeviceUI;
        this.f186881e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f186880d;
        chattingSendDataToDeviceUI.T.clear();
        chattingSendDataToDeviceUI.T.addAll(this.f186881e);
        WxRecyclerAdapter wxRecyclerAdapter = chattingSendDataToDeviceUI.M;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
        Iterator it = chattingSendDataToDeviceUI.R.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((NetworkDeviceInfo) next).f62743d, chattingSendDataToDeviceUI.J1)) {
                    break;
                }
            }
        }
        if (next == null) {
            NetworkDeviceInfo networkDeviceInfo = new NetworkDeviceInfo();
            networkDeviceInfo.f62751o = true;
            networkDeviceInfo.f62743d = chattingSendDataToDeviceUI.J1;
            networkDeviceInfo.f62745f = chattingSendDataToDeviceUI.getString(R.string.c47);
            chattingSendDataToDeviceUI.R.add(networkDeviceInfo);
        }
    }
}
