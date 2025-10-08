package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.autogen.events.MusicPostSelectEvent;
import com.tencent.mm.choosemsgfile.compat.MsgFile;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class jo implements ln.j {

    /* renamed from: a */
    public final /* synthetic */ SelectLocalFileRouterUI f104463a;

    public jo(SelectLocalFileRouterUI selectLocalFileRouterUI) {
        this.f104463a = selectLocalFileRouterUI;
    }

    @Override // ln.j
    public void a(int i16, String str, ArrayList arrayList) {
        StringBuilder sb6 = new StringBuilder("resultCode:");
        sb6.append(i16);
        sb6.append(" filePaths:");
        sb6.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", sb6.toString(), null);
        SelectLocalFileRouterUI selectLocalFileRouterUI = this.f104463a;
        if (i16 != -1) {
            MusicPostSelectEvent musicPostSelectEvent = new MusicPostSelectEvent();
            dl.jk jkVar = musicPostSelectEvent.f51858g;
            jkVar.f213282a = "";
            jkVar.f213284c = true;
            musicPostSelectEvent.e();
            selectLocalFileRouterUI.finish();
            return;
        }
        if (arrayList == null || arrayList.size() <= 0) {
            int i17 = SelectLocalFileRouterUI.f103903q;
            selectLocalFileRouterUI.P6(-100);
            return;
        }
        String str2 = ((MsgFile) arrayList.get(0)).f61675e;
        if (com.tencent.mm.vfs.w6.k(str2)) {
            ah0.v.V(new io(selectLocalFileRouterUI, str2));
            return;
        }
        int i18 = SelectLocalFileRouterUI.f103903q;
        selectLocalFileRouterUI.P6(-201);
        com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", "chooseFromChat fail, file not exixt", null);
    }
}
