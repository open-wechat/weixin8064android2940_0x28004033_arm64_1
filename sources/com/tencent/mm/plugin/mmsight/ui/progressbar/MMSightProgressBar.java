package com.tencent.mm.plugin.mmsight.ui.progressbar;

import a73.b;
import a73.c;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.wcdb.support.Log;
import is4.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class MMSightProgressBar extends View {

    /* renamed from: h, reason: collision with root package name */
    public static final int f140590h = a.b(a3.f181960a, 3);

    /* renamed from: i, reason: collision with root package name */
    public static final int f140591i = a.b(a3.f181960a, 5);

    /* renamed from: d, reason: collision with root package name */
    public final List f140592d;

    /* renamed from: e, reason: collision with root package name */
    public int f140593e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f140594f;

    /* renamed from: g, reason: collision with root package name */
    public q3 f140595g;

    static {
        Color.parseColor("#F5B3B2");
        Color.parseColor("#EB6866");
        Color.parseColor("#E64340");
    }

    public MMSightProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f140592d = new ArrayList(5);
        this.f140593e = 0;
        this.f140595g = null;
        a();
    }

    public final void a() {
        Paint paint = new Paint();
        this.f140594f = paint;
        paint.setColor(-65536);
        this.f140594f.setAntiAlias(true);
        this.f140595g = new a73.a(this, Looper.getMainLooper());
        Log.i("MicroMsg.MMSightProgressBar", "init, pointRadius: %s, pointDistance: %s", Integer.valueOf(f140590h), Integer.valueOf(f140591i));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f16;
        int i16;
        super.onDraw(canvas);
        int iSave = canvas.save();
        List list = this.f140592d;
        int size = ((ArrayList) list).size();
        this.f140593e = size;
        int i17 = size % 2;
        int i18 = f140591i;
        int i19 = f140590h;
        if (i17 == 0) {
            f16 = (i18 / 2.0f) + (((size / 2) - 1) * i18);
            i16 = size / 2;
        } else {
            f16 = (i19 / 2.0f) + ((size / 2) * i18);
            i16 = size / 2;
        }
        float f17 = -(f16 + (i16 * i19));
        Log.d("MicroMsg.MMSightProgressBar", "draw, translateX: %s, currentPointCount: %s", Float.valueOf(f17), Integer.valueOf(this.f140593e));
        canvas.translate(f17, 0.0f);
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            Paint paint = this.f140594f;
            cVar.getClass();
            paint.setColor(0);
            cVar.getClass();
            cVar.getClass();
            cVar.f1476a = 0 + (((i19 * 2) + i18) * 0);
            cVar.getClass();
            cVar.f1477b = 0;
            Log.d("MicroMsg.MMSightProgressPoint", "draw, index: %s, pointX: %s", 0, Float.valueOf(cVar.f1476a));
            canvas.drawCircle(cVar.f1476a, cVar.f1477b, i19, paint);
            paint.setShader(null);
        }
        canvas.restoreToCount(iSave);
    }

    public void setProgressCallback(b bVar) {
    }

    public MMSightProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140592d = new ArrayList(5);
        this.f140593e = 0;
        this.f140595g = null;
        a();
    }
}
