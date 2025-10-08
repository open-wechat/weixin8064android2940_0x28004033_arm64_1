package d35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;

/* loaded from: classes.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f208016d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f208016d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return new WxLinearLayoutManager(this.f208016d);
    }
}
