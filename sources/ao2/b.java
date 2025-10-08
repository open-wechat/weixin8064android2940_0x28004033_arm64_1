package ao2;

import android.graphics.Paint;
import com.tencent.mm.R;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f8239d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f8239d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f8239d.f8240a.getResources().getDimension(R.dimen.bg));
        return paint;
    }
}
