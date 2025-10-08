package rt2;

import android.os.Vibrator;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f349439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f349439d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f349439d.getSystemService("vibrator");
        if (systemService instanceof Vibrator) {
            return (Vibrator) systemService;
        }
        return null;
    }
}
