package com.tencent.mm.pluginsdk.forward;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.ui.widget.dialog.i1;
import o55.r;
import tw4.h4;
import tw4.t4;

/* loaded from: classes6.dex */
public final class l implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f178501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f178502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f178503f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h4 f178504g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f178505h;

    public l(m mVar, i1 i1Var, View view, h4 h4Var, int i16) {
        this.f178501d = mVar;
        this.f178502e = i1Var;
        this.f178503f = view;
        this.f178504g = h4Var;
        this.f178505h = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Context context = this.f178503f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        m mVar = this.f178501d;
        mVar.Na(this.f178502e, context, this.f178504g, this.f178505h);
        r rVar = mVar.f178509g;
        if (rVar != null) {
            rVar.a();
        }
    }
}
