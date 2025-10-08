package vi2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.button.WeButton;

/* loaded from: classes2.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f382248d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(AppCompatActivity appCompatActivity) {
        super(0);
        this.f382248d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeButton) this.f382248d.findViewById(R.id.fwf);
    }
}
