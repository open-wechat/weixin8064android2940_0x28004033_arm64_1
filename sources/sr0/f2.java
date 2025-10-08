package sr0;

import android.graphics.Paint;
import android.text.TextPaint;

/* loaded from: classes3.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p2 f358052d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(p2 p2Var) {
        super(0);
        this.f358052d = p2Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(((Number) ((oh5.n) this.f358052d.f358179t).getValue()).intValue());
        textPaint.setTextSize((int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 8));
        textPaint.setTextAlign(Paint.Align.LEFT);
        return textPaint;
    }
}
