package com.tencent.mm.plugin.voip.model;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes9.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f166389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f166390e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cm3.i f166391f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o3 f166392g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g2 f166393h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(AppCompatActivity appCompatActivity, String str, cm3.i iVar, o3 o3Var, g2 g2Var) {
        super(1);
        this.f166389d = appCompatActivity;
        this.f166390e = str;
        this.f166391f = iVar;
        this.f166392g = o3Var;
        this.f166393h = g2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Boolean) obj).booleanValue();
        tl3.s.a(tl3.u.f365573f, this.f166389d, 1, this.f166390e, 9, false, this.f166391f, 16, null);
        this.f166392g.z();
        this.f166393h.f166485e = null;
        return oh5.f0.f319900a;
    }
}
