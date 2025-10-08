package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.FinderTagClickEvent;
import java.util.ArrayList;
import java.util.Objects;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class xz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTagClickEvent f105244d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c00 f105245e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz(FinderTagClickEvent finderTagClickEvent, c00 c00Var) {
        super(0);
        this.f105244d = finderTagClickEvent;
        this.f105245e = c00Var;
    }

    @Override // di5.a
    public Object invoke() throws CloneNotSupportedException {
        FinderTagClickEvent finderTagClickEvent = this.f105244d;
        Objects.toString(finderTagClickEvent.f51676g.f213269a);
        dl.jd jdVar = finderTagClickEvent.f51676g;
        jdVar.getClass();
        vr2 tag = jdVar.f213269a;
        kotlin.jvm.internal.o.f(tag, "tag");
        c00 c00Var = this.f105245e;
        if (c00Var.J(tag)) {
            vr2 tag2 = jdVar.f213269a;
            kotlin.jvm.internal.o.f(tag2, "tag");
            c00Var.f100574q = tag2;
            c00Var.L(new wz(c00Var));
        } else {
            if (c00Var.J(c00Var.f100574q)) {
                Object objClone = c00Var.f103191e.getDataListJustForAdapter().clone();
                kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.plugin.finder.model.BaseFinderFeed>");
                ArrayList arrayList = (ArrayList) objClone;
                to2.d2 d2Var = c00Var.f100583z;
                d2Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTopicFeedCacheVM", "lastDataList size=" + Integer.valueOf(arrayList.size()) + ' ', null);
                d2Var.f366196e = arrayList;
            }
            vr2 tag3 = jdVar.f213269a;
            kotlin.jvm.internal.o.f(tag3, "tag");
            c00Var.f100574q = tag3;
            c00Var.L(new vz(c00Var));
        }
        return oh5.f0.f319900a;
    }
}
