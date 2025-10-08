package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.gg0;
import wq4.of0;
import wq4.rf0;

/* loaded from: classes10.dex */
public class v {

    /* renamed from: a */
    public int f92223a;

    /* renamed from: b */
    public List f92224b;

    /* renamed from: c */
    public of0 f92225c;

    /* renamed from: d */
    public List f92226d;

    /* renamed from: e */
    public List f92227e;

    /* renamed from: f */
    public List f92228f;

    public void a() {
        List list = this.f92228f;
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f92228f);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            this.f92224b.add(0, new pt1.i((rf0) arrayList.get(size)));
            this.f92223a++;
            ((LinkedList) this.f92228f).remove(arrayList.get(size));
        }
    }

    public void b(List list, int i16) {
        pt1.i iVar;
        gg0 gg0Var;
        if (i16 == 1 || i16 == -1) {
            this.f92224b = list;
            return;
        }
        if (i16 != 2) {
            m2.e("MicroMsg.emoji.EmotionListModel", "unknow status.", null);
            return;
        }
        List list2 = this.f92224b;
        if (list2 == null) {
            this.f92224b = new ArrayList();
        } else {
            int size = list2.size() - 1;
            if (size >= 0 && size < this.f92224b.size() && (iVar = (pt1.i) this.f92224b.get(size)) != null && (gg0Var = iVar.f330603b) != null && !x8.K0(gg0Var.f399871d) && iVar.f330603b.f399871d.equals("17")) {
                this.f92224b.remove(iVar);
            }
        }
        this.f92224b.addAll(list);
    }
}
