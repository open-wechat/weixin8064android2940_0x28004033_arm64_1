package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Iterator;
import java.util.List;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class zu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ av f109333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f109334e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu(av avVar, List list) {
        super(0);
        this.f109333d = avVar;
        this.f109334e = list;
    }

    @Override // di5.a
    public Object invoke() {
        FinderContact finderContact;
        String headUrl;
        av.s1(this.f109333d);
        List list = this.f109334e;
        av avVar = this.f109333d;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                th1 th1Var = (th1) ((xa1) it.next()).getCustom(13);
                if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null && (headUrl = finderContact.getHeadUrl()) != null) {
                    avVar.L.add(headUrl);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
