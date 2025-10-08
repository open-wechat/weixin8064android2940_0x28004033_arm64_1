package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class t4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f97073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97074e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(Context context, BaseFinderFeed baseFinderFeed) {
        super(0);
        this.f97073d = context;
        this.f97074e = baseFinderFeed;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        m5.f96902a.e(this.f97073d, ah0.v.t(this.f97074e.getItemId()), 1);
        return oh5.f0.f319900a;
    }
}
