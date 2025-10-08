package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class h implements qa0.u {

    /* renamed from: a */
    public final /* synthetic */ DoFavoriteEvent f159782a;

    /* renamed from: b */
    public final /* synthetic */ SnsInfo f159783b;

    /* renamed from: c */
    public final /* synthetic */ q84 f159784c;

    /* renamed from: d */
    public final /* synthetic */ c f159785d;

    public h(c cVar, DoFavoriteEvent doFavoriteEvent, SnsInfo snsInfo, q84 q84Var) {
        this.f159785d = cVar;
        this.f159782a = doFavoriteEvent;
        this.f159783b = snsInfo;
        this.f159784c = q84Var;
    }

    @Override // qa0.u
    public void a(boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onGetThumbResult", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener$3");
        ah0.v.W(new g(this, str));
        SnsMethodCalculate.markEndTimeMs("onGetThumbResult", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener$3");
    }
}
