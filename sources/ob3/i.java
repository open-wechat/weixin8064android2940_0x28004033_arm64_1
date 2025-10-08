package ob3;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f317669d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f317670e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, AppCompatActivity appCompatActivity) {
        super(0);
        this.f317669d = jVar;
        this.f317670e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) ad.b(this.f317670e).inflate(R.layout.a1x, (ViewGroup) this.f317669d.findViewById(R.id.jlt)).findViewById(R.id.g9_);
    }
}
