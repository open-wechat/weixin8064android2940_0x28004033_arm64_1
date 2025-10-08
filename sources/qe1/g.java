package qe1;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f336028d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f336029e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f336030f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f336031g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t f336032h;

    public g(t tVar, String str, String str2, String str3, String str4) {
        this.f336032h = tVar;
        this.f336028d = str;
        this.f336029e = str2;
        this.f336030f = str3;
        this.f336031g = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iL;
        String str = this.f336028d;
        String str2 = this.f336029e;
        int i16 = t.f336053q;
        t tVar = this.f336032h;
        tVar.getClass();
        int color = Color.parseColor("#E6000000");
        try {
            color = zc1.z.l(str);
        } catch (Exception unused) {
        }
        tVar.f336057g = color;
        int color2 = Color.parseColor("#07C160");
        try {
            color2 = zc1.z.l(str2);
        } catch (Exception unused2) {
        }
        tVar.f336058h = color2;
        String str3 = this.f336030f;
        float fC = t.c(tVar.getContext(), 1) / 2.0f;
        int i17 = fC > 1.0f ? (int) fC : 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        try {
            iL = zc1.z.l(str3);
        } catch (Exception unused3) {
            iL = -1;
        }
        gradientDrawable.setColor(iL);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(0);
        if ("white".equals(this.f336031g)) {
            gradientDrawable2.setStroke(i17, 872415231);
        } else {
            gradientDrawable2.setStroke(i17, 855638016);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
        if ("top".equals(tVar.f336056f)) {
            int i18 = -i17;
            layerDrawable.setLayerInset(1, i18, i18, i18, i18);
        } else {
            int i19 = -i17;
            layerDrawable.setLayerInset(1, i19, 0, i19, i19);
        }
        tVar.setBackground(layerDrawable);
        tVar.e(new b(tVar));
    }
}
