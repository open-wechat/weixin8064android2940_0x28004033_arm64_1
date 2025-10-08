package wd2;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f391053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f391053d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f391053d.findViewById(R.id.fdp);
    }
}
