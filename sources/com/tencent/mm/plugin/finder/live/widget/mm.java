package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FollowUserEvent;

/* loaded from: classes3.dex */
public final class mm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FollowUserEvent f112511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zm f112512e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm(FollowUserEvent followUserEvent, zm zmVar) {
        super(0);
        this.f112511d = followUserEvent;
        this.f112512e = zmVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        dl.yd ydVar;
        FollowUserEvent followUserEvent = this.f112511d;
        Integer numValueOf = (followUserEvent == null || (ydVar = followUserEvent.f51691g) == null) ? null : Integer.valueOf(ydVar.f214636b);
        zm zmVar = this.f112512e;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            String string = zmVar.S ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7f) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e7d);
            kotlin.jvm.internal.o.d(string);
            ah0.v.V(new rm(zmVar, string, R.raw.icons_outlined_done));
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f47670e83);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            zmVar.getClass();
            ah0.v.V(new rm(zmVar, string2, R.raw.icons_outlined_done));
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f47669e82);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            zmVar.getClass();
            ah0.v.V(new rm(zmVar, string3, R.raw.icons_outlined_done));
        }
        zmVar.Y(zmVar.P);
        return oh5.f0.f319900a;
    }
}
