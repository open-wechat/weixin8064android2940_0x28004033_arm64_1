package tw4;

import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes14.dex */
public class m8 extends z7 {

    /* renamed from: b */
    public final float[] f367728b;

    /* renamed from: c */
    public final /* synthetic */ MMViewPager f367729c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(MMViewPager mMViewPager) {
        super(mMViewPager);
        this.f367729c = mMViewPager;
        this.f367728b = new float[9];
    }

    @Override // tw4.z7
    public void a() {
        this.f367729c.F.post(new l8(this));
    }
}
