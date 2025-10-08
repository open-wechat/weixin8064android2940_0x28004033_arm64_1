package um;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f374179d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity appCompatActivity) {
        super(0);
        this.f374179d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        AppCompatActivity appCompatActivity = this.f374179d;
        sb6.append(appCompatActivity.getPackageName());
        sb6.append("_preferences");
        return appCompatActivity.getSharedPreferences(sb6.toString(), 0);
    }
}
