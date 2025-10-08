package p62;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ja extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f324869d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(AppCompatActivity appCompatActivity) {
        super(0);
        this.f324869d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f324869d.findViewById(R.id.t1b);
    }
}
