package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes14.dex */
public class s3 {

    /* renamed from: a, reason: collision with root package name */
    public int[] f7904a;

    /* renamed from: b, reason: collision with root package name */
    public List f7905b;

    public void a(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem) {
        if (this.f7905b == null) {
            this.f7905b = new ArrayList();
        }
        int size = this.f7905b.size();
        for (int i16 = 0; i16 < size; i16++) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.f7905b.get(i16);
            if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.f7624d == staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f7624d) {
                this.f7905b.remove(i16);
            }
            if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.f7624d >= staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f7624d) {
                this.f7905b.add(i16, staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                return;
            }
        }
        this.f7905b.add(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
    }

    public void b(int i16) {
        int[] iArr = this.f7904a;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i16, 10) + 1];
            this.f7904a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i16 >= iArr.length) {
            int length = iArr.length;
            while (length <= i16) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f7904a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = this.f7904a;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public int c(int i16) {
        List list = this.f7905b;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.f7905b.get(size)).f7624d >= i16) {
                    this.f7905b.remove(size);
                }
            }
        }
        return f(i16);
    }

    public StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem d(int i16, int i17, int i18, boolean z16) {
        List list = this.f7905b;
        if (list == null) {
            return null;
        }
        int size = list.size();
        for (int i19 = 0; i19 < size; i19++) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.f7905b.get(i19);
            int i26 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f7624d;
            if (i26 >= i17) {
                return null;
            }
            if (i26 >= i16 && (i18 == 0 || staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f7625e == i18 || (z16 && staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f7627g))) {
                return staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
            }
        }
        return null;
    }

    public StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem e(int i16) {
        List list = this.f7905b;
        if (list == null) {
            return null;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.f7905b.get(size);
            if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f7624d == i16) {
                return staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int f(int r5) {
        /*
            r4 = this;
            int[] r0 = r4.f7904a
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r0.length
            if (r5 < r0) goto La
            return r1
        La:
            java.util.List r0 = r4.f7905b
            if (r0 != 0) goto L10
        Le:
            r0 = r1
            goto L46
        L10:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r0 = r4.e(r5)
            if (r0 == 0) goto L1b
            java.util.List r2 = r4.f7905b
            r2.remove(r0)
        L1b:
            java.util.List r0 = r4.f7905b
            int r0 = r0.size()
            r2 = 0
        L22:
            if (r2 >= r0) goto L34
            java.util.List r3 = r4.f7905b
            java.lang.Object r3 = r3.get(r2)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) r3
            int r3 = r3.f7624d
            if (r3 < r5) goto L31
            goto L35
        L31:
            int r2 = r2 + 1
            goto L22
        L34:
            r2 = r1
        L35:
            if (r2 == r1) goto Le
            java.util.List r0 = r4.f7905b
            java.lang.Object r0 = r0.get(r2)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) r0
            java.util.List r3 = r4.f7905b
            r3.remove(r2)
            int r0 = r0.f7624d
        L46:
            if (r0 != r1) goto L52
            int[] r0 = r4.f7904a
            int r2 = r0.length
            java.util.Arrays.fill(r0, r5, r2, r1)
            int[] r5 = r4.f7904a
            int r5 = r5.length
            return r5
        L52:
            int[] r2 = r4.f7904a
            int r0 = r0 + 1
            java.util.Arrays.fill(r2, r5, r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.s3.f(int):int");
    }

    public void g(int i16, int i17) {
        int[] iArr = this.f7904a;
        if (iArr == null || i16 >= iArr.length) {
            return;
        }
        int i18 = i16 + i17;
        b(i18);
        int[] iArr2 = this.f7904a;
        System.arraycopy(iArr2, i16, iArr2, i18, (iArr2.length - i16) - i17);
        Arrays.fill(this.f7904a, i16, i18, -1);
        List list = this.f7905b;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.f7905b.get(size);
            int i19 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f7624d;
            if (i19 >= i16) {
                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f7624d = i19 + i17;
            }
        }
    }

    public void h(int i16, int i17) {
        int[] iArr = this.f7904a;
        if (iArr == null || i16 >= iArr.length) {
            return;
        }
        int i18 = i16 + i17;
        b(i18);
        int[] iArr2 = this.f7904a;
        System.arraycopy(iArr2, i18, iArr2, i16, (iArr2.length - i16) - i17);
        int[] iArr3 = this.f7904a;
        Arrays.fill(iArr3, iArr3.length - i17, iArr3.length, -1);
        List list = this.f7905b;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.f7905b.get(size);
            int i19 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f7624d;
            if (i19 >= i16) {
                if (i19 < i18) {
                    this.f7905b.remove(size);
                } else {
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f7624d = i19 - i17;
                }
            }
        }
    }
}
