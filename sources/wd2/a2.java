package wd2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f390793d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(AppCompatActivity appCompatActivity) {
        super(0);
        this.f390793d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMEditText) this.f390793d.findViewById(R.id.t19);
    }
}
