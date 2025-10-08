package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class ho implements im2.u0 {

    /* renamed from: d */
    public final /* synthetic */ lo f126580d;

    public ho(lo loVar) {
        this.f126580d = loVar;
    }

    @Override // im2.u0
    public void onPostErr(long j16, boolean z16) {
    }

    @Override // im2.u0
    public void onPostFakeOk(long j16) {
    }

    @Override // im2.u0
    public void onPostNotify(long j16, boolean z16) {
    }

    @Override // im2.u0
    public void onPostOk(long j16, long j17) {
        lo loVar = this.f126580d;
        Activity context = loVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderItem finderItem = ((oo) zVar.a((AppCompatActivity) context).a(oo.class)).f127309e;
        if (finderItem == null) {
            finderItem = new FinderItem();
        }
        if (finderItem.getLocalId() == j16) {
            ah0.v.V(new go(loVar, j17));
        }
    }

    @Override // im2.u0
    public void onPostStart(long j16) {
    }
}
