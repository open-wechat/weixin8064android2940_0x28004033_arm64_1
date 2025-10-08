package c64;

import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class f extends g {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f19819d;

    public f(ArrayList iconDataList) {
        o.g(iconDataList, "iconDataList");
        this.f19819d = iconDataList;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        g other = (g) obj;
        o.g(other, "other");
        return false;
    }

    @Override // c64.g, pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        g other = (g) obj;
        o.g(other, "other");
        return 0;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return 2;
    }

    @Override // pb3.d
    public String v() {
        return String.valueOf(hashCode());
    }
}
