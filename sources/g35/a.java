package g35;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.q;
import r25.e;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f235867d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity appCompatActivity) {
        super(0);
        this.f235867d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return new e(this.f235867d);
    }
}
