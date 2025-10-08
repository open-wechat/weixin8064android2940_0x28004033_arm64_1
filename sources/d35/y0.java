package d35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f208009d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f208009d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f208009d.getIntent().getBooleanExtra("need_show_expand_btn", false));
    }
}
