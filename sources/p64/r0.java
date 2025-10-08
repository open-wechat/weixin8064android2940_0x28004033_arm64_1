package p64;

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public final class r0 extends y45.n {

    /* renamed from: g */
    public static final int f325414g = is4.a.b(a3.f181960a, 4);

    /* renamed from: e */
    public final b64.f f325415e;

    /* renamed from: f */
    public final s44.c f325416f;

    public r0(Drawable drawable, int i16, b64.f fVar, s44.c cVar) {
        super(drawable, i16);
        this.f325415e = fVar;
        this.f325416f = cVar;
    }

    @Override // y45.n, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        super.draw(canvas, charSequence, i16, i17, f16 + f325414g, i18, i19, i26, paint);
    }

    @Override // y45.n, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i16, int i17, Paint.FontMetricsInt fontMetricsInt) {
        kotlin.jvm.internal.o.g(paint, "paint");
        return super.getSize(paint, charSequence, i16, i17, fontMetricsInt) + f325414g;
    }

    @Override // y45.n
    public void onClick(View view) {
        s44.c cVar;
        b64.f fVar = this.f325415e;
        if (fVar == null || (cVar = this.f325416f) == null || cVar != s44.c.SNS_FEED || !kotlin.jvm.internal.o.b(fVar.field_IconID, "2021")) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", fVar.field_UserName);
        oq4.l.j(view != null ? view.getContext() : null, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }
}
