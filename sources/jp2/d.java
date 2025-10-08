package jp2;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.p7;
import gf5.m4;
import java.util.LinkedList;
import oe2.o1;
import oe2.p1;
import ph5.n0;
import v52.d5;

/* loaded from: classes9.dex */
public final class d extends b {

    /* renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f281709d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f281710e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, z config) {
        super(context, q.f281752e, config);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        this.f281709d = constraintLayout;
        ImageView imageView = new ImageView(context);
        this.f281710e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setBackgroundColor(is4.a.d(context, R.color.f35393an));
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, 0);
        layoutParams.f6568h = 0;
        layoutParams.f6574k = 0;
        layoutParams.B = "V,1:1";
        constraintLayout.addView(imageView, layoutParams);
    }

    @Override // jp2.b
    public View b(m4 item) {
        kotlin.jvm.internal.o.g(item, "item");
        LinkedList linkedList = item.f242185f;
        kotlin.jvm.internal.o.f(linkedList, "getImgUrls(...)");
        String str = (String) n0.Y(linkedList, 0);
        if (str == null) {
            str = "";
        }
        p1 p1Var = p1.f319052a;
        p1Var.f().c(((p7) ((d5) bv4.n0.c(d5.class))).aa(str, f40.f119622f), this.f281710e, p1Var.h(o1.f319025d));
        if (str.length() == 0) {
            m2.j(a(), "coverUrl is empty", null);
        }
        return this.f281709d;
    }
}
