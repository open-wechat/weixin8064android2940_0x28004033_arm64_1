package tw4;

import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes14.dex */
public class i8 extends z7 {

    /* renamed from: b */
    public final float[] f367684b;

    /* renamed from: c */
    public final /* synthetic */ MMViewPager f367685c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(MMViewPager mMViewPager) {
        super(mMViewPager);
        this.f367685c = mMViewPager;
        this.f367684b = new float[9];
    }

    @Override // tw4.z7
    public void a() {
        this.f367685c.F.post(new h8(this));
    }
}
