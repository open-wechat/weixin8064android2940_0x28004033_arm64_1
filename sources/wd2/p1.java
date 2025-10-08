package wd2;

import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f391019d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f391019d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f391019d.findViewById(R.id.fdo);
    }
}
