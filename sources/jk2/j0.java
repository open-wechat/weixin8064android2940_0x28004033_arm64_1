package jk2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.io.IOException;
import pp2.v5;

/* loaded from: classes2.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderObject f280574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v5 f280575e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeImageView f280576f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f280577g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(FinderObject finderObject, v5 v5Var, WeImageView weImageView, m0 m0Var) {
        super(2);
        this.f280574d = finderObject;
        this.f280575e = v5Var;
        this.f280576f = weImageView;
        this.f280577g = m0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException, IOException {
        String url = (String) obj;
        Bitmap bitmap = (Bitmap) obj2;
        kotlin.jvm.internal.o.g(url, "url");
        StringBuilder sb6 = new StringBuilder("[setIconInTimeLineFeedLike] ");
        sb6.append(ah0.v.t(this.f280574d.getId()));
        sb6.append(" bitmap is null?");
        sb6.append(bitmap == null);
        sb6.append(" url=");
        sb6.append(url);
        m2.j("Finder.DynamicIconResService", sb6.toString(), null);
        v5 v5Var = this.f280575e;
        WeImageView weImageView = this.f280576f;
        if (bitmap != null) {
            if (v5Var.f329601b) {
                weImageView.setAlpha(1.0f);
            } else {
                weImageView.setAlpha(0.8f);
            }
            weImageView.setImageDrawable(new BitmapDrawable(weImageView.getResources(), bitmap));
        } else {
            this.f280577g.lb(weImageView, v5Var);
        }
        return oh5.f0.f319900a;
    }
}
