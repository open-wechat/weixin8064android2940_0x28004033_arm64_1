package nt2;

import com.tencent.mm.ui.gallery.BaseMediaTabActivity;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import oh5.f0;

/* loaded from: classes9.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f314625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VASCommonFragment f314626e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(di5.l lVar, VASCommonFragment vASCommonFragment) {
        super(1);
        this.f314625d = lVar;
        this.f314626e = vASCommonFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        VASActivity vASActivity = this.f314626e.f197740p;
        kotlin.jvm.internal.o.e(vASActivity, "null cannot be cast to non-null type com.tencent.mm.ui.gallery.BaseMediaTabActivity");
        this.f314625d.invoke((BaseMediaTabActivity) vASActivity);
        return f0.f319900a;
    }
}
