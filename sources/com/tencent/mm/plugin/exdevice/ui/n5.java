package com.tencent.mm.plugin.exdevice.ui;

import java.util.LinkedList;
import java.util.List;
import wq4.qj6;

/* loaded from: classes10.dex */
public class n5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f94044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExdeviceRankDataSourceUI f94045e;

    public n5(ExdeviceRankDataSourceUI exdeviceRankDataSourceUI, List list) {
        this.f94045e = exdeviceRankDataSourceUI;
        this.f94044d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceRankDataSourceUI exdeviceRankDataSourceUI = this.f94045e;
        LinkedList linkedList = (LinkedList) exdeviceRankDataSourceUI.f93787f.f94086d;
        linkedList.clear();
        List<qj6> list = this.f94044d;
        if (list != null && list.size() != 0) {
            for (qj6 qj6Var : list) {
                if (qj6Var != null) {
                    int i16 = ExdeviceRankDataSourceUI.f93785g;
                    o5 o5Var = new o5(null);
                    o5Var.f94063b = null;
                    o5Var.f94062a = qj6Var;
                    linkedList.add(o5Var);
                }
            }
        }
        exdeviceRankDataSourceUI.f93787f.notifyDataSetChanged();
    }
}
