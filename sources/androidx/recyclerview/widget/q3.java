package androidx.recyclerview.widget;

import java.util.Arrays;

/* loaded from: classes14.dex */
public class q3 {

    /* renamed from: a, reason: collision with root package name */
    public int f7885a;

    /* renamed from: b, reason: collision with root package name */
    public int f7886b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7887c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7888d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7889e;

    /* renamed from: f, reason: collision with root package name */
    public int[] f7890f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f7891g;

    public q3(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f7891g = staggeredGridLayoutManager;
        a();
    }

    public void a() {
        this.f7885a = -1;
        this.f7886b = Integer.MIN_VALUE;
        this.f7887c = false;
        this.f7888d = false;
        this.f7889e = false;
        int[] iArr = this.f7890f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
