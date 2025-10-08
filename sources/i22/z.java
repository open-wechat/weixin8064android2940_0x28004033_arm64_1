package i22;

import android.widget.ImageView;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class z implements oj0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f266349a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266350b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f266351c;

    public z(String str, FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC, ImageView imageView) {
        this.f266349a = str;
        this.f266350b = finderMusicTopicHeaderUIC;
        this.f266351c = imageView;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        m2.j("FinderMusicTopicHeaderUIC", "[loadCover] source:" + this.f266349a + " 2, success:" + z16, null);
        if (z16) {
            return;
        }
        this.f266350b.getClass();
        ah0.v.V(new i(this.f266351c));
    }
}
