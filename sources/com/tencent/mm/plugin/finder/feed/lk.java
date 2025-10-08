package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class lk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f101439d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f101440e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk(zk zkVar, sf2.r1 r1Var) {
        super(0);
        this.f101439d = zkVar;
        this.f101440e = r1Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        zk.b(this.f101439d, this.f101440e, null, 0, 6, null);
        zk zkVar = this.f101439d;
        long longExtra = zkVar.f105435d.getIntent().getLongExtra("KEY_VIDEO_START_PLAY_TIME_MS", 0L);
        if (longExtra > 0) {
            ah0.v.T(0L, new fj(zkVar, longExtra));
        }
        return oh5.f0.f319900a;
    }
}
