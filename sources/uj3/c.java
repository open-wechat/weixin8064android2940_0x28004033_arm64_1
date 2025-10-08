package uj3;

import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.b1;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.j1;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.component.z;
import dz0.a7;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import m00.j0;
import m00.k0;
import oh5.g;
import oh5.h;
import oh5.n;
import wq4.hr0;
import wq4.ks;

/* loaded from: classes12.dex */
public final class c extends j1 {
    public final hr0 L;
    public final g M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ViewGroup parent, z status, hr0 finderCgiType, int i16, i iVar) {
        super(parent, status);
        finderCgiType = (i16 & 4) != 0 ? hr0.kFinderBgmListTypeSearch : finderCgiType;
        o.g(parent, "parent");
        o.g(status, "status");
        o.g(finderCgiType, "finderCgiType");
        this.L = finderCgiType;
        this.M = h.a(new b(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public void i(boolean z16, b1 searchType, ks ksVar) {
        o.g(searchType, "searchType");
        ((xj3.b) ((n) this.M).getValue()).a(this.f146914z, z16, searchType, ksVar);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public int j() {
        return 10;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public void n() {
        super.n();
        xj3.b bVar = (xj3.b) ((n) this.M).getValue();
        tj3.a aVar = bVar.f424276e;
        if (aVar != null) {
            aVar.e();
        }
        bVar.f424276e = null;
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a1
    public boolean r() {
        return ((a7) ((k0) n0.c(k0.class))).Ca(j0.f301604g);
    }
}
