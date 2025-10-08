package d35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;

/* loaded from: classes.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f207927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(AppCompatActivity appCompatActivity) {
        super(0);
        this.f207927d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return new WxLinearLayoutManager(this.f207927d);
    }
}
