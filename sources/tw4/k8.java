package tw4;

import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes14.dex */
public class k8 extends z7 {

    /* renamed from: b */
    public final float[] f367710b;

    /* renamed from: c */
    public final /* synthetic */ MMViewPager f367711c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(MMViewPager mMViewPager) {
        super(mMViewPager);
        this.f367711c = mMViewPager;
        this.f367710b = new float[9];
    }

    @Override // tw4.z7
    public void a() {
        this.f367711c.F.post(new j8(this));
    }
}
