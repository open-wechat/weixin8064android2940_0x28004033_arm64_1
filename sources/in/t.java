package in;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u f271192d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar) {
        super(0);
        this.f271192d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Context context = this.f271192d.f271194d;
        paint.setColor(context != null ? context.getColor(R.color.kj) : Color.parseColor("#1a000000"));
        return paint;
    }
}
