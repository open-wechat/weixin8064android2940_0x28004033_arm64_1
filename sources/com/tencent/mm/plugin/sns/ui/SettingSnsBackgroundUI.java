package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsCoverReportStruct;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mediabasic.data.MediaResultInfo;
import com.tencent.mm.plugin.mediabasic.data.MediaSingleInfo;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout;
import com.tencent.mm.plugin.sns.cover.edit.SnsCoverVideoEditPluginLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class SettingSnsBackgroundUI extends MMPreference {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f156883i = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f156884e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f156885f;

    /* renamed from: g, reason: collision with root package name */
    public SharedPreferences f156886g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f156887h = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_bg_artist_preference_open, true);

    public final void M6(String str) throws NoSuchAlgorithmException {
        RecordConfigProvider recordConfigProviderC;
        SnsMethodCalculate.markStartTimeMs("mediaEdit", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        jw3.a aVar = jw3.a.f284448a;
        int i16 = 1;
        if (aVar.b()) {
            String strC = mt4.g.c(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingSnsBackgroundUI", "mediaEdit mimeType:%s", strC);
            if (TextUtils.isEmpty(strC)) {
                SnsMethodCalculate.markEndTimeMs("mediaEdit", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
                return;
            }
            if (strC.contains("image")) {
                recordConfigProviderC = RecordConfigProvider.b(str, kk3.h.f290933a.c("sns_cover", null));
                recordConfigProviderC.a(1, SnsCoverImageEditPluginLayout.class.getName());
                SnsMethodCalculate.markStartTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
                SnsCoverReportStruct snsCoverReportStruct = ow3.b.f322760a;
                if (snsCoverReportStruct != null) {
                    snsCoverReportStruct.f57603h = 1;
                }
                if (snsCoverReportStruct != null) {
                    snsCoverReportStruct.f57599d = 4;
                }
                SnsMethodCalculate.markEndTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            } else {
                String[] strArrE = kk3.h.f290933a.e("sns_cover", "video", "thumb");
                recordConfigProviderC = RecordConfigProvider.c(str, strArrE[0], strArrE[1]);
                i16 = 2;
                recordConfigProviderC.a(2, SnsCoverVideoEditPluginLayout.class.getName());
                SnsMethodCalculate.markStartTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
                SnsCoverReportStruct snsCoverReportStruct2 = ow3.b.f322760a;
                if (snsCoverReportStruct2 != null) {
                    snsCoverReportStruct2.f57603h = 2;
                }
                if (snsCoverReportStruct2 != null) {
                    snsCoverReportStruct2.f57599d = 4;
                }
                SnsMethodCalculate.markEndTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            }
            RecordConfigProvider recordConfigProvider = recordConfigProviderC;
            VideoTransPara videoTransParaA = aVar.a();
            recordConfigProvider.f146462n = videoTransParaA;
            recordConfigProvider.f146471w = videoTransParaA.f66757h * 1000;
            recordConfigProvider.f146474z = false;
            gi3.i.f247264a.f(getContext(), 8, R.anim.f34723e0, -1, recordConfigProvider, i16, 0);
        } else {
            SnsMethodCalculate.markStartTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            SnsCoverReportStruct snsCoverReportStruct3 = ow3.b.f322760a;
            if (snsCoverReportStruct3 != null) {
                snsCoverReportStruct3.f57603h = 1;
            }
            if (snsCoverReportStruct3 != null) {
                snsCoverReportStruct3.f57599d = 4;
            }
            SnsMethodCalculate.markEndTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            Intent intent = new Intent();
            intent.putExtra("CropImageMode", 1);
            intent.putExtra("CropImage_ImgPath", str);
            intent.putExtra("CropImage_OutputPath", com.tencent.mm.plugin.sns.model.l4.ma() + rj.k.g((str + System.currentTimeMillis()).getBytes()));
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.m(this, intent, 6);
        }
        SnsMethodCalculate.markEndTimeMs("mediaEdit", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
    }

    public final void N6(int i16, int i17, Intent intent) {
        String str;
        String str2;
        Object next;
        String str3;
        String str4;
        String str5;
        String str6;
        SnsMethodCalculate.markStartTimeMs("onActivityResultImp", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        if (i16 == 2) {
            str = "onActivityResultImp";
            str2 = "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI";
            String strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(getApplicationContext(), intent, com.tencent.mm.plugin.sns.model.l4.ma());
            this.f156884e = strB;
            if (strB == null) {
                SnsMethodCalculate.markEndTimeMs(str, str2);
                return;
            }
            M6(strB);
        } else if (i16 == 5) {
            str = "onActivityResultImp";
            str2 = "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI";
            if (intent == null) {
                SnsMethodCalculate.markEndTimeMs(str, str2);
                return;
            }
            String strB2 = com.tencent.mm.ui.tools.p0.b(getApplicationContext(), intent, com.tencent.mm.plugin.sns.model.l4.ma());
            this.f156884e = strB2;
            if (strB2 == null) {
                SnsMethodCalculate.markEndTimeMs(str, str2);
                return;
            }
            M6(strB2);
        } else {
            if (i16 != 6) {
                switch (i16) {
                    case 8:
                        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).sa();
                        MediaResultInfo mediaResultInfo = (MediaResultInfo) intent.getParcelableExtra("media_basic_out_model");
                        if (mediaResultInfo != null && mediaResultInfo.f139832d) {
                            Iterator it = mediaResultInfo.f139833e.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (((MediaSingleInfo) next).f139835d == l53.a.f296026d) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            if (next != null) {
                                com.tencent.mm.plugin.sns.model.x7 x7VarVc = com.tencent.mm.plugin.sns.model.l4.Vc();
                                ArrayList arrayList = mediaResultInfo.f139833e;
                                x7VarVc.getClass();
                                SnsMethodCalculate.markStartTimeMs("setSnsCoverByVideo", "com.tencent.mm.plugin.sns.model.UploadManager");
                                Iterator it5 = arrayList.iterator();
                                String str7 = "";
                                String str8 = str7;
                                String str9 = str8;
                                while (it5.hasNext()) {
                                    MediaSingleInfo mediaSingleInfo = (MediaSingleInfo) it5.next();
                                    if (mediaSingleInfo.f139835d == l53.a.f296026d) {
                                        str8 = mediaSingleInfo.f139836e;
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "videoPath:%s", str8);
                                    }
                                    if (mediaSingleInfo.f139835d == l53.a.f296028f) {
                                        str9 = mediaSingleInfo.f139836e;
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "thumbPath:%s", str9);
                                    }
                                    if (mediaSingleInfo.f139835d == l53.a.f296027e) {
                                        str7 = mediaSingleInfo.f139836e;
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "coverPath:%s", str7);
                                    }
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadManager", "videoPath:%s thumbPath:%s", str8, str9);
                                if (x7VarVc.i() == null || x7VarVc.i().equals("")) {
                                    str5 = "setSnsCoverByVideo";
                                    str3 = "onActivityResultImp";
                                    str4 = "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI";
                                    str6 = "com.tencent.mm.plugin.sns.model.UploadManager";
                                } else {
                                    String strD = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), x7VarVc.i());
                                    com.tencent.mm.vfs.w6.v(strD);
                                    String thumbPath = strD + x7VarVc.i() + "thumb_bg_";
                                    String videoPath = strD + x7VarVc.i() + "vdieo_bg_";
                                    String imagePath = strD + x7VarVc.i() + "image_bg_";
                                    com.tencent.mm.vfs.w6.h(strD + x7VarVc.i() + "bg_");
                                    x7VarVc.o(str8, videoPath);
                                    x7VarVc.o(str9, thumbPath);
                                    x7VarVc.o(str7, imagePath);
                                    com.tencent.mm.plugin.sns.storage.v1 v1VarRb = com.tencent.mm.plugin.sns.model.l4.Rb();
                                    String userName = x7VarVc.i();
                                    v1VarRb.getClass();
                                    str3 = "onActivityResultImp";
                                    str4 = "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI";
                                    SnsMethodCalculate.markStartTimeMs("updateCoverVideoInfoLocal", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
                                    kotlin.jvm.internal.o.g(userName, "userName");
                                    kotlin.jvm.internal.o.g(videoPath, "videoPath");
                                    kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
                                    kotlin.jvm.internal.o.g(imagePath, "imagePath");
                                    str5 = "setSnsCoverByVideo";
                                    str6 = "com.tencent.mm.plugin.sns.model.UploadManager";
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCoverStorage", "updateCoverVideoInfoLocal :".concat(userName), null);
                                    com.tencent.mm.plugin.sns.storage.s1 s1VarS0 = v1VarRb.S0(userName);
                                    s1VarS0.field_userName = userName;
                                    v1VarRb.G0(s1VarS0);
                                    s1VarS0.field_type = 2;
                                    if (!kotlin.jvm.internal.o.b(videoPath, s1VarS0.field_localVideo)) {
                                        ((rd5.t0) rd5.t0.f344539d).a(new com.tencent.mm.plugin.sns.storage.u1(s1VarS0.field_localVideo));
                                        s1VarS0.field_localVideo = videoPath;
                                    }
                                    if (!kotlin.jvm.internal.o.b(thumbPath, s1VarS0.field_localThumb)) {
                                        ((rd5.t0) rd5.t0.f344539d).a(new com.tencent.mm.plugin.sns.storage.u1(s1VarS0.field_localThumb));
                                        s1VarS0.field_localThumb = thumbPath;
                                    }
                                    if (!kotlin.jvm.internal.o.b(imagePath, s1VarS0.field_localImage)) {
                                        ((rd5.t0) rd5.t0.f344539d).a(new com.tencent.mm.plugin.sns.storage.u1(s1VarS0.field_localImage));
                                        s1VarS0.field_localImage = imagePath;
                                    }
                                    v1VarRb.e1(s1VarS0, false);
                                    SnsMethodCalculate.markEndTimeMs("updateCoverVideoInfoLocal", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
                                }
                                x7VarVc.j();
                                SnsMethodCalculate.markStartTimeMs("uploadSnsVideoCover", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper");
                                com.tencent.mm.plugin.sns.model.h8 h8Var = new com.tencent.mm.plugin.sns.model.h8(7, null);
                                if (com.tencent.mm.vfs.w6.k(str7)) {
                                    h8Var.a(str7, "");
                                }
                                if (com.tencent.mm.vfs.w6.k(str8)) {
                                    h8Var.f(str8, str9, "", com.tencent.mm.vfs.w6.q(str8));
                                }
                                h8Var.F(1);
                                int i18 = h8Var.i();
                                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.X = i18;
                                SnsMethodCalculate.markStartTimeMs("setLocalId", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
                                ow3.b.f322762c = i18;
                                ow3.b.f322761b = System.currentTimeMillis();
                                SnsMethodCalculate.markEndTimeMs("setLocalId", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
                                SnsMethodCalculate.markEndTimeMs("uploadSnsVideoCover", "com.tencent.mm.plugin.sns.model.upload.SnsCoverUploadHelper");
                                SnsMethodCalculate.markEndTimeMs(str5, str6);
                            } else {
                                str3 = "onActivityResultImp";
                                str4 = "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI";
                                com.tencent.mm.plugin.sns.model.l4.Vc().r(mediaResultInfo.f139833e);
                            }
                            setResult(-1);
                            finish();
                            str = str3;
                            str2 = str4;
                            break;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingSnsBackgroundUI", "CaptureVideoNormalModel is null", null);
                            SnsMethodCalculate.markEndTimeMs("onActivityResultImp", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
                            break;
                        }
                        break;
                    case 9:
                        if (intent != null) {
                            z04.a.f440986a.a(this, 10, intent.getByteArrayExtra("SELECT_OBJECT"), intent.getIntExtra("SELECT_TAB_TYPE", 0), 0);
                            str = "onActivityResultImp";
                            str2 = "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI";
                            break;
                        } else {
                            SnsMethodCalculate.markEndTimeMs("onActivityResultImp", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
                            break;
                        }
                    case 10:
                        FinderObject finderObject = new FinderObject();
                        try {
                            finderObject.parseFrom(intent.getByteArrayExtra("SELECT_OBJECT"));
                        } catch (IOException e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingSnsBackgroundUI", e16, "FinderObject error", new Object[0]);
                        }
                        if (finderObject.getObjectDesc() != null) {
                            if (finderObject.getObjectDesc().getMediaType() == 2) {
                                SnsMethodCalculate.markStartTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
                                SnsCoverReportStruct snsCoverReportStruct = ow3.b.f322760a;
                                if (snsCoverReportStruct != null) {
                                    snsCoverReportStruct.f57603h = 4;
                                }
                                if (snsCoverReportStruct != null) {
                                    snsCoverReportStruct.f57599d = 4;
                                }
                                SnsMethodCalculate.markEndTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
                            } else if (finderObject.getObjectDesc().getMediaType() == 4) {
                                SnsMethodCalculate.markStartTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
                                SnsCoverReportStruct snsCoverReportStruct2 = ow3.b.f322760a;
                                if (snsCoverReportStruct2 != null) {
                                    snsCoverReportStruct2.f57603h = 3;
                                }
                                if (snsCoverReportStruct2 != null) {
                                    snsCoverReportStruct2.f57599d = 4;
                                }
                                SnsMethodCalculate.markEndTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
                            }
                        }
                        com.tencent.mm.plugin.sns.model.l4.Vc().q(finderObject);
                        setResult(-1);
                        finish();
                        str = "onActivityResultImp";
                        str2 = "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI";
                        break;
                    default:
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingSnsBackgroundUI", "onActivityResult: not found this requestCode", null);
                        SnsMethodCalculate.markEndTimeMs("onActivityResultImp", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
                        break;
                }
                return;
            }
            str = "onActivityResultImp";
            str2 = "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI";
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new g8(this));
            if (intent == null) {
                SnsMethodCalculate.markEndTimeMs(str, str2);
                return;
            }
            String stringExtra = intent.getStringExtra("CropImage_OutputPath");
            this.f156884e = stringExtra;
            if (stringExtra == null) {
                SnsMethodCalculate.markEndTimeMs(str, str2);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingSnsBackgroundUI", "REQUEST_CODE_IMAGE_BROUND_SEND_COMFIRM   " + this.f156884e, null);
            ArrayList arrayList2 = new ArrayList();
            String path = this.f156884e;
            kotlin.jvm.internal.o.g(path, "path");
            arrayList2.add(new MediaSingleInfo(l53.a.f296027e, path, null, 4, null));
            com.tencent.mm.plugin.sns.model.l4.Vc().r(arrayList2);
            setResult(-1);
            finish();
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    public final void O6() {
        SnsMethodCalculate.markStartTimeMs("takePhotoAfterPermissionGranted", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        jw3.a aVar = jw3.a.f284448a;
        if (aVar.b()) {
            String[] strArrE = kk3.h.f290933a.e("sns_cover", "video", "thumb");
            RecordConfigProvider recordConfigProviderD = RecordConfigProvider.d(strArrE[0], strArrE[1]);
            com.tencent.mm.plugin.sns.statistics.d dVar = com.tencent.mm.plugin.sns.statistics.d.f155086a;
            dVar.a(recordConfigProviderD, dVar.i());
            recordConfigProviderD.a(1, SnsCoverImageEditPluginLayout.class.getName());
            recordConfigProviderD.a(2, SnsCoverVideoEditPluginLayout.class.getName());
            VideoTransPara videoTransParaA = aVar.a();
            recordConfigProviderD.f146462n = videoTransParaA;
            recordConfigProviderD.f146471w = videoTransParaA.f66757h * 1000;
            recordConfigProviderD.f146474z = true;
            recordConfigProviderD.f146470v = Boolean.FALSE;
            gi3.i.f247264a.d(getContext(), 8, R.anim.f34723e0, -1, recordConfigProviderD, 0);
        } else {
            if (!com.tencent.mm.pluginsdk.ui.tools.g7.k(this, vj0.b.m(), "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG, 2)) {
                co.a.makeText(this, getString(R.string.igw), 1).show();
            }
        }
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.D().f57595d = 2;
        SnsMethodCalculate.markEndTimeMs("takePhotoAfterPermissionGranted", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        SnsMethodCalculate.markStartTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        SnsMethodCalculate.markEndTimeMs("getResourceId", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        return R.xml.f50470cj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        setMMTitle(R.string.iyk);
        SnsArtistPreference snsArtistPreference = (SnsArtistPreference) ((com.tencent.mm.ui.base.preference.h0) this.f156885f).h("settings_sns_bg_select_bg");
        if (snsArtistPreference != null) {
            if (this.f156887h) {
                String string = this.f156886g.getString("artist_name", "");
                SnsMethodCalculate.markStartTimeMs("setArtistName", "com.tencent.mm.plugin.sns.ui.SnsArtistPreference");
                snsArtistPreference.Q = string;
                snsArtistPreference.T();
                SnsMethodCalculate.markEndTimeMs("setArtistName", "com.tencent.mm.plugin.sns.ui.SnsArtistPreference");
                ((com.tencent.mm.ui.base.preference.h0) this.f156885f).notifyDataSetChanged();
            } else {
                ((com.tencent.mm.ui.base.preference.h0) this.f156885f).v(snsArtistPreference);
            }
        }
        setBackBtn(new j8(this));
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingSnsBackgroundUI", "onAcvityResult requestCode:" + i16 + " " + i17, null);
        if (i17 != -1) {
            if (i16 == 2 || i16 == 5 || i16 == 6) {
                new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new h8(this));
            }
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
            return;
        }
        rg0.j1.i();
        rg0.j1.b().m();
        if (com.tencent.mm.plugin.sns.model.l4.Fd()) {
            new com.tencent.mm.sdk.platformtools.q3(Looper.myLooper()).postDelayed(new i8(this, i16, i17, intent), 2000L);
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        } else {
            N6(i16, i17, intent);
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        super.onBackPressed();
        SnsMethodCalculate.markStartTimeMs("markPageOut", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        SnsCoverReportStruct snsCoverReportStruct = ow3.b.f322760a;
        if (snsCoverReportStruct != null) {
            snsCoverReportStruct.f57599d = 3;
        }
        if (snsCoverReportStruct != null) {
            snsCoverReportStruct.k();
        }
        ow3.b.f322760a = null;
        SnsMethodCalculate.markEndTimeMs("markPageOut", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        super.onCreate(bundle);
        this.f156885f = getPreferenceScreen();
        this.f156886g = getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0);
        if (!jw3.a.f284448a.b()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f156885f).w("settings_sns_bg_select_from_finder");
        }
        initView();
        SnsMethodCalculate.markStartTimeMs("markPageIn", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        ow3.b.f322760a = new SnsCoverReportStruct();
        SnsMethodCalculate.markEndTimeMs("markPageIn", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        super.onDestroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onNewIntent", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        super.onNewIntent(intent);
        setIntent(intent);
        setResult(-1);
        finish();
        SnsMethodCalculate.markEndTimeMs("onNewIntent", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        SnsMethodCalculate.markStartTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        String str = preference.f186190q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingSnsBackgroundUI", str + " item has been clicked!", null);
        boolean z16 = true;
        if (str.equals("settings_sns_bg_select_from_album")) {
            SnsMethodCalculate.markStartTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            SnsCoverReportStruct snsCoverReportStruct = ow3.b.f322760a;
            if (snsCoverReportStruct != null) {
                snsCoverReportStruct.f57603h = 10;
            }
            if (snsCoverReportStruct != null) {
                snsCoverReportStruct.f57599d = 4;
            }
            SnsMethodCalculate.markEndTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            SnsMethodCalculate.markStartTimeMs("setSelectFromAlbum", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
            rg0.j1.i();
            if (rg0.j1.u().l()) {
                if (jw3.a.f284448a.b()) {
                    com.tencent.mm.pluginsdk.ui.tools.g7.c(this, 5, 1, 31, 3, false, null);
                } else {
                    com.tencent.mm.pluginsdk.ui.tools.g7.g(this, 5, null);
                }
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.D().f57595d = 1;
                SnsMethodCalculate.markEndTimeMs("setSelectFromAlbum", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
            } else {
                tw4.u7.k(this, null);
                SnsMethodCalculate.markEndTimeMs("setSelectFromAlbum", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
                z16 = false;
            }
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
            return z16;
        }
        if (str.equals("settings_sns_bg_select_from_finder")) {
            SnsMethodCalculate.markStartTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            SnsCoverReportStruct snsCoverReportStruct2 = ow3.b.f322760a;
            if (snsCoverReportStruct2 != null) {
                snsCoverReportStruct2.f57603h = 11;
            }
            if (snsCoverReportStruct2 != null) {
                snsCoverReportStruct2.f57599d = 4;
            }
            SnsMethodCalculate.markEndTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            SnsMethodCalculate.markStartTimeMs("setSelectFromFinder", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
            rg0.j1.i();
            if (rg0.j1.u().l()) {
                Intent intent = new Intent();
                intent.putExtra("BIZ_SCENE", 3);
                ArrayList<Integer> arrayList = new ArrayList<>();
                arrayList.add(2);
                arrayList.add(4);
                arrayList.add(5);
                arrayList.add(3);
                arrayList.add(1);
                intent.putIntegerArrayListExtra("TAB_LIST", arrayList);
                overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Qb(this, intent, 9);
                SnsMethodCalculate.markEndTimeMs("setSelectFromFinder", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
            } else {
                tw4.u7.k(this, null);
                SnsMethodCalculate.markEndTimeMs("setSelectFromFinder", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
                z16 = false;
            }
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
            return z16;
        }
        if (!str.equals("settings_sns_bg_take_photo")) {
            if (!str.equals("settings_sns_bg_select_bg")) {
                SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
                return false;
            }
            SnsMethodCalculate.markStartTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            SnsCoverReportStruct snsCoverReportStruct3 = ow3.b.f322760a;
            if (snsCoverReportStruct3 != null) {
                snsCoverReportStruct3.f57603h = 13;
            }
            if (snsCoverReportStruct3 != null) {
                snsCoverReportStruct3.f57599d = 4;
            }
            SnsMethodCalculate.markEndTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
            SnsMethodCalculate.markStartTimeMs("setSelectBg", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
            Intent intent2 = new Intent(this, (Class<?>) ArtistUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SettingSnsBackgroundUI", "setSelectBg", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/sns/ui/SettingSnsBackgroundUI", "setSelectBg", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.D().f57595d = 8;
            l0Var.D().f57596e = 1;
            SnsMethodCalculate.markEndTimeMs("setSelectBg", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
            SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
            return true;
        }
        SnsMethodCalculate.markStartTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        SnsCoverReportStruct snsCoverReportStruct4 = ow3.b.f322760a;
        if (snsCoverReportStruct4 != null) {
            snsCoverReportStruct4.f57603h = 12;
        }
        if (snsCoverReportStruct4 != null) {
            snsCoverReportStruct4.f57599d = 4;
        }
        SnsMethodCalculate.markEndTimeMs("markType", "com.tencent.mm.plugin.sns.cover.report.SnsCoverReporter");
        SnsMethodCalculate.markStartTimeMs("setTakePhoto", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        rg0.j1.i();
        if (rg0.j1.u().l()) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            AppCompatActivity context = getContext();
            ((g70.f) jVar).getClass();
            boolean zA = pp4.u.a(context, "android.permission.CAMERA", 16, "", "");
            Boolean boolValueOf = Boolean.valueOf(zA);
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingSnsBackgroundUI", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), getContext());
            if (zA) {
                O6();
                SnsMethodCalculate.markEndTimeMs("setTakePhoto", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
                SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
                return z16;
            }
            SnsMethodCalculate.markEndTimeMs("setTakePhoto", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        } else {
            tw4.u7.k(this, null);
            SnsMethodCalculate.markEndTimeMs("setTakePhoto", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        }
        z16 = false;
        SnsMethodCalculate.markEndTimeMs("onPreferenceTreeClick", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        return z16;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        SnsMethodCalculate.markStartTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingSnsBackgroundUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            SnsMethodCalculate.markEndTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingSnsBackgroundUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 == 16) {
            if (iArr[0] == 0) {
                O6();
            } else {
                tw4.e1.B(this, getString(R.string.hh8), getString(R.string.hht), getString(R.string.g6z), getString(R.string.f46319sg), false, new k8(this), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onRequestPermissionsResult", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
        super.onResume();
        com.tencent.mm.ui.base.preference.r rVar = this.f156885f;
        if (rVar != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SettingSnsBackgroundUI");
    }
}
