package y62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class at extends d72.b {

    /* renamed from: m */
    public ViewGroup f430252m;

    /* renamed from: n */
    public Space f430253n;

    /* renamed from: o */
    public Space f430254o;

    /* renamed from: p */
    public Space f430255p;

    /* renamed from: q */
    public int f430256q;

    /* renamed from: r */
    public int f430257r;

    /* renamed from: s */
    public View f430258s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public static void N3(at atVar, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 4) != 0) {
            z18 = false;
        }
        atVar.getClass();
        ah0.v.V(new zs(atVar, z17, z16, z18));
    }

    public final boolean O3() {
        LinkedList linkedList;
        l92.c cVar = (l92.c) ((zd2.d4) business(zd2.d4.class)).B.getValue();
        boolean z16 = !(cVar != null && cVar.f296819c == 1);
        l92.c cVar2 = (l92.c) ((zd2.d4) business(zd2.d4.class)).B.getValue();
        Integer numValueOf = cVar2 != null ? Integer.valueOf(cVar2.f296819c) : null;
        l92.c cVar3 = (l92.c) ((zd2.d4) business(zd2.d4.class)).B.getValue();
        boolean z17 = ((cVar3 == null || (linkedList = cVar3.f296817a) == null) ? 1 : linkedList.size()) > 1;
        boolean zB3 = ((zd2.x6) business(zd2.x6.class)).B3();
        o82.d dVar = ((zd2.k4) business(zd2.k4.class)).f443879m;
        boolean zB = dVar != null ? kotlin.jvm.internal.o.b(dVar.getValue(), Boolean.TRUE) : false;
        if ((!md2.k4.f304092a.B1() || !z17 || !z16) && !zB3) {
            qb2.nc ncVar = qb2.nc.f334681a;
            ei0.v0 v0Var = qb2.nc.f334685c;
            if (!(v0Var != null && v0Var.V()) || !z16 || zB) {
                ei0.v0 v0Var2 = qb2.nc.f334685c;
                if ((!((v0Var2 == null || v0Var2.V()) ? false : true) || !((zd2.v0) business(zd2.v0.class)).N4()) && (numValueOf == null || numValueOf.intValue() != 7)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void P3(int i16) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        l92.c cVar = (l92.c) ((zd2.d4) business(zd2.d4.class)).B.getValue();
        Integer numValueOf = cVar != null ? Integer.valueOf(cVar.f296819c) : null;
        Space space = this.f430253n;
        if (space != null && (layoutParams3 = space.getLayoutParams()) != null) {
            layoutParams3.height = (numValueOf != null && numValueOf.intValue() == 7) ? 0 : i16;
        }
        Space space2 = this.f430255p;
        if (space2 != null && (layoutParams2 = space2.getLayoutParams()) != null) {
            layoutParams2.height = i16;
        }
        Space space3 = this.f430254o;
        if (space3 == null || (layoutParams = space3.getLayoutParams()) == null) {
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 7) {
            i16 = 0;
        }
        layoutParams.height = i16;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        ViewGroup.LayoutParams layoutParams;
        super.onLiveDeactivate();
        Space space = this.f430253n;
        if (((space == null || (layoutParams = space.getLayoutParams()) == null) ? 0 : layoutParams.height) > 0) {
            P3(0);
            View view = this.f430258s;
            if (view != null) {
                view.requestLayout();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStartFromWindow() {
        P3(this.f430256q);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f430252m = pluginLayout;
        this.f430253n = (Space) pluginLayout.findViewById(R.id.p0d);
        this.f430254o = (Space) pluginLayout.findViewById(R.id.qxp);
        this.f430258s = pluginLayout.findViewById(R.id.fh8);
        this.f430255p = (Space) pluginLayout.findViewById(R.id.p0c);
        this.f430257r = 0;
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f430252m = null;
        this.f430253n = null;
        this.f430254o = null;
        this.f430258s = null;
        this.f430255p = null;
    }
}
