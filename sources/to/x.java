package to;

import android.graphics.Paint;
import android.graphics.Point;
import android.text.TextPaint;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes14.dex */
public class x extends a {

    /* renamed from: i */
    public final String f366109i;

    /* renamed from: j */
    public int f366110j;

    /* renamed from: k */
    public int f366111k;

    /* renamed from: l */
    public int[] f366112l;

    /* renamed from: m */
    public uo.a[] f366113m;

    /* renamed from: n */
    public List f366114n;

    /* renamed from: o */
    public List f366115o;

    public x(vo.d dVar, b bVar, Comparator comparator, xo.i iVar, xo.e eVar) {
        super(dVar, bVar, comparator, iVar, eVar);
        this.f366109i = "Danmaku_R2LWindow";
        this.f366109i = dVar.f385238i + "_R2LWindow";
    }

    @Override // to.a
    public void a() {
        for (int i16 = 0; i16 < this.f366111k; i16++) {
            this.f366113m[i16] = null;
        }
        int size = ((ArrayList) this.f366114n).size();
        for (int i17 = 0; i17 < size; i17++) {
            Iterator it = ((List) ((ArrayList) this.f366114n).get(i17)).iterator();
            while (it.hasNext()) {
                uo.a aVar = (uo.a) it.next();
                it.remove();
                this.f366046a--;
                ((LinkedList) this.f366048c).add(aVar);
            }
        }
    }

    @Override // to.a
    public uo.a d(xo.m mVar) {
        Iterator it;
        float[] fArr;
        int size = ((ArrayList) this.f366114n).size();
        for (int i16 = 0; i16 < size; i16++) {
            for (Iterator it5 = ((List) ((ArrayList) this.f366114n).get(i16)).iterator(); it5.hasNext(); it5 = it) {
                uo.a aVar = (uo.a) it5.next();
                aVar.getClass();
                if (vo.d.d().f385248h) {
                    Point point = mVar.f425684b;
                    float f16 = point.x;
                    float f17 = point.y;
                    float f18 = mVar.f425685c;
                    uo.f fVar = (uo.f) aVar;
                    if (fVar.e()) {
                        it = it5;
                        float fJ = fVar.j(mVar.f425683a);
                        if (fVar.C == null) {
                            fVar.C = new float[4];
                        }
                        fArr = fVar.C;
                        fArr[0] = fJ;
                        float f19 = fVar.B;
                        fArr[1] = f19;
                        fArr[2] = fJ + fVar.f374531i;
                        fArr[3] = f19 + fVar.f374532j;
                    } else {
                        it = it5;
                        fArr = null;
                    }
                    if (fArr != null && fArr[0] <= f16 && f16 <= fArr[2] + f18 && fArr[1] <= f17 && f17 <= fArr[3]) {
                        if (m2.g() <= 0) {
                            aVar.toString();
                        }
                        return aVar;
                    }
                } else {
                    it = it5;
                }
            }
        }
        return null;
    }

    @Override // to.a
    public void e() {
        vo.i iVarD = vo.d.d();
        this.f366110j = iVarD.f385242b;
        if (this.f366112l == null || this.f366111k != iVarD.f385243c) {
            int i16 = iVarD.f385243c;
            this.f366111k = i16;
            this.f366112l = new int[i16];
            uo.a[] aVarArr = new uo.a[i16];
            uo.a[] aVarArr2 = this.f366113m;
            if (aVarArr2 != null) {
                System.arraycopy(aVarArr2, 0, aVarArr, 0, Math.min(i16, aVarArr2.length));
            }
            this.f366113m = aVarArr;
            List list = this.f366114n;
            if (list != null) {
                int size = ((ArrayList) list).size();
                if (size >= this.f366111k) {
                    while (true) {
                        size--;
                        if (size < this.f366111k) {
                            break;
                        }
                        this.f366048c.addAll((List) ((ArrayList) this.f366114n).remove(size));
                    }
                } else {
                    while (size < this.f366111k) {
                        ((ArrayList) this.f366114n).add(new LinkedList());
                        size++;
                    }
                }
            } else {
                this.f366114n = new ArrayList(this.f366111k);
                for (int i17 = 0; i17 < this.f366111k; i17++) {
                    ((ArrayList) this.f366114n).add(new LinkedList());
                }
            }
        }
        this.f366050e.getClass();
        float f16 = vo.d.d().f385252l;
        TextPaint textPaint = vo.d.f385228l;
        textPaint.setTextSize(f16);
        HashMap map = (HashMap) vo.d.f385229m;
        Float fValueOf = (Float) map.get(Float.valueOf(f16));
        if (fValueOf == null) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            fValueOf = Float.valueOf((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading);
            map.put(Float.valueOf(f16), fValueOf);
        }
        int iCeil = (int) Math.ceil(fValueOf.floatValue() + (vo.d.d().f385244d * 2) + (r0.f385253m * 2.0f) + (r0.f385254n * 2.0f));
        for (int i18 = 0; i18 < this.f366111k; i18++) {
            this.f366112l[i18] = (i18 * iCeil) + this.f366110j;
        }
        h(this.f366114n, this.f366112l);
        h(this.f366114n, this.f366112l);
    }

    public final void g(uo.a aVar, int i16, int i17) {
        if (aVar.f374535m && vo.i.f385239q) {
            this.f366051f.getClass();
        }
        float f16 = i16;
        long j16 = this.f366052g.f425675a;
        long j17 = this.f366053h.f425669a;
        uo.f fVar = (uo.f) aVar;
        if (fVar.f(j16)) {
            fVar.f374534l = 0;
            return;
        }
        fVar.toString();
        fVar.A = fVar.j(j17);
        if (fVar.f374534l == 1) {
            return;
        }
        fVar.B = f16;
        fVar.f374534l = 1;
    }

    public final void h(List list, int[] iArr) {
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            Iterator it = ((List) list.get(i16)).iterator();
            while (it.hasNext()) {
                uo.f fVar = (uo.f) ((uo.a) it.next());
                fVar.getClass();
                fVar.f374527e = new xo.h(vo.d.d().f385241a);
                long j16 = this.f366053h.f425669a;
                int i17 = (int) fVar.A;
                fVar.f374546x = true;
                fVar.f374545w = true;
                float f16 = fVar.f374531i;
                t.a(this.f366050e, fVar);
                float fB = (fVar.f374531i + fVar.b()) / (f16 + fVar.b());
                fVar.f374527e.f425674a = (long) (r7.f425674a * fB);
                fVar.f374526d = j16 - ((int) ((fVar.b() - i17) / (-(-fVar.D))));
                fVar.B = iArr[i16];
                fVar.A = i17;
            }
        }
    }
}
