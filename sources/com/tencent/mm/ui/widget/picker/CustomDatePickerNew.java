package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.picker.base.view.WheelView;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class CustomDatePickerNew extends FrameLayout {

    /* renamed from: y */
    public static final /* synthetic */ int f198783y = 0;

    /* renamed from: d */
    public View f198784d;

    /* renamed from: e */
    public final xy0.g f198785e;

    /* renamed from: f */
    public final Context f198786f;

    /* renamed from: g */
    public Date f198787g;

    /* renamed from: h */
    public Date f198788h;

    /* renamed from: i */
    public int f198789i;

    /* renamed from: m */
    public int f198790m;

    /* renamed from: n */
    public int f198791n;

    /* renamed from: o */
    public boolean f198792o;

    /* renamed from: p */
    public boolean f198793p;

    /* renamed from: q */
    public boolean f198794q;

    /* renamed from: r */
    public int f198795r;

    /* renamed from: s */
    public int f198796s;

    /* renamed from: t */
    public int f198797t;

    /* renamed from: u */
    public boolean f198798u;

    /* renamed from: v */
    public int f198799v;

    /* renamed from: w */
    public wy0.e f198800w;

    /* renamed from: x */
    public wy0.f f198801x;

    public CustomDatePickerNew(Context context) {
        super(new ContextThemeWrapper(context, R.style.ve));
        this.f198784d = null;
        this.f198792o = true;
        this.f198793p = true;
        this.f198794q = true;
        this.f198798u = false;
        this.f198799v = -1;
        this.f198786f = context;
        this.f198785e = new xy0.g(context);
    }

    public void a() throws Resources.NotFoundException {
        if (this.f198798u) {
            this.f198795r++;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.f198795r, this.f198796s - 1, this.f198797t);
        Calendar calendar2 = Calendar.getInstance();
        if (this.f198787g == null) {
            this.f198787g = new Date(calendar.getTimeInMillis());
        }
        calendar2.setTime(this.f198787g);
        Calendar calendar3 = Calendar.getInstance();
        if (this.f198788h == null) {
            Calendar calendar4 = Calendar.getInstance();
            calendar4.set(this.f198795r + 100, this.f198796s - 1, this.f198797t);
            this.f198788h = new Date(calendar4.getTimeInMillis());
        }
        calendar3.setTime(this.f198788h);
        boolean z16 = this.f198798u;
        xy0.g gVar = this.f198785e;
        gVar.f428321s = z16;
        xy0.n nVar = gVar.f428318p;
        if (nVar != null) {
            nVar.f428354w = z16;
        }
        c cVar = new c(this);
        Context context = this.f198786f;
        uy0.b bVar = new uy0.b(context, cVar);
        b bVar2 = new b(this);
        vy0.a aVar = bVar.f376849a;
        aVar.f387156c = bVar2;
        aVar.f387159f = false;
        aVar.f387160g = new boolean[]{this.f198794q, this.f198793p, this.f198792o, false, false, false};
        aVar.f387161h = calendar;
        bVar.b(calendar2, calendar3);
        aVar.f387168o = context.getResources().getDimensionPixelSize(R.dimen.cz);
        bVar.a(gVar);
        gVar.g(context.getResources().getDimensionPixelSize(R.dimen.pc));
        context.getResources().getDimensionPixelSize(R.dimen.cz);
        xy0.n nVar2 = gVar.f428318p;
        nVar2.getClass();
        boolean z17 = this.f198798u;
        int i16 = this.f198799v;
        if (nVar2 != null) {
            nVar2.g(z17, i16);
        }
        Object obj = u3.j.f369215a;
        nVar2.f(u3.f.a(context, R.color.BW_0_Alpha_0_1));
        gVar.h(0, context.getResources().getDimensionPixelSize(R.dimen.cn), 0, context.getResources().getDimensionPixelSize(R.dimen.cn));
        Iterator it = ((ArrayList) gVar.e()).iterator();
        int i17 = 0;
        while (it.hasNext()) {
            WheelView wheelView = (WheelView) it.next();
            if (this.f198798u && this.f198795r == 2 && i17 > 0) {
                wheelView.e(0);
                wheelView.f68199d = context.getResources().getDimensionPixelSize(R.dimen.cn);
                wheelView.invalidate();
                wheelView.setBackgroundColor(u3.f.a(context, R.color.f));
            } else {
                wheelView.e(u3.f.a(context, R.color.BW_0_Alpha_0_9));
                wheelView.f68199d = context.getResources().getDimensionPixelSize(R.dimen.cn);
                wheelView.invalidate();
                wheelView.setBackgroundColor(u3.f.a(context, R.color.f));
            }
            i17++;
        }
        ArrayList arrayList = (ArrayList) gVar.e();
        if (arrayList.size() == 1) {
            ((WheelView) arrayList.get(0)).setPadding(0, context.getResources().getDimensionPixelSize(R.dimen.cn), 0, context.getResources().getDimensionPixelSize(R.dimen.cn));
            return;
        }
        if (arrayList.size() == 2) {
            ((WheelView) arrayList.get(0)).setPadding(0, context.getResources().getDimensionPixelSize(R.dimen.cn), context.getResources().getDimensionPixelSize(R.dimen.cn), context.getResources().getDimensionPixelSize(R.dimen.cn));
            ((WheelView) arrayList.get(1)).setPadding(context.getResources().getDimensionPixelSize(R.dimen.cn), context.getResources().getDimensionPixelSize(R.dimen.cn), 0, context.getResources().getDimensionPixelSize(R.dimen.cn));
        } else if (arrayList.size() == 3) {
            ((WheelView) arrayList.get(0)).setPadding(0, context.getResources().getDimensionPixelSize(R.dimen.cn), context.getResources().getDimensionPixelSize(R.dimen.bl), context.getResources().getDimensionPixelSize(R.dimen.cn));
            ((WheelView) arrayList.get(1)).setPadding(context.getResources().getDimensionPixelSize(R.dimen.bl), context.getResources().getDimensionPixelSize(R.dimen.cn), context.getResources().getDimensionPixelSize(R.dimen.bl), context.getResources().getDimensionPixelSize(R.dimen.cn));
            ((WheelView) arrayList.get(2)).setPadding(context.getResources().getDimensionPixelSize(R.dimen.bl), context.getResources().getDimensionPixelSize(R.dimen.cn), 0, context.getResources().getDimensionPixelSize(R.dimen.cn));
        }
    }

    public int getDayOfMonth() throws ParseException {
        xy0.g gVar = this.f198785e;
        if (gVar != null) {
            gVar.f();
        }
        return this.f198791n;
    }

    public int getMonth() throws ParseException {
        xy0.g gVar = this.f198785e;
        if (gVar != null) {
            gVar.f();
        }
        return this.f198790m;
    }

    public View getView() {
        if (this.f198784d == null) {
            this.f198784d = this.f198785e.d();
        }
        return this.f198784d;
    }

    public int getYear() throws ParseException {
        xy0.g gVar = this.f198785e;
        if (gVar != null) {
            gVar.f();
        }
        return this.f198789i;
    }

    public void setLongTermYear(boolean z16) {
        this.f198798u = z16;
    }

    public void setMaxDate(Long l16) {
        this.f198788h = new Date(l16.longValue());
    }

    public void setMinDate(Long l16) {
        this.f198787g = new Date(l16.longValue());
    }

    public void setOnTimeSelectListener(wy0.f fVar) {
        this.f198801x = fVar;
    }

    public void setTimeSelectChangeListener(wy0.e eVar) {
        this.f198800w = eVar;
    }

    public CustomDatePickerNew(Context context, AttributeSet attributeSet) {
        super(new ContextThemeWrapper(context, R.style.ve), attributeSet);
        this.f198784d = null;
        this.f198792o = true;
        this.f198793p = true;
        this.f198794q = true;
        this.f198798u = false;
        this.f198799v = -1;
        this.f198786f = context;
        this.f198785e = new xy0.g(context);
    }

    public CustomDatePickerNew(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f198784d = null;
        this.f198792o = true;
        this.f198793p = true;
        this.f198794q = true;
        this.f198798u = false;
        this.f198799v = -1;
        this.f198786f = context;
        this.f198785e = new xy0.g(context);
    }
}
