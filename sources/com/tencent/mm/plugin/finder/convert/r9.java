package com.tencent.mm.plugin.finder.convert;

import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class r9 implements s65.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98735a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ od f98736b;

    public r9(c75.s0 s0Var, od odVar) {
        this.f98735a = s0Var;
        this.f98736b = odVar;
    }

    @Override // s65.i1
    public void a(View view, MotionEvent motionEvent) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "onSingleClickListener onMediaClick  " + this.f98735a.f20435i, null);
        Intent intent = new Intent();
        intent.putExtra("KEY_FEED_ENTER_CLICK_AREA", 4);
        od odVar = this.f98736b;
        c75.s0 s0Var = this.f98735a;
        odVar.l0(s0Var, view, ((BaseFinderFeed) s0Var.f20435i).getFeedObject().getFeedObject(), motionEvent, intent);
    }
}
