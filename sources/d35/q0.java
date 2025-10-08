package d35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f207947d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f207947d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f207947d.getIntent().getIntExtra("key_confirm_menu_color", 0));
    }
}
