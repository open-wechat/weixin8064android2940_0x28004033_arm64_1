package gv1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class d implements e {

    /* renamed from: a */
    public CharSequence f256385a;

    /* renamed from: b */
    public String f256386b;

    /* renamed from: c */
    public final Map f256387c;

    /* renamed from: d */
    public final a f256388d;

    public d(String[] fontPaths, int i16) {
        o.g(fontPaths, "fontPaths");
        this.f256386b = "";
        this.f256387c = new HashMap();
        this.f256388d = new a();
        for (String str : fontPaths) {
            c cVar = new c(str, i16);
            if (cVar.f256382a.f64152a != 0) {
                this.f256387c.put(str, cVar);
            }
        }
    }

    @Override // gv1.e
    public void a() {
        for (c cVar : ((HashMap) this.f256387c).values()) {
            CharSequence charSequence = this.f256385a;
            ArrayList arrayList = (ArrayList) cVar.f256383b;
            arrayList.clear();
            ArrayList arrayList2 = (ArrayList) cVar.f256384c;
            arrayList2.clear();
            if (charSequence != null) {
                for (int i16 = 0; i16 < charSequence.length(); i16++) {
                    char cCharAt = charSequence.charAt(i16);
                    Path path = new Path();
                    RectF rectF = new RectF();
                    if (cVar.f256382a.a(cCharAt, path, rectF)) {
                        arrayList.add(path);
                        arrayList2.add(rectF);
                    } else {
                        arrayList.add(null);
                        arrayList2.add(null);
                    }
                }
            }
        }
    }

    @Override // gv1.e
    public void b(String fontPath) {
        o.g(fontPath, "fontPath");
        this.f256386b = fontPath;
    }

    @Override // gv1.e
    public void c(Canvas canvas, int i16, int i17, float f16, float f17, Paint paint, boolean z16) {
        float fMeasureText;
        o.g(canvas, "canvas");
        o.g(paint, "paint");
        if (x8.J0(this.f256385a)) {
            return;
        }
        c cVar = (c) ((HashMap) this.f256387c).get(this.f256386b);
        if (cVar == null) {
            this.f256388d.c(canvas, i16, i17, f16, f17, paint, z16);
            return;
        }
        canvas.save();
        canvas.translate(f16, f17);
        int i18 = -1;
        int i19 = i16;
        int i26 = -1;
        while (i19 < i17) {
            ArrayList arrayList = (ArrayList) cVar.f256383b;
            if (arrayList.get(i19) != null) {
                Object obj = arrayList.get(i19);
                o.d(obj);
                canvas.drawPath((Path) obj, paint);
                fMeasureText = paint.measureText(this.f256385a, i19, i19 + 1);
            } else {
                CharSequence charSequence = this.f256385a;
                o.d(charSequence);
                char cCharAt = charSequence.charAt(i19);
                boolean z17 = false;
                if (('\ud800' <= cCharAt && cCharAt < '\ue000') && i26 == i18) {
                    i26 = i19;
                } else if (i26 != i18) {
                    CharSequence charSequence2 = this.f256385a;
                    o.d(charSequence2);
                    if (i19 < charSequence2.length() + i18) {
                        CharSequence charSequence3 = this.f256385a;
                        o.d(charSequence3);
                        char cCharAt2 = charSequence3.charAt(i19 + 1);
                        if ('\ud800' <= cCharAt2 && cCharAt2 < '\ue000') {
                            z17 = true;
                        }
                        if (z17) {
                        }
                    }
                    canvas.save();
                    CharSequence charSequence4 = this.f256385a;
                    o.d(charSequence4);
                    int i27 = i19 + 1;
                    canvas.drawText(charSequence4, i26, i27, 0.0f, 0.0f, paint);
                    canvas.restore();
                    fMeasureText = paint.measureText(this.f256385a, i26, i27);
                    i26 = -1;
                } else {
                    CharSequence charSequence5 = this.f256385a;
                    o.d(charSequence5);
                    int i28 = i19 + 1;
                    canvas.drawText(charSequence5, i19, i28, 0.0f, 0.0f, paint);
                    fMeasureText = paint.measureText(this.f256385a, i19, i28);
                }
                i19++;
                i18 = -1;
            }
            canvas.translate(fMeasureText, 0.0f);
            i19++;
            i18 = -1;
        }
        if (z16) {
            canvas.drawText("...", 0.0f, 0.0f, paint);
        }
        canvas.restore();
    }

    @Override // gv1.e
    public void setText(CharSequence text) {
        o.g(text, "text");
        this.f256385a = text;
        a aVar = this.f256388d;
        aVar.getClass();
        aVar.f256380a = text;
    }
}
