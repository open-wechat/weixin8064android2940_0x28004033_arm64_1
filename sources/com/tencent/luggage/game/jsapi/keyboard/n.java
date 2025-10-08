package com.tencent.luggage.game.jsapi.keyboard;

import android.view.View;
import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes12.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WAGamePanelInputEditText f28766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8 f28767e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f28768f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pd.d f28769g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r11.f f28770h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r f28771i;

    public n(r rVar, WAGamePanelInputEditText wAGamePanelInputEditText, t8 t8Var, boolean z16, pd.d dVar, r11.f fVar) {
        this.f28771i = rVar;
        this.f28766d = wAGamePanelInputEditText;
        this.f28767e = t8Var;
        this.f28768f = z16;
        this.f28769g = dVar;
        this.f28770h = fVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f28771i.f28783i.x(this.f28766d.getEditableText().toString(), this.f28767e);
        this.f28771i.f28781g.x(this.f28766d.getEditableText().toString(), this.f28767e);
        if (this.f28768f) {
            return;
        }
        try {
            this.f28769g.z();
            this.f28767e.getRuntime().M.c(this.f28770h);
        } catch (Exception unused) {
        }
    }
}
