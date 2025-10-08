package dp2;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f215276d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity appCompatActivity) {
        super(0);
        this.f215276d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f215276d.findViewById(R.id.p8y);
    }
}
