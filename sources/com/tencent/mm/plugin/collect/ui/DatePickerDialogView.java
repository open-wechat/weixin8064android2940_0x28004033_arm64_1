package com.tencent.mm.plugin.collect.ui;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.MMSpinnerDatePicker;
import ie0.a;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class DatePickerDialogView extends LinearLayout implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public CollectRadioBtnView f91003d;

    /* renamed from: e, reason: collision with root package name */
    public CollectRadioBtnView f91004e;

    /* renamed from: f, reason: collision with root package name */
    public CollectRadioBtnView f91005f;

    /* renamed from: g, reason: collision with root package name */
    public MMSpinnerDatePicker f91006g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f91007h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f91008i;

    /* renamed from: m, reason: collision with root package name */
    public int f91009m;

    public DatePickerDialogView(Context context, AttributeSet attributeSet) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, attributeSet);
        this.f91009m = 0;
        a(context);
    }

    public final void a(Context context) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        View viewInflate = ad.b(context).inflate(R.layout.f44740yz, this);
        this.f91003d = (CollectRadioBtnView) viewInflate.findViewById(R.id.ptb);
        this.f91004e = (CollectRadioBtnView) viewInflate.findViewById(R.id.jqe);
        this.f91005f = (CollectRadioBtnView) viewInflate.findViewById(R.id.cqv);
        this.f91007h = (TextView) viewInflate.findViewById(R.id.c9z);
        this.f91008i = (TextView) viewInflate.findViewById(R.id.b5i);
        this.f91003d.setOnClickListener(this);
        this.f91004e.setOnClickListener(this);
        this.f91005f.setOnClickListener(this);
        this.f91003d.setTitleText("\u5e74");
        this.f91004e.setTitleText("\u6708");
        this.f91005f.setTitleText("\u65e5");
        MMSpinnerDatePicker mMSpinnerDatePicker = (MMSpinnerDatePicker) viewInflate.findViewById(R.id.cqt);
        this.f91006g = mMSpinnerDatePicker;
        mMSpinnerDatePicker.getClass();
        try {
            Field declaredField = NumberPicker.class.getDeclaredField("mSelectionDivider");
            declaredField.setAccessible(true);
            ColorDrawable colorDrawable = new ColorDrawable();
            colorDrawable.setColor(mMSpinnerDatePicker.getResources().getColor(R.color.a9e));
            declaredField.set(mMSpinnerDatePicker.f197945d, colorDrawable);
            declaredField.set(mMSpinnerDatePicker.f197946e, colorDrawable);
            declaredField.set(mMSpinnerDatePicker.f197947f, colorDrawable);
            mMSpinnerDatePicker.invalidate();
        } catch (IllegalAccessException e16) {
            m2.n("MicroMsg.MMSpinnerDatePicker", e16, "", new Object[0]);
        } catch (NoSuchFieldException e17) {
            m2.n("MicroMsg.MMSpinnerDatePicker", e17, "", new Object[0]);
        }
        this.f91006g.setTextSize(R.dimen.f36708ia);
    }

    public final void b() {
        int i16 = this.f91009m;
        if (i16 == 2) {
            this.f91003d.setRadioSrc(R.raw.radio_on);
            this.f91004e.setRadioSrc(R.raw.radio_off);
            this.f91005f.setRadioSrc(R.raw.radio_off);
        } else if (i16 == 1) {
            this.f91003d.setRadioSrc(R.raw.radio_off);
            this.f91004e.setRadioSrc(R.raw.radio_on);
            this.f91005f.setRadioSrc(R.raw.radio_off);
        } else {
            this.f91003d.setRadioSrc(R.raw.radio_off);
            this.f91004e.setRadioSrc(R.raw.radio_off);
            this.f91005f.setRadioSrc(R.raw.radio_on);
        }
        this.f91006g.setPickerMode(this.f91009m);
    }

    public int getDatePickerMode() {
        return this.f91006g.getPickerMode();
    }

    public int getDayOfMonth() {
        return this.f91006g.getDayOfMonth();
    }

    public int getMonth() {
        return this.f91006g.getMonth();
    }

    public int getYear() {
        return this.f91006g.getYear();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/collect/ui/DatePickerDialogView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        if (id6 == R.id.ptb) {
            this.f91009m = 2;
        } else if (id6 == R.id.jqe) {
            this.f91009m = 1;
        } else if (id6 == R.id.cqv) {
            this.f91009m = 0;
        } else {
            m2.j("MicroMsg.DatePickerDialogView", "unhandled click view: %s", view.getClass().toString());
        }
        b();
        a.h(this, "com/tencent/mm/plugin/collect/ui/DatePickerDialogView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public void setDatePickerMode(int i16) {
        this.f91009m = i16;
        b();
    }

    public void setOnCancelBtnClickListener(View.OnClickListener onClickListener) {
        this.f91008i.setOnClickListener(onClickListener);
    }

    public void setOnOkBtnClickListener(View.OnClickListener onClickListener) {
        this.f91007h.setOnClickListener(onClickListener);
    }

    public DatePickerDialogView(Context context, AttributeSet attributeSet, int i16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, attributeSet, i16);
        this.f91009m = 0;
        a(context);
    }
}
