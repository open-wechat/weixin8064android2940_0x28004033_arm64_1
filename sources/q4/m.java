package q4;

import java.util.Arrays;

/* loaded from: classes12.dex */
public class m {

    /* renamed from: a */
    public final k[] f332912a;

    /* renamed from: b */
    public int f332913b;

    /* renamed from: c */
    public final k[][] f332914c;

    /* renamed from: d */
    public final int[] f332915d;

    /* renamed from: e */
    public final /* synthetic */ androidx.gridlayout.widget.a f332916e;

    public m(androidx.gridlayout.widget.a aVar, k[] kVarArr) {
        this.f332916e = aVar;
        int length = kVarArr.length;
        this.f332912a = new k[length];
        this.f332913b = length - 1;
        int iF = aVar.f() + 1;
        k[][] kVarArr2 = new k[iF][];
        int[] iArr = new int[iF];
        for (k kVar : kVarArr) {
            int i16 = kVar.f332907a.f332920a;
            iArr[i16] = iArr[i16] + 1;
        }
        for (int i17 = 0; i17 < iF; i17++) {
            kVarArr2[i17] = new k[iArr[i17]];
        }
        Arrays.fill(iArr, 0);
        for (k kVar2 : kVarArr) {
            int i18 = kVar2.f332907a.f332920a;
            k[] kVarArr3 = kVarArr2[i18];
            int i19 = iArr[i18];
            iArr[i18] = i19 + 1;
            kVarArr3[i19] = kVar2;
        }
        this.f332914c = kVarArr2;
        this.f332915d = new int[this.f332916e.f() + 1];
    }

    public void a(int i16) {
        int[] iArr = this.f332915d;
        if (iArr[i16] != 0) {
            return;
        }
        iArr[i16] = 1;
        for (k kVar : this.f332914c[i16]) {
            a(kVar.f332907a.f332921b);
            int i17 = this.f332913b;
            this.f332913b = i17 - 1;
            this.f332912a[i17] = kVar;
        }
        iArr[i16] = 2;
    }
}
