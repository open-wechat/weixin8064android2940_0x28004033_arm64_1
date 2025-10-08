package n10;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.nk;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f308109d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity appCompatActivity) {
        super(0);
        this.f308109d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(((int) (nk.b(r0).y * 0.8d)) - is4.a.b(this.f308109d, 240));
    }
}
