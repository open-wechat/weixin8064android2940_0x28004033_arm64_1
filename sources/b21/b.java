package b21;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import java.io.Serializable;
import zc1.h0;

/* loaded from: classes12.dex */
public class b extends Paint implements Serializable {

    /* renamed from: e, reason: collision with root package name */
    public float f11234e;

    /* renamed from: f, reason: collision with root package name */
    public int f11235f;

    /* renamed from: g, reason: collision with root package name */
    public String f11236g;

    /* renamed from: h, reason: collision with root package name */
    public int f11237h;

    /* renamed from: d, reason: collision with root package name */
    public a f11233d = a.NORMAL;

    /* renamed from: i, reason: collision with root package name */
    public float f11238i = Float.MAX_VALUE;

    /* renamed from: m, reason: collision with root package name */
    public int f11239m = Integer.MAX_VALUE;

    public b() {
        c();
    }

    public b a() throws SecurityException {
        b bVar = new b();
        bVar.setColor(getColor());
        bVar.setFlags(getFlags());
        bVar.setDither(isDither());
        Shader shader = getShader();
        if (shader != null) {
            Object objA = h0.a(Shader.class, "copy", shader, new Class[0], new Object[0]);
            if (objA != null && (objA instanceof Shader)) {
                shader = (Shader) objA;
            }
            bVar.setShader(shader);
        }
        bVar.setStrokeJoin(getStrokeJoin());
        bVar.setStrokeMiter(getStrokeMiter());
        bVar.setStrokeWidth(getStrokeWidth());
        bVar.setStrokeCap(getStrokeCap());
        bVar.setStyle(getStyle());
        bVar.setTextSize(getTextSize());
        bVar.setTextAlign(getTextAlign());
        bVar.setTypeface(getTypeface());
        bVar.f11233d = this.f11233d;
        return bVar;
    }

    public b b(b bVar) throws SecurityException {
        bVar.setColor(getColor());
        bVar.setFlags(getFlags());
        bVar.setDither(isDither());
        Shader shader = getShader();
        if (shader != null) {
            Object objA = h0.a(Shader.class, "copy", shader, new Class[0], new Object[0]);
            if (objA != null && (objA instanceof Shader)) {
                shader = (Shader) objA;
            }
            bVar.setShader(shader);
        }
        bVar.setStrokeJoin(getStrokeJoin());
        bVar.setStrokeMiter(getStrokeMiter());
        bVar.setStrokeWidth(getStrokeWidth());
        bVar.setStrokeCap(getStrokeCap());
        bVar.setStyle(getStyle());
        bVar.setTextSize(getTextSize());
        bVar.setTextAlign(getTextAlign());
        bVar.setTypeface(getTypeface());
        bVar.f11233d = this.f11233d;
        return bVar;
    }

    public final void c() {
        this.f11234e = 0.0f;
        this.f11235f = 0;
        this.f11236g = null;
        this.f11237h = 0;
        float f16 = this.f11238i;
        if (f16 == Float.MAX_VALUE) {
            float alpha = getAlpha() / 255.0f;
            this.f11234e = alpha;
            this.f11238i = alpha;
        } else {
            this.f11234e = f16;
        }
        int i16 = this.f11239m;
        if (i16 != Integer.MAX_VALUE) {
            this.f11235f = i16;
            return;
        }
        int color = getColor();
        this.f11235f = color;
        this.f11239m = color;
    }

    public Object clone() {
        return super.clone();
    }

    public void d(int i16) {
        this.f11237h = i16;
        setTypeface(Typeface.create(this.f11236g, i16));
    }

    @Override // android.graphics.Paint
    public void reset() {
        super.reset();
        this.f11233d = a.NORMAL;
    }

    @Override // android.graphics.Paint
    public void setColor(int i16) {
        this.f11235f = i16;
        super.setColor((i16 & 16777215) | ((((int) (Color.alpha(i16) * this.f11234e)) & 255) << 24));
    }
}
