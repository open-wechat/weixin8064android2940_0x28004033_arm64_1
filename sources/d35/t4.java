package d35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class t4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f207972d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(AppCompatActivity appCompatActivity) {
        super(0);
        this.f207972d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f207972d.getIntent().getBooleanExtra("need_show_all_selected", false));
    }
}
