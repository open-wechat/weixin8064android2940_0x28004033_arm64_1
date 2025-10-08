package rf3;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public final class f extends r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f344938e;

    /* renamed from: f, reason: collision with root package name */
    public final String f344939f;

    /* renamed from: g, reason: collision with root package name */
    public final ln.j f344940g;

    public f(di5.l onClickRecommendImage, String str, ln.j onGetChatImage) {
        kotlin.jvm.internal.o.g(onClickRecommendImage, "onClickRecommendImage");
        kotlin.jvm.internal.o.g(onGetChatImage, "onGetChatImage");
        this.f344938e = onClickRecommendImage;
        this.f344939f = str;
        this.f344940g = onGetChatImage;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e1c;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws IOException {
        h item = (h) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.f42853tr4);
        LinearLayout linearLayout2 = (LinearLayout) holder.n(R.id.f42852tr3);
        MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) holder.n(R.id.tr5);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iB = (int) ((is4.a.B(context) - ((2 * ((float) Math.rint(is4.a.g(context) * 12))) + (6 * ((float) Math.rint(is4.a.g(context) * 4))))) / 3);
        LinearLayout linearLayout3 = (LinearLayout) holder.n(R.id.cdj);
        ViewGroup.LayoutParams layoutParams = linearLayout3.getLayoutParams();
        layoutParams.width = iB;
        layoutParams.height = iB;
        linearLayout3.setLayoutParams(layoutParams);
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout3.setOnClickListener(new a(holder, this));
        if (!item.k()) {
            linearLayout.setVisibility(8);
            return;
        }
        String str = item.f344946h;
        if (str == null) {
            return;
        }
        linearLayout.setVisibility(0);
        Bitmap bitmapB = com.tencent.mm.sdk.platformtools.j.b(str, 4194304);
        if (bitmapB != null) {
            mMRoundCornerImageView.setImageBitmap(bitmapB);
        }
        mMRoundCornerImageView.setImageBitmap(bitmapB);
        linearLayout2.setOnClickListener(new b(this, item));
    }
}
