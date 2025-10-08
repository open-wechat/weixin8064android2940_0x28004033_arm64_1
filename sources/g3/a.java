package g3;

import a2.y0;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import kotlin.jvm.internal.o;
import z1.k;

/* loaded from: classes12.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* renamed from: d, reason: collision with root package name */
    public final y0 f235325d;

    /* renamed from: e, reason: collision with root package name */
    public k f235326e;

    public a(y0 shaderBrush) {
        o.g(shaderBrush, "shaderBrush");
        this.f235325d = shaderBrush;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        k kVar;
        if (textPaint == null || (kVar = this.f235326e) == null) {
            return;
        }
        textPaint.setShader(this.f235325d.b(kVar.f441028a));
    }
}
