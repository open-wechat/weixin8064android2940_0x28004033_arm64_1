package c75;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f20462a;

    /* renamed from: b, reason: collision with root package name */
    public int f20463b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f20464c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f20465d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f20466e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f20467f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f20468g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f20469h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f20470i = new LinkedList();

    /* renamed from: j, reason: collision with root package name */
    public final LinkedList f20471j = new LinkedList();

    public w0(int i16) {
        this.f20462a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w0) && this.f20462a == ((w0) obj).f20462a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f20462a);
    }

    public String toString() {
        return "WxRVData(state=" + this.f20462a + ')';
    }
}
