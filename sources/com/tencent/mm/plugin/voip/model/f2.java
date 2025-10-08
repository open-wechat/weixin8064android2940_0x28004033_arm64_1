package com.tencent.mm.plugin.voip.model;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes9.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cm3.i f166440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f166441e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f166442f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f166443g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g2 f166444h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(cm3.i iVar, di5.l lVar, AppCompatActivity appCompatActivity, String str, g2 g2Var) {
        super(1);
        this.f166440d = iVar;
        this.f166441e = lVar;
        this.f166442f = appCompatActivity;
        this.f166443g = str;
        this.f166444h = g2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o3 dialog = (o3) obj;
        kotlin.jvm.internal.o.g(dialog, "dialog");
        if (this.f166440d.j()) {
            this.f166441e.invoke(new e2(this.f166442f, this.f166443g, this.f166440d, dialog, this.f166444h));
        }
        return oh5.f0.f319900a;
    }
}
