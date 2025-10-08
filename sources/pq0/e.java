package pq0;

import com.tencent.maas.model.time.MJTime;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class e implements i {

    /* renamed from: a, reason: collision with root package name */
    public String f329803a = String.valueOf(System.currentTimeMillis());

    /* renamed from: b, reason: collision with root package name */
    public MJTime f329804b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f329805c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f329806d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f329807e;

    /* renamed from: f, reason: collision with root package name */
    public ho0.u f329808f;

    public e() {
        MJTime InvalidTime = MJTime.InvalidTime;
        kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
        this.f329804b = InvalidTime;
        this.f329805c = new float[0];
        this.f329807e = new ArrayList();
        this.f329808f = ho0.u.f263601e;
    }

    @Override // pq0.i
    public ho0.u b() {
        return this.f329808f;
    }

    @Override // pq0.i
    public void c(ho0.u uVar) {
        kotlin.jvm.internal.o.g(uVar, "<set-?>");
        this.f329808f = uVar;
    }
}
