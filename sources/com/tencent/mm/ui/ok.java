package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public abstract class ok {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f196327a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f196328b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f196329c;

    /* renamed from: d, reason: collision with root package name */
    public static final List f196330d;

    static {
        Object[] objArr = {Float.valueOf(1.65f), Float.valueOf(1.55f), Float.valueOf(1.4f), Float.valueOf(1.125f), Float.valueOf(1.12f), Float.valueOf(1.1f), Float.valueOf(1.0f), Float.valueOf(0.8f)};
        ArrayList arrayList = new ArrayList(8);
        for (int i16 = 0; i16 < 8; i16++) {
            Object obj = objArr[i16];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        f196330d = Collections.unmodifiableList(arrayList);
    }

    public static void a(LinearLayout linearLayout, int i16) {
        for (int i17 = 0; i17 < linearLayout.getChildCount(); i17++) {
            View childAt = linearLayout.getChildAt(i17);
            if ((childAt.getTag(R.id.f43405tz3) instanceof Integer) && ((Integer) childAt.getTag(R.id.f43405tz3)).intValue() == R.layout.c_6) {
                TextView textView = (TextView) childAt.findViewById(R.id.obc);
                int iE = (i16 * 2) - lk.e(linearLayout.getContext(), R.dimen.f36490c9);
                TextPaint paint = textView.getPaint();
                String string = textView.getText().toString();
                float f16 = iE;
                if (paint.measureText(string) > f16) {
                    float textSize = textView.getTextSize();
                    textView.getContext();
                    float f17 = textSize / lk.f195936b;
                    int i18 = 0;
                    while (true) {
                        List list = f196330d;
                        if (i18 < list.size()) {
                            float fFloatValue = ((Float) list.get(i18)).floatValue() * f17;
                            paint.setTextSize(fFloatValue);
                            if (paint.measureText(string) <= f16) {
                                textView.setTextSize(0, fFloatValue);
                                textView.setText(string);
                                break;
                            }
                            i18++;
                        }
                    }
                }
            }
        }
    }

    public static int b(LinearLayout linearLayout, int i16, int i17) {
        if (i16 == i17) {
            return i17;
        }
        for (int i18 = 0; i18 < linearLayout.getChildCount(); i18++) {
            View childAt = linearLayout.getChildAt(i18);
            if ((childAt.getTag(R.id.f43405tz3) instanceof Integer) && ((Integer) childAt.getTag(R.id.f43405tz3)).intValue() == R.layout.c_6) {
                TextView textView = (TextView) childAt.findViewById(R.id.obc);
                int iMeasureText = (int) textView.getPaint().measureText(textView.getText().toString());
                if (iMeasureText > i16) {
                    i16 = iMeasureText < i17 ? iMeasureText : i17;
                }
            }
        }
        return i16;
    }

    public static Path c(RectF rectF, float f16, float f17, float f18, float f19, float f26) {
        float f27;
        float f28;
        float f29;
        float f36;
        float f37;
        float f38;
        float f39;
        float f46;
        Path path = new Path();
        float f47 = f16 < 0.0f ? 0.0f : f16;
        float f48 = f17 < 0.0f ? 0.0f : f17;
        float f49 = f19 < 0.0f ? 0.0f : f19;
        float f56 = f18 < 0.0f ? 0.0f : f18;
        float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fMin2 = Math.min(f48, fMin);
        float f57 = f26 + 1.0f;
        float fMin3 = Math.min(f57 * fMin2, fMin);
        float f58 = fMin / 2.0f;
        if (f48 <= f58) {
            f28 = (1.0f - f26) * 90.0f;
            f27 = f26 * 45.0f;
        } else {
            float f59 = 1.0f - ((fMin2 - f58) / f58);
            f27 = f59 * f26 * 45.0f;
            f28 = (1.0f - (f26 * f59)) * 90.0f;
        }
        float f66 = (90.0f - f28) / 2.0f;
        double d16 = fMin2;
        float f67 = f47;
        float fTan = (float) (Math.tan((f66 / 2.0f) * 0.017453292f) * d16);
        float fSin = (float) (Math.sin((f28 / 2.0f) * 0.017453292f) * d16 * Math.sqrt(2.0d));
        double d17 = f27 * 0.017453292f;
        float fCos = (float) (fTan * Math.cos(d17));
        float fTan2 = (float) (fCos * Math.tan(d17));
        float f68 = (((fMin3 - fSin) - fCos) - fTan2) / 3.0f;
        float f69 = fWidth / 2.0f;
        path.moveTo(Math.max(f69, fWidth - fMin3), 0.0f);
        float f76 = fMin3 - (f68 * 2.0f);
        float f77 = f76 - f68;
        path.cubicTo(fWidth - f76, 0.0f, fWidth - f77, 0.0f, fWidth - (f77 - fCos), fTan2);
        float f78 = fMin2 * 2.0f;
        path.arcTo(new RectF(fWidth - f78, 0.0f, fWidth, f78), f66 + 270.0f, 90.0f - (f66 * 2.0f), false);
        float f79 = fHeight / 2.0f;
        path.cubicTo(fWidth, f77, fWidth, f76, fWidth, Math.min(f79, fMin3));
        float fMin4 = Math.min(f56, fMin);
        float fMin5 = Math.min(f57 * fMin4, fMin);
        if (f56 <= f58) {
            f36 = (1.0f - f26) * 90.0f;
            f29 = f26 * 45.0f;
        } else {
            float f86 = 1.0f - ((fMin4 - f58) / f58);
            f29 = f86 * f26 * 45.0f;
            f36 = (1.0f - (f26 * f86)) * 90.0f;
        }
        float f87 = (90.0f - f36) / 2.0f;
        double d18 = fMin4;
        float fTan3 = (float) (Math.tan((f87 / 2.0f) * 0.017453292f) * d18);
        float fSin2 = (float) (Math.sin((f36 / 2.0f) * 0.017453292f) * d18 * Math.sqrt(2.0d));
        double d19 = f29 * 0.017453292f;
        float fCos2 = (float) (fTan3 * Math.cos(d19));
        float fTan4 = (float) (fCos2 * Math.tan(d19));
        float f88 = (((fMin5 - fSin2) - fCos2) - fTan4) / 3.0f;
        path.lineTo(fWidth, Math.max(f79, fHeight - fMin5));
        float f89 = fMin5 - (f88 * 2.0f);
        float f96 = f89 - f88;
        path.cubicTo(fWidth, fHeight - f89, fWidth, fHeight - f96, fWidth - fTan4, fHeight - (f96 - fCos2));
        float f97 = fMin4 * 2.0f;
        path.arcTo(new RectF(fWidth - f97, fHeight - f97, fWidth, fHeight), f87 + 0.0f, 90.0f - (f87 * 2.0f), false);
        path.cubicTo(fWidth - f96, fHeight, fWidth - f89, fHeight, Math.max(f69, fWidth - fMin5), fHeight);
        float fMin6 = Math.min(f49, fMin);
        float fMin7 = Math.min(f57 * fMin6, fMin);
        if (f49 <= f58) {
            f38 = (1.0f - f26) * 90.0f;
            f37 = f26 * 45.0f;
        } else {
            float f98 = 1.0f - ((fMin6 - f58) / f58);
            f37 = f98 * f26 * 45.0f;
            f38 = (1.0f - (f26 * f98)) * 90.0f;
        }
        float f99 = (90.0f - f38) / 2.0f;
        double d26 = fMin6;
        float fTan5 = (float) (Math.tan((f99 / 2.0f) * 0.017453292f) * d26);
        float fSin3 = (float) (Math.sin((f38 / 2.0f) * 0.017453292f) * d26 * Math.sqrt(2.0d));
        double d27 = f37 * 0.017453292f;
        float fCos3 = (float) (fTan5 * Math.cos(d27));
        float fTan6 = (float) (fCos3 * Math.tan(d27));
        float f100 = (((fMin7 - fSin3) - fCos3) - fTan6) / 3.0f;
        path.lineTo(Math.min(f69, fMin7), fHeight);
        float f101 = fMin7 - (f100 * 2.0f);
        float f102 = f101 - f100;
        path.cubicTo(f101, fHeight, f102, fHeight, f102 - fCos3, fHeight - fTan6);
        float f103 = fMin6 * 2.0f;
        path.arcTo(new RectF(0.0f, fHeight - f103, f103, fHeight), f99 + 90.0f, 90.0f - (f99 * 2.0f), false);
        path.cubicTo(0.0f, fHeight - f102, 0.0f, fHeight - f101, 0.0f, Math.max(f79, fHeight - fMin7));
        float fMin8 = Math.min(f67, fMin);
        float fMin9 = Math.min(f57 * fMin8, fMin);
        if (f67 <= f58) {
            f39 = (1.0f - f26) * 90.0f;
            f46 = f26 * 45.0f;
        } else {
            float f104 = 1.0f - ((fMin8 - f58) / f58);
            f39 = (1.0f - (f26 * f104)) * 90.0f;
            f46 = f104 * f26 * 45.0f;
        }
        float f105 = (90.0f - f39) / 2.0f;
        double d28 = fMin8;
        float fTan7 = (float) (Math.tan((f105 / 2.0f) * 0.017453292f) * d28);
        float fSin4 = (float) (Math.sin((f39 / 2.0f) * 0.017453292f) * d28 * Math.sqrt(2.0d));
        double d29 = f46 * 0.017453292f;
        float fCos4 = (float) (fTan7 * Math.cos(d29));
        float fTan8 = (float) (fCos4 * Math.tan(d29));
        float f106 = (((fMin9 - fSin4) - fCos4) - fTan8) / 3.0f;
        path.lineTo(0.0f, Math.min(f79, fMin9));
        float f107 = fMin9 - (f106 * 2.0f);
        float f108 = f107 - f106;
        path.cubicTo(0.0f, f107, 0.0f, f108, fTan8, f108 - fCos4);
        float f109 = fMin8 * 2.0f;
        path.arcTo(new RectF(0.0f, 0.0f, f109, f109), f105 + 180.0f, 90.0f - (f105 * 2.0f), false);
        path.cubicTo(f108, 0.0f, f107, 0.0f, Math.min(f69, fMin9), 0.0f);
        path.lineTo(Math.max(f69, fWidth - fMin9), 0.0f);
        path.close();
        return path;
    }

    public static Point d(Context context) {
        Point point = new Point();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealSize(point);
        return point;
    }

    public static int e(Context context) {
        int identifier;
        if (!f(context) || (identifier = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID)) <= 0) {
            return 0;
        }
        return Resources.getSystem().getDimensionPixelSize(identifier);
    }

    public static boolean f(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        Point pointD = d(context);
        return Math.max(pointD.y, pointD.x) > Math.max(point.y, point.x);
    }

    public static boolean g() {
        if (f196329c == null) {
            String str = Build.MANUFACTURER;
            f196329c = Boolean.valueOf(!TextUtils.isEmpty(str) && str.equalsIgnoreCase("xiaomi"));
        }
        return f196329c.booleanValue();
    }

    public static void h(LinearLayout linearLayout, int i16) {
        View viewFindViewById;
        for (int i17 = 0; i17 < linearLayout.getChildCount(); i17++) {
            View childAt = linearLayout.getChildAt(i17);
            if ((childAt.getTag(R.id.f43405tz3) instanceof Integer) && ((Integer) childAt.getTag(R.id.f43405tz3)).intValue() == R.layout.c_6 && (viewFindViewById = childAt.findViewById(R.id.cg7)) != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                layoutParams.width = i16;
                viewFindViewById.setLayoutParams(layoutParams);
            }
        }
    }

    public static void i(Paint paint) {
        if (paint == null) {
            return;
        }
        if (f196327a) {
            paint.setFakeBoldText(true);
        } else {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            paint.setStrokeWidth(0.8f);
        }
    }
}
