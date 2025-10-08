package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class fe implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DataBuffer f116770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileReplayLiveUIC f116771e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f116772f;

    public fe(DataBuffer dataBuffer, FinderProfileReplayLiveUIC finderProfileReplayLiveUIC, long j16) {
        this.f116770d = dataBuffer;
        this.f116771e = finderProfileReplayLiveUIC;
        this.f116772f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16;
        String strX;
        FinderObject finderObject;
        jp1 liveInfo;
        DataBuffer dataBuffer = this.f116770d;
        Iterator<T> it = dataBuffer.iterator();
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            j16 = this.f116772f;
            if (!zHasNext) {
                i16 = -1;
                break;
            }
            sf2.j5 j5Var = (sf2.j5) it.next();
            sf2.o2 o2Var = j5Var instanceof sf2.o2 ? (sf2.o2) j5Var : null;
            if ((o2Var == null || (finderObject = o2Var.f355502n) == null || (liveInfo = finderObject.getLiveInfo()) == null || liveInfo.getLong(0) != j16) ? false : true) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 >= 0 && i16 < dataBuffer.size()) {
            z16 = true;
        }
        FinderProfileReplayLiveUIC finderProfileReplayLiveUIC = this.f116771e;
        if (z16) {
            Object objRemove = dataBuffer.remove(i16);
            kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
            sf2.j5 j5Var2 = (sf2.j5) objRemove;
            androidx.recyclerview.widget.c2 adapter = finderProfileReplayLiveUIC.C3().getAdapter();
            if (adapter != null) {
                adapter.notifyItemRemoved(i16);
            }
            qd2.a aVar = qd2.a.f335566a;
            sf2.o2 o2Var2 = j5Var2 instanceof sf2.o2 ? (sf2.o2) j5Var2 : null;
            strX = aVar.x(o2Var2 != null ? o2Var2.f355502n : null, i16);
        } else {
            strX = "fail,live:" + j16 + ",pos:" + i16;
        }
        com.tencent.mm.sdk.platformtools.m2.j(finderProfileReplayLiveUIC.f116529i, "delete replay " + strX, null);
    }
}
