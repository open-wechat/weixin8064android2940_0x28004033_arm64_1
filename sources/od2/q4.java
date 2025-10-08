package od2;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s4 f318486d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(s4 s4Var) {
        super(0);
        this.f318486d = s4Var;
    }

    @Override // di5.a
    public Object invoke() {
        return LayoutInflater.from(this.f318486d.f318535d).inflate(R.layout.art, (ViewGroup) null);
    }
}
