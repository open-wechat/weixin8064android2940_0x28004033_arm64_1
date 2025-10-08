package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.kj;
import com.tencent.mm.ui.lj;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class LargeTouchableAreasItemView extends LinearLayout implements r75.a0 {

    /* renamed from: o, reason: collision with root package name */
    public static final int f60841o = Color.argb(0, 0, 0, 0);

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f60842d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f60843e;

    /* renamed from: f, reason: collision with root package name */
    public kj f60844f;

    /* renamed from: g, reason: collision with root package name */
    public int f60845g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f60846h;

    /* renamed from: i, reason: collision with root package name */
    public int f60847i;

    /* renamed from: m, reason: collision with root package name */
    public int f60848m;

    /* renamed from: n, reason: collision with root package name */
    public ImageButton f60849n;

    public LargeTouchableAreasItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f60842d = new ArrayList();
        Paint paint = new Paint();
        this.f60843e = paint;
        this.f60847i = -1;
        this.f60848m = -1;
        setOrientation(0);
        setDescendantFocusability(393216);
        this.f60844f = new kj(this);
        paint.setStyle(Paint.Style.FILL);
        this.f60845g = (int) ((context.getResources().getDisplayMetrics().density * 66.0f) + 0.5f);
        LayoutInflater.from(context).inflate(R.layout.f44714yc, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Iterator it = this.f60842d.iterator();
        while (it.hasNext()) {
            h3 h3Var = (h3) it.next();
            Paint paint = this.f60843e;
            paint.setColor(h3Var.f61272b);
            canvas.drawRect(h3Var.f61271a, paint);
        }
        super.dispatchDraw(canvas);
    }

    public boolean getSelected() {
        return this.f60846h;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        ImageButton imageButton = (ImageButton) findViewById(R.id.b16);
        this.f60849n = imageButton;
        imageButton.setOnClickListener(new f3(this));
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = i18 - i16;
        int i27 = i19 - i17;
        if (i26 == this.f60847i && i27 == this.f60848m) {
            return;
        }
        this.f60847i = i26;
        this.f60848m = i27;
        kj kjVar = this.f60844f;
        ArrayList arrayList = kjVar.f195887a;
        if (arrayList != null) {
            arrayList.clear();
        }
        kjVar.f195888b = null;
        Rect rect = new Rect((i26 - this.f60849n.getWidth()) - this.f60845g, 0, i26, i27);
        this.f60844f.a(new lj(rect, this.f60849n));
        this.f60842d.add(new h3(rect, f60841o));
        setTouchDelegate(this.f60844f);
    }

    public void setItemViewSelected(boolean z16) {
        if (this.f60846h != z16) {
            this.f60846h = z16;
            this.f60849n.setImageResource(z16 ? R.raw.checkbox_selected : R.drawable.f38060oo);
        }
    }

    public void setOnLargeTouchableAreasListener(g3 g3Var) {
    }
}
