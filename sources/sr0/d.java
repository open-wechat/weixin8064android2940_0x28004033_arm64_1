package sr0;

import android.graphics.Rect;
import android.text.TextPaint;

/* loaded from: classes12.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f358041d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar) {
        super(0);
        this.f358041d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        Rect rect = new Rect();
        i iVar = this.f358041d;
        TextPaint textPaint = (TextPaint) ((oh5.n) iVar.f358088n).getValue();
        oh5.g gVar = iVar.f358084j;
        textPaint.getTextBounds((String) ((oh5.n) gVar).getValue(), 0, ((String) ((oh5.n) gVar).getValue()).length(), rect);
        return rect;
    }
}
