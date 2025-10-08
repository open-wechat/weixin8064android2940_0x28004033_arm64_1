package d35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f207953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f207954e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AppCompatActivity appCompatActivity, d1 d1Var) {
        super(0);
        this.f207953d = appCompatActivity;
        this.f207954e = d1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f207953d.getIntent().getStringExtra("key_confirm_menu_name");
        return stringExtra == null ? this.f207954e.getString(R.string.f46412v5) : stringExtra;
    }
}
