package i22;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f266302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity appCompatActivity) {
        super(0);
        this.f266302d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f266302d.getResources().getDimensionPixelOffset(R.dimen.ch));
    }
}
