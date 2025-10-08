package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class lg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qg f98271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f98272e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg(qg qgVar, ArrayList arrayList) {
        super(0);
        this.f98271d = qgVar;
        this.f98272e = arrayList;
    }

    @Override // di5.a
    public Object invoke() {
        FinderObject finderObject;
        FinderContact contact;
        sf2.g1 g1Var = this.f98271d.f98649i;
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        long j16 = g1Var.f355364f;
        dl.ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213389a = j16;
        int liveStatus = 1;
        kaVar.f213392d = 1;
        ArrayList arrayList = this.f98272e;
        sf2.h1 h1Var = (sf2.h1) ph5.n0.X(arrayList);
        if (h1Var != null && (finderObject = h1Var.f355383d) != null && (contact = finderObject.getContact()) != null) {
            liveStatus = contact.getLiveStatus();
        }
        kaVar.f213396h = liveStatus;
        kaVar.f213395g = sf2.m.f355457e.b(arrayList);
        kaVar.f213390b = 9;
        feedUpdateEvent.e();
        return oh5.f0.f319900a;
    }
}
