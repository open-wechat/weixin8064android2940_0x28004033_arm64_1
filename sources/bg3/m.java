package bg3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMGridLayout;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class m extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f15707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f15708e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMGridLayout f15709f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(float f16, c cVar, MMGridLayout mMGridLayout) {
        super(3);
        this.f15707d = f16;
        this.f15708e = cVar;
        this.f15709f = mMGridLayout;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        MMRoundCornerImageView imageView = (MMRoundCornerImageView) obj2;
        String str = (String) obj3;
        kotlin.jvm.internal.o.g(imageView, "imageView");
        m2.j("MicroMsg.InfoItemConvert", "imageView: " + imageView + ", path: " + str, null);
        imageView.setImageBitmap(com.tencent.mm.sdk.platformtools.j.a(str, this.f15707d));
        imageView.setVisibility(0);
        imageView.setOnClickListener(new l(this.f15708e, this.f15709f, iIntValue));
        return f0.f319900a;
    }
}
