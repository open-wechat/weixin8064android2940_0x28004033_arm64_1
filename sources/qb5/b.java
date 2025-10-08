package qb5;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rb5.d;

/* loaded from: classes12.dex */
public abstract class b implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f335417d;

    /* renamed from: e, reason: collision with root package name */
    public final int f335418e;

    /* renamed from: f, reason: collision with root package name */
    public final int f335419f;

    /* renamed from: g, reason: collision with root package name */
    public final CharacterStyle f335420g;

    public b(int i16, int i17, CharacterStyle characterStyle) {
        this.f335418e = i16;
        this.f335419f = i17;
        this.f335420g = characterStyle;
    }

    public void a(List list) {
        if (this.f335417d == null) {
            this.f335417d = new LinkedList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                int i16 = dVar.f344115f;
                int i17 = this.f335419f;
                int i18 = dVar.f344116g;
                int i19 = this.f335418e;
                if (i16 <= i19 && i17 < i18) {
                    this.f335417d.add(dVar.d(i19, i17));
                    return;
                }
                if (i16 <= i19 && i19 < i18 && i18 <= i17) {
                    this.f335417d.add(dVar.d(i19, i18));
                } else if (i19 < i16 && i17 < i18 && i17 >= i16) {
                    this.f335417d.add(dVar.d(i16, i17));
                    return;
                } else if (i19 < i16 && i17 >= i18) {
                    this.f335417d.add(dVar.d(i16, i18));
                }
            }
        }
    }

    public abstract void b(Canvas canvas, TextPaint textPaint, List list);

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            b bVar = (b) obj;
            if (bVar.f335418e == this.f335418e && bVar.f335419f == this.f335419f) {
                for (int i16 = 0; i16 < this.f335417d.size(); i16++) {
                    if (!((RectF) this.f335417d.get(i16)).equals((RectF) bVar.f335417d.get(i16))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (int i16 = 0; i16 < this.f335417d.size(); i16++) {
            iHashCode += ((RectF) this.f335417d.get(i16)).hashCode();
        }
        return this.f335418e + this.f335419f + iHashCode;
    }

    public String toString() {
        return "CharacterBgStyle{mRectFList=" + this.f335417d + ", mStart=" + this.f335418e + ", mEnd=" + this.f335419f + '}';
    }
}
