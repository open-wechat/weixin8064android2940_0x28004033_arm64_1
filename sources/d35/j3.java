package d35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f207892d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(AppCompatActivity appCompatActivity) {
        super(0);
        this.f207892d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f207892d.getIntent().getBooleanExtra("need_show_multiSelect_bottom", false));
    }
}
