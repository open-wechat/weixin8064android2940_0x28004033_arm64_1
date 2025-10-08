package w92;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.ViewGroup;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes14.dex */
public final class n extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o f389936d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(1);
        this.f389936d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LayerDrawable layerDrawable = new LayerDrawable(new ColorDrawable[]{new ColorDrawable(((Number) obj).intValue()), new ColorDrawable(Color.parseColor("#80000000"))});
        o oVar = this.f389936d;
        oVar.G = layerDrawable;
        ViewGroup micTagLayout = oVar.getMicTagLayout();
        if (micTagLayout != null) {
            micTagLayout.setBackgroundDrawable(oVar.getTagLayoutBackgroundDrawable());
        }
        return f0.f319900a;
    }
}
