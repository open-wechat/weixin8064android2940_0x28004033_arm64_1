package j9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes15.dex */
public class x {

    /* renamed from: h, reason: collision with root package name */
    public static final Comparator f278632h = new u();

    /* renamed from: i, reason: collision with root package name */
    public static final Comparator f278633i = new v();

    /* renamed from: a, reason: collision with root package name */
    public final int f278634a;

    /* renamed from: e, reason: collision with root package name */
    public int f278638e;

    /* renamed from: f, reason: collision with root package name */
    public int f278639f;

    /* renamed from: g, reason: collision with root package name */
    public int f278640g;

    /* renamed from: c, reason: collision with root package name */
    public final w[] f278636c = new w[5];

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f278635b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public int f278637d = -1;

    public x(int i16) {
        this.f278634a = i16;
    }

    public void a(int i16, float f16) {
        w wVar;
        int i17 = this.f278637d;
        ArrayList arrayList = this.f278635b;
        if (i17 != 1) {
            Collections.sort(arrayList, f278632h);
            this.f278637d = 1;
        }
        int i18 = this.f278640g;
        w[] wVarArr = this.f278636c;
        if (i18 > 0) {
            int i19 = i18 - 1;
            this.f278640g = i19;
            wVar = wVarArr[i19];
        } else {
            wVar = new w(null);
        }
        int i26 = this.f278638e;
        this.f278638e = i26 + 1;
        wVar.f278629a = i26;
        wVar.f278630b = i16;
        wVar.f278631c = f16;
        arrayList.add(wVar);
        this.f278639f += i16;
        while (true) {
            int i27 = this.f278639f;
            int i28 = this.f278634a;
            if (i27 <= i28) {
                return;
            }
            int i29 = i27 - i28;
            w wVar2 = (w) arrayList.get(0);
            int i36 = wVar2.f278630b;
            if (i36 <= i29) {
                this.f278639f -= i36;
                arrayList.remove(0);
                int i37 = this.f278640g;
                if (i37 < 5) {
                    this.f278640g = i37 + 1;
                    wVarArr[i37] = wVar2;
                }
            } else {
                wVar2.f278630b = i36 - i29;
                this.f278639f -= i29;
            }
        }
    }

    public float b(float f16) {
        int i16 = this.f278637d;
        ArrayList arrayList = this.f278635b;
        if (i16 != 0) {
            Collections.sort(arrayList, f278633i);
            this.f278637d = 0;
        }
        float f17 = f16 * this.f278639f;
        int i17 = 0;
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            w wVar = (w) arrayList.get(i18);
            i17 += wVar.f278630b;
            if (i17 >= f17) {
                return wVar.f278631c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((w) arrayList.get(arrayList.size() - 1)).f278631c;
    }
}
