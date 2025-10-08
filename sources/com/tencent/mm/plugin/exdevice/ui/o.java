package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f94049d;

    public o(q qVar) {
        this.f94049d = qVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        q qVar = this.f94049d;
        ((LinkedList) qVar.f94079e.f93622g).remove(qVar.f94078d);
        ExdeviceAddDataSourceUI exdeviceAddDataSourceUI = qVar.f94079e;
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
