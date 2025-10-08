package com.tencent.luggage.game.jsapi.keyboard;

import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;

/* loaded from: classes8.dex */
public class j implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pd.d f28756d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WAGamePanelInputEditText f28757e;

    public j(r rVar, pd.d dVar, WAGamePanelInputEditText wAGamePanelInputEditText) {
        this.f28756d = dVar;
        this.f28757e = wAGamePanelInputEditText;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (r11.b.DESTROYED == bVar) {
            pd.d dVar = this.f28756d;
            if (dVar.getAttachedEditText() == this.f28757e) {
                dVar.z();
            }
        }
    }
}
