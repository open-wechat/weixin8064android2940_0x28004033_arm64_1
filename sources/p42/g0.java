package p42;

import android.widget.TextView;

/* loaded from: classes9.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f324261d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(TextView textView) {
        super(0);
        this.f324261d = textView;
    }

    @Override // di5.a
    public Object invoke() {
        float[] fArr = new float[1];
        this.f324261d.getPaint().getTextWidths("$", 0, 1, fArr);
        return Float.valueOf(fArr[0]);
    }
}
