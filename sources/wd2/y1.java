package wd2;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f391195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f391195d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f391195d.findViewById(R.id.fed);
    }
}
