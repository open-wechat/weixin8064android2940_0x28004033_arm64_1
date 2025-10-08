package wd2;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f390880d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(AppCompatActivity appCompatActivity) {
        super(0);
        this.f390880d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f390880d.findViewById(R.id.feb);
    }
}
