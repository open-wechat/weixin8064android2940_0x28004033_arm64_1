package ru1;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.math.BigDecimal;
import java.util.Arrays;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f349658a = new e();

    public static ou1.g d(e eVar, Context context, EmojiInfo info, boolean z16, di5.a aVar, di5.a aVar2, String str, int i16, long j16, int i17, int i18, long j17, String str2, di5.a aVar3, String str3, int i19, Object obj) {
        boolean z17 = (i19 & 4) != 0 ? false : z16;
        di5.a aVar4 = (i19 & 8) != 0 ? null : aVar;
        di5.a aVar5 = (i19 & 16) != 0 ? null : aVar2;
        int i26 = (i19 & 64) != 0 ? 0 : i16;
        long j18 = (i19 & 128) != 0 ? 0L : j16;
        int i27 = (i19 & 256) != 0 ? 29 : i17;
        int i28 = (i19 & 512) == 0 ? i18 : 0;
        long j19 = (i19 & 1024) == 0 ? j17 : 0L;
        String str4 = (i19 & 2048) != 0 ? null : str2;
        di5.a aVar6 = (i19 & 4096) == 0 ? aVar3 : null;
        String sdkRequestID = (i19 & 8192) != 0 ? "" : str3;
        eVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(sdkRequestID, "sdkRequestID");
        ou1.g gVar = new ou1.g(context, info, z17, j19, str4, sdkRequestID, i27);
        gVar.B = i28;
        gVar.A = j18;
        gVar.f322507z = i26;
        gVar.f322504w = aVar4;
        gVar.f322505x = aVar5;
        gVar.f322506y = aVar6;
        gVar.f322493i.A();
        return gVar;
    }

    public final GradientDrawable a(int i16, float f16, float f17, float f18, float f19) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i16);
        gradientDrawable.setCornerRadii(new float[]{f16, f16, f17, f17, f19, f19, f18, f18});
        return gradientDrawable;
    }

    public final Drawable b(int i16, int i17, float f16, float f17, float f18, float f19) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, a(i17, f16, f17, f18, f19));
        stateListDrawable.addState(new int[0], a(i16, f16, f17, f18, f19));
        return stateListDrawable;
    }

    public final String c(long j16) throws Resources.NotFoundException {
        try {
            if (k2.j()) {
                float f16 = j16;
                if (f16 < 10000.0f) {
                    return String.valueOf(j16);
                }
                if (f16 >= 10000.0f && f16 < 1.0E8f) {
                    float fFloatValue = new BigDecimal(j16 / 10000.0f).setScale(1, 4).floatValue();
                    if (fFloatValue % ((float) 1) == 0.0f) {
                        String string = a3.f181960a.getResources().getString(com.tencent.mm.R.string.es6);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf((int) fFloatValue)}, 1));
                        kotlin.jvm.internal.o.f(str, "format(...)");
                        return str;
                    }
                    String string2 = a3.f181960a.getResources().getString(com.tencent.mm.R.string.f47836es0);
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
                    kotlin.jvm.internal.o.f(str2, "format(...)");
                    return str2;
                }
                float fFloatValue2 = new BigDecimal(j16 / 1.0E8f).setScale(2, 4).floatValue();
                if (fFloatValue2 % ((float) 1) == 0.0f) {
                    String string3 = a3.f181960a.getResources().getString(com.tencent.mm.R.string.es9);
                    kotlin.jvm.internal.o.f(string3, "getString(...)");
                    String str3 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf((int) fFloatValue2)}, 1));
                    kotlin.jvm.internal.o.f(str3, "format(...)");
                    return str3;
                }
                if ((100 * fFloatValue2) % 10 > 0.0f) {
                    String string4 = a3.f181960a.getResources().getString(com.tencent.mm.R.string.esd);
                    kotlin.jvm.internal.o.f(string4, "getString(...)");
                    String str4 = String.format(string4, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue2)}, 1));
                    kotlin.jvm.internal.o.f(str4, "format(...)");
                    return str4;
                }
                String string5 = a3.f181960a.getResources().getString(com.tencent.mm.R.string.esc);
                kotlin.jvm.internal.o.f(string5, "getString(...)");
                String str5 = String.format(string5, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue2)}, 1));
                kotlin.jvm.internal.o.f(str5, "format(...)");
                return str5;
            }
            float f17 = j16;
            if (f17 < 1000.0f) {
                return String.valueOf(j16);
            }
            if (f17 >= 1000.0f && f17 < 1000000.0f) {
                float fFloatValue3 = new BigDecimal(j16 / 1000.0f).setScale(1, 4).floatValue();
                if (fFloatValue3 % ((float) 1) == 0.0f) {
                    String string6 = a3.f181960a.getResources().getString(com.tencent.mm.R.string.es7);
                    kotlin.jvm.internal.o.f(string6, "getString(...)");
                    String str6 = String.format(string6, Arrays.copyOf(new Object[]{Integer.valueOf((int) fFloatValue3)}, 1));
                    kotlin.jvm.internal.o.f(str6, "format(...)");
                    return str6;
                }
                String string7 = a3.f181960a.getResources().getString(com.tencent.mm.R.string.f47839es3);
                kotlin.jvm.internal.o.f(string7, "getString(...)");
                String str7 = String.format(string7, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue3)}, 1));
                kotlin.jvm.internal.o.f(str7, "format(...)");
                return str7;
            }
            if (f17 < 1000000.0f || f17 >= 1.0E9f) {
                float fFloatValue4 = new BigDecimal(j16 / 1.0E9f).setScale(1, 4).floatValue();
                if (fFloatValue4 % ((float) 1) == 0.0f) {
                    String string8 = a3.f181960a.getResources().getString(com.tencent.mm.R.string.esh);
                    kotlin.jvm.internal.o.f(string8, "getString(...)");
                    String str8 = String.format(string8, Arrays.copyOf(new Object[]{Integer.valueOf((int) fFloatValue4)}, 1));
                    kotlin.jvm.internal.o.f(str8, "format(...)");
                    return str8;
                }
                String string9 = a3.f181960a.getResources().getString(com.tencent.mm.R.string.esg);
                kotlin.jvm.internal.o.f(string9, "getString(...)");
                String str9 = String.format(string9, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue4)}, 1));
                kotlin.jvm.internal.o.f(str9, "format(...)");
                return str9;
            }
            float fFloatValue5 = new BigDecimal(j16 / 1000000.0f).setScale(1, 4).floatValue();
            if (fFloatValue5 % ((float) 1) == 0.0f) {
                String string10 = a3.f181960a.getResources().getString(com.tencent.mm.R.string.es_);
                kotlin.jvm.internal.o.f(string10, "getString(...)");
                String str10 = String.format(string10, Arrays.copyOf(new Object[]{Integer.valueOf((int) fFloatValue5)}, 1));
                kotlin.jvm.internal.o.f(str10, "format(...)");
                return str10;
            }
            String string11 = a3.f181960a.getResources().getString(com.tencent.mm.R.string.esa);
            kotlin.jvm.internal.o.f(string11, "getString(...)");
            String str11 = String.format(string11, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue5)}, 1));
            kotlin.jvm.internal.o.f(str11, "format(...)");
            return str11;
        } catch (Exception e16) {
            m2.j("VersionedParcelParcel", "[formatNumber] errMsg:" + e16.getMessage(), null);
            return "";
        }
    }
}
