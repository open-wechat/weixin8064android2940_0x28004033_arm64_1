package rt2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f349529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity appCompatActivity) {
        super(0);
        this.f349529d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        int iF;
        AppCompatActivity activity = this.f349529d;
        kotlin.jvm.internal.o.g(activity, "activity");
        y0 y0Var = (y0) d05.z.f207384a.a(activity).e(y0.class);
        if (y0Var != null) {
            iF = y0Var.f349549n * is4.a.f(y0Var.getContext(), R.dimen.j2);
        } else {
            iF = 0;
        }
        return Integer.valueOf(iF);
    }
}
