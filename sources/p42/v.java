package p42;

import android.text.TextPaint;
import java.util.HashMap;
import wq4.p50;
import wq4.po3;
import wq4.wo3;
import wq4.xc5;
import wq4.zc5;

/* loaded from: classes9.dex */
public final class v {

    /* renamed from: a */
    public final zc5 f324349a;

    /* renamed from: b */
    public final int f324350b;

    /* renamed from: c */
    public boolean f324351c;

    /* renamed from: d */
    public String f324352d;

    /* renamed from: e */
    public boolean f324353e;

    /* renamed from: f */
    public String f324354f;

    /* renamed from: g */
    public boolean f324355g;

    /* renamed from: h */
    public String f324356h;

    /* renamed from: i */
    public a f324357i;

    /* renamed from: j */
    public final oh5.g f324358j;

    public v(zc5 renderNode, int i16) {
        kotlin.jvm.internal.o.g(renderNode, "renderNode");
        this.f324349a = renderNode;
        this.f324350b = i16;
        this.f324352d = "";
        this.f324354f = "";
        this.f324356h = "";
        this.f324358j = oh5.h.a(u.f324348d);
    }

    public final float[] a(String content) {
        kotlin.jvm.internal.o.g(content, "content");
        if (b().containsKey(content)) {
            return (float[]) b().get(content);
        }
        c(content, 0.0f);
        return (float[]) b().get(content);
    }

    public final HashMap b() {
        return (HashMap) ((oh5.n) this.f324358j).getValue();
    }

    public final void c(String str, float f16) {
        float[] fArr;
        if ((str == null || str.length() == 0) || b().containsKey(str)) {
            return;
        }
        float fFloatValue = (f16 > 0.0f ? Float.valueOf(f16) : Integer.valueOf(s.k(s.f324339a, this.f324349a, null, 0.0f, 3, null))).floatValue();
        if (str == null || str.length() == 0) {
            fArr = new float[0];
        } else {
            TextPaint textPaint = new TextPaint();
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(fFloatValue);
            fArr = new float[str.length()];
            textPaint.getTextWidths(str, 0, str.length(), fArr);
        }
        b().put(str, fArr);
    }

    public final void d(t renderNodeType, String clientThumbnail) {
        kotlin.jvm.internal.o.g(renderNodeType, "renderNodeType");
        kotlin.jvm.internal.o.g(clientThumbnail, "clientThumbnail");
        this.f324351c = false;
        this.f324352d = "";
        this.f324353e = false;
        this.f324354f = "";
        this.f324355g = false;
        this.f324356h = "";
        int iOrdinal = renderNodeType.ordinal();
        if (iOrdinal == 0) {
            this.f324351c = true;
            this.f324352d = clientThumbnail;
        } else if (iOrdinal == 1) {
            this.f324353e = true;
            this.f324354f = clientThumbnail;
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.f324355g = true;
            this.f324356h = clientThumbnail;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.o.b(this.f324349a, vVar.f324349a) && this.f324350b == vVar.f324350b;
    }

    public int hashCode() {
        return (this.f324349a.hashCode() * 31) + Integer.hashCode(this.f324350b);
    }

    public String toString() {
        String string;
        p50 p50Var;
        p50 p50Var2;
        po3 po3Var;
        p50 p50Var3;
        po3 po3Var2;
        p50 p50Var4;
        po3 po3Var3;
        p50 p50Var5;
        p50 p50Var6;
        p50 p50Var7;
        zc5 zc5Var = this.f324349a;
        xc5 xc5Var = zc5Var.f415926e;
        wo3 wo3Var = null;
        String str = (xc5Var == null || (p50Var7 = xc5Var.f414209f) == null) ? null : p50Var7.f407094d;
        if (str == null || str.length() == 0) {
            StringBuilder sb6 = new StringBuilder("origin=");
            xc5 xc5Var2 = zc5Var.f415926e;
            sb6.append((xc5Var2 == null || (p50Var6 = xc5Var2.f414207d) == null) ? null : p50Var6.f407094d);
            sb6.append("/thumb=");
            xc5 xc5Var3 = zc5Var.f415926e;
            sb6.append((xc5Var3 == null || (p50Var5 = xc5Var3.f414208e) == null) ? null : p50Var5.f407094d);
            string = sb6.toString();
        } else {
            xc5 xc5Var4 = zc5Var.f415926e;
            string = (xc5Var4 == null || (p50Var = xc5Var4.f414209f) == null) ? null : p50Var.f407094d;
        }
        xc5 xc5Var5 = zc5Var.f415926e;
        if (((xc5Var5 == null || (p50Var4 = xc5Var5.f414209f) == null || (po3Var3 = p50Var4.f407095e) == null) ? null : po3Var3.f407544e) != null) {
            if (xc5Var5 != null && (p50Var3 = xc5Var5.f414209f) != null && (po3Var2 = p50Var3.f407095e) != null) {
                wo3Var = po3Var2.f407544e;
            }
        } else if (xc5Var5 != null && (p50Var2 = xc5Var5.f414207d) != null && (po3Var = p50Var2.f407095e) != null) {
            wo3Var = po3Var.f407544e;
        }
        return "[index=" + this.f324350b + ";renderNode=" + zc5Var.f415925d + ',' + string + ',' + wo3Var + ",capsuleMarginInfo=" + this.f324357i + ']';
    }
}
