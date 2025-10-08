package s65;

/* loaded from: classes13.dex */
public class g6 extends h {
    @Override // s65.h
    public v65.f a() {
        return new v65.j(getContext(), getPresenter());
    }

    @Override // s65.h
    public x65.c b() {
        return new x65.h(getContext(), getPresenter());
    }

    @Override // s65.h
    public vj.k6[] getFeatures() {
        if (this.f352462g == null) {
            this.f352462g = new vj.k6[]{vj.k6.DOODLE, vj.k6.EMOJI, vj.k6.TEXT, vj.k6.CROP_VIDEO};
        }
        return this.f352462g;
    }
}
