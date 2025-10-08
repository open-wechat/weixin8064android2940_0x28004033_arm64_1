package d35;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f207951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(AppCompatActivity appCompatActivity) {
        super(0);
        this.f207951d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return x8.O1(this.f207951d.getIntent().getStringExtra("custom_contact"), ",");
    }
}
