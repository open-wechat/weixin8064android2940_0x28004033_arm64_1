package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class fa implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ od f97758a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97759b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f97760c;

    public fa(od odVar, BaseFinderFeed baseFinderFeed, int i16) {
        this.f97758a = odVar;
        this.f97759b = baseFinderFeed;
        this.f97760c = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public final void a() throws JSONException {
        fk2.n3.f230498a.c(this.f97758a.f98484f.getF115726d(), "button_cancel", this.f97759b.getItemId(), this.f97760c);
    }
}
