package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import com.tencent.mm.R;
import com.tencent.mm.ui.kk;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes14.dex */
public class w0 extends s0 {

    /* renamed from: d */
    public final NumberPicker f198934d;

    /* renamed from: e */
    public final NumberPicker f198935e;

    /* renamed from: f */
    public final NumberPicker f198936f;

    /* renamed from: g */
    public final LinearLayout f198937g;

    /* renamed from: h */
    public final EditText f198938h;

    /* renamed from: i */
    public final EditText f198939i;

    /* renamed from: j */
    public final EditText f198940j;

    /* renamed from: k */
    public final CalendarView f198941k;

    /* renamed from: l */
    public final DateFormat f198942l;

    /* renamed from: m */
    public String[] f198943m;

    /* renamed from: n */
    public int f198944n;

    /* renamed from: o */
    public Calendar f198945o;

    /* renamed from: p */
    public Calendar f198946p;

    /* renamed from: q */
    public Calendar f198947q;

    /* renamed from: r */
    public Calendar f198948r;

    /* renamed from: s */
    public boolean f198949s;

    public w0(YADatePicker yADatePicker, Context context, AttributeSet attributeSet, int i16, int i17) {
        LinearLayout linearLayout;
        super(yADatePicker, context);
        this.f198942l = new SimpleDateFormat("MM/dd/yyyy");
        this.f198949s = true;
        this.f198925a = yADatePicker;
        this.f198926b = context;
        a(Locale.getDefault());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s55.a.f352104f, i16, i17);
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(16, true);
        boolean z17 = typedArrayObtainStyledAttributes.getBoolean(1, true);
        int i18 = typedArrayObtainStyledAttributes.getInt(17, 1900);
        int i19 = typedArrayObtainStyledAttributes.getInt(5, 2100);
        String string = typedArrayObtainStyledAttributes.getString(15);
        String string2 = typedArrayObtainStyledAttributes.getString(14);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(13, R.layout.a3j);
        typedArrayObtainStyledAttributes.recycle();
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(resourceId, (ViewGroup) this.f198925a, true);
        u0 u0Var = new u0(this);
        LinearLayout linearLayout2 = (LinearLayout) this.f198925a.findViewById(R.id.kvu);
        this.f198937g = linearLayout2;
        CalendarView calendarView = (CalendarView) this.f198925a.findViewById(R.id.b50);
        this.f198941k = calendarView;
        calendarView.setOnDateChangeListener(new v0(this));
        NumberPicker numberPicker = (NumberPicker) this.f198925a.findViewById(R.id.cqu);
        this.f198934d = numberPicker;
        numberPicker.setFormatter(new q0());
        numberPicker.setOnLongPressUpdateInterval(100L);
        numberPicker.setOnValueChangedListener(u0Var);
        this.f198938h = p0.b(numberPicker);
        NumberPicker numberPicker2 = (NumberPicker) this.f198925a.findViewById(R.id.jqd);
        this.f198935e = numberPicker2;
        numberPicker2.setMinValue(0);
        numberPicker2.setMaxValue(this.f198944n - 1);
        numberPicker2.setDisplayedValues(this.f198943m);
        numberPicker2.setOnLongPressUpdateInterval(200L);
        numberPicker2.setOnValueChangedListener(u0Var);
        this.f198939i = p0.b(numberPicker2);
        NumberPicker numberPicker3 = (NumberPicker) this.f198925a.findViewById(R.id.pta);
        this.f198936f = numberPicker3;
        numberPicker3.setOnLongPressUpdateInterval(100L);
        numberPicker3.setOnValueChangedListener(u0Var);
        this.f198940j = p0.b(numberPicker3);
        if (z16 || z17) {
            linearLayout = linearLayout2;
            linearLayout.setVisibility(z16 ? 0 : 8);
            calendarView.setVisibility(z17 ? 0 : 8);
        } else {
            linearLayout = linearLayout2;
            linearLayout.setVisibility(0);
        }
        this.f198945o.clear();
        if (TextUtils.isEmpty(string) || !c(string, this.f198945o)) {
            this.f198945o.set(i18, 0, 1);
        }
        g(this.f198945o.getTimeInMillis());
        this.f198945o.clear();
        if (TextUtils.isEmpty(string2) || !c(string2, this.f198945o)) {
            this.f198945o.set(i19, 11, 31);
        }
        f(this.f198945o.getTimeInMillis());
        this.f198948r.setTimeInMillis(System.currentTimeMillis());
        d(this.f198948r.get(1), this.f198948r.get(2), this.f198948r.get(5));
        i();
        h();
        linearLayout.removeAllViews();
        char[] dateFormatOrder = this.f198925a.getLayoutDirection() == 0 ? new char[]{'y', 'M', 'd'} : android.text.format.DateFormat.getDateFormatOrder(this.f198925a.getContext());
        int length = dateFormatOrder.length;
        for (int i26 = 0; i26 < length; i26++) {
            char c16 = dateFormatOrder[i26];
            if (c16 == 'M') {
                NumberPicker numberPicker4 = this.f198935e;
                linearLayout.addView(numberPicker4);
                e(numberPicker4, length, i26);
            } else if (c16 == 'd') {
                NumberPicker numberPicker5 = this.f198934d;
                linearLayout.addView(numberPicker5);
                e(numberPicker5, length, i26);
            } else {
                if (c16 != 'y') {
                    throw new IllegalArgumentException(Arrays.toString(dateFormatOrder));
                }
                NumberPicker numberPicker6 = this.f198936f;
                linearLayout.addView(numberPicker6);
                e(numberPicker6, length, i26);
            }
        }
        if (this.f198925a.getImportantForAccessibility() == 0) {
            this.f198925a.setImportantForAccessibility(1);
        }
    }

    @Override // com.tencent.mm.ui.widget.picker.s0
    public void a(Locale locale) {
        if (!locale.equals(this.f198927c)) {
            this.f198927c = locale;
        }
        this.f198945o = b(this.f198945o, locale);
        this.f198946p = b(this.f198946p, locale);
        this.f198947q = b(this.f198947q, locale);
        this.f198948r = b(this.f198948r, locale);
        this.f198944n = this.f198945o.getActualMaximum(2) + 1;
        String[] shortMonths = new DateFormatSymbols().getShortMonths();
        this.f198943m = shortMonths;
        int i16 = 0;
        if (Character.isDigit(shortMonths[0].charAt(0))) {
            this.f198943m = new String[this.f198944n];
            while (i16 < this.f198944n) {
                int i17 = i16 + 1;
                this.f198943m[i16] = String.format("%d", Integer.valueOf(i17));
                i16 = i17;
            }
        }
    }

    public final Calendar b(Calendar calendar, Locale locale) {
        if (calendar == null) {
            return Calendar.getInstance(locale);
        }
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance(locale);
        calendar2.setTimeInMillis(timeInMillis);
        return calendar2;
    }

    public final boolean c(String str, Calendar calendar) {
        try {
            calendar.setTime(this.f198942l.parse(str));
            return true;
        } catch (ParseException unused) {
            int i16 = YADatePicker.f198830e;
            kk.f("YADatePicker", "Date: " + str + " not in format: MM/dd/yyyy", new Object[0]);
            return false;
        }
    }

    public final void d(int i16, int i17, int i18) {
        this.f198948r.set(i16, i17, i18);
        if (this.f198948r.before(this.f198946p)) {
            this.f198948r.setTimeInMillis(this.f198946p.getTimeInMillis());
        } else if (this.f198948r.after(this.f198947q)) {
            this.f198948r.setTimeInMillis(this.f198947q.getTimeInMillis());
        }
    }

    public final void e(NumberPicker numberPicker, int i16, int i17) {
        int i18 = i17 < i16 + (-1) ? 5 : 6;
        EditText editTextB = p0.b(numberPicker);
        if (editTextB != null) {
            editTextB.setImeOptions(i18);
        }
    }

    public void f(long j16) {
        this.f198945o.setTimeInMillis(j16);
        if (this.f198945o.get(1) != this.f198947q.get(1) || this.f198945o.get(6) == this.f198947q.get(6)) {
            this.f198947q.setTimeInMillis(j16);
            this.f198941k.setMaxDate(j16);
            if (this.f198948r.after(this.f198947q)) {
                this.f198948r.setTimeInMillis(this.f198947q.getTimeInMillis());
                h();
            }
            i();
        }
    }

    public void g(long j16) {
        this.f198945o.setTimeInMillis(j16);
        if (this.f198945o.get(1) != this.f198946p.get(1) || this.f198945o.get(6) == this.f198946p.get(6)) {
            this.f198946p.setTimeInMillis(j16);
            this.f198941k.setMinDate(j16);
            if (this.f198948r.before(this.f198946p)) {
                this.f198948r.setTimeInMillis(this.f198946p.getTimeInMillis());
                h();
            }
            i();
        }
    }

    public final void h() {
        this.f198941k.setDate(this.f198948r.getTimeInMillis(), false, false);
    }

    public final void i() {
        boolean zEquals = this.f198948r.equals(this.f198946p);
        NumberPicker numberPicker = this.f198934d;
        NumberPicker numberPicker2 = this.f198935e;
        if (zEquals) {
            numberPicker.setMinValue(this.f198948r.get(5));
            numberPicker.setMaxValue(this.f198948r.getActualMaximum(5));
            numberPicker.setWrapSelectorWheel(false);
            numberPicker2.setDisplayedValues(null);
            numberPicker2.setMinValue(this.f198948r.get(2));
            numberPicker2.setMaxValue(this.f198948r.getActualMaximum(2));
            numberPicker2.setWrapSelectorWheel(false);
        } else if (this.f198948r.equals(this.f198947q)) {
            numberPicker.setMinValue(this.f198948r.getActualMinimum(5));
            numberPicker.setMaxValue(this.f198948r.get(5));
            numberPicker.setWrapSelectorWheel(false);
            numberPicker2.setDisplayedValues(null);
            numberPicker2.setMinValue(this.f198948r.getActualMinimum(2));
            numberPicker2.setMaxValue(this.f198948r.get(2));
            numberPicker2.setWrapSelectorWheel(false);
        } else {
            numberPicker.setMinValue(1);
            numberPicker.setMaxValue(this.f198948r.getActualMaximum(5));
            numberPicker.setWrapSelectorWheel(true);
            numberPicker2.setDisplayedValues(null);
            numberPicker2.setMinValue(0);
            numberPicker2.setMaxValue(11);
            numberPicker2.setWrapSelectorWheel(true);
        }
        numberPicker2.setDisplayedValues((String[]) Arrays.copyOfRange(this.f198943m, numberPicker2.getMinValue(), numberPicker2.getMaxValue() + 1));
        int i16 = this.f198946p.get(1);
        NumberPicker numberPicker3 = this.f198936f;
        numberPicker3.setMinValue(i16);
        numberPicker3.setMaxValue(this.f198947q.get(1));
        numberPicker3.setWrapSelectorWheel(false);
        numberPicker3.setValue(this.f198948r.get(1));
        numberPicker2.setValue(this.f198948r.get(2));
        numberPicker.setValue(this.f198948r.get(5));
        if (Character.isDigit(this.f198943m[0].charAt(0))) {
            this.f198939i.setRawInputType(2);
        }
    }
}
