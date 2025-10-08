package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class k4 implements com.tencent.mm.plugin.finder.convert.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderColumnFrameLayout f124475a;

    public k4(FinderColumnFrameLayout finderColumnFrameLayout) {
        this.f124475a = finderColumnFrameLayout;
    }

    @Override // com.tencent.mm.plugin.finder.convert.d0
    public void a(int i16, BaseFinderFeed item, View view) throws JSONException {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(view, "view");
        FinderColumnFrameLayout.a(this.f124475a, i16, view);
    }
}
