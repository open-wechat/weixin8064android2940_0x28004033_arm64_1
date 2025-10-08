package tw4;

import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes14.dex */
public class o8 extends z7 {

    /* renamed from: b */
    public final float[] f367748b;

    /* renamed from: c */
    public final /* synthetic */ MMViewPager f367749c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(MMViewPager mMViewPager) {
        super(mMViewPager);
        this.f367749c = mMViewPager;
        this.f367748b = new float[9];
    }

    @Override // tw4.z7
    public void a() {
        this.f367749c.F.post(new n8(this));
    }
}
