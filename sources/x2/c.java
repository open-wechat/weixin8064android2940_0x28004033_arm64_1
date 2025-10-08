package x2;

import android.text.Layout;
import java.util.ArrayList;
import java.util.List;
import wk5.n0;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Layout f419471a;

    /* renamed from: b, reason: collision with root package name */
    public final List f419472b;

    /* renamed from: c, reason: collision with root package name */
    public final List f419473c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean[] f419474d;

    /* renamed from: e, reason: collision with root package name */
    public char[] f419475e;

    public c(Layout layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        this.f419471a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            CharSequence text = this.f419471a.getText();
            kotlin.jvm.internal.o.f(text, "layout.text");
            int iH = n0.H(text, '\n', length, false, 4, null);
            length = iH < 0 ? this.f419471a.getText().length() : iH + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.f419471a.getText().length());
        this.f419472b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i16 = 0; i16 < size; i16++) {
            arrayList2.add(null);
        }
        this.f419473c = arrayList2;
        this.f419474d = new boolean[this.f419472b.size()];
        this.f419472b.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00f6 A[EDGE_INSN: B:215:0x00f6->B:76:0x00f6 BREAK  A[LOOP:0: B:51:0x00bd->B:75:0x00f4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f4 A[LOOP:0: B:51:0x00bd->B:75:0x00f4, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float a(int r26, boolean r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x2.c.a(int, boolean, boolean):float");
    }
}
