package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ac extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175880f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f175881g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f175882h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(gj4.j jVar, String str, gj4.y2 y2Var, kotlin.jvm.internal.h0 h0Var, boolean z16) {
        super(0);
        this.f175878d = jVar;
        this.f175879e = str;
        this.f175880f = y2Var;
        this.f175881g = h0Var;
        this.f175882h = z16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        gj4.j jVar = this.f175878d;
        tw4.e1.x(jVar.f247396a, this.f175879e, "", com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.apu), new zb(jVar, this.f175880f, this.f175881g, this.f175882h));
        return oh5.f0.f319900a;
    }
}
