package p62;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class x6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f325218d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(AppCompatActivity appCompatActivity) {
        super(0);
        this.f325218d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f325218d.findViewById(R.id.fds);
    }
}
