package d35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;

/* loaded from: classes.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f207864d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(AppCompatActivity appCompatActivity) {
        super(0);
        this.f207864d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return new WxLinearLayoutManager(this.f207864d);
    }
}
