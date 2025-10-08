package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class da0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f106351d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da0(za0 za0Var) {
        super(1);
        this.f106351d = za0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTitlePlugin", "#followAnchor-withBiz result=" + ((Boolean) obj).booleanValue(), null);
        this.f106351d.t1();
        return oh5.f0.f319900a;
    }
}
