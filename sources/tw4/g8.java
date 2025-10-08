package tw4;

import com.tencent.mm.ui.base.MMViewPager;

/* loaded from: classes14.dex */
public class g8 extends z7 {

    /* renamed from: b */
    public final float[] f367641b;

    /* renamed from: c */
    public final /* synthetic */ MMViewPager f367642c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(MMViewPager mMViewPager) {
        super(mMViewPager);
        this.f367642c = mMViewPager;
        this.f367641b = new float[9];
    }

    @Override // tw4.z7
    public void a() {
        this.f367642c.F.post(new f8(this));
    }
}
