package t65;

import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f361819d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f361819d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f361819d.findViewById(R.id.h_r);
    }
}
