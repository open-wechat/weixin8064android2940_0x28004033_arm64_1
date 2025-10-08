package b93;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f13406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f13407e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f13408f;

    public i(v vVar, boolean z16, Bitmap bitmap) {
        this.f13406d = vVar;
        this.f13407e = z16;
        this.f13408f = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f13406d;
        f fVar = vVar.f13445r;
        if (fVar != null) {
            x3.h(new h93.j((h93.l) fVar, !Boolean.valueOf(vVar.f13441n).booleanValue() || Boolean.valueOf(vVar.f13441n) == null, Boolean.valueOf(vVar.f13441n).booleanValue(), new h(this.f13407e, vVar, this.f13408f)));
        }
    }
}
