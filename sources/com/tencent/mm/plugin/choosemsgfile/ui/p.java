package com.tencent.mm.plugin.choosemsgfile.ui;

import android.widget.Button;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChooseMsgFileUI f90249d;

    public p(ChooseMsgFileUI chooseMsgFileUI) {
        this.f90249d = chooseMsgFileUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChooseMsgFileUI chooseMsgFileUI = this.f90249d;
        Button button = chooseMsgFileUI.f90226v;
        Map map = chooseMsgFileUI.f90218n.f254801b;
        button.setEnabled((map == null ? 0 : ((ConcurrentHashMap) map).size()) > 0);
    }
}
