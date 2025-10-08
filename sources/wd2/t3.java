package wd2;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;

/* loaded from: classes.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f391087d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(AppCompatActivity appCompatActivity) {
        super(0);
        this.f391087d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f391087d.findViewById(R.id.fex);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        return textView;
    }
}
