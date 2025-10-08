package com.tencent.mm.plugin.finder.profile;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.qg2;

/* loaded from: classes2.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f117574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f117575e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(List list, String str) {
        super(0);
        this.f117574d = list;
        this.f117575e = str;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        List list = this.f117574d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(new e0(262144, (qg2) it.next()));
        }
        m2.j("Finder.UserPoiHandler", "[saveData] infoList.size=" + list.size() + ", firstPage.size=" + linkedList.size(), null);
        if (linkedList.size() > 0) {
            cl2.e0.f24667a.a(20, this.f117575e, linkedList);
        }
        return oh5.f0.f319900a;
    }
}
