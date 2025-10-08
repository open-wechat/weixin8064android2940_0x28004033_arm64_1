package de2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.th1;

/* loaded from: classes3.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ th1 f210559e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(k4 k4Var, th1 th1Var) {
        super(0);
        this.f210558d = k4Var;
        this.f210559e = th1Var;
    }

    @Override // di5.a
    public Object invoke() {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        i72.r0 r0Var;
        k4 k4Var = this.f210558d;
        boolean zIsFinishing = k4Var.f389171b.isFinishing();
        AppCompatActivity appCompatActivity = k4Var.f389171b;
        if (zIsFinishing || appCompatActivity.isDestroyed()) {
            com.tencent.mm.sdk.platformtools.m2.j(k4Var.f210430f, "onRandomMicAccept: context is dead:" + appCompatActivity, null);
        } else {
            td2.a aVar = k4Var.f389172c;
            if (aVar != null && (data = aVar.getData()) != null && (liveRoomControllerStore = data.f422692f) != null && (r0Var = (i72.r0) liveRoomControllerStore.controller(i72.r0.class)) != null) {
                r0Var.P3(this.f210559e);
            }
        }
        return oh5.f0.f319900a;
    }
}
