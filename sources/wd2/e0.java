package wd2;

import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f390843d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f390843d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (RelativeLayout) this.f390843d.findViewById(R.id.ewa);
    }
}
