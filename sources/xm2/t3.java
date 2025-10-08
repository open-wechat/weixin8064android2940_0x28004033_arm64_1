package xm2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;

/* loaded from: classes9.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f425195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLivePlayView f425196e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(Bitmap bitmap, FinderLivePlayView finderLivePlayView) {
        super(0);
        this.f425195d = bitmap;
        this.f425196e = finderLivePlayView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLivePlayView finderLivePlayView;
        ImageView imageView;
        Bitmap bitmap = this.f425195d;
        if (bitmap != null && (imageView = (finderLivePlayView = this.f425196e).f122833o) != null) {
            imageView.setImageDrawable(new BitmapDrawable(finderLivePlayView.getContext().getResources(), bitmap));
        }
        return oh5.f0.f319900a;
    }
}
