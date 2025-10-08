package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsAlbumFeedBehaviourStruct;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wq4.nu2;
import wq4.q84;
import wq4.r50;

@rg0.a2
/* loaded from: classes4.dex */
public class SnsGalleryUI extends SnsBaseGalleryUI implements bi {
    public static final /* synthetic */ int X = 0;
    public int S = 0;
    public String T = "";
    public int U = 0;
    public boolean V = false;
    public List W = null;

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.plugin.sns.ui.m4
    public void A1(String str, int i16) {
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("onSelectedId", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        super.A1(str, i16);
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str);
        if (snsInfoJ1 != null) {
            if (this.B) {
                gx3.y0 y0Var = gx3.y0.f256936a;
                SnsMethodCalculate.markStartTimeMs("browseGalleryFeed", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
                String strS0 = pw3.x0.s0(snsInfoJ1.field_snsId);
                ArrayList arrayList = gx3.y0.f256940e;
                if (!arrayList.contains(strS0)) {
                    arrayList.add(strS0);
                }
                SnsMethodCalculate.markEndTimeMs("browseGalleryFeed", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
                SnsMethodCalculate.markStartTimeMs("browseGalleryMedia", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
                String str2 = pw3.x0.s0(snsInfoJ1.field_snsId) + '_' + i16;
                ArrayList arrayList2 = gx3.y0.f256941f;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                }
                SnsMethodCalculate.markEndTimeMs("browseGalleryMedia", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
            } else {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("browseGalleryFeed", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                String strS02 = pw3.x0.s0(snsInfoJ1.field_snsId);
                ArrayList arrayList3 = (ArrayList) l0Var.f155144v;
                if (!arrayList3.contains(strS02)) {
                    arrayList3.add(strS02);
                }
                SnsMethodCalculate.markEndTimeMs("browseGalleryFeed", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                SnsMethodCalculate.markStartTimeMs("browseGalleryMedia", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                String str3 = pw3.x0.s0(snsInfoJ1.field_snsId) + "_" + i16;
                ArrayList arrayList4 = (ArrayList) l0Var.f155145w;
                if (!arrayList4.contains(str3)) {
                    arrayList4.add(str3);
                }
                SnsMethodCalculate.markEndTimeMs("browseGalleryMedia", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            }
            TimeLineObject timeLine = snsInfoJ1.getTimeLine();
            if (timeLine != null && (r50Var = timeLine.ContentObj) != null && !com.tencent.mm.sdk.platformtools.x8.L0(r50Var.f408750h)) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var2.getClass();
                SnsMethodCalculate.markStartTimeMs("getLastSnsAlbumFeedBehaviourStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                SnsAlbumFeedBehaviourStruct snsAlbumFeedBehaviourStruct = (SnsAlbumFeedBehaviourStruct) l0Var2.F.peekLast();
                SnsMethodCalculate.markEndTimeMs("getLastSnsAlbumFeedBehaviourStruct", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                int i17 = this.B ? 2 : 1;
                if (this.C == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryUI", "sessionId is null", null);
                    this.C = "";
                }
                if (snsAlbumFeedBehaviourStruct == null) {
                    SnsAlbumFeedBehaviourStruct snsAlbumFeedBehaviourStructK = l0Var2.K(i17, this.C);
                    snsAlbumFeedBehaviourStructK.f57532j = 1L;
                    snsAlbumFeedBehaviourStructK.f57528f = snsAlbumFeedBehaviourStructK.b("FeedId", pw3.x0.s0(snsInfoJ1.field_snsId), true);
                    snsAlbumFeedBehaviourStructK.f57526d = snsAlbumFeedBehaviourStructK.b("ToUsername", l0Var2.B().f57850d, true);
                    snsAlbumFeedBehaviourStructK.f57527e = l0Var2.B().f57851e;
                    r50 r50Var2 = timeLine.ContentObj;
                    snsAlbumFeedBehaviourStructK.f57529g = r50Var2.f408747e;
                    snsAlbumFeedBehaviourStructK.f57531i = r50Var2.f408750h.size();
                    l0Var2.u();
                } else if (!com.tencent.mm.sdk.platformtools.x8.D0(pw3.x0.s0(snsInfoJ1.field_snsId), snsAlbumFeedBehaviourStruct.f57528f)) {
                    l0Var2.j();
                    SnsAlbumFeedBehaviourStruct snsAlbumFeedBehaviourStructK2 = l0Var2.K(i17, this.C);
                    snsAlbumFeedBehaviourStructK2.f57532j = 0L;
                    snsAlbumFeedBehaviourStructK2.f57528f = snsAlbumFeedBehaviourStructK2.b("FeedId", pw3.x0.s0(snsInfoJ1.field_snsId), true);
                    snsAlbumFeedBehaviourStructK2.f57526d = snsAlbumFeedBehaviourStructK2.b("ToUsername", l0Var2.B().f57850d, true);
                    snsAlbumFeedBehaviourStructK2.f57527e = l0Var2.B().f57851e;
                    r50 r50Var3 = timeLine.ContentObj;
                    snsAlbumFeedBehaviourStructK2.f57529g = r50Var3.f408747e;
                    snsAlbumFeedBehaviourStructK2.f57531i = r50Var3.f408750h.size();
                    l0Var2.u();
                }
                SnsMethodCalculate.markStartTimeMs("feedBrowseGalleryMedia", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                String str4 = pw3.x0.s0(snsInfoJ1.field_snsId) + "_" + i16;
                ArrayList arrayList5 = (ArrayList) l0Var2.H;
                if (!arrayList5.contains(str4)) {
                    arrayList5.add(str4);
                }
                SnsMethodCalculate.markEndTimeMs("feedBrowseGalleryMedia", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSelectedId", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI
    public int V6() {
        SnsMethodCalculate.markStartTimeMs("getImageOCRScene", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        SnsMethodCalculate.markEndTimeMs("getImageOCRScene", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        return 4;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI
    public int W6() {
        SnsMethodCalculate.markStartTimeMs("getTranslationScene", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        SnsMethodCalculate.markEndTimeMs("getTranslationScene", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        return 4;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI
    public boolean Y6() {
        SnsMethodCalculate.markStartTimeMs("isTranslationImgEnable", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        SnsMethodCalculate.markEndTimeMs("isTranslationImgEnable", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI
    public void a7(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onTranslateEnd", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        if ((z16 || z17) && X6() != null) {
            c4 c4VarX6 = X6();
            c4VarX6.getClass();
            SnsMethodCalculate.markStartTimeMs("isShowingMenu", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            m04.l1 l1Var = c4VarX6.f158276h;
            boolean z18 = l1Var != null && l1Var.g();
            SnsMethodCalculate.markEndTimeMs("isShowingMenu", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            if (z18) {
                String selectId = this.f157061p.getSelectId();
                String selectedMediaId = this.f157061p.getSelectedMediaId();
                nu2 selectItem = this.f157061p.getSelectItem();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryUI", "onTranslateEnd showTranslateMenu: %s, showOcrMenu: %s, selectLocalId: %s, mediaId: %s", Boolean.valueOf(z16), Boolean.valueOf(z17), selectId, selectedMediaId);
                SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(selectId);
                X6().m(this.V, snsInfoJ1, selectItem.f406016d, z16, z17, 1, this.f157061p.getCurrentImageView(), h7(snsInfoJ1));
            }
        }
        SnsMethodCalculate.markEndTimeMs("onTranslateEnd", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            return zDispatchKeyEvent;
        }
        SnsMethodCalculate.markStartTimeMs("backPress", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        boolean z16 = O6() || P6();
        SnsMethodCalculate.markEndTimeMs("backPress", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            return true;
        }
        Intent intent = new Intent();
        intent.putExtra("sns_cmd_list", X6().h());
        setResult(-1, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        return true;
    }

    public void g7(c3 c3Var) {
        SnsMethodCalculate.markStartTimeMs("addMediaChangeListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip == null) {
            SnsMethodCalculate.markEndTimeMs("addMediaChangeListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        } else {
            snsInfoFlip.e(c3Var);
            SnsMethodCalculate.markEndTimeMs("addMediaChangeListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        return R.layout.crv;
    }

    public final int h7(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        int position = this.f157061p.getPosition();
        int size = snsInfo.getTimeLine().ContentObj.f408750h.size();
        int i16 = (size <= 1 || position <= 1 || position > size) ? 0 : position - 1;
        SnsMethodCalculate.markEndTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        return i16;
    }

    public void i7(c3 c3Var) {
        SnsMethodCalculate.markStartTimeMs("removeMediaChangeListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip == null) {
            SnsMethodCalculate.markEndTimeMs("removeMediaChangeListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        } else {
            snsInfoFlip.v(c3Var);
            SnsMethodCalculate.markEndTimeMs("removeMediaChangeListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        com.tencent.mm.storage.w6 w6VarA;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        this.U = getIntent().getIntExtra("sns_video_scene", 0);
        this.T = getIntent().getStringExtra("sns_gallery_userName");
        int intExtra = getIntent().getIntExtra("sns_gallery_localId", 0);
        this.V = getIntent().getBooleanExtra("sns_gallery_is_self", false);
        this.S = getIntent().getIntExtra("sns_gallery_position", 0);
        String strI = com.tencent.mm.plugin.sns.storage.r2.i("sns_table_", intExtra);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryUI", "initView localId:%s, pos:%d", strI, Integer.valueOf(this.S));
        A1(strI, this.S);
        N6(this.V, 1);
        SnsInfoFlip snsInfoFlip = new SnsInfoFlip(this);
        this.f157061p = snsInfoFlip;
        snsInfoFlip.setVideoScene(this.U);
        this.f157061p.setNeedScanImage(true);
        com.tencent.mm.plugin.sns.model.d6 d6VarJc = com.tencent.mm.plugin.sns.model.l4.Jc();
        String str = this.T;
        d6VarJc.getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsGalleryItems", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        ArrayList arrayList = (ArrayList) ((HashMap) d6VarJc.f154373p).get(str);
        SnsMethodCalculate.markEndTimeMs("getSnsGalleryItems", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = arrayList;
        this.f157061p.setShowTitle(true);
        this.f157061p.setEnableHorLongBmpMode(false);
        this.f157061p.setGalleyLongClickOverListener(new tw4.b8() { // from class: com.tencent.mm.plugin.sns.ui.SnsGalleryUI$$b
            @Override // tw4.b8
            public final void a() {
                int i16 = SnsGalleryUI.X;
                this.f157399a.j7();
            }
        });
        SnsInfoFlip snsInfoFlip2 = this.f157061p;
        View contentView = getContentView();
        snsInfoFlip2.getClass();
        SnsMethodCalculate.markStartTimeMs("setSetTouchScalePreviewLayout", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        snsInfoFlip2.P1 = true;
        snsInfoFlip2.Q1 = contentView;
        SnsMethodCalculate.markEndTimeMs("setSetTouchScalePreviewLayout", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (this.f157053e) {
            this.f157061p.V(arrayList2, this.T, this.S, T6(), this);
        } else {
            this.f157061p.V(arrayList2, this.T, this.S, S6(), this);
        }
        this.f157061p.setOnDeleteAllAction(new qg(this));
        this.f157061p.setOnPageSelectListener(this);
        this.f157061p.setOnPageScrollChangeListener(this);
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.T, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0 || !d3VarN.u2()) {
            w6VarA = this.T.equals(nt0.w1.s()) ? com.tencent.mm.storage.w6.a() : new com.tencent.mm.storage.w6("album_stranger");
        } else {
            w6VarA = new com.tencent.mm.storage.w6("album_friend");
        }
        this.f157061p.setFromScene(w6VarA);
        this.f157061p.setUIFromScene(U6());
        SnsInfoFlip snsInfoFlip3 = this.f157061p;
        snsInfoFlip3.f156553q = this.T;
        addView(snsInfoFlip3);
        setBackBtn(new rg(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new sg(this));
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    public final void j7() {
        SnsMethodCalculate.markStartTimeMs("showBottomSheetMenu", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        String selectId = this.f157061p.getSelectId();
        String selectedMediaId = this.f157061p.getSelectedMediaId();
        nu2 selectItem = this.f157061p.getSelectItem();
        if (TextUtils.isEmpty(selectId) || TextUtils.isEmpty(selectedMediaId) || selectItem == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsGalleryUI", "showBottomSheetMenu >> data is invalid", null);
            SnsMethodCalculate.markEndTimeMs("showBottomSheetMenu", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            return;
        }
        this.f157061p.getClass();
        SnsMethodCalculate.markStartTimeMs("needTranslationImage", "com.tencent.mm.plugin.sns.ui.FlipView");
        SnsMethodCalculate.markEndTimeMs("needTranslationImage", "com.tencent.mm.plugin.sns.ui.FlipView");
        this.f157061p.getClass();
        SnsMethodCalculate.markStartTimeMs("needOCRImage", "com.tencent.mm.plugin.sns.ui.FlipView");
        SnsMethodCalculate.markEndTimeMs("needOCRImage", "com.tencent.mm.plugin.sns.ui.FlipView");
        if (selectItem.f406020h) {
            this.f157061p.i0(selectItem);
            SnsMethodCalculate.markEndTimeMs("showBottomSheetMenu", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            return;
        }
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(selectId);
        if (snsInfoJ1 != null && !snsInfoJ1.isWaitPost()) {
            d7(com.tencent.mm.plugin.sns.model.i1.l(selectItem.f406016d), true);
        }
        try {
            int iH7 = h7(snsInfoJ1);
            c4 c4VarX6 = X6();
            c4VarX6.getClass();
            SnsMethodCalculate.markStartTimeMs("clearQBarDataList", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            c4VarX6.f158287v.clear();
            SnsMethodCalculate.markEndTimeMs("clearQBarDataList", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            c4 c4VarX62 = X6();
            boolean z16 = this.V;
            q84 q84Var = selectItem.f406016d;
            SnsInfoFlip snsInfoFlip = this.f157061p;
            snsInfoFlip.getClass();
            SnsMethodCalculate.markStartTimeMs("needTranslationImage", "com.tencent.mm.plugin.sns.ui.FlipView");
            boolean z17 = snsInfoFlip.f156555s;
            SnsMethodCalculate.markEndTimeMs("needTranslationImage", "com.tencent.mm.plugin.sns.ui.FlipView");
            SnsInfoFlip snsInfoFlip2 = this.f157061p;
            snsInfoFlip2.getClass();
            SnsMethodCalculate.markStartTimeMs("needOCRImage", "com.tencent.mm.plugin.sns.ui.FlipView");
            boolean z18 = snsInfoFlip2.f156556t;
            SnsMethodCalculate.markEndTimeMs("needOCRImage", "com.tencent.mm.plugin.sns.ui.FlipView");
            c4VarX62.m(z16, snsInfoJ1, q84Var, z17, z18, 1, this.f157061p.getCurrentImageView(), iH7);
            m04.d2.a(this);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsGalleryUI", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("showBottomSheetMenu", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.plugin.sns.ui.m4
    public void o3(boolean z16, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("notifyData", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        if (this.f157061p != null) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && i16 != 3) {
                this.f157061p.d0(str);
            }
            if (z16) {
                this.f157061p.Y(true);
            } else {
                this.f157061p.U();
            }
        }
        SnsMethodCalculate.markEndTimeMs("notifyData", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        q84 q84Var;
        String selectId;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryUI", "onAcvityResult requestCode:" + i16, null);
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            return;
        }
        if (2 == i16) {
            if (-1 == i17) {
                String stringExtra = intent.getStringExtra("Select_Conv_User");
                String stringExtra2 = intent.getStringExtra("custom_send_text");
                SnsInfoFlip snsInfoFlip = this.f157061p;
                if (snsInfoFlip != null) {
                    q84 q84Var2 = snsInfoFlip.getSelectItem().f406016d;
                    if (q84Var2.f408100e != 6) {
                        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
                        return;
                    } else {
                        selectId = this.f157061p.getSelectId();
                        q84Var = q84Var2;
                    }
                } else {
                    q84Var = null;
                    selectId = null;
                }
                if (q84Var == null || selectId == null) {
                    SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
                    return;
                }
                m04.l1.f301762g.c(this, stringExtra, stringExtra2, q84Var, selectId);
            }
        } else if (1 == i16) {
            int intExtra = intent.getIntExtra("sns_gallery_op_id", 0);
            String strI = com.tencent.mm.plugin.sns.storage.r2.i("sns_table_", intent.getIntExtra("sns_gallery_op_id", 0));
            c4 c4VarX6 = X6();
            c4VarX6.getClass();
            SnsMethodCalculate.markStartTimeMs("addOpCmd", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            if (intExtra == 0) {
                SnsMethodCalculate.markEndTimeMs("addOpCmd", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            } else {
                c4VarX6.f158273e.a(intExtra);
                SnsMethodCalculate.markEndTimeMs("addOpCmd", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            }
            o3(true, strI, 1);
            if (intent.getBooleanExtra("sns_gallery_force_finish", false)) {
                Intent intent2 = new Intent();
                intent2.putExtra("sns_cmd_list", X6().h());
                setResult(-1, intent2);
                finish();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        com.tencent.mm.ui.oj.r0(this);
        super.onCreate(bundle);
        getWindow().addFlags(128);
        setActionbarColor(getContext().getResources().getColor(R.color.j7));
        setNavigationbarColor(getContext().getResources().getColor(R.color.j7));
        initView();
        if (this.B) {
            gx3.y0 y0Var = gx3.y0.f256936a;
            SnsMethodCalculate.markStartTimeMs("galleryPageStart", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
            gx3.y0.f256946k = System.currentTimeMillis();
            SnsMethodCalculate.markEndTimeMs("galleryPageStart", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        } else {
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("galleryPageStart", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            l0Var.B = System.currentTimeMillis();
            SnsMethodCalculate.markEndTimeMs("galleryPageStart", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        getWindow().clearFlags(128);
        com.tencent.mm.plugin.sns.model.l4.Na().O(this);
        super.onDestroy();
        if (this.B) {
            gx3.y0 y0Var = gx3.y0.f256936a;
            SnsMethodCalculate.markStartTimeMs("galleryPageStop", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
            if (gx3.y0.f256946k != 0) {
                gx3.y0.f256947l += System.currentTimeMillis() - gx3.y0.f256946k;
                gx3.y0.f256946k = 0L;
            }
            SnsMethodCalculate.markEndTimeMs("galleryPageStop", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        } else {
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("galleryPageStop", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            if (l0Var.B != 0) {
                l0Var.C += System.currentTimeMillis() - l0Var.B;
                l0Var.B = 0L;
            }
            SnsMethodCalculate.markEndTimeMs("galleryPageStop", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        }
        com.tencent.mm.plugin.sns.statistics.l0 l0Var2 = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var2.v();
        l0Var2.j();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        super.onPause();
        ji1.h0.b();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        super.onResume();
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            q84 cntMedia = snsInfoFlip.getCntMedia();
            this.f157061p.Y(cntMedia != null && cntMedia.f408100e == 6);
        }
        ji1.h0.a(true, true, true);
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        super.onStart();
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.u();
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        super.onStop();
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.v();
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.m4
    public void s2(final String str, final List list) {
        SnsMethodCalculate.markStartTimeMs("onCodeScanned", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        SnsMethodCalculate.markStartTimeMs("dispatchCodeScanned", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.SnsGalleryUI$$a
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = SnsGalleryUI.X;
                SnsGalleryUI snsGalleryUI = this.f157396d;
                snsGalleryUI.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$dispatchCodeScanned$0", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
                if (snsGalleryUI.W == null) {
                    SnsMethodCalculate.markEndTimeMs("lambda$dispatchCodeScanned$0", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
                    return;
                }
                Iterator it = new ArrayList(snsGalleryUI.W).iterator();
                while (it.hasNext()) {
                    m04.v1 v1Var = (m04.v1) ((tg) it.next());
                    v1Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("onCodeScanned", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$scanCodeListener$1");
                    StringBuilder sb6 = new StringBuilder("onCodeScanned, mediaPath: ");
                    String str2 = str;
                    sb6.append(str2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_SnsGalleryUI", sb6.toString(), null);
                    if (kotlin.jvm.internal.o.b(str2, v1Var.f301856a)) {
                        ((di5.l) v1Var.f301857b.f292782d).invoke(Boolean.valueOf(((ra1.p) v1Var.f301858c).aa(list)));
                        SnsMethodCalculate.markEndTimeMs("onCodeScanned", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$scanCodeListener$1");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("onCodeScanned", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$scanCodeListener$1");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("lambda$dispatchCodeScanned$0", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            }
        };
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        }
        ((rd5.t0) rd5.t0.f344539d).B(runnable);
        SnsMethodCalculate.markEndTimeMs("dispatchCodeScanned", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        SnsMethodCalculate.markEndTimeMs("onCodeScanned", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    }
}
