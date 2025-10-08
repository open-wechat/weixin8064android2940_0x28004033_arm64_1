package tf2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.ui.kj;
import com.tencent.mm.ui.lj;

/* loaded from: classes2.dex */
public final class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderImgFeedMusicTag f364237d;

    /* renamed from: e */
    public final /* synthetic */ Context f364238e;

    public w(FinderImgFeedMusicTag finderImgFeedMusicTag, Context context) {
        this.f364237d = finderImgFeedMusicTag;
        this.f364238e = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderImgFeedMusicTag finderImgFeedMusicTag = this.f364237d;
        kj kjVar = new kj(finderImgFeedMusicTag);
        int iF = is4.a.f(this.f364238e, R.dimen.dv);
        Rect rect = new Rect();
        finderImgFeedMusicTag.getHitRect(rect);
        int i16 = -iF;
        rect.inset(i16, i16);
        kjVar.a(new lj(rect, finderImgFeedMusicTag));
    }
}
