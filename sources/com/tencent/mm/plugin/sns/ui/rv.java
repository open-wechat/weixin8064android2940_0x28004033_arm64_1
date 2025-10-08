package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class rv extends fy3.v {

    /* renamed from: j, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f160486j = null;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f160487k;

    public rv(SnsUserUI snsUserUI) {
        this.f160487k = snsUserUI;
    }

    @Override // fy3.v
    public void a(int i16, String str, int i17) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onDetailsMaskClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "click desc_count, localId = %d, position = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        SnsUserUI snsUserUI = this.f160487k;
        SnsUserUI.K6(snsUserUI).F(i16);
        if (SnsUserUI.O6(snsUserUI) && i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserUI", "click desc_count, position = -1", null);
        } else {
            Intent intent = new Intent(snsUserUI, (Class<?>) SnsCommentDetailUI.class);
            intent.putExtra("INTENT_TALKER", SnsUserUI.L6(snsUserUI));
            intent.putExtra("INTENT_SNS_LOCAL_ID", com.tencent.mm.plugin.sns.storage.r2.i("sns_table_", i16));
            intent.putExtra("INTENT_FROMGALLERY", false);
            intent.putExtra("INTENT_NEED_RPT_FEED", true);
            intent.putExtra("INTENT_ALBUM_COMMENT_SESSION_ID", SnsUserUI.P6(snsUserUI));
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.c(com.tencent.mm.plugin.sns.model.l4.ic().G1(i16));
            snsUserUI.startActivityForResult(intent, 12);
        }
        SnsMethodCalculate.markEndTimeMs("onDetailsMaskClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
    }

    @Override // fy3.v
    public void b(int i16, String str, int i17) {
        SnsMethodCalculate.markStartTimeMs("onFailLongClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
        SnsInfo snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().G1(i16);
        if (snsInfoG1 != null && snsInfoG1.isInValid() && snsInfoG1.isDieItem()) {
            int i18 = SnsUserUI.U;
            SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            SnsUserUI snsUserUI = this.f160487k;
            snsUserUI.getClass();
            SnsMethodCalculate.markStartTimeMs("showDeleteDialog", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            tw4.e1.j(snsUserUI, R.string.f46340t2, R.string.f46545yv, R.string.f46478x1, R.string.f46319sg, new cv(snsUserUI, i16), new dv(snsUserUI));
            SnsMethodCalculate.markEndTimeMs("showDeleteDialog", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        }
        SnsMethodCalculate.markEndTimeMs("onFailLongClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
    }

    @Override // fy3.v
    public void c(int i16, String str, int i17) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onHBClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
        SnsInfo snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().G1(i16);
        if (snsInfoG1 == null) {
            SnsMethodCalculate.markEndTimeMs("onHBClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
            return;
        }
        SnsUserUI snsUserUI = this.f160487k;
        SnsUserUI.K6(snsUserUI).F(i16);
        Intent intent = new Intent();
        intent.setClass(snsUserUI, SnsCommentDetailUI.class);
        intent.putExtra("INTENT_TALKER", snsInfoG1.getUserName());
        intent.putExtra("INTENT_NEED_RPT_FEED", true);
        intent.putExtra("INTENT_SNS_LOCAL_ID", com.tencent.mm.plugin.sns.storage.r2.i("sns_table_", i16));
        intent.putExtra("INTENT_ALBUM_COMMENT_SESSION_ID", SnsUserUI.P6(snsUserUI));
        snsUserUI.startActivityForResult(intent, 12);
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.c(snsInfoG1);
        SnsMethodCalculate.markEndTimeMs("onHBClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
    }

    @Override // fy3.v
    public void e(int i16, String str, int i17) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onSignClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
        SnsInfo snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().G1(i16);
        if (snsInfoG1 == null) {
            SnsMethodCalculate.markEndTimeMs("onSignClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
            return;
        }
        SnsUserUI snsUserUI = this.f160487k;
        SnsUserUI.K6(snsUserUI).F(i16);
        if (snsInfoG1.field_type == 15) {
            Intent intent = new Intent(snsUserUI, (Class<?>) SnsGalleryUI.class);
            intent.putExtra("sns_gallery_userName", SnsUserUI.L6(snsUserUI));
            intent.putExtra("sns_gallery_is_self", SnsUserUI.O6(snsUserUI));
            intent.putExtra("sns_gallery_localId", i16);
            intent.putExtra("sns_source", SnsUserUI.Q6(snsUserUI));
            intent.putExtra("sns_gallery_st_time", SnsUserUI.K6(snsUserUI).w());
            intent.putExtra("sns_gallery_ed_time", SnsUserUI.K6(snsUserUI).s());
            intent.putExtra("sns_video_scene", 4);
            intent.putExtra("key_from_scene", 4);
            intent.putExtra("INTENT_ALBUM_COMMENT_SESSION_ID", SnsUserUI.P6(snsUserUI));
            if (SnsUserUI.K6(snsUserUI) != null) {
                intent.putExtra("sns_gallery_limit_seq", SnsUserUI.K6(snsUserUI).L());
                SnsUserUI.R6(snsUserUI).s(SnsUserUI.L6(snsUserUI), SnsUserUI.K6(snsUserUI).N(i16, i17));
                mm mmVarK6 = SnsUserUI.K6(snsUserUI);
                mmVarK6.getClass();
                SnsMethodCalculate.markStartTimeMs("getFixPosition", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                int i18 = mmVarK6.L;
                SnsMethodCalculate.markEndTimeMs("getFixPosition", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                intent.putExtra("sns_gallery_position", i18);
            }
            snsUserUI.startActivityForResult(intent, 8);
        } else {
            Intent intent2 = new Intent();
            intent2.setClass(snsUserUI, SnsCommentDetailUI.class);
            intent2.putExtra("INTENT_TALKER", snsInfoG1.getUserName());
            intent2.putExtra("INTENT_NEED_RPT_FEED", true);
            intent2.putExtra("INTENT_SNS_LOCAL_ID", com.tencent.mm.plugin.sns.storage.r2.i("sns_table_", i16));
            intent2.putExtra("INTENT_ALBUM_COMMENT_SESSION_ID", SnsUserUI.P6(snsUserUI));
            snsUserUI.startActivityForResult(intent2, 12);
        }
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.c(snsInfoG1);
        SnsMethodCalculate.markEndTimeMs("onSignClick", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener");
    }
}
