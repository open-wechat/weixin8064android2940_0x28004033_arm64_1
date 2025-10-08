package i52;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;

/* loaded from: classes10.dex */
public final class s implements yp.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiView f267111a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f267112b;

    public s(FinderEmojiView finderEmojiView, ImageView imageView) {
        this.f267111a = finderEmojiView;
        this.f267112b = imageView;
    }

    @Override // yp.q
    public void a(int i16, IEmojiInfo emojiInfo, Object obj) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        FinderEmojiView finderEmojiView = this.f267111a;
        finderEmojiView.setVisibility(4);
        finderEmojiView.y();
        this.f267112b.setImageBitmap((Bitmap) obj);
    }
}
