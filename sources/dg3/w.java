package dg3;

import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f211197d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppCompatActivity appCompatActivity) {
        super(0);
        this.f211197d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f211197d.findViewById(R.id.ccc);
    }
}
