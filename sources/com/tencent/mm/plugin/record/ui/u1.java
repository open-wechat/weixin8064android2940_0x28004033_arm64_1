package com.tencent.mm.plugin.record.ui;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.ui.tools.m4;
import com.tencent.mm.vfs.w6;
import java.util.List;

/* loaded from: classes13.dex */
public class u1 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146269a;

    public u1(RecordMsgImageUI recordMsgImageUI) {
        this.f146269a = recordMsgImageUI;
    }

    @Override // com.tencent.mm.ui.tools.m4
    public void a() {
        RecordMsgImageUI recordMsgImageUI = this.f146269a;
        com.tencent.mm.plugin.fav.ui.gallery.c item = recordMsgImageUI.f146094m.getItem(recordMsgImageUI.f146093i.getSelectedItemPosition());
        if (item != null && item.l() == 0 && item.k() != 2 && w6.k(item.j())) {
            List<View> list = (List) recordMsgImageUI.f146091g.get(item.j());
            if (list != null && list.size() > 0) {
                for (View view : list) {
                    if (view instanceof FavVideoView) {
                        ((FavVideoView) view).a();
                    }
                }
                return;
            }
        }
        if (recordMsgImageUI.f146104w.f95921d != 1) {
            recordMsgImageUI.L6();
        }
    }
}
