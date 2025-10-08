package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class ga extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f97844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od f97845e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97846f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f97847g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(View view, od odVar, BaseFinderFeed baseFinderFeed, int i16) {
        super(0);
        this.f97844d = view;
        this.f97845e = odVar;
        this.f97846f = baseFinderFeed;
        this.f97847g = i16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        this.f97844d.setTag(Boolean.FALSE);
        fk2.n3.f230498a.d(this.f97845e.f98484f.getF115726d(), this.f97846f.getItemId(), this.f97847g);
        return oh5.f0.f319900a;
    }
}
