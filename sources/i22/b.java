package i22;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f266300d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity appCompatActivity) {
        super(0);
        this.f266300d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f266300d.getResources().getDimensionPixelOffset(R.dimen.bw));
    }
}
