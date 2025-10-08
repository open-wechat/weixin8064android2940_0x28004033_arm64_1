package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.picker.base.view.WheelView;
import java.util.Arrays;

/* loaded from: classes14.dex */
public class CustomOptionPickNew extends FrameLayout {

    /* renamed from: d */
    public String[] f198802d;

    /* renamed from: e */
    public final xy0.e f198803e;

    /* renamed from: f */
    public final Context f198804f;

    /* renamed from: g */
    public int f198805g;

    /* renamed from: h */
    public int f198806h;

    public CustomOptionPickNew(Context context) throws Resources.NotFoundException {
        super(new ContextThemeWrapper(context, R.style.ve));
        this.f198804f = context;
        this.f198803e = new xy0.e(context);
        b();
    }

    public String a() {
        this.f198803e.e();
        return this.f198802d[this.f198805g];
    }

    public void b() throws Resources.NotFoundException {
        d dVar = new d(this);
        Context context = this.f198804f;
        uy0.a aVar = new uy0.a(context, dVar);
        int i16 = this.f198806h;
        vy0.a aVar2 = aVar.f376848a;
        aVar2.f387158e = i16;
        Object obj = u3.j.f369215a;
        aVar2.f387165l = u3.f.a(context, R.color.BW_0_Alpha_0_1);
        xy0.e eVar = this.f198803e;
        aVar.a(eVar);
        setDividerHeight(context.getResources().getDimensionPixelSize(R.dimen.pc));
        setItemHeight(context.getResources().getDimensionPixelSize(R.dimen.cz));
        setDividerColor(u3.f.a(context, R.color.BW_0_Alpha_0_1));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cn);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.cn);
        xy0.i iVar = eVar.f428315p;
        iVar.f428324b.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize2);
        WheelView wheelView = iVar.f428324b;
        wheelView.e(u3.f.a(context, R.color.BW_0_Alpha_0_9));
        wheelView.f68199d = context.getResources().getDimensionPixelSize(R.dimen.cn);
        wheelView.invalidate();
        wheelView.setBackgroundColor(u3.f.a(context, R.color.f));
    }

    public void c(int i16) {
        this.f198803e.d().setCurrentItem(i16);
    }

    public int getValue() {
        this.f198803e.e();
        return this.f198805g;
    }

    public WheelView getView() {
        return this.f198803e.d();
    }

    public void setDividerColor(int i16) {
        this.f198803e.f428315p.f428324b.setDividerColor(i16);
    }

    public void setDividerHeight(float f16) {
        this.f198803e.f428315p.f428324b.setDividerHeight(f16);
    }

    public void setItemHeight(int i16) {
        this.f198803e.f428315p.getClass();
    }

    public void setOnValueChangedListener(wy0.c cVar) {
        xy0.e eVar = this.f198803e;
        eVar.f428309g.f387157d = cVar;
        eVar.f428315p.f428326d = cVar;
    }

    public void setOptionsArray(String[] strArr) {
        this.f198802d = strArr;
        this.f198803e.f(Arrays.asList(strArr));
    }

    public void setValue(int i16) {
        this.f198806h = i16;
    }

    public CustomOptionPickNew(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(new ContextThemeWrapper(context, R.style.ve), attributeSet);
        this.f198804f = context;
        this.f198803e = new xy0.e(context);
        b();
    }

    public CustomOptionPickNew(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f198804f = context;
        this.f198803e = new xy0.e(context);
        b();
    }
}
