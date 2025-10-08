package dp2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f215282d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity appCompatActivity) {
        super(0);
        this.f215282d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (WxRecyclerView) this.f215282d.findViewById(R.id.p9x);
    }
}
