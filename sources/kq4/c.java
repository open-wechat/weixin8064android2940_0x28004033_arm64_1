package kq4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f293649d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity appCompatActivity) {
        super(0);
        this.f293649d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("LoadHdHeadUIC_1", this.f293649d, 0, 4, null);
    }
}
