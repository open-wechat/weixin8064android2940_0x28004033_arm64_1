package com.tencent.mm.plugin.choosemsgfile.ui;

import android.widget.Button;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChooseMsgFileListUI f90238d;

    public e(ChooseMsgFileListUI chooseMsgFileListUI) {
        this.f90238d = chooseMsgFileListUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChooseMsgFileListUI chooseMsgFileListUI = this.f90238d;
        Button button = chooseMsgFileListUI.f90194p;
        Map map = chooseMsgFileListUI.f90191m.f254801b;
        button.setEnabled((map == null ? 0 : ((ConcurrentHashMap) map).size()) > 0);
    }
}
