package l52;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f295885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFeedMiniView f295886e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f295887f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(ImageView imageView, FinderLiveFeedMiniView finderLiveFeedMiniView, Bitmap bitmap) {
        super(0);
        this.f295885d = imageView;
        this.f295886e = finderLiveFeedMiniView;
        this.f295887f = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        this.f295885d.setImageDrawable(new BitmapDrawable(this.f295886e.getContext().getResources(), this.f295887f));
        m2.j("FinderLiveFeedMiniView", "loadBackgroundImage success!", null);
        return oh5.f0.f319900a;
    }
}
