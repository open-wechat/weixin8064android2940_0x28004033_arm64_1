package com.tencent.mm.plugin.finder.profile;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import sf2.j5;
import wq4.qg2;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f116479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f116480e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, w wVar) {
        super(0);
        this.f116479d = str;
        this.f116480e = wVar;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        f0 f0Var;
        qg2 qg2Var;
        List<j5> listH = cl2.e0.f24667a.h(20, this.f116479d);
        LinkedList linkedList = new LinkedList();
        for (j5 j5Var : listH) {
            if ((j5Var instanceof sf2.i) && (f0Var = ((sf2.i) j5Var).f355402d.f120266e) != null && (qg2Var = f0Var.f116417a) != null) {
                linkedList.add(qg2Var);
            }
        }
        m2.j("Finder.UserPoiHandler", "[loadLocalData] infoList.size=" + linkedList.size(), null);
        if (linkedList.size() > 0) {
            ah0.v.V(new n(this.f116480e, linkedList));
        }
        return oh5.f0.f319900a;
    }
}
