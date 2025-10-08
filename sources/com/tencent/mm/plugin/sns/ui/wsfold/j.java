package com.tencent.mm.plugin.sns.ui.wsfold;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f161534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f161535e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(v vVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f161534d = vVar;
        this.f161535e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$liveList$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$liveList$2");
        long longExtra = this.f161534d.getIntent().getLongExtra("key_ws_feed_id", 0L);
        pb3.n0 n0Var = new pb3.n0();
        n0Var.f326459a = false;
        n0Var.f326460b = 10;
        n0Var.f326461c = -1;
        n0Var.f326462d = Long.valueOf(longExtra);
        MvvmList mvvmList = new MvvmList(new l0(), n0Var, this.f161535e, null, ph5.p0.f327427d, 8, null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$liveList$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$liveList$2");
        return mvvmList;
    }
}
