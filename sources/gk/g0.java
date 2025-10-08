package gk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.SpannableString;
import android.view.MotionEvent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public final class g0 extends z {
    public static final /* synthetic */ int W = 0;
    public boolean Q;
    public boolean T;
    public final Paint V;
    public final String P = "MicroMsg.StickerArtist";
    public final uj.i R = new uj.i(this);
    public final float[] S = new float[8];
    public final List U = new ArrayList(2);

    public g0() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(0);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(is4.a.d(a3.f181960a, R.color.BW_100_Alpha_0_5));
        paint2.setStrokeWidth(3.0f);
        this.V = paint2;
    }

    @Override // gk.z
    public float[] G() {
        return this.Q ? new float[]{this.f247723c.width() * 0.5f, this.f247723c.height() * 0.5f} : super.G();
    }

    @Override // gk.z
    public boolean J(gf0.f fVar, MotionEvent motionEvent, Rect rect, float f16) {
        if (fVar == null || !fVar.u() || rect == null || motionEvent == null) {
            return false;
        }
        motionEvent.getRawY();
        motionEvent.getPointerCount();
        return this.T && this.f247843v && motionEvent.getPointerCount() == 1 && ((float) rect.top) <= motionEvent.getRawY();
    }

    @Override // gk.z
    public gf0.f K(Context context, Matrix matrix, String id6, Rect layerRect, Rect maxInteractRect, SpannableString spannableString, int i16, int i17, String font) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(matrix, "matrix");
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(layerRect, "layerRect");
        kotlin.jvm.internal.o.g(maxInteractRect, "maxInteractRect");
        kotlin.jvm.internal.o.g(font, "font");
        return new gf0.o(context, matrix, id6, layerRect, maxInteractRect, spannableString, i16, i17, font, false, false);
    }

    @Override // gk.z
    public void Q(gf0.f item, float f16) {
        kotlin.jvm.internal.o.g(item, "item");
        Rect rect = new Rect();
        item.t(rect, false);
        if (item.f237919i.contains(rect)) {
            return;
        }
        m2.j(this.P, "resetScaleOnUpdateTextItem: currentScale:" + item.f237922o + ", not safe", null);
        item.f237922o = f16;
    }

    @Override // gk.z, gk.b
    public a m() {
        return a.STICKER;
    }

    @Override // gk.z, gk.b
    public boolean w(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                boolean z16 = this.f247726f && this.f247725e;
                String str = this.P;
                if (!z16) {
                    m2.e(str, "[ACTION_UP] is not alive!", null);
                    return false;
                }
                if (d() == null) {
                    m2.e(str, "[getCache] is null!", null);
                    return false;
                }
                ((ul.g) d()).g();
            }
        } else {
            gf0.f fVarG = ((ul.g) d()).g();
            if (fVarG != null && fVarG.u() && (fVarG instanceof hf0.a)) {
                a(event.getX(), event.getY());
                Iterator it = ((ArrayList) this.U).iterator();
                if (it.hasNext()) {
                    s.e.a(it.next());
                    throw null;
                }
            }
        }
        return super.w(event);
    }

    @Override // gk.z, gk.b
    public void x(Canvas canvas) {
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        ul.m mVarD = d();
        ul.t tVar = mVarD instanceof ul.t ? (ul.t) mVarD : null;
        if (tVar != null) {
            linkedList = new LinkedList();
            Iterator it = tVar.e(true).iterator();
            while (it.hasNext()) {
                gf0.f fVar = (gf0.f) it.next();
                if ((fVar instanceof hf0.a) && ((hf0.a) fVar).F) {
                    linkedList.add(fVar);
                }
            }
        } else {
            linkedList = null;
        }
        if (linkedList != null) {
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                ((hf0.a) it5.next()).i(canvas);
            }
        }
        super.x(canvas);
        ul.g gVar = (ul.g) d();
        gf0.f fVarG = gVar != null ? gVar.g() : null;
        if (fVarG instanceof hf0.a) {
            hf0.a aVar = (hf0.a) fVarG;
            if (!aVar.u()) {
                aVar.E = false;
                return;
            }
            float f16 = aVar.f237922o;
            float f17 = aVar.f237921n;
            float[] fArr = this.S;
            aVar.D(fArr, f16, f17);
            float f18 = fArr[0];
            float f19 = fArr[1];
            float f26 = fArr[2];
            float f27 = fArr[3];
            float f28 = fArr[4];
            float f29 = fArr[5];
            float f36 = fArr[6];
            float f37 = fArr[7];
            Paint paint = this.V;
            canvas.drawLine(f18, f19, f26, f27, paint);
            canvas.drawLine(f18, f19, f28, f29, paint);
            canvas.drawLine(f26, f27, f36, f37, paint);
            canvas.drawLine(f36, f37, f28, f29, paint);
            ArrayList arrayList = (ArrayList) this.U;
            if (arrayList.size() > 0) {
                s.e.a(arrayList.get(0));
                throw null;
            }
            if (aVar.E) {
                return;
            }
            aVar.E = true;
        }
    }
}
