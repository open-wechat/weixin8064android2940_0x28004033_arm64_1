package ft2;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class h extends g {

    /* renamed from: d */
    public final String f233411d;

    /* renamed from: e */
    public final int f233412e;

    /* renamed from: f */
    public final String f233413f;

    /* renamed from: g */
    public final long f233414g;

    /* renamed from: h */
    public volatile boolean f233415h;

    /* renamed from: i */
    public Bitmap f233416i;

    /* renamed from: m */
    public final long f233417m;

    /* renamed from: n */
    public final /* synthetic */ j f233418n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, String str, int i16, String str2, long j16, int i17, long j17) {
        super(jVar);
        this.f233418n = jVar;
        this.f233411d = str;
        this.f233412e = i16;
        this.f233413f = str2;
        this.f233414g = j16;
        this.f233417m = j17;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        if (this.f233415h) {
            return false;
        }
        Bitmap bitmapB = this.f233418n.f233440a.b(this.f233411d, this.f233413f, this.f233414g, null, this.f233417m);
        this.f233416i = bitmapB;
        if (bitmapB != null && !bitmapB.isRecycled()) {
            return true;
        }
        if (this.f233415h) {
            return false;
        }
        Bitmap bitmapF = s1.f(this.f233414g, this.f233412e, this.f233411d, this.f233413f, 12288);
        this.f233416i = bitmapF;
        if (bitmapF == null || bitmapF.isRecycled()) {
            return false;
        }
        this.f233418n.f233440a.c(this.f233411d, this.f233413f, this.f233414g, this.f233416i, null, this.f233417m);
        return true;
    }
}
