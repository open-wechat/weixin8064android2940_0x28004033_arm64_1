package pc2;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMRoundCornerImageView f326522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f326523e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MMRoundCornerImageView mMRoundCornerImageView, Bitmap bitmap) {
        super(0);
        this.f326522d = mMRoundCornerImageView;
        this.f326523e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        this.f326522d.setImageBitmap(this.f326523e);
        return f0.f319900a;
    }
}
