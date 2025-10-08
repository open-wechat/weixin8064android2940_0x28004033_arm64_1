package p62;

import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f324864d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(AppCompatActivity appCompatActivity) {
        super(0);
        this.f324864d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f324864d.findViewById(R.id.feh);
    }
}
