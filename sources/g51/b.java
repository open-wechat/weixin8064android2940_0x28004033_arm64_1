package g51;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final float f236108a;

    /* renamed from: b, reason: collision with root package name */
    public final float f236109b;

    /* renamed from: c, reason: collision with root package name */
    public final float f236110c;

    /* renamed from: d, reason: collision with root package name */
    public final float f236111d;

    /* renamed from: e, reason: collision with root package name */
    public final float f236112e;

    public b(f fVar, float[] fArr) {
        this.f236108a = 0.0f;
        this.f236109b = 0.0f;
        this.f236110c = 0.0f;
        this.f236111d = 0.0f;
        this.f236112e = 0.0f;
        if (fArr == null || fArr.length != 5) {
            return;
        }
        this.f236108a = fArr[0];
        this.f236109b = fArr[1];
        this.f236110c = fArr[2];
        this.f236111d = fArr[3];
        this.f236112e = fArr[4];
    }
}
