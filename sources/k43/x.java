package k43;

/* loaded from: classes3.dex */
public final class x extends com.tencent.mm.xcompat.viewpager2.widget.o {

    /* renamed from: a */
    public final /* synthetic */ y f286278a;

    public x(y yVar) {
        this.f286278a = yVar;
    }

    @Override // com.tencent.mm.xcompat.viewpager2.widget.o
    public void a(int i16) {
        this.f286278a.f286282g.onPageScrollStateChanged(i16);
    }

    @Override // com.tencent.mm.xcompat.viewpager2.widget.o
    public void b(int i16, float f16, int i17) {
        this.f286278a.f286282g.onPageScrolled(i16, f16, i17);
    }

    @Override // com.tencent.mm.xcompat.viewpager2.widget.o
    public void c(int i16) {
        this.f286278a.f286282g.onPageSelected(i16);
    }
}
