package s65;

import android.graphics.RectF;
import com.tencent.mm.view.PhotoView;

/* loaded from: classes14.dex */
public class e3 implements b3 {

    /* renamed from: a */
    public final /* synthetic */ PhotoView f352400a;

    public e3(PhotoView photoView) {
        this.f352400a = photoView;
    }

    @Override // s65.b3
    public float a() {
        RectF rectF = this.f352400a.L;
        return (rectF.top + rectF.bottom) / 2.0f;
    }
}
