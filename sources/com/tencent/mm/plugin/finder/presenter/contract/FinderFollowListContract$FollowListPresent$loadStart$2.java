package com.tencent.mm.plugin.finder.presenter.contract;

import b32.d;
import com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protocal.protobuf.FinderContact;
import di5.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.d0;
import sf2.t1;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "result", "Ljava/util/LinkedList;", "Lcom/tencent/mm/protocal/protobuf/FinderContact;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
final class FinderFollowListContract$FollowListPresent$loadStart$2 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFollowListContract.FollowListPresent f115695d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFollowListContract$FollowListPresent$loadStart$2(FinderFollowListContract.FollowListPresent followListPresent) {
        super(1);
        this.f115695d = followListPresent;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList linkedList = (LinkedList) obj;
        FinderFollowListContract.FollowListPresent followListPresent = this.f115695d;
        g gVar = followListPresent.f115688f;
        if (gVar != null) {
            return gVar;
        }
        if (linkedList == null) {
            return null;
        }
        ArrayList arrayList = followListPresent.f115689g;
        if (arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new t1(d.h((FinderContact) it.next(), null, false, 3, null)));
            }
            arrayList.addAll(arrayList2);
            FinderFollowListContract.FollowListViewCallback followListViewCallback = followListPresent.f115687e;
            if (followListViewCallback == null) {
                o.o("viewCallback");
                throw null;
            }
            followListViewCallback.j(false, 0, arrayList.size());
        }
        return f0.f319900a;
    }
}
