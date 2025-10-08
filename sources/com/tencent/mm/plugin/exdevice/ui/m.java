package com.tencent.mm.plugin.exdevice.ui;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceAddDataSourceUI f94015d;

    public m(ExdeviceAddDataSourceUI exdeviceAddDataSourceUI) {
        this.f94015d = exdeviceAddDataSourceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceAddDataSourceUI exdeviceAddDataSourceUI = this.f94015d;
        t tVar = exdeviceAddDataSourceUI.f93621f;
        List list = exdeviceAddDataSourceUI.f93622g;
        LinkedList linkedList = (LinkedList) tVar.f94117d;
        linkedList.clear();
        if (list != null && ((LinkedList) list).size() != 0) {
            linkedList.addAll(list);
        }
        exdeviceAddDataSourceUI.f93621f.notifyDataSetChanged();
    }
}
