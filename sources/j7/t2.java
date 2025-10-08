package j7;

import android.graphics.Canvas;
import android.graphics.Picture;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public class t2 {

    /* renamed from: a */
    public s1 f277979a = null;

    /* renamed from: b */
    public float f277980b = 96.0f;

    /* renamed from: c */
    public final t f277981c = new t();

    /* renamed from: d */
    public final Map f277982d = new HashMap();

    public final f0 a(float f16) {
        q2 q2Var;
        q2 q2Var2;
        q2 q2Var3;
        q2 q2Var4;
        float fA;
        q2 q2Var5;
        s1 s1Var = this.f277979a;
        t0 t0Var = s1Var.f277974r;
        t0 t0Var2 = s1Var.f277975s;
        if (t0Var == null || t0Var.g() || (q2Var2 = t0Var.f277978e) == (q2Var = q2.percent) || q2Var2 == (q2Var3 = q2.em) || q2Var2 == (q2Var4 = q2.ex)) {
            return new f0(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fA2 = t0Var.a(f16);
        if (t0Var2 == null) {
            f0 f0Var = this.f277979a.f277783o;
            fA = f0Var != null ? (f0Var.f277789d * fA2) / f0Var.f277788c : fA2;
        } else {
            if (t0Var2.g() || (q2Var5 = t0Var2.f277978e) == q2Var || q2Var5 == q2Var3 || q2Var5 == q2Var4) {
                return new f0(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fA = t0Var2.a(f16);
        }
        return new f0(0.0f, 0.0f, fA2, fA);
    }

    public float b() {
        if (this.f277979a != null) {
            return a(this.f277980b).f277789d;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public float c() {
        if (this.f277979a != null) {
            return a(this.f277980b).f277788c;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final y1 d(w1 w1Var, String str) {
        y1 y1VarD;
        y1 y1Var = (y1) w1Var;
        if (str.equals(y1Var.f278041c)) {
            return y1Var;
        }
        for (Object obj : w1Var.f()) {
            if (obj instanceof y1) {
                y1 y1Var2 = (y1) obj;
                if (str.equals(y1Var2.f278041c)) {
                    return y1Var2;
                }
                if ((obj instanceof w1) && (y1VarD = d((w1) obj, str)) != null) {
                    return y1VarD;
                }
            }
        }
        return null;
    }

    public y1 e(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f277979a.f278041c)) {
            return this.f277979a;
        }
        Map map = this.f277982d;
        if (((HashMap) map).containsKey(str)) {
            return (y1) ((HashMap) map).get(str);
        }
        y1 y1VarD = d(this.f277979a, str);
        ((HashMap) map).put(str, y1VarD);
        return y1VarD;
    }

    public void f(Canvas canvas) {
        d0 d0Var = new d0();
        if (!(d0Var.f277774e != null)) {
            d0Var.f277774e = new f0(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new f3(canvas, this.f277980b).J(this, d0Var);
    }

    public Picture g(int i16, int i17, d0 d0Var) {
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i16, i17);
        if (d0Var == null || d0Var.f277774e == null) {
            d0Var = d0Var == null ? new d0() : new d0(d0Var);
            d0Var.f277774e = new f0(0.0f, 0.0f, i16, i17);
        }
        new f3(canvasBeginRecording, this.f277980b).J(this, d0Var);
        picture.endRecording();
        return picture;
    }

    public a2 h(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        String strReplace = str.replace("\\\n", "").replace("\\A", "\n");
        if (strReplace.length() <= 1 || !strReplace.startsWith("#")) {
            return null;
        }
        return e(strReplace.substring(1));
    }

    public void i(float f16) {
        s1 s1Var = this.f277979a;
        if (s1Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        s1Var.f277975s = new t0(f16);
    }

    public void j(float f16) {
        s1 s1Var = this.f277979a;
        if (s1Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        s1Var.f277974r = new t0(f16);
    }
}
