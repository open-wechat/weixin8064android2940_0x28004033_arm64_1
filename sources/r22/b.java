package r22;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f341521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity appCompatActivity) {
        super(0);
        this.f341521d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f341521d.getResources().getDimensionPixelOffset(R.dimen.f36476bw));
    }
}
