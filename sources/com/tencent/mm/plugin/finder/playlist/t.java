package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import com.tencent.mm.plugin.finder.assist.r7;
import wq4.om2;

/* loaded from: classes7.dex */
public final class t implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ Context f115519a;

    /* renamed from: b */
    public final /* synthetic */ om2 f115520b;

    /* renamed from: c */
    public final /* synthetic */ m0 f115521c;

    /* renamed from: d */
    public final /* synthetic */ String f115522d;

    public t(Context context, om2 om2Var, m0 m0Var, String str) {
        this.f115519a = context;
        this.f115520b = om2Var;
        this.f115521c = m0Var;
        this.f115522d = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            r7.f97042a.r(this.f115519a, this.f115520b, this.f115521c.v(), true, this.f115522d, str);
        }
    }
}
