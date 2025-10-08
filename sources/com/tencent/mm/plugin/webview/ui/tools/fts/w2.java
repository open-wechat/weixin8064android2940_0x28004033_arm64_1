package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class w2 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mh4.w1 f174649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f174650e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x2 f174651f;

    public w2(x2 x2Var, mh4.w1 w1Var, int i16) {
        this.f174651f = x2Var;
        this.f174649d = w1Var;
        this.f174650e = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        int i16 = this.f174650e;
        mh4.w1 w1Var = this.f174649d;
        if (w1Var != null) {
            ((i0) w1Var).a(-1, i16);
        }
        ((HashMap) this.f174651f.f174661a).remove(Integer.valueOf(i16));
    }
}
