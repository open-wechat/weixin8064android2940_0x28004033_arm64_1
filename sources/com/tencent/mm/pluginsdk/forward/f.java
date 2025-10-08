package com.tencent.mm.pluginsdk.forward;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class f implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f178489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f178490e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f178491f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f178492g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f178493h;

    public f(m mVar, Context context, i1 i1Var, int i16, di5.l lVar) {
        this.f178489d = mVar;
        this.f178490e = context;
        this.f178491f = i1Var;
        this.f178492g = i16;
        this.f178493h = lVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        this.f178489d.da(this.f178490e, g4Var, this.f178491f, this.f178492g, this.f178493h);
    }
}
