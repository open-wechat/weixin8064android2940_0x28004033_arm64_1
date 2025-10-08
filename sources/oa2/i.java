package oa2;

import android.graphics.Paint;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i f317510d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Paint paint = new Paint();
        paint.setColor(a3.f181964e.getColor(R.color.f35908pe));
        paint.setStrokeWidth(2.0f);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }
}
