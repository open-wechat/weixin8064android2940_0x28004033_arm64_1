package p62;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f324835d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(AppCompatActivity appCompatActivity) {
        super(0);
        this.f324835d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f324835d.findViewById(R.id.tyi);
    }
}
