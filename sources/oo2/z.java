package oo2;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;

/* loaded from: classes4.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsFinderVideoBackPreview f321232d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        super(1);
        this.f321232d = snsFinderVideoBackPreview;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f321232d.getThumbView().setImageBitmap((Bitmap) obj);
        return oh5.f0.f319900a;
    }
}
