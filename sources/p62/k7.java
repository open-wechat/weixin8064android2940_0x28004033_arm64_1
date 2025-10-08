package p62;

import android.widget.ScrollView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f324891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(AppCompatActivity appCompatActivity) {
        super(0);
        this.f324891d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ScrollView) this.f324891d.findViewById(R.id.nsr);
    }
}
