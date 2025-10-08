package com.tencent.mm.plugin.finder.live.widget;

import org.json.JSONException;

/* loaded from: classes.dex */
public final class o00 implements j11.p0 {

    /* renamed from: d, reason: collision with root package name */
    public String f112656d;

    @Override // j11.p0
    public String a() {
        try {
            lf0.g gVar = new lf0.g(this.f112656d);
            gVar.r("usePushAnimation", true);
            String string = gVar.toString();
            kotlin.jvm.internal.o.d(string);
            return string;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderLiveVisitorGameTeamWidget", e16, "extraData toJsonString", new Object[0]);
            return "{}";
        }
    }

    public String toString() {
        return a();
    }
}
