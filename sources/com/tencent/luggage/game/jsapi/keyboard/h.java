package com.tencent.luggage.game.jsapi.keyboard;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes12.dex */
public class h implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WAGamePanelInputEditText f28739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8 f28740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f28741f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f28742g;

    public h(r rVar, WAGamePanelInputEditText wAGamePanelInputEditText, t8 t8Var, boolean z16) {
        this.f28742g = rVar;
        this.f28739d = wAGamePanelInputEditText;
        this.f28740e = t8Var;
        this.f28741f = z16;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        this.f28742g.f28783i.x(this.f28739d.getEditableText().toString(), this.f28740e);
        return this.f28741f;
    }
}
