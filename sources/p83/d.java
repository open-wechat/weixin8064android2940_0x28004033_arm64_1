package p83;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.ui.f1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f325792d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f325793e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        float fB = is4.a.b(a3.f181960a, 2);
        View viewFindViewById = itemView.findViewById(R.id.jwz);
        o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f325793e = imageView;
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(new f1(fB));
        View viewFindViewById2 = itemView.findViewById(R.id.f42385jx0);
        o.e(viewFindViewById2, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        WeImageView weImageView = (WeImageView) viewFindViewById2;
        this.f325792d = weImageView;
        weImageView.setClipToOutline(true);
        weImageView.setOutlineProvider(new f1(fB));
    }
}
