package s65;

import android.content.Context;

/* loaded from: classes13.dex */
public final class u2 extends h {
    @Override // s65.h
    public v65.f a() {
        return new v65.g(getContext(), getPresenter());
    }

    @Override // s65.h
    public x65.c b() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qq4.q presenter = getPresenter();
        kotlin.jvm.internal.o.f(presenter, "getPresenter(...)");
        return new x65.d(context, presenter);
    }

    @Override // s65.h
    public vj.k6[] getFeatures() {
        if (this.f352462g == null) {
            this.f352462g = new vj.k6[]{vj.k6.DOODLE, vj.k6.EMOJI, vj.k6.TEXT, vj.k6.MOSAIC, vj.k6.CROP_PHOTO};
        }
        vj.k6[] mFeaturesTypes = this.f352462g;
        kotlin.jvm.internal.o.f(mFeaturesTypes, "mFeaturesTypes");
        return mFeaturesTypes;
    }
}
