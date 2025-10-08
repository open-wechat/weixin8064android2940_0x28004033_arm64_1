package f9;

import android.text.SpannableStringBuilder;
import j9.d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class m implements y8.d {

    /* renamed from: d, reason: collision with root package name */
    public final List f227444d;

    /* renamed from: e, reason: collision with root package name */
    public final int f227445e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f227446f;

    /* renamed from: g, reason: collision with root package name */
    public final long[] f227447g;

    public m(List list) {
        this.f227444d = list;
        int size = list.size();
        this.f227445e = size;
        this.f227446f = new long[size * 2];
        for (int i16 = 0; i16 < this.f227445e; i16++) {
            g gVar = (g) list.get(i16);
            int i17 = i16 * 2;
            long[] jArr = this.f227446f;
            jArr[i17] = gVar.f227425g;
            jArr[i17 + 1] = gVar.f227426h;
        }
        long[] jArr2 = this.f227446f;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f227447g = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // y8.d
    public long a(int i16) {
        j9.a.a(i16 >= 0);
        long[] jArr = this.f227447g;
        j9.a.a(i16 < jArr.length);
        return jArr[i16];
    }

    @Override // y8.d
    public int h() {
        return this.f227447g.length;
    }

    @Override // y8.d
    public int i(long j16) {
        long[] jArr = this.f227447g;
        int iB = d0.b(jArr, j16, false, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // y8.d
    public List j(long j16) {
        ArrayList arrayList;
        g gVar = null;
        SpannableStringBuilder spannableStringBuilder = null;
        ArrayList arrayList2 = null;
        for (int i16 = 0; i16 < this.f227445e; i16++) {
            int i17 = i16 * 2;
            long[] jArr = this.f227446f;
            if (jArr[i17] <= j16 && j16 < jArr[i17 + 1]) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                g gVar2 = (g) this.f227444d.get(i16);
                if (!(gVar2.f432807e == Float.MIN_VALUE && gVar2.f432808f == Float.MIN_VALUE)) {
                    arrayList2.add(gVar2);
                } else if (gVar == null) {
                    gVar = gVar2;
                } else {
                    CharSequence charSequence = gVar2.f432806d;
                    if (spannableStringBuilder == null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        spannableStringBuilder2.append(gVar.f432806d).append((CharSequence) "\n").append(charSequence);
                        spannableStringBuilder = spannableStringBuilder2;
                    } else {
                        spannableStringBuilder.append((CharSequence) "\n").append(charSequence);
                    }
                }
            }
        }
        if (spannableStringBuilder != null) {
            arrayList = arrayList2;
            arrayList.add(new g(0L, 0L, spannableStringBuilder, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE));
        } else {
            arrayList = arrayList2;
            if (gVar != null) {
                arrayList.add(gVar);
            }
        }
        return arrayList != null ? arrayList : Collections.emptyList();
    }
}
