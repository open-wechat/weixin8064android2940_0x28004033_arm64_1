package i22;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class y implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f266346a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266347b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f266348c;

    public y(String str, FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC, ImageView imageView) {
        this.f266346a = str;
        this.f266347b = finderMusicTopicHeaderUIC;
        this.f266348c = imageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        m2.j("FinderMusicTopicHeaderUIC", "[loadCover] source:" + this.f266346a + " 1, resource:" + bitmap, null);
        if (bitmap == null) {
            this.f266347b.getClass();
            ah0.v.V(new i(this.f266348c));
        }
    }
}
