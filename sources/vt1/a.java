package vt1;

import android.util.Size;
import com.tencent.mm.plugin.gif.x;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes10.dex */
public final class a implements x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f386012a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.gif.k f386013b;

    public a(b bVar, com.tencent.mm.plugin.gif.k kVar) {
        this.f386012a = bVar;
        this.f386013b = kVar;
    }

    @Override // com.tencent.mm.plugin.gif.x
    public void invalidate() {
        i2 i2Var = this.f386012a.f386020d;
        com.tencent.mm.plugin.gif.k kVar = this.f386013b;
        ((g3) i2Var).i(new Size(kVar.getIntrinsicWidth(), kVar.getIntrinsicHeight()));
    }

    @Override // com.tencent.mm.plugin.gif.x
    public void onAnimationEnd() {
    }
}
