package tw;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import xv.z;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f367329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dm.i f367330e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(boolean z16, dm.i iVar) {
        super(1);
        this.f367329d = z16;
        this.f367330e = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        StringBuilder sb6 = new StringBuilder("#downloadUrlRes user-direct invokeOnCancellation isCanCancel: ");
        boolean z16 = this.f367329d;
        sb6.append(z16);
        m2.j("Download.SuperDownloaderWrapCore", sb6.toString(), null);
        dm.i iVar = this.f367330e;
        dm.j jVar = iVar.f214949f;
        dm.d dVar = jVar instanceof dm.d ? (dm.d) jVar : null;
        if (dVar != null) {
            dVar.f214920d = null;
        }
        if (z16) {
            ((wv.l) ((z) n0.c(z.class))).ga(iVar.field_mediaId);
        }
        return f0.f319900a;
    }
}
