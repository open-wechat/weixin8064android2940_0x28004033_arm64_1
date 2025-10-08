package po0;

import com.tencent.mm.mj_publisher.finder.movie_composing.music.MovieComposingMusicPickerComponentLayout;

/* loaded from: classes6.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f329124d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l lVar) {
        super(1);
        this.f329124d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f329124d.f329148c = zBooleanValue;
        MovieComposingMusicPickerComponentLayout movieComposingMusicPickerComponentLayoutE = this.f329124d.f329146a.e();
        movieComposingMusicPickerComponentLayoutE.q(zBooleanValue);
        if (zBooleanValue) {
            if (!movieComposingMusicPickerComponentLayoutE.o()) {
                c0 c0Var = this.f329124d.f329147b;
                l lVar = this.f329124d;
                c0Var.e(lVar.f329149d, lVar.f329155j, null);
            }
            gb4.b.f237161a.f(25496, this.f329124d.a());
        } else {
            this.f329124d.f329147b.c(false, new c(this.f329124d));
        }
        return oh5.f0.f319900a;
    }
}
