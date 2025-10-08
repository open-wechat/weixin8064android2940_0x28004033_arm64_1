package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class ji implements xp4.k0 {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f191577a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191578b;

    public ji(yh yhVar, WeakReference weakReference, com.tencent.mm.storage.i8 i8Var) {
        this.f191577a = weakReference;
        this.f191578b = i8Var;
    }

    @Override // xp4.p3
    public void onFinish() {
        ph phVar = (ph) this.f191577a.get();
        if (phVar == null) {
            return;
        }
        rh rhVar = phVar.f192080j;
        rhVar.f191991c.setVisibility(0);
        if (com.tencent.mm.plugin.brandservice.ui.timeline.j3.a(this.f191578b.getMsgId(), 0).equals(pz4.l.c(null))) {
            rhVar.f192303f.setImageResource(R.drawable.n4);
        } else {
            rhVar.f192303f.setImageResource(R.drawable.n5);
        }
    }

    @Override // xp4.p3
    public void onStart() {
    }
}
