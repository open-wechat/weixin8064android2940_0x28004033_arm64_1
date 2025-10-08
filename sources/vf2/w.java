package vf2;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f381382d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppCompatActivity appCompatActivity) {
        super(0);
        this.f381382d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f381382d.findViewById(R.id.k6f);
    }
}
