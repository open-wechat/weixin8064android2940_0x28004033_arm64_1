package wd2;

import android.widget.ScrollView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f390846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(AppCompatActivity appCompatActivity) {
        super(0);
        this.f390846d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ScrollView) this.f390846d.findViewById(R.id.mc9);
    }
}
