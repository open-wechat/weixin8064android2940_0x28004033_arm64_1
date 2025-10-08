package lj3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.wcdb.core.Database;
import kotlin.jvm.internal.o;
import wq4.vp;

/* loaded from: classes10.dex */
public final class d extends a {

    /* renamed from: e, reason: collision with root package name */
    public final kj3.d f298365e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f298366f;

    /* renamed from: g, reason: collision with root package name */
    public final hj3.h f298367g;

    /* renamed from: h, reason: collision with root package name */
    public final int f298368h;

    /* renamed from: i, reason: collision with root package name */
    public final Matrix f298369i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f298370j;

    /* renamed from: k, reason: collision with root package name */
    public final float f298371k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(kj3.d captionItem) {
        super(captionItem.f290590f);
        o.g(captionItem, "captionItem");
        this.f298365e = captionItem;
        this.f298366f = new Paint();
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        this.f298367g = new hj3.h(context);
        this.f298368h = nk.b(a3.f181960a).x;
        this.f298369i = new Matrix();
        float[] fArr = new float[9];
        this.f298357a.getValues(fArr);
        double d16 = fArr[0];
        double d17 = fArr[3];
        this.f298371k = (float) Math.sqrt((d16 * d16) + (d17 * d17));
    }

    @Override // lj3.a
    public void b() {
    }

    @Override // lj3.a
    public void c(Canvas canvas, Paint paint) {
        o.g(canvas, "canvas");
        o.g(paint, "paint");
        if (this.f298370j) {
            canvas.save();
            Matrix matrix = this.f298369i;
            matrix.reset();
            float f16 = this.f298368h;
            hj3.h hVar = this.f298367g;
            matrix.postTranslate((f16 - (hVar.getMeasuredWidth() * this.f298371k)) / 2.0f, 0.0f);
            canvas.concat(matrix);
            canvas.concat(this.f298357a);
            hVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // lj3.a
    public void d() {
        this.f298366f.setAntiAlias(true);
        hj3.h hVar = this.f298367g;
        kj3.d dVar = this.f298365e;
        hVar.setCaptionItem(dVar);
        hVar.setTag(dVar);
    }

    @Override // lj3.a
    public long e() {
        return Database.DictDefaultMatchValue;
    }

    @Override // lj3.a
    public void f(long j16) {
        boolean z16;
        this.f298360d = j16;
        hj3.h hVar = this.f298367g;
        if (hVar.a(j16)) {
            kj3.d dVar = hVar.f262181n;
            if (dVar != null) {
                vp vpVarI = dVar.i(j16);
                z16 = !(vpVarI != null ? vpVarI.f412715g : true);
            } else {
                z16 = false;
            }
            if (z16) {
                this.f298370j = true;
                hVar.measure(0, 0);
                hVar.layout(0, 0, hVar.getMeasuredWidth(), hVar.getMeasuredHeight());
                return;
            }
        }
        this.f298370j = false;
    }
}
