package mu1;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public int f307096a = a3.f181964e.getDisplayMetrics().widthPixels;

    /* renamed from: b, reason: collision with root package name */
    public int f307097b;

    /* renamed from: c, reason: collision with root package name */
    public int f307098c;

    /* renamed from: d, reason: collision with root package name */
    public int f307099d;

    /* renamed from: e, reason: collision with root package name */
    public int f307100e;

    public abstract float a();

    public abstract float b();

    public abstract float c();

    public final void d(int i16) {
        m2.j("MicroMsg.EmojiStoreV3ItemSizeResolver", "setParentWidth: " + i16, null);
        if (i16 <= 0) {
            return;
        }
        this.f307096a = i16;
        e();
    }

    public void e() {
        float f16 = 2;
        float fA = this.f307096a - (a() * f16);
        if (fA < b() * f16) {
            this.f307097b = 1;
            return;
        }
        int iC = (int) ((c() + fA) / (b() + c()));
        float f17 = iC;
        this.f307098c = (int) ((fA - (b() * f17)) / (iC - 1));
        this.f307099d = (int) (((this.f307096a - (b() * f17)) - (this.f307098c * iC)) / f16);
        m2.j("MicroMsg.EmojiStoreV3ItemSizeResolver", "updateSize: " + b() + ", " + a() + ", " + c() + ", " + this.f307097b + ", " + this.f307098c + ", " + this.f307099d, null);
        this.f307097b = iC;
    }
}
