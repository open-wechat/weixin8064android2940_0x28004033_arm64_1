package tg5;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f364354a;

    public a(int i16, int i17, ArrayList arrayList) {
        this.f364354a = arrayList;
    }

    public int[] a() {
        ArrayList arrayList = this.f364354a;
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        int size = arrayList.size();
        int[] iArr = new int[size * 2];
        for (int i16 = 0; i16 < size; i16++) {
            c cVar = (c) arrayList.get(i16);
            if (cVar != null) {
                int i17 = i16 * 2;
                long j16 = cVar.f364360b;
                iArr[i17] = (int) j16;
                iArr[i17 + 1] = (int) (j16 + cVar.f364361c);
            } else {
                int i18 = i16 * 2;
                iArr[i18] = 0;
                iArr[i18 + 1] = 0;
            }
        }
        return iArr;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        ArrayList arrayList = this.f364354a;
        if (arrayList == null) {
            return null;
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            c cVar = (c) arrayList.get(i16);
            sb6.append(i16);
            sb6.append(":");
            sb6.append(cVar.f364360b);
            sb6.append(":");
            sb6.append(cVar.f364359a);
            sb6.append(":");
            sb6.append(cVar.f364361c + cVar.f364360b);
            sb6.append("\n");
        }
        return sb6.toString();
    }
}
