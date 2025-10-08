package p62;

import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f324865d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(AppCompatActivity appCompatActivity) {
        super(0);
        this.f324865d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f324865d.findViewById(R.id.obn);
    }
}
