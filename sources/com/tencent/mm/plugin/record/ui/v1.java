package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import com.tencent.mm.ui.tools.j4;
import wq4.zk0;

/* loaded from: classes13.dex */
public class v1 implements j4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146277a;

    public v1(RecordMsgImageUI recordMsgImageUI) {
        this.f146277a = recordMsgImageUI;
    }

    @Override // com.tencent.mm.ui.tools.j4
    public void a() {
        int i16 = RecordMsgImageUI.K;
        RecordMsgImageUI recordMsgImageUI = this.f146277a;
        if (!recordMsgImageUI.O6()) {
            if (recordMsgImageUI.isFinishing() || recordMsgImageUI.activityHasDestroyed()) {
                return;
            }
            recordMsgImageUI.P6(false);
            return;
        }
        if (recordMsgImageUI.f146104w.f95921d == 1) {
            return;
        }
        nt0.i2 i2VarC = nt0.k2.d().c("basescanui@datacenter", true);
        i2VarC.i("key_basescanui_screen_position", Boolean.TRUE);
        i2VarC.i("key_basescanui_screen_x", Float.valueOf(recordMsgImageUI.f146093i.getXDown()));
        i2VarC.i("key_basescanui_screen_y", Float.valueOf(recordMsgImageUI.f146093i.getYDown()));
        GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
        galleryTranslateReportStruct.f55481e = 1L;
        galleryTranslateReportStruct.f55482f = 5L;
        int selectedItemPosition = recordMsgImageUI.f146093i.getSelectedItemPosition();
        if (-1 != selectedItemPosition) {
            zk0 zk0VarN = recordMsgImageUI.f146094m.getItem(selectedItemPosition).n();
            galleryTranslateReportStruct.q(zk0VarN.f416107s);
            galleryTranslateReportStruct.p(zk0VarN.f416111u);
        }
        galleryTranslateReportStruct.k();
        int i17 = recordMsgImageUI.f146104w.f95921d;
        if (i17 == 0 || i17 == 2) {
            recordMsgImageUI.P6(com.tencent.mm.plugin.scanner.j1.c());
        } else {
            recordMsgImageUI.P6(false);
        }
    }
}
