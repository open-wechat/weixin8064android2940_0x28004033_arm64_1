package fi2;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import md2.j4;

/* loaded from: classes9.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f229509d;

    public a(LinkedList colorList) {
        kotlin.jvm.internal.o.g(colorList, "colorList");
        this.f229509d = colorList;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            LinkedList linkedList = this.f229509d;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(j4.f304079a.N((String) it.next())));
            }
            int[] iArrP0 = ph5.n0.P0(arrayList);
            if (linkedList.size() >= 2) {
                textPaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, textPaint.descent() - textPaint.ascent(), iArrP0, (float[]) null, Shader.TileMode.CLAMP));
                return;
            }
            Integer numK = ph5.z.K(iArrP0);
            if (numK != null) {
                textPaint.setColor(numK.intValue());
            }
        }
    }
}
