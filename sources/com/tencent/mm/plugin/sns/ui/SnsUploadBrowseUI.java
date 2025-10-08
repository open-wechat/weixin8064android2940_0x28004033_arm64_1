package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishImageItem;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wq4.nu2;
import wq4.q84;

/* loaded from: classes4.dex */
public class SnsUploadBrowseUI extends SnsBaseGalleryUI {
    public ArrayList S = new ArrayList();
    public ArrayList T = new ArrayList();
    public int U = 0;
    public final HashMap V = new HashMap();
    public boolean W = false;

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.plugin.sns.ui.m4
    public void A1(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("onSelectedId", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        SnsMethodCalculate.markEndTimeMs("onSelectedId", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
            g7();
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
            return true;
        }
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        return zDispatchKeyEvent;
    }

    public void g7() {
        SnsMethodCalculate.markStartTimeMs("finishWithIntent", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        Intent intent = new Intent();
        List<nu2> flipList = this.f157061p.getFlipList();
        if (flipList == null) {
            SnsMethodCalculate.markEndTimeMs("finishWithIntent", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadBrowseUI", "finishWithIntent >> isMultiItems: %b", Boolean.valueOf(this.W));
        if (this.W) {
            this.T.clear();
            for (nu2 nu2Var : flipList) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadBrowseUI", "finishWithIntent >> mediaId: %s", nu2Var.f406016d.f408099d);
                if (nu2Var.f406016d.f408099d.startsWith("pre_temp_sns_live_photo")) {
                    this.T.add(new SnsPublishLivePhotoItem(nu2Var.f406016d.f408104i, 0, 0, 0L, 0L, 0L, "", "", "", 0, 0, 0, "", ""));
                } else {
                    String strSubstring = com.tencent.mm.plugin.sns.model.l4.ma() + nu2Var.f406016d.f408099d;
                    if (nu2Var.f406016d.f408099d.startsWith("pre_temp_extend_pic")) {
                        strSubstring = nu2Var.f406016d.f408099d.substring(19);
                    }
                    this.T.add(new SnsPublishImageItem(strSubstring, 0, 0, 0));
                }
            }
            intent.putParcelableArrayListExtra("sns_temp_multi_pic_items", this.T);
        } else {
            this.S.clear();
            for (nu2 nu2Var2 : flipList) {
                String strSubstring2 = com.tencent.mm.plugin.sns.model.l4.ma() + nu2Var2.f406016d.f408099d;
                if (nu2Var2.f406016d.f408099d.startsWith("pre_temp_extend_pic")) {
                    strSubstring2 = nu2Var2.f406016d.f408099d.substring(19);
                }
                this.S.add(strSubstring2);
            }
            intent.putExtra("sns_gallery_temp_paths", this.S);
        }
        HashMap map = this.V;
        intent.putExtra("sns_update_preview_image_count", map.size());
        map.clear();
        setResult(-1, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("finishWithIntent", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        return R.layout.cqv;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.plugin.sns.ui.ci
    public void h0(q84 q84Var, int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("onPageChange", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        super.h0(q84Var, i16, str);
        this.V.put(Integer.valueOf(i16), Boolean.TRUE);
        SnsMethodCalculate.markEndTimeMs("onPageChange", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String str;
        String str2;
        ArrayList arrayList;
        Iterator it;
        String str3;
        String str4;
        String str5 = "initView";
        String str6 = "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI";
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        boolean booleanExtra = getIntent().getBooleanExtra("k_need_delete", true);
        String stringExtra = getIntent().getStringExtra("sns_gallery_userName");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str7 = stringExtra == null ? "" : stringExtra;
        this.S = getIntent().getStringArrayListExtra("sns_gallery_temp_paths");
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("sns_temp_multi_pic_items");
        this.T = parcelableArrayListExtra;
        if (this.S == null && parcelableArrayListExtra == null) {
            SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
            return;
        }
        boolean z17 = (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) ? false : true;
        this.W = z17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadBrowseUI", "initView >> isMultiItems: %b", Boolean.valueOf(z17));
        this.U = getIntent().getIntExtra("sns_gallery_position", 0);
        SnsInfoFlip snsInfoFlip = new SnsInfoFlip(this);
        this.f157061p = snsInfoFlip;
        snsInfoFlip.setEnableHorLongBmpMode(false);
        this.f157061p.setShowTitle(true);
        if (this.W) {
            ArrayList arrayList2 = this.T;
            int i16 = com.tencent.mm.plugin.sns.model.s5.f154916d;
            SnsMethodCalculate.markStartTimeMs("getUploadsList", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            ArrayList arrayList3 = new ArrayList();
            if (arrayList2 == null) {
                SnsMethodCalculate.markEndTimeMs("getUploadsList", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
                str = "initView";
                str2 = "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI";
            } else {
                Iterator it5 = arrayList2.iterator();
                int i17 = 0;
                while (it5.hasNext()) {
                    SnsPublishBaseMultiPicItem snsPublishBaseMultiPicItem = (SnsPublishBaseMultiPicItem) it5.next();
                    nu2 nu2Var = new nu2();
                    q84 q84Var = new q84();
                    if (snsPublishBaseMultiPicItem.e()) {
                        SnsPublishLivePhotoItem snsPublishLivePhotoItem = (SnsPublishLivePhotoItem) snsPublishBaseMultiPicItem;
                        boolean zI = snsPublishLivePhotoItem.i();
                        it = it5;
                        str3 = str5;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "getUploadsList >> livePhotoItem: id: %d, isParseFinish, %b", Long.valueOf(snsPublishLivePhotoItem.f()), Boolean.valueOf(zI));
                        StringBuilder sb6 = new StringBuilder("pre_temp_sns_live_photo");
                        str4 = str6;
                        sb6.append(snsPublishLivePhotoItem.f());
                        q84Var.f408099d = sb6.toString();
                        q84Var.f408104i = snsPublishLivePhotoItem.b();
                        q84 q84Var2 = new q84();
                        if (zI) {
                            q84Var2.f408102g = snsPublishLivePhotoItem.h();
                        } else {
                            SnsMethodCalculate.markStartTimeMs("getTempVideoPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                            String str8 = snsPublishLivePhotoItem.f161355s;
                            SnsMethodCalculate.markEndTimeMs("getTempVideoPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem");
                            q84Var2.f408102g = str8;
                        }
                        q84Var.X = q84Var2;
                    } else {
                        it = it5;
                        str3 = str5;
                        str4 = str6;
                        q84Var.f408099d = "pre_temp_extend_pic" + snsPublishBaseMultiPicItem.b();
                    }
                    nu2Var.f406016d = q84Var;
                    nu2Var.f406017e = "";
                    nu2Var.f406019g = i17;
                    arrayList3.add(nu2Var);
                    i17++;
                    it5 = it;
                    str5 = str3;
                    str6 = str4;
                }
                str = str5;
                str2 = str6;
                SnsMethodCalculate.markEndTimeMs("getUploadsList", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            }
            arrayList = arrayList3;
        } else {
            str = "initView";
            str2 = "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI";
            com.tencent.mm.plugin.sns.model.l4.ma();
            ArrayList<String> arrayList4 = this.S;
            int i18 = com.tencent.mm.plugin.sns.model.s5.f154916d;
            SnsMethodCalculate.markStartTimeMs("getUploadsList", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            ArrayList arrayList5 = new ArrayList();
            if (arrayList4 == null) {
                SnsMethodCalculate.markEndTimeMs("getUploadsList", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            } else {
                arrayList5.clear();
                int i19 = 0;
                for (String str9 : arrayList4) {
                    nu2 nu2Var2 = new nu2();
                    q84 q84Var3 = new q84();
                    q84Var3.f408099d = "pre_temp_extend_pic" + str9;
                    nu2Var2.f406016d = q84Var3;
                    nu2Var2.f406017e = "";
                    nu2Var2.f406019g = i19;
                    arrayList5.add(nu2Var2);
                    i19++;
                }
                SnsMethodCalculate.markEndTimeMs("getUploadsList", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            }
            arrayList = arrayList5;
        }
        SnsInfoFlip snsInfoFlip2 = this.f157061p;
        View contentView = getContentView();
        snsInfoFlip2.getClass();
        SnsMethodCalculate.markStartTimeMs("setSetTouchScalePreviewLayout", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        snsInfoFlip2.P1 = true;
        snsInfoFlip2.Q1 = contentView;
        SnsMethodCalculate.markEndTimeMs("setSetTouchScalePreviewLayout", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (this.f157053e) {
            this.f157061p.V(arrayList, str7, this.U, T6(), this);
        } else {
            this.f157061p.V(arrayList, str7, this.U, S6(), this);
        }
        this.f157061p.setOnPageSelectListener(this);
        addView(this.f157061p);
        setBackBtn(new zt(this));
        if (booleanExtra) {
            addIconOptionMenu(0, R.string.t0, R.raw.icons_outlined_delete, new cu(this));
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.plugin.sns.ui.m4
    public void o3(boolean z16, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("notifyData", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            if (z16) {
                snsInfoFlip.Y(true);
            } else {
                snsInfoFlip.U();
            }
        }
        SnsMethodCalculate.markEndTimeMs("notifyData", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUploadBrowseUI", "onAcvityResult requestCode:" + i16, null);
        if (i17 != -1) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        } else {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        com.tencent.mm.ui.oj.r0(this);
        super.onCreate(bundle);
        initView();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        com.tencent.mm.plugin.sns.model.l4.Na().O(this);
        super.onDestroy();
        lp1.g.f299044a.j("SnsPublishProcess", "mediaPreviewPageStaytime_", Long.valueOf(getActivityBrowseTimeMs()), jp1.u.f281697e);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.X();
        }
        super.onPause();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
        super.onResume();
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.Y(false);
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI");
    }
}
