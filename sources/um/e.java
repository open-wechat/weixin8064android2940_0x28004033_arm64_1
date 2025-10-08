package um;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.base.preference.MMPreference;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f374176d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity appCompatActivity) {
        super(0);
        this.f374176d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f374176d;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.MMPreference");
        return ((MMPreference) appCompatActivity).getPreferenceScreen();
    }
}
