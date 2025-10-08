package l52;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFeedMiniView f295904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f295905e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(FinderLiveFeedMiniView finderLiveFeedMiniView, Bitmap bitmap) {
        super(0);
        this.f295904d = finderLiveFeedMiniView;
        this.f295905e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveFeedMiniView finderLiveFeedMiniView = this.f295904d;
        finderLiveFeedMiniView.f105489m.setImageBitmap(this.f295905e);
        ImageView imageView = finderLiveFeedMiniView.f105489m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniView$setFloatBitmapCover$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(imageView, "com/tencent/mm/plugin/finder/floatball/FinderLiveFeedMiniView$setFloatBitmapCover$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}
