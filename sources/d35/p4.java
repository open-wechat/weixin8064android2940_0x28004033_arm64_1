package d35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f207945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(AppCompatActivity appCompatActivity) {
        super(0);
        this.f207945d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f207945d.getIntent().getBooleanExtra("all_selected_checked", true));
    }
}
