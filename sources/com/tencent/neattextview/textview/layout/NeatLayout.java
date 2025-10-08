package com.tencent.neattextview.textview.layout;

import android.text.TextPaint;
import android.text.TextUtils;
import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import rb5.c;
import rb5.d;

/* loaded from: classes12.dex */
public class NeatLayout extends c {
    public int L;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("linebreak");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/neattextview/textview/layout/NeatLayout", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/neattextview/textview/layout/NeatLayout", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public NeatLayout(CharSequence charSequence, float[] fArr) {
        super(charSequence, fArr);
        this.L = 0;
    }

    private native int nComputeBreak(String str, float[] fArr, float[] fArr2, float f16, int[] iArr, float[] fArr3, float f17, boolean[] zArr, char[] cArr, float[] fArr4, char[] cArr2, float[] fArr5, boolean[] zArr2);

    @Override // rb5.a
    public int d() {
        return this.L;
    }

    @Override // rb5.c
    public void p(TextPaint textPaint, float[] fArr, float f16, float f17, float f18, int i16, TextUtils.TruncateAt truncateAt, boolean z16) {
        float fMax;
        NeatLayout neatLayout = this;
        float fRound = Math.round(textPaint.getTextSize() / 2.0f);
        float textSize = z16 ? textPaint.getTextSize() / 12.0f : 0.0f;
        int length = neatLayout.f344087b.length();
        int[] iArr = new int[length];
        float[] fArr2 = new float[length];
        boolean[] zArr = new boolean[length];
        for (int i17 = 0; i17 < fArr.length; i17++) {
            fArr[i17] = fArr[i17] + fRound;
        }
        int i18 = i16;
        int iNComputeBreak = nComputeBreak(neatLayout.f344087b, neatLayout.f344090e, fArr, f16 + fRound, iArr, fArr2, textSize, zArr, pb5.a.f326504b, neatLayout.f344093h, pb5.a.f326503a, neatLayout.f344092g, neatLayout.F);
        neatLayout.L = iNComputeBreak;
        float fMin = 0.0f;
        int i19 = 0;
        while (i19 < iNComputeBreak && i19 < i18) {
            float f19 = fArr2[i19];
            int i26 = i18;
            float f26 = i19 < fArr.length ? fArr[i19] : f16;
            if (fMin < f19) {
                fMin = Math.min(f19, f26);
            }
            i19++;
            i18 = i26;
        }
        float[] fArr3 = fArr;
        int i27 = i18;
        int i28 = 0;
        int i29 = 0;
        while (i29 < iNComputeBreak && i29 < i27) {
            int i36 = iArr[i29];
            boolean z17 = zArr[i29];
            int i37 = i36 - i28;
            float f27 = i29 < fArr3.length ? fArr3[i29] - fRound : f16;
            float f28 = f27 - fArr2[i29];
            if (f28 > 0.0f) {
                f28 -= 2.0f;
            }
            boolean z18 = f28 < 0.0f || Math.abs(f28) - 1.0f <= fRound;
            if (z18) {
                int i38 = i36 - 1;
                char[] cArr = neatLayout.f344088c;
                if (i38 >= 0 && cArr[i38] == '\n') {
                    i37--;
                }
                for (int i39 = i28; i39 < i36; i39++) {
                    if (cArr[i39] != '\n' && neatLayout.f344090e[i39] == 0.0f) {
                        i37--;
                    }
                }
                fMax = f28 / (Math.max(2, i37) - 1);
            } else {
                fMax = 0.0f;
            }
            float f29 = z18 ? f27 : fArr2[i29];
            char[] cArr2 = neatLayout.f344088c;
            float[] fArr4 = neatLayout.f344090e;
            ArrayList arrayList = neatLayout.f344095j;
            int size = arrayList.size();
            float f36 = z18 ? f27 : fMin;
            float f37 = neatLayout.f344100o;
            if (neatLayout.f344091f != null) {
                for (int i46 = i28; i46 < i36; i46++) {
                    float f38 = neatLayout.f344091f[i46];
                    if (f38 > neatLayout.f344100o) {
                        f37 = f38;
                    }
                }
            }
            float f39 = f37;
            int i47 = i29;
            d dVar = new d(this, cArr2, i28, i36, 0.0f, neatLayout.D, fArr4, f29, f39, fMax, neatLayout.f344089d, z17, textSize, size, neatLayout.f344104s, f36);
            this.D += f39;
            arrayList.add(dVar);
            i29 = i47 + 1;
            fArr3 = fArr;
            i27 = i16;
            neatLayout = this;
            iNComputeBreak = iNComputeBreak;
            i28 = i36;
        }
    }
}
