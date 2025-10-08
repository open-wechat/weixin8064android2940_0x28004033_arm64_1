package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class IPCallCountryCodeScrollbar extends View {

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f134096r = {ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z"};

    /* renamed from: d, reason: collision with root package name */
    public float f134097d;

    /* renamed from: e, reason: collision with root package name */
    public int f134098e;

    /* renamed from: f, reason: collision with root package name */
    public String[] f134099f;

    /* renamed from: g, reason: collision with root package name */
    public int f134100g;

    /* renamed from: h, reason: collision with root package name */
    public float f134101h;

    /* renamed from: i, reason: collision with root package name */
    public float f134102i;

    /* renamed from: m, reason: collision with root package name */
    public float f134103m;

    /* renamed from: n, reason: collision with root package name */
    public tw4.d5 f134104n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f134105o;

    /* renamed from: p, reason: collision with root package name */
    public j1 f134106p;

    /* renamed from: q, reason: collision with root package name */
    public Paint f134107q;

    public IPCallCountryCodeScrollbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f134102i = 0.0f;
        this.f134099f = new String[]{"\u2191"};
        this.f134097d = 1.3f;
        this.f134098e = 79;
        setFocusable(true);
        setFocusableInTouchMode(true);
        com.tencent.mm.sdk.platformtools.j.d(context, 3.0f);
        View viewInflate = View.inflate(context, getToastLayoutId(), null);
        int iD = com.tencent.mm.sdk.platformtools.j.d(context, this.f134098e);
        this.f134104n = new tw4.d5(viewInflate, iD, iD);
        this.f134105o = (TextView) viewInflate.findViewById(R.id.mvd);
        Paint paint = new Paint();
        this.f134107q = paint;
        paint.setAntiAlias(true);
        this.f134107q.setColor(-11119018);
        this.f134107q.setTextAlign(Paint.Align.CENTER);
    }

    public int getToastLayoutId() {
        return R.layout.cna;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        super.onDraw(canvas);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        float f16 = measuredHeight;
        this.f134101h = f16 / (this.f134099f.length * this.f134097d);
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36708ia);
        if (this.f134101h > dimensionPixelSize) {
            this.f134101h = dimensionPixelSize;
        }
        this.f134107q.setTextSize(this.f134101h);
        float f17 = this.f134102i;
        float f18 = this.f134101h;
        if (f17 != f18) {
            this.f134102i = f18;
            post(new i1(this, measuredWidth, measuredHeight));
        }
        float f19 = this.f134101h;
        int i16 = 0;
        if (f19 == dimensionPixelSize) {
            float length = (f16 - ((this.f134099f.length * f19) * this.f134097d)) / 2.0f;
            while (true) {
                String[] strArr = this.f134099f;
                if (i16 >= strArr.length) {
                    return;
                }
                float f26 = this.f134101h;
                canvas.drawText(strArr[i16], measuredWidth / 2.0f, length + f26 + (i16 * f26 * this.f134097d), this.f134107q);
                i16++;
            }
        } else {
            while (true) {
                String[] strArr2 = this.f134099f;
                if (i16 >= strArr2.length) {
                    return;
                }
                float f27 = this.f134101h;
                canvas.drawText(strArr2[i16], measuredWidth / 2.0f, f27 + (i16 * f27 * this.f134097d), this.f134107q);
                i16++;
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            float y16 = motionEvent.getY();
            this.f134103m = y16;
            if (y16 < 0.0f) {
                this.f134103m = 0.0f;
            }
            if (this.f134103m > getMeasuredHeight()) {
                this.f134103m = getMeasuredHeight();
            }
            setBackgroundDrawable(is4.a.i(getContext(), R.drawable.aye));
            float f16 = this.f134103m;
            float f17 = this.f134101h * this.f134097d;
            float measuredHeight = getMeasuredHeight();
            String[] strArr = this.f134099f;
            int length = (int) ((f16 - ((measuredHeight - (strArr.length * f17)) / 2.0f)) / f17);
            if (length < 0) {
                length = 0;
            }
            if (length >= strArr.length) {
                length = strArr.length - 1;
            }
            this.f134100g = length;
            if (length == -1) {
                this.f134105o.setText(R.string.ibx);
            } else {
                this.f134105o.setText(strArr[length]);
            }
            this.f134104n.showAtLocation(this, 17, 0, 0);
            j1 j1Var = this.f134106p;
            if (j1Var != null) {
                int i16 = this.f134100g;
                if (i16 == -1) {
                    ((m1) j1Var).a(is4.a.r(getContext(), R.string.ibx));
                } else {
                    ((m1) j1Var).a(this.f134099f[i16]);
                }
            }
            invalidate();
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            setBackgroundResource(0);
            this.f134104n.dismiss();
        }
        return true;
    }

    public void setOnScrollBarTouchListener(j1 j1Var) {
        this.f134106p = j1Var;
    }
}
