package wd2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f390791d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f390791d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMSwitchBtn) this.f390791d.findViewById(R.id.ew5);
    }
}
