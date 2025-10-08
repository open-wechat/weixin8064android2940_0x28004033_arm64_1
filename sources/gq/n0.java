package gq;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class n0 {

    /* renamed from: a, reason: collision with root package name */
    public int f255234a;

    /* renamed from: b, reason: collision with root package name */
    public int f255235b;

    /* renamed from: c, reason: collision with root package name */
    public int f255236c;

    /* renamed from: d, reason: collision with root package name */
    public int f255237d;

    /* renamed from: e, reason: collision with root package name */
    public int f255238e;

    public n0() {
        Context context = a3.f181960a;
        context.getResources();
        this.f255234a = is4.a.b(context, 400);
    }

    public abstract float a();

    public abstract float b();

    public abstract float c();

    public final void d(int i16) {
        m2.j("MicroMsg.PanelSizeResolver", "setParentWidth: " + i16, null);
        if (i16 <= 0) {
            return;
        }
        this.f255234a = i16;
        e();
    }

    public final void e() {
        float f16 = 2;
        float fA = this.f255234a - (a() * f16);
        if (fA < b() * f16) {
            this.f255235b = 1;
            return;
        }
        int iB = ((int) ((fA - b()) / (b() + c()))) + 1;
        float f17 = iB;
        this.f255236c = (int) ((fA - (b() * f17)) / (iB - 1));
        float fB = this.f255234a - (b() * f17);
        int i16 = this.f255236c;
        this.f255237d = (int) ((fB - (i16 * iB)) / f16);
        this.f255238e = i16 / 2;
        m2.j("MicroMsg.PanelSizeResolver", "updateSize: " + b() + ", " + a() + ", " + c() + ", " + this.f255235b + ", " + this.f255236c + ", " + this.f255237d + ", " + this.f255238e, null);
        this.f255235b = iB;
    }
}
