package wd2;

import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f390987d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f390987d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f390987d.findViewById(R.id.fdn);
    }
}
