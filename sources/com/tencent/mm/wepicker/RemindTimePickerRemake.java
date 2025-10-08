package com.tencent.mm.wepicker;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.wxmm.v2helper;
import g4.w1;
import ia5.c;
import ia5.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import ji5.j;
import ji5.k;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.d0;
import ph5.p0;
import ph5.x0;
import s55.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0004B'\b\u0007\u0012\u0006\u00101\u001a\u000200\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\b\b\u0002\u00104\u001a\u00020\f\u00a2\u0006\u0004\b5\u00106J\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0017\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\"\u0010\u001b\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\"\u0010+\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R\"\u0010/\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"\u00a8\u00067"}, d2 = {"Lcom/tencent/mm/wepicker/RemindTimePickerRemake;", "Landroid/view/ViewGroup;", "Ljava/util/Calendar;", "getSelectCalendar", "Lia5/d;", "d", "Lia5/d;", "getListener", "()Lia5/d;", "setListener", "(Lia5/d;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "e", "I", "getShowSize", "()I", "setShowSize", "(I)V", "showSize", "f", "getTextColor", "setTextColor", "textColor", "g", "getTextSideColor", "setTextSideColor", "textSideColor", "", "h", "F", "getTextSize", "()F", "setTextSize", "(F)V", "textSize", "i", "getSideOffset", "setSideOffset", "sideOffset", "m", "getMinScaleRate", "setMinScaleRate", "minScaleRate", "n", "getMinAlpha", "setMinAlpha", "minAlpha", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RemindTimePickerRemake extends ViewGroup {

    /* renamed from: d, reason: from kotlin metadata */
    public d com.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String;

    /* renamed from: e, reason: from kotlin metadata */
    public int showSize;

    /* renamed from: f, reason: from kotlin metadata */
    public int textColor;

    /* renamed from: g, reason: from kotlin metadata */
    public int textSideColor;

    /* renamed from: h, reason: from kotlin metadata */
    public float textSize;

    /* renamed from: i, reason: from kotlin metadata */
    public float sideOffset;

    /* renamed from: m, reason: from kotlin metadata */
    public float minScaleRate;

    /* renamed from: n, reason: from kotlin metadata */
    public float minAlpha;

    /* renamed from: o */
    public int f200946o;

    /* renamed from: p */
    public final ArrayList f200947p;

    /* renamed from: q */
    public final List f200948q;

    /* renamed from: r */
    public final Calendar f200949r;

    /* renamed from: s */
    public final Calendar f200950s;

    /* renamed from: t */
    public final int f200951t;

    /* renamed from: u */
    public final int f200952u;

    /* renamed from: v */
    public final int f200953v;

    /* renamed from: w */
    public final int f200954w;

    /* renamed from: x */
    public final int f200955x;

    /* renamed from: y */
    public final Vibrator f200956y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RemindTimePickerRemake(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static List a(RemindTimePickerRemake remindTimePickerRemake, boolean z16, int i16, Object obj) {
        boolean z17;
        Calendar calendar;
        Calendar calendar2;
        String string;
        int i17 = 1;
        boolean z18 = (i16 & 1) != 0 ? true : z16;
        remindTimePickerRemake.getClass();
        ArrayList arrayList = new ArrayList();
        int i18 = remindTimePickerRemake.f200951t;
        int i19 = remindTimePickerRemake.f200952u;
        int iD = remindTimePickerRemake.d(i18, i19);
        Calendar calendar3 = Calendar.getInstance();
        int i26 = remindTimePickerRemake.f200953v;
        calendar3.set(i18, i19 - 1, i26);
        Calendar calendar4 = remindTimePickerRemake.f200949r;
        if (calendar4.get(5) == remindTimePickerRemake.f200950s.get(5)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(remindTimePickerRemake.getContext().getString(R.string.lxj));
            sb6.append(z18 ? " ".concat(remindTimePickerRemake.e(calendar3)) : "");
            arrayList.add(sb6.toString());
        }
        calendar3.add(6, 1);
        StringBuilder sb7 = new StringBuilder();
        sb7.append(remindTimePickerRemake.getContext().getString(R.string.lxk));
        sb7.append(z18 ? " ".concat(remindTimePickerRemake.e(calendar3)) : "");
        arrayList.add(sb7.toString());
        calendar3.add(6, 1);
        StringBuilder sb8 = new StringBuilder();
        sb8.append(remindTimePickerRemake.getContext().getString(R.string.lxd));
        sb8.append(z18 ? " ".concat(remindTimePickerRemake.e(calendar3)) : "");
        arrayList.add(sb8.toString());
        Iterator it = new k(0, 365).iterator();
        while (((j) it).hasNext()) {
            if (((x0) it).b() >= arrayList.size()) {
                calendar3.set(i18, i19 - 1, i26);
                String strConcat = z18 ? " ".concat(remindTimePickerRemake.e(calendar3)) : "";
                StringBuilder sb9 = new StringBuilder();
                if (i18 == calendar4.get(i17)) {
                    z17 = z18;
                    calendar = calendar3;
                    string = remindTimePickerRemake.getContext().getString(R.string.lxh, Integer.valueOf(i19), Integer.valueOf(i26));
                    o.f(string, "getString(...)");
                    calendar2 = calendar4;
                } else {
                    z17 = z18;
                    calendar = calendar3;
                    Context context = remindTimePickerRemake.getContext();
                    String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i18 % 100)}, 1));
                    o.f(str, "format(...)");
                    calendar2 = calendar4;
                    string = context.getString(R.string.lxg, str, Integer.valueOf(i19), Integer.valueOf(i26));
                    o.f(string, "getString(...)");
                }
                sb9.append(string);
                sb9.append(strConcat);
                arrayList.add(sb9.toString());
            } else {
                z17 = z18;
                calendar = calendar3;
                calendar2 = calendar4;
            }
            i26++;
            if (i26 > iD) {
                i19++;
                if (i19 > 12) {
                    i18++;
                    i19 = 1;
                }
                iD = remindTimePickerRemake.d(i18, i19);
                i26 = 1;
            }
            z18 = z17;
            calendar3 = calendar;
            calendar4 = calendar2;
            i17 = 1;
        }
        return arrayList;
    }

    public final List b() {
        k kVar = new k(((Number) this.f200948q.get(0)).intValue() == 0 ? this.f200954w : 0, 23);
        ArrayList arrayList = new ArrayList(d0.q(kVar, 10));
        Iterator it = kVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((x0) it).b() + getContext().getString(R.string.lxe));
        }
        return arrayList;
    }

    public final List c() {
        List list = this.f200948q;
        int i16 = 0;
        if (((Number) list.get(0)).intValue() == 0 && ((Number) list.get(1)).intValue() == 0) {
            i16 = this.f200955x;
        }
        k kVar = new k(i16, 59);
        ArrayList arrayList = new ArrayList(d0.q(kVar, 10));
        Iterator it = kVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((x0) it).b() + getContext().getString(R.string.lxf));
        }
        return arrayList;
    }

    public final int d(int i16, int i17) {
        return i17 == 2 ? (i16 % 400 == 0 || (i16 % 100 != 0 && i16 % 4 == 0)) ? 29 : 28 : c0.i(4, 6, 9, 11).contains(Integer.valueOf(i17)) ? 30 : 31;
    }

    public final String e(Calendar calendar) {
        switch (calendar.get(7)) {
            case 1:
                String string = getContext().getString(R.string.o4k);
                o.f(string, "getString(...)");
                return string;
            case 2:
                String string2 = getContext().getString(R.string.o4i);
                o.f(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = getContext().getString(R.string.o4m);
                o.f(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = getContext().getString(R.string.o4n);
                o.f(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = getContext().getString(R.string.o4l);
                o.f(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = getContext().getString(R.string.o4h);
                o.f(string6, "getString(...)");
                return string6;
            case 7:
                String string7 = getContext().getString(R.string.o4j);
                o.f(string7, "getString(...)");
                return string7;
            default:
                return "";
        }
    }

    /* renamed from: getListener, reason: from getter */
    public final d getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String() {
        return this.com.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String;
    }

    public final float getMinAlpha() {
        return this.minAlpha;
    }

    public final float getMinScaleRate() {
        return this.minScaleRate;
    }

    public final Calendar getSelectCalendar() {
        Object objClone = this.f200950s.clone();
        o.e(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        List list = this.f200948q;
        calendar.add(6, ((Number) list.get(0)).intValue());
        if (((Number) list.get(0)).intValue() == 0) {
            calendar.set(11, ((Number) list.get(1)).intValue() + this.f200954w);
        } else {
            calendar.set(11, ((Number) list.get(1)).intValue());
        }
        calendar.set(12, (((Number) list.get(0)).intValue() == 0 && ((Number) list.get(1)).intValue() == 0) ? (((Number) list.get(2)).intValue() * 1) + this.f200955x : ((Number) list.get(2)).intValue() * 1);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public final int getShowSize() {
        return this.showSize;
    }

    public final float getSideOffset() {
        return this.sideOffset;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final int getTextSideColor() {
        return this.textSideColor;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        w1 w1Var = new w1(this);
        int i26 = 0;
        int dimensionPixelSize = 0;
        while (w1Var.hasNext()) {
            Object next = w1Var.next();
            int i27 = i26 + 1;
            if (i26 < 0) {
                c0.p();
                throw null;
            }
            View view = (View) next;
            if (i26 == 0) {
                int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.dv);
                int dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(R.dimen.c2) + dimensionPixelSize2;
                view.layout(dimensionPixelSize2, 0, dimensionPixelSize3, getMeasuredHeight());
                dimensionPixelSize = dimensionPixelSize3 + getContext().getResources().getDimensionPixelSize(R.dimen.dv);
            } else if (i26 != 1) {
                view.layout(dimensionPixelSize, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                int measuredWidth = ((getMeasuredWidth() - dimensionPixelSize) / 2) + dimensionPixelSize;
                view.layout(dimensionPixelSize, 0, measuredWidth, getMeasuredHeight());
                dimensionPixelSize = measuredWidth;
            }
            i26 = i27;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.f200946o = View.MeasureSpec.getSize(i16);
        int size = View.MeasureSpec.getSize(i17);
        int i18 = this.showSize;
        setMeasuredDimension(this.f200946o, (size / i18) * i18);
        measureChildren(i16, i17);
    }

    public final void setListener(d dVar) {
        this.com.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String = dVar;
    }

    public final void setMinAlpha(float f16) {
        this.minAlpha = f16;
    }

    public final void setMinScaleRate(float f16) {
        this.minScaleRate = f16;
    }

    public final void setShowSize(int i16) {
        this.showSize = i16;
    }

    public final void setSideOffset(float f16) {
        this.sideOffset = f16;
    }

    public final void setTextColor(int i16) {
        this.textColor = i16;
    }

    public final void setTextSideColor(int i16) {
        this.textSideColor = i16;
    }

    public final void setTextSize(float f16) {
        this.textSize = f16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemindTimePickerRemake(Context context, AttributeSet attributeSet, int i16) throws Throwable {
        int i17;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.showSize = 5;
        this.textColor = -16777216;
        this.textSideColor = -16777216;
        this.minScaleRate = 0.7f;
        this.minAlpha = 0.3f;
        this.f200947p = new ArrayList();
        this.f200948q = c0.k(0, 0, 0);
        this.f200949r = Calendar.getInstance();
        Calendar calendar = Calendar.getInstance();
        this.f200950s = calendar;
        this.f200956y = (Vibrator) context.getSystemService("vibrator");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352115q);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i18 = typedArrayObtainStyledAttributes.getInt(2, 5);
        this.showSize = i18;
        if (i18 % 2 == 0 || i18 < 3) {
            throw new Throwable("dpvDateSize value must be  odd number and must be bigger than 2");
        }
        int color = typedArrayObtainStyledAttributes.getColor(4, -16777216);
        this.textColor = color;
        this.textSideColor = typedArrayObtainStyledAttributes.getColor(5, color);
        this.textSize = typedArrayObtainStyledAttributes.getDimension(6, 18 * getResources().getDisplayMetrics().density);
        this.sideOffset = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.minScaleRate = typedArrayObtainStyledAttributes.getDimension(1, 0.7f);
        this.minAlpha = typedArrayObtainStyledAttributes.getDimension(0, 0.3f);
        typedArrayObtainStyledAttributes.recycle();
        calendar.add(13, v2helper.VOIP_ENC_HEIGHT_LV1);
        this.f200951t = calendar.get(1);
        this.f200952u = calendar.get(2) + 1;
        this.f200953v = calendar.get(5);
        this.f200954w = calendar.get(11);
        this.f200955x = calendar.get(12);
        for (int i19 = 0; i19 < 3; i19++) {
            WePicker wePicker = new WePicker(context, null, 0, 6, null);
            wePicker.setTag(Integer.valueOf(i19));
            wePicker.setOffset((1 - i19) * this.sideOffset);
            wePicker.setTextSize(this.textSize);
            wePicker.setTextColor(this.textColor);
            wePicker.setTextSideColor(this.textSideColor);
            wePicker.setTextSelectMedium(true);
            wePicker.setShowSize(this.showSize);
            wePicker.setMinAlpha(this.minAlpha);
            wePicker.setMinScaleRate(this.minScaleRate);
            wePicker.f(new c(i19, this, wePicker));
            this.f200947p.add(wePicker);
            addView(wePicker);
        }
        int i26 = this.f200954w;
        int i27 = i26 + 1;
        i27 = this.f200955x >= 56 ? i27 + 1 : i27;
        if (i27 > 23) {
            i27 -= 24;
            i17 = 1;
        } else {
            i17 = 0;
        }
        Integer numValueOf = Integer.valueOf(i17);
        List list = this.f200948q;
        list.set(0, numValueOf);
        list.set(1, Integer.valueOf(i17 == 0 ? i27 - i26 : i27));
        list.set(2, 0);
        int i28 = 0;
        int i29 = 0;
        while (true) {
            if (!(i28 < getChildCount())) {
                return;
            }
            int i36 = i28 + 1;
            View childAt = getChildAt(i28);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            int i37 = i29 + 1;
            if (i29 < 0) {
                c0.p();
                throw null;
            }
            if (childAt instanceof WePicker) {
                ((WePicker) childAt).f1(i29 != 0 ? i29 != 1 ? i29 != 2 ? p0.f327427d : c() : b() : a(this, false, 1, null), ((Number) list.get(i29)).intValue());
            }
            i28 = i36;
            i29 = i37;
        }
    }
}
