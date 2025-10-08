package gk3;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f247903a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f247904b;

    /* renamed from: c, reason: collision with root package name */
    public final List f247905c;

    /* renamed from: d, reason: collision with root package name */
    public final int f247906d;

    /* renamed from: e, reason: collision with root package name */
    public final int f247907e;

    /* renamed from: f, reason: collision with root package name */
    public final int f247908f;

    /* renamed from: g, reason: collision with root package name */
    public final int f247909g;

    /* renamed from: h, reason: collision with root package name */
    public final int f247910h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f247911i;

    /* renamed from: j, reason: collision with root package name */
    public final String f247912j;

    public d(float[] drawingRect, float[] fArr, List editorItems, int i16, int i17, int i18, int i19, int i26, boolean z16, String blurBgPath) {
        o.g(drawingRect, "drawingRect");
        o.g(editorItems, "editorItems");
        o.g(blurBgPath, "blurBgPath");
        this.f247903a = drawingRect;
        this.f247904b = fArr;
        this.f247905c = editorItems;
        this.f247906d = i16;
        this.f247907e = i17;
        this.f247908f = i18;
        this.f247909g = i19;
        this.f247910h = i26;
        this.f247911i = z16;
        this.f247912j = blurBgPath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f247903a, dVar.f247903a) && o.b(this.f247904b, dVar.f247904b) && o.b(this.f247905c, dVar.f247905c) && this.f247906d == dVar.f247906d && this.f247907e == dVar.f247907e && this.f247908f == dVar.f247908f && this.f247909g == dVar.f247909g && this.f247910h == dVar.f247910h && this.f247911i == dVar.f247911i && o.b(this.f247912j, dVar.f247912j);
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.f247903a) * 31;
        float[] fArr = this.f247904b;
        return ((((((((((((((((iHashCode + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31) + this.f247905c.hashCode()) * 31) + Integer.hashCode(this.f247906d)) * 31) + Integer.hashCode(this.f247907e)) * 31) + Integer.hashCode(this.f247908f)) * 31) + Integer.hashCode(this.f247909g)) * 31) + Integer.hashCode(this.f247910h)) * 31) + Boolean.hashCode(this.f247911i)) * 31) + this.f247912j.hashCode();
    }

    public String toString() {
        String string;
        StringBuilder sb6 = new StringBuilder("RetrieverData(drawingRect=");
        String string2 = Arrays.toString(this.f247903a);
        o.f(string2, "toString(...)");
        sb6.append(string2);
        sb6.append(", validRect=");
        float[] fArr = this.f247904b;
        if (fArr != null) {
            string = Arrays.toString(fArr);
            o.f(string, "toString(...)");
        } else {
            string = null;
        }
        sb6.append(string);
        sb6.append(", editorItems=");
        sb6.append(this.f247905c);
        sb6.append(", width=");
        sb6.append(this.f247906d);
        sb6.append(", height=");
        sb6.append(this.f247907e);
        sb6.append(", videoWidth=");
        sb6.append(this.f247908f);
        sb6.append(", videoHeight=");
        sb6.append(this.f247909g);
        sb6.append(", rotate=");
        sb6.append(this.f247910h);
        sb6.append(", isForMix=");
        sb6.append(this.f247911i);
        sb6.append(", blurBgPath='");
        sb6.append(this.f247912j);
        sb6.append("')");
        return sb6.toString();
    }

    public /* synthetic */ d(float[] fArr, float[] fArr2, List list, int i16, int i17, int i18, int i19, int i26, boolean z16, String str, int i27, i iVar) {
        this(fArr, (i27 & 2) != 0 ? null : fArr2, list, i16, i17, i18, i19, i26, (i27 & 256) != 0 ? false : z16, (i27 & 512) != 0 ? "" : str);
    }
}
