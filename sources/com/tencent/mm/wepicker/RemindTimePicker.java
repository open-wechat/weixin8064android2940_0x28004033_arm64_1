package com.tencent.mm.wepicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;
import com.tencent.wxmm.v2helper;
import g4.w1;
import ia5.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import ji5.j;
import ji5.k;
import ji5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.d0;
import ph5.p0;
import ph5.x0;
import s55.a;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00011B'\b\u0007\u0012\u0006\u00109\u001a\u000208\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\b\b\u0002\u0010<\u001a\u00020\r\u00a2\u0006\u0004\b=\u0010>J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0018\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\"\u0010\u001c\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010(\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\"\u0010,\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\"\u00100\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010\u001f\u001a\u0004\b.\u0010!\"\u0004\b/\u0010#R$\u00102\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107\u00a8\u0006?"}, d2 = {"Lcom/tencent/mm/wepicker/RemindTimePicker;", "Landroid/view/ViewGroup;", "Ljava/util/Calendar;", "calendar", "Loh5/f0;", "setSelectTime", "getSelectCalendar", "", "d", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "", "e", "I", "getShowSize", "()I", "setShowSize", "(I)V", "showSize", "f", "getTextColor", "setTextColor", "textColor", "g", "getTextSideColor", "setTextSideColor", "textSideColor", "", "h", "F", "getTextSize", "()F", "setTextSize", "(F)V", "textSize", "i", "getSideOffset", "setSideOffset", "sideOffset", "m", "getMinScaleRate", "setMinScaleRate", "minScaleRate", "n", "getMinAlpha", "setMinAlpha", "minAlpha", "Lia5/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lia5/b;", "getListener", "()Lia5/b;", "setListener", "(Lia5/b;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "weui-native-android-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RemindTimePicker extends ViewGroup {

    /* renamed from: d, reason: from kotlin metadata */
    public final String TAG;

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
    public int f200927o;

    /* renamed from: p */
    public final ArrayList f200928p;

    /* renamed from: q */
    public final List f200929q;

    /* renamed from: r */
    public final Calendar f200930r;

    /* renamed from: s */
    public final Calendar f200931s;

    /* renamed from: t */
    public final int f200932t;

    /* renamed from: u */
    public final int f200933u;

    /* renamed from: v */
    public final int f200934v;

    /* renamed from: w */
    public final int f200935w;

    /* renamed from: x */
    public final int f200936x;

    /* renamed from: y */
    public final Vibrator f200937y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RemindTimePicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final List a() {
        String string;
        ArrayList arrayList = new ArrayList();
        int i16 = this.f200932t;
        int i17 = this.f200933u;
        int iD = d(i16, i17);
        Calendar calendar = this.f200930r;
        if (calendar.get(5) == this.f200931s.get(5)) {
            arrayList.add(getContext().getString(R.string.lxj));
        }
        arrayList.add(getContext().getString(R.string.lxk));
        arrayList.add(getContext().getString(R.string.lxd));
        Iterator it = new k(0, 365).iterator();
        int i18 = this.f200934v;
        while (it.hasNext()) {
            if (((x0) it).b() >= arrayList.size()) {
                if (i16 == calendar.get(1)) {
                    string = getContext().getString(R.string.lxh, Integer.valueOf(i17), Integer.valueOf(i18));
                    o.f(string, "getString(...)");
                } else {
                    Context context = getContext();
                    String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i16 % 100)}, 1));
                    o.f(str, "format(...)");
                    string = context.getString(R.string.lxg, str, Integer.valueOf(i17), Integer.valueOf(i18));
                    o.f(string, "getString(...)");
                }
                arrayList.add(string);
            }
            i18++;
            if (i18 > iD) {
                i17++;
                if (i17 > 12) {
                    i16++;
                    i17 = 1;
                }
                iD = d(i16, i17);
                i18 = 1;
            }
        }
        return arrayList;
    }

    public final List b() {
        k kVar = new k(((Number) this.f200929q.get(0)).intValue() == 0 ? this.f200935w : 0, 23);
        ArrayList arrayList = new ArrayList(d0.q(kVar, 10));
        Iterator it = kVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((x0) it).b() + getContext().getString(R.string.lxe));
        }
        return arrayList;
    }

    public final List c() {
        List list = this.f200929q;
        int i16 = 0;
        if (((Number) list.get(0)).intValue() == 0 && ((Number) list.get(1)).intValue() == 0) {
            i16 = this.f200936x;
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

    public final b getListener() {
        return null;
    }

    public final float getMinAlpha() {
        return this.minAlpha;
    }

    public final float getMinScaleRate() {
        return this.minScaleRate;
    }

    public final Calendar getSelectCalendar() {
        Object objClone = this.f200931s.clone();
        o.e(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        List list = this.f200929q;
        calendar.add(6, ((Number) list.get(0)).intValue());
        if (((Number) list.get(0)).intValue() == 0) {
            calendar.set(11, ((Number) list.get(1)).intValue() + this.f200935w);
        } else {
            calendar.set(11, ((Number) list.get(1)).intValue());
        }
        if (((Number) list.get(0)).intValue() == 0 && ((Number) list.get(1)).intValue() == 0) {
            calendar.set(12, ((Number) list.get(2)).intValue() + this.f200936x);
        } else {
            calendar.set(12, ((Number) list.get(2)).intValue());
        }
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

    public final String getTAG() {
        return this.TAG;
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
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        w1 w1Var = new w1(this);
        int i26 = 0;
        int i27 = 0;
        while (w1Var.hasNext()) {
            Object next = w1Var.next();
            int i28 = i26 + 1;
            if (i26 < 0) {
                c0.p();
                throw null;
            }
            int measuredWidth = (getMeasuredWidth() / 3) + i27;
            ((View) next).layout(i27, 0, measuredWidth, getMeasuredHeight());
            i27 = measuredWidth;
            i26 = i28;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        this.f200927o = View.MeasureSpec.getSize(i16);
        int size = View.MeasureSpec.getSize(i17);
        int i18 = this.showSize;
        setMeasuredDimension(this.f200927o, (size / i18) * i18);
        measureChildren(i16, i17);
    }

    public final void setListener(b bVar) {
    }

    public final void setMinAlpha(float f16) {
        this.minAlpha = f16;
    }

    public final void setMinScaleRate(float f16) {
        this.minScaleRate = f16;
    }

    public final void setSelectTime(Calendar calendar) {
        o.g(calendar, "calendar");
        long timeInMillis = calendar.getTimeInMillis();
        Calendar curCalendar = this.f200930r;
        long timeInMillis2 = timeInMillis - curCalendar.getTimeInMillis();
        if (timeInMillis2 <= 360000 || timeInMillis2 >= 31536000000L) {
            kk.f(this.TAG, "set time error", new Object[0]);
            return;
        }
        o.f(curCalendar, "curCalendar");
        Iterator it = p.l(curCalendar.get(1), calendar.get(1)).iterator();
        int i16 = 0;
        while (((j) it).hasNext()) {
            int iB = ((x0) it).b();
            i16 += (iB % 400 == 0 || (iB % 100 != 0 && iB % 4 == 0)) ? 366 : 365;
        }
        int i17 = (i16 + calendar.get(6)) - curCalendar.get(6);
        ArrayList arrayList = this.f200928p;
        ((WePicker) arrayList.get(0)).f1(a(), i17);
        List list = this.f200929q;
        list.set(0, Integer.valueOf(i17));
        int i18 = calendar.get(11);
        if (i17 == 0) {
            i18 -= this.f200935w;
        }
        ((WePicker) arrayList.get(1)).f1(b(), i18);
        list.set(1, Integer.valueOf(i18));
        int i19 = (i17 == 0 && i18 == 0) ? calendar.get(12) - this.f200936x : calendar.get(12);
        ((WePicker) arrayList.get(2)).f1(c(), i19);
        list.set(2, Integer.valueOf(i19));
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
    public RemindTimePicker(Context context, AttributeSet attributeSet, int i16) throws Throwable {
        int i17;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.TAG = "MicroMsg.RemindTimePicker";
        this.showSize = 5;
        this.textColor = -16777216;
        this.textSideColor = -16777216;
        this.minScaleRate = 0.7f;
        this.minAlpha = 0.3f;
        this.f200928p = new ArrayList();
        this.f200929q = c0.k(0, 0, 0);
        this.f200930r = Calendar.getInstance();
        Calendar calendar = Calendar.getInstance();
        this.f200931s = calendar;
        this.f200937y = (Vibrator) context.getSystemService("vibrator");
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
        this.f200932t = calendar.get(1);
        this.f200933u = calendar.get(2) + 1;
        this.f200934v = calendar.get(5);
        this.f200935w = calendar.get(11);
        this.f200936x = calendar.get(12);
        for (int i19 = 0; i19 < 3; i19++) {
            WePicker wePicker = new WePicker(context, null, 0, 6, null);
            wePicker.setTag(Integer.valueOf(i19));
            wePicker.setOffset((1 - i19) * this.sideOffset);
            wePicker.setTextSize(this.textSize);
            wePicker.setTextColor(this.textColor);
            wePicker.setTextSideColor(this.textSideColor);
            wePicker.setShowSize(this.showSize);
            wePicker.setMinAlpha(this.minAlpha);
            wePicker.setMinScaleRate(this.minScaleRate);
            wePicker.f(new ia5.a(i19, this, wePicker));
            this.f200928p.add(wePicker);
            addView(wePicker);
        }
        int i26 = this.f200935w;
        int i27 = i26 + 1;
        i27 = this.f200936x >= 56 ? i27 + 1 : i27;
        if (i27 > 23) {
            i27 -= 24;
            i17 = 1;
        } else {
            i17 = 0;
        }
        Integer numValueOf = Integer.valueOf(i17);
        List list = this.f200929q;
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
                ((WePicker) childAt).f1(i29 != 0 ? i29 != 1 ? i29 != 2 ? p0.f327427d : c() : b() : a(), ((Number) list.get(i29)).intValue());
            }
            i28 = i36;
            i29 = i37;
        }
    }
}
