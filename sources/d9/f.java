package d9;

import android.text.SpannableStringBuilder;
import j9.d0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* loaded from: classes12.dex */
public final class f implements y8.d {

    /* renamed from: d, reason: collision with root package name */
    public final c f209144d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f209145e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f209146f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f209147g;

    public f(c cVar, Map map, Map map2) {
        this.f209144d = cVar;
        this.f209147g = map2;
        this.f209146f = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        cVar.getClass();
        TreeSet treeSet = new TreeSet();
        int i16 = 0;
        cVar.b(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i16] = ((Long) it.next()).longValue();
            i16++;
        }
        this.f209145e = jArr;
    }

    @Override // y8.d
    public long a(int i16) {
        return this.f209145e[i16];
    }

    @Override // y8.d
    public int h() {
        return this.f209145e.length;
    }

    @Override // y8.d
    public int i(long j16) {
        long[] jArr = this.f209145e;
        int iB = d0.b(jArr, j16, false, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // y8.d
    public List j(long j16) {
        int i16;
        int i17;
        c cVar = this.f209144d;
        cVar.getClass();
        TreeMap treeMap = new TreeMap();
        cVar.e(j16, false, cVar.f209120g, treeMap);
        cVar.d(this.f209146f, treeMap);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : treeMap.entrySet()) {
            d dVar = (d) this.f209147g.get(entry.getKey());
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) entry.getValue();
            int length = spannableStringBuilder.length();
            int i18 = 0;
            for (int i19 = 0; i19 < length; i19++) {
                if (spannableStringBuilder.charAt(i19) == ' ') {
                    int i26 = i19 + 1;
                    int i27 = i26;
                    while (i27 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i27) == ' ') {
                        i27++;
                    }
                    int i28 = i27 - i26;
                    if (i28 > 0) {
                        spannableStringBuilder.delete(i19, i19 + i28);
                        length -= i28;
                    }
                }
            }
            if (length > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
                length--;
            }
            int i29 = 0;
            while (true) {
                i16 = length - 1;
                if (i29 >= i16) {
                    break;
                }
                if (spannableStringBuilder.charAt(i29) == '\n') {
                    int i36 = i29 + 1;
                    if (spannableStringBuilder.charAt(i36) == ' ') {
                        spannableStringBuilder.delete(i36, i29 + 2);
                        length = i16;
                    }
                }
                i29++;
            }
            if (length > 0 && spannableStringBuilder.charAt(i16) == ' ') {
                spannableStringBuilder.delete(i16, length);
                length = i16;
            }
            while (true) {
                i17 = length - 1;
                if (i18 >= i17) {
                    break;
                }
                if (spannableStringBuilder.charAt(i18) == ' ') {
                    int i37 = i18 + 1;
                    if (spannableStringBuilder.charAt(i37) == '\n') {
                        spannableStringBuilder.delete(i18, i37);
                        length = i17;
                    }
                }
                i18++;
            }
            if (length > 0 && spannableStringBuilder.charAt(i17) == '\n') {
                spannableStringBuilder.delete(i17, length);
            }
            arrayList.add(new y8.a(spannableStringBuilder, null, dVar.f209127c, dVar.f209128d, dVar.f209129e, dVar.f209126b, Integer.MIN_VALUE, dVar.f209130f));
        }
        return arrayList;
    }
}
