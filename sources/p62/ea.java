package p62;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ea extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f324735d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(AppCompatActivity appCompatActivity) {
        super(0);
        this.f324735d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f324735d.findViewById(R.id.backBtn);
    }
}
