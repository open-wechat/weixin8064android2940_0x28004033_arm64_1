package com.tencent.mm.plugin.wear.model;

import com.tencent.mm.pluginsdk.model.a3;
import java.util.LinkedList;
import nt0.n8;

/* loaded from: classes10.dex */
public class m extends gh4.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f171404d;

    public m(o oVar, WearBizLogic$1 wearBizLogic$1) {
        this.f171404d = oVar;
    }

    @Override // gh4.d
    public void a() {
        n8.e().a(30, this.f171404d);
        LinkedList linkedList = new LinkedList();
        linkedList.add("gh_43f2581f6fd6");
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(1);
        n8.e().g(new a3(1, linkedList, linkedList2, "", ""));
    }

    @Override // gh4.d
    public String b() {
        return "AddContactTask";
    }
}
