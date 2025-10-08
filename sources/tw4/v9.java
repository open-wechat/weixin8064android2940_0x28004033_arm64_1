package tw4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class v9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f367854d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(Context context) {
        super(0);
        this.f367854d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return new hl.f1(LayoutInflater.from(this.f367854d).inflate(R.layout.e_e, (ViewGroup) null));
    }
}
