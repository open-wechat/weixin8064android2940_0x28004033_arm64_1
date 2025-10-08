package n92;

import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.plugin.i;
import di5.l;
import ei0.v0;
import qb2.dd;
import qb2.m;

/* loaded from: classes3.dex */
public interface c {
    i a();

    b b();

    void c(m mVar, l lVar);

    LiveRoomController getController(Class cls);

    default v0 h() {
        return null;
    }

    boolean i();

    void j();

    void k(int i16);

    aj0.c l();

    tb2.e m();

    void n();

    LivePreviewView o();

    dd p();
}
