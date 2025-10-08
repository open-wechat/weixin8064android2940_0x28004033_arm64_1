package ps2;

import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f330544d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity appCompatActivity) {
        super(0);
        this.f330544d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f330544d.findViewById(R.id.f43828pi0);
    }
}
