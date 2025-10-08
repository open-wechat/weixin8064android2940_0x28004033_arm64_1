package d35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class h4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f207877d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(AppCompatActivity appCompatActivity) {
        super(0);
        this.f207877d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f207877d.getIntent().getBooleanExtra("need_show_multiSelect_bottom", false));
    }
}
