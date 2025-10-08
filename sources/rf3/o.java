package rf3;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public final class o extends r {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f344963e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f344964f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f344965g;

    public o(boolean z16, di5.l onDelete, di5.l onClick) {
        kotlin.jvm.internal.o.g(onDelete, "onDelete");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        this.f344963e = z16;
        this.f344964f = onDelete;
        this.f344965g = onClick;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e1d;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws IOException {
        h item = (h) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) holder.n(R.id.f41776ha5);
        if (mMRoundCornerImageView == null) {
            return;
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iB = (int) ((is4.a.B(context) - ((2 * ((float) Math.rint(is4.a.g(context) * 12))) + (6 * ((float) Math.rint(is4.a.g(context) * 4))))) / 3);
        ViewGroup.LayoutParams layoutParams = mMRoundCornerImageView.getLayoutParams();
        layoutParams.width = iB;
        layoutParams.height = iB;
        mMRoundCornerImageView.setLayoutParams(layoutParams);
        String str = item.f344946h;
        if (str == null) {
            return;
        }
        if (!item.k()) {
            mMRoundCornerImageView.setBackgroundColor(is4.a.d(context, R.color.f35331b));
            return;
        }
        Context context2 = holder.f20431e;
        Bitmap bitmapB = com.tencent.mm.sdk.platformtools.j.b(str, 4194304);
        if (bitmapB != null) {
            mMRoundCornerImageView.setImageBitmap(bitmapB);
        }
        if (!this.f344963e) {
            mMRoundCornerImageView.setOnLongClickListener(new m(context2, mMRoundCornerImageView, this, item, holder));
        }
        mMRoundCornerImageView.setOnClickListener(new n(this, item));
    }
}
