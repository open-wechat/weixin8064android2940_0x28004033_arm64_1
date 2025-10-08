package fb4;

import com.tencent.mm.plugin.vlog.model.i0;
import gf5.el;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f227678d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f227678d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f227678d.f227680b == i0.f165542e ? el.FinderMusicReportInfoSceneShoot : el.FinderMusicReportInfoSceneEdit;
    }
}
