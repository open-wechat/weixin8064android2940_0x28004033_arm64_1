package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsBeforePostImageInfoStruct;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishImageItem;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wq4.e74;
import wq4.i24;
import wq4.ix5;
import wq4.m61;
import wq4.mw5;

/* loaded from: classes4.dex */
public abstract class o7 extends n1 implements s4 {
    public final String A;
    public ScanCodeInfo B;
    public m61 C;
    public mw5 D;
    public Map E;
    public String F;
    public String G;
    public final t4 H;
    public final k04.d I;

    /* renamed from: J */
    public i24 f160085J;

    /* renamed from: g */
    public final w7 f160086g;

    /* renamed from: h */
    public u4 f160087h;

    /* renamed from: i */
    public boolean f160088i;

    /* renamed from: j */
    public final Map f160089j;

    /* renamed from: k */
    public final Map f160090k;

    /* renamed from: l */
    public int f160091l;

    /* renamed from: m */
    public String f160092m;

    /* renamed from: n */
    public String f160093n;

    /* renamed from: o */
    public String f160094o;

    /* renamed from: p */
    public String f160095p;

    /* renamed from: q */
    public boolean f160096q;

    /* renamed from: r */
    public boolean f160097r;

    /* renamed from: s */
    public boolean f160098s;

    /* renamed from: t */
    public WXMediaMessage f160099t;

    /* renamed from: u */
    public int f160100u;

    /* renamed from: v */
    public tv0.w f160101v;

    /* renamed from: w */
    public int f160102w;

    /* renamed from: x */
    public String f160103x;

    /* renamed from: y */
    public final int f160104y;

    /* renamed from: z */
    public i24 f160105z;

    public o7(MMActivity mMActivity) {
        super(mMActivity);
        this.f160086g = new w7(this);
        this.f160088i = false;
        this.f160089j = new HashMap();
        this.f160090k = new HashMap();
        this.f160091l = 0;
        this.f160096q = false;
        this.f160097r = false;
        this.f160098s = false;
        this.f160099t = null;
        this.f160101v = null;
        this.f160102w = 1;
        this.f160103x = "";
        this.f160104y = 9;
        this.A = z04.c.f440988a.a();
        this.G = "";
        this.H = new p7(this);
        this.I = new q7(this);
    }

    @Override // com.tencent.mm.plugin.sns.ui.s4
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("handleMediaOptResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
        if (obj instanceof e80.g1) {
            e80.g1 g1Var = (e80.g1) obj;
            Integer numValueOf = Integer.valueOf(g1Var.f219659b);
            int i16 = g1Var.f219660c;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "handleMediaOptResult: resultCode=%d, optCode=%d", numValueOf, Integer.valueOf(i16));
            if (g1Var.f219659b == -1 && i16 == 0) {
                e80.f1 f1VarA = g1Var.a();
                com.tencent.mm.plugin.sns.model.g6 g6Var = com.tencent.mm.plugin.sns.model.g6.f154420a;
                String str = f1VarA.f219648b;
                Bundle bundle = g1Var.f219662e;
                g6Var.c(str, bundle, "key_edit_safe_strategy_emotion_info_list");
                if (f1VarA.a()) {
                    String str2 = f1VarA.f219648b;
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_clear_sns_tmp_file, true)) {
                            kk3.c0.f290904a.v(str2);
                        }
                        o(Collections.singletonList(str2), 0, true);
                        SnsMethodCalculate.markEndTimeMs("handleMediaOptResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                        return;
                    }
                } else {
                    e74 e74Var = new e74();
                    e74Var.f397992e = true;
                    e74Var.f397991d = false;
                    String str3 = f1VarA.f219648b;
                    SightCaptureResult sightCaptureResult = new SightCaptureResult(true, str3, f1VarA.f219649c, com.tencent.mm.vfs.w6.r(str3), gg5.y.c(str3), (int) (f1VarA.f219650d / 1000), e74Var);
                    MMActivity mMActivity = this.f159994d;
                    mMActivity.getIntent().putExtra("key_extra_data", bundle);
                    ((SnsUploadUI) mMActivity).h7(sightCaptureResult);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleMediaOptResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public View b() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.PicWidget");
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.PicWidget");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0310  */
    @Override // com.tencent.mm.plugin.sns.ui.z4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(int r22, int r23, nn5.i r24, java.lang.String r25, java.util.List r26, wq4.i24 r27, java.util.LinkedList r28, int r29, boolean r30, java.util.List r31, com.tencent.mm.pointers.PInt r32, java.lang.String r33, int r34, int r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 895
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.o7.c(int, int, nn5.i, java.lang.String, java.util.List, wq4.i24, java.util.LinkedList, int, boolean, java.util.List, com.tencent.mm.pointers.PInt, java.lang.String, int, int):boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.PicWidget");
        super.e();
        u4 u4Var = this.f160087h;
        if (u4Var != null) {
            ((k04.s) u4Var).d();
        }
        ((HashMap) this.f160089j).clear();
        ((HashMap) this.f160090k).clear();
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.PicWidget");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x002b  */
    @Override // com.tencent.mm.plugin.sns.ui.z4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean f() {
        /*
            r8 = this;
            java.lang.String r0 = "enableNext"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.PicWidget"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 1
            r3 = 0
            com.tencent.mm.plugin.sns.ui.w7 r4 = r8.f160086g
            if (r4 == 0) goto L2b
            r4.getClass()
            java.lang.String r5 = "enable"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            java.util.ArrayList r7 = r4.f160895a
            if (r7 == 0) goto L23
            int r7 = r7.size()
            if (r7 <= 0) goto L23
            r7 = r2
            goto L24
        L23:
            r7 = r3
        L24:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            if (r7 == 0) goto L2b
            r5 = r2
            goto L2c
        L2b:
            r5 = r3
        L2c:
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]
            if (r4 != 0) goto L33
            r4 = r2
            goto L34
        L33:
            r4 = r3
        L34:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r6[r3] = r4
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r5)
            r6[r2] = r3
            java.lang.String r2 = "MicroMsg.PicWidget"
            java.lang.String r3 = "enableNext: mediaObj null:[%b], enable:%b"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.o7.f():boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.PicWidget");
        bundle.putString("sns_kemdia_path_list", this.f160086g.toString());
        ArrayList<String> arrayList = new ArrayList<>();
        for (Map.Entry entry : ((HashMap) this.f160089j).entrySet()) {
            arrayList.add(String.format("%s\n%f\n%f", entry.getKey(), Double.valueOf(((eo.n) entry.getValue()).f222324a), Double.valueOf(((eo.n) entry.getValue()).f222325b)));
        }
        bundle.putStringArrayList("sns_media_latlong_list", arrayList);
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.PicWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.PicWidget");
        MMActivity mMActivity = this.f159994d;
        boolean z16 = mMActivity instanceof SnsSpringUploadUI;
        boolean z17 = true;
        w7 w7Var = this.f160086g;
        if (z16 && w7.a(w7Var).isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return true;
        }
        SnsMethodCalculate.markStartTimeMs("checkMediaFile", "com.tencent.mm.plugin.sns.ui.PicWidget");
        if (w7Var == null || com.tencent.mm.sdk.platformtools.x8.L0(w7.a(w7Var))) {
            z17 = false;
            break;
        }
        Iterator it = w7.a(w7Var).iterator();
        while (it.hasNext()) {
            if (!com.tencent.mm.vfs.w6.k((String) it.next())) {
                z17 = false;
                break;
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkMediaFile", "com.tencent.mm.plugin.sns.ui.PicWidget");
        if (!z17) {
            tw4.e1.i(mMActivity, R.string.jh0, R.string.yv);
        }
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.PicWidget");
        return z17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03f3  */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.tencent.mm.vfs.z2, java.lang.Object[]] */
    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(android.os.Bundle r35) {
        /*
            Method dump skipped, instructions count: 1018
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.o7.i(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.PicWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.PicWidget");
        return true;
    }

    public boolean o(List list, int i16, boolean z16) {
        String str;
        com.tencent.mm.vfs.x1 x1VarM;
        SnsMethodCalculate.markStartTimeMs("addPreviewImage", "com.tencent.mm.plugin.sns.ui.PicWidget");
        boolean z17 = true;
        if (list == null || list.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "no image selected", null);
            SnsMethodCalculate.markEndTimeMs("addPreviewImage", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return true;
        }
        w7 w7Var = this.f160086g;
        if (w7Var.c() >= 9) {
            SnsMethodCalculate.markEndTimeMs("addPreviewImage", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return true;
        }
        Iterator it = list.iterator();
        boolean z18 = z16;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (com.tencent.mm.vfs.w6.k(str2)) {
                String str3 = "pre_temp_sns_pic" + rj.k.g((str2 + System.currentTimeMillis()).getBytes());
                String str4 = this.A;
                com.tencent.mm.plugin.sns.storage.h2.R0(str4, str2, str3);
                kk3.c0.f290904a.k(str2);
                String str5 = str4 + str3;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "addPreviewImage oldPath:%s, newPath\uff1a%s", str2, str5);
                boolean z19 = (SnsTimeLineUI.x7() && com.tencent.mm.plugin.sns.statistics.c0.f155083a.j(str2)) ? z17 : z18;
                SnsMethodCalculate.markStartTimeMs("addMedia", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
                w7Var.b(str5, i16, z19, null, null, null);
                SnsMethodCalculate.markEndTimeMs("addMedia", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
                ((k04.s) this.f160087h).f(w7Var.c());
                u4 u4Var = this.f160087h;
                ArrayList paths = w7Var.d();
                SnsMethodCalculate.markStartTimeMs("pathListToPublishItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem$Companion");
                kotlin.jvm.internal.o.g(paths, "paths");
                ArrayList arrayList = new ArrayList();
                Iterator it5 = paths.iterator();
                while (it5.hasNext()) {
                    arrayList.add(new SnsPublishImageItem((String) it5.next(), 0, 0, 0, 8, null));
                }
                SnsMethodCalculate.markEndTimeMs("pathListToPublishItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem$Companion");
                ((k04.s) u4Var).g(new ArrayList(arrayList), this.f160104y);
                MMActivity mMActivity = this.f159994d;
                mMActivity.getIntent().putExtra("sns_kemdia_path_list", w7Var.d());
                if (mMActivity instanceof SnsUploadUI) {
                    ((SnsUploadUI) mMActivity).i7();
                }
                try {
                    com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str2);
                    String str6 = z7VarA.f199965f;
                    if (str6 != null) {
                        String strK = com.tencent.mm.vfs.e8.k(str6, false, false);
                        if (!str6.equals(strK)) {
                            z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    ix5 ix5Var = new ix5();
                    ix5Var.f401962h = z19 ? 1 : 2;
                    com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                    ix5Var.f401964m = ((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199921e : 0L) / 1000;
                    ix5Var.f401963i = Exif.fromFile(str2).getUxtimeDatatimeOriginal();
                    str = str5;
                    try {
                        ((HashMap) this.f160090k).put(str, ix5Var);
                    } catch (Exception e16) {
                        e = e16;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PicWidget", "get report info error " + e.getMessage(), null);
                        com.tencent.mm.plugin.sns.model.g6.f154420a.d(str2, str);
                        z18 = z19;
                        z17 = true;
                    }
                } catch (Exception e17) {
                    e = e17;
                    str = str5;
                }
                com.tencent.mm.plugin.sns.model.g6.f154420a.d(str2, str);
                z18 = z19;
                z17 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("addPreviewImage", "com.tencent.mm.plugin.sns.ui.PicWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        int intExtra;
        Bitmap frameAtTime;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
        if (i16 != 13 || intent == null) {
            intExtra = i16;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "onActivityResult from AlbumRecordContainer", null);
            intExtra = intent.getIntExtra("intent_request_code", -1);
        }
        if (intExtra == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "onActivityResult 1 CONTEXT_CHOSE_IMAGE", null);
            if (intent == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                return false;
            }
            Intent intent2 = new Intent();
            intent2.putExtra("CropImageMode", 4);
            intent2.putExtra("CropImage_DirectlyIntoFilter", true);
            intent2.putExtra("CropImage_Filter", true);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.n(this.f159994d, intent, intent2, com.tencent.mm.plugin.sns.model.l4.ma(), 4, new s7(this));
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return true;
        }
        MMActivity mMActivity = this.f159994d;
        if (intExtra == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "onActivityResult 2 CONTEXT_MENU_TAKE_PICTURE", null);
            String strB = com.tencent.mm.pluginsdk.ui.tools.g7.b(mMActivity.getApplicationContext(), intent, com.tencent.mm.plugin.sns.model.l4.ma());
            if (strB == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                return true;
            }
            Intent intent3 = new Intent();
            intent3.putExtra("CropImageMode", 4);
            intent3.putExtra("CropImage_Filter", true);
            intent3.putExtra("CropImage_DirectlyIntoFilter", true);
            intent3.putExtra("CropImage_ImgPath", strB);
            String strG = rj.k.g((strB + System.currentTimeMillis()).getBytes());
            intent3.putExtra("CropImage_OutputPath", com.tencent.mm.plugin.sns.model.l4.ma() + strG);
            ix5 ix5Var = new ix5();
            ix5Var.f401962h = 1;
            ix5Var.f401964m = System.currentTimeMillis();
            ix5Var.f401963i = com.tencent.mm.sdk.platformtools.x8.E1(Exif.fromFile(strB).dateTime);
            ((HashMap) this.f160090k).put(com.tencent.mm.plugin.sns.model.l4.ma() + strG, ix5Var);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.m(mMActivity, intent3, 4);
            this.f160088i = true;
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return true;
        }
        int i18 = this.f160104y;
        w7 w7Var = this.f160086g;
        if (intExtra == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "onActivityResult 3 REQUEST_CODE_IMAGE_SEND_COMFIRM", null);
            if (intent == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                return true;
            }
            String stringExtra = intent.getStringExtra("CropImage_OutputPath");
            if (stringExtra == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                return true;
            }
            if (!com.tencent.mm.vfs.w6.k(stringExtra)) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                return true;
            }
            if (w7Var.c() >= 9) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                return true;
            }
            int intExtra2 = intent.getIntExtra("CropImage_filterId", 0);
            StringBuilder sb6 = new StringBuilder("pre_temp_sns_pic");
            sb6.append(rj.k.g((stringExtra + System.currentTimeMillis()).getBytes()));
            String string = sb6.toString();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "onactivity result " + com.tencent.mm.vfs.w6.l(stringExtra) + " " + stringExtra, null);
            StringBuilder sb7 = new StringBuilder();
            String str = this.A;
            sb7.append(str);
            sb7.append(string);
            com.tencent.mm.vfs.w6.c(stringExtra, sb7.toString());
            HashMap map = (HashMap) this.f160089j;
            if (map.containsKey(stringExtra)) {
                map.put(str + string, (eo.n) map.get(stringExtra));
            }
            SnsMethodCalculate.markStartTimeMs("addMedia", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
            w7Var.b(str + string, intExtra2, false, null, null, null);
            SnsMethodCalculate.markEndTimeMs("addMedia", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
            mMActivity.getIntent().putExtra("sns_kemdia_path_list", w7Var.d());
            ((k04.s) this.f160087h).f(w7Var.c());
            u4 u4Var = this.f160087h;
            ArrayList paths = w7Var.d();
            SnsMethodCalculate.markStartTimeMs("pathListToPublishItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem$Companion");
            kotlin.jvm.internal.o.g(paths, "paths");
            ArrayList arrayList = new ArrayList();
            Iterator it = paths.iterator();
            while (it.hasNext()) {
                arrayList.add(new SnsPublishImageItem((String) it.next(), 0, 0, 0, 8, null));
            }
            SnsMethodCalculate.markEndTimeMs("pathListToPublishItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem$Companion");
            ((k04.s) u4Var).g(new ArrayList(arrayList), i18);
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return true;
        }
        if (intExtra == 7) {
            if (intent == null) {
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "onActivityResult: pic state edit", null);
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("sns_gallery_temp_paths");
            w7Var.getClass();
            SnsMethodCalculate.markStartTimeMs("setMedias", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
            HashMap map2 = (HashMap) w7Var.f160896b;
            map2.clear();
            if (stringArrayListExtra == null) {
                w7Var.f160895a = new ArrayList();
            } else {
                w7Var.f160895a = stringArrayListExtra;
                for (Iterator<String> it5 = stringArrayListExtra.iterator(); it5.hasNext(); it5 = it5) {
                    map2.put(it5.next(), Boolean.FALSE);
                }
            }
            SnsMethodCalculate.markEndTimeMs("setMedias", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
            mMActivity.getIntent().putExtra("sns_kemdia_path_list", w7Var.d());
            u4 u4Var2 = this.f160087h;
            ArrayList paths2 = w7Var.d();
            SnsMethodCalculate.markStartTimeMs("pathListToPublishItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem$Companion");
            kotlin.jvm.internal.o.g(paths2, "paths");
            ArrayList arrayList2 = new ArrayList();
            Iterator it6 = paths2.iterator();
            while (it6.hasNext()) {
                arrayList2.add(new SnsPublishImageItem((String) it6.next(), 0, 0, 0, 8, null));
            }
            SnsMethodCalculate.markEndTimeMs("pathListToPublishItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem$Companion");
            ((k04.s) u4Var2).g(new ArrayList(arrayList2), i18);
            ((k04.s) this.f160087h).f(w7Var.c());
            this.f160091l = intent.getIntExtra("sns_update_preview_image_count", 0);
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return true;
        }
        if (intExtra == 9) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "onActivityResult CONTEXT_MENU_IMAGE_FROM_MMGALLERY", null);
            if (intent.hasExtra("key_video_template_info")) {
                mMActivity.getIntent().putExtra("KSnsVideoTempalteInfo", intent.getByteArrayExtra("key_video_template_info"));
            }
            Bundle bundleExtra = intent.getBundleExtra("key_extra_data");
            if (bundleExtra != null && bundleExtra.getByteArray("key_bg_generate_pb") != null && bundleExtra.getByteArray("key_bg_generate_extra_config") != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "goto vlog mode", null);
                mMActivity.getIntent().getExtras().clear();
                mMActivity.getIntent().putExtra("Kis_take_photo", false);
                mMActivity.getIntent().putExtra("KSnsPostManu", true);
                mMActivity.getIntent().putExtra("Ksnsupload_type", 14);
                mMActivity.getIntent().putExtra("key_extra_data", intent.getBundleExtra("key_extra_data"));
                ((SnsUploadUI) mMActivity).e7(null);
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                return true;
            }
            ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("key_select_video_list");
            if ((stringArrayListExtra2 == null || stringArrayListExtra2.size() <= 0) && com.tencent.mm.sdk.platformtools.x8.K0(intent.getStringExtra("K_SEGMENTVIDEOPATH"))) {
                SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
                if (sightCaptureResult != null && !sightCaptureResult.f140004e && (mMActivity instanceof SnsUploadUI)) {
                    ((SnsUploadUI) mMActivity).h7(sightCaptureResult);
                    SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                    return true;
                }
                ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("CropImage_OutputPath_List");
                int intExtra3 = intent.getIntExtra("CropImage_filterId", 0);
                boolean booleanExtra = intent.getBooleanExtra("isTakePhoto", false);
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_clear_sns_tmp_file, true) && stringArrayListExtra3 != null) {
                    kk3.c0.f290904a.x(stringArrayListExtra3);
                }
                o(stringArrayListExtra3, intExtra3, booleanExtra);
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                return true;
            }
            String stringExtra2 = (stringArrayListExtra2 == null || stringArrayListExtra2.size() <= 0) ? intent.getStringExtra("K_SEGMENTVIDEOPATH") : stringArrayListExtra2.get(0);
            String stringExtra3 = intent.getStringExtra("KSEGMENTVIDEOTHUMBPATH");
            mMActivity.getIntent().putExtra("key_extra_data", intent.getBundleExtra("key_extra_data"));
            mMActivity.getIntent().putExtra("Kis_from_sns_drafg_stg", false);
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3) || !com.tencent.mm.vfs.w6.k(stringExtra3)) {
                String str2 = com.tencent.mm.plugin.sns.model.l4.ma() + com.tencent.mm.vfs.w6.q(stringExtra2);
                fo.d dVar = new fo.d();
                try {
                    try {
                        dVar.setDataSource(stringExtra2);
                        je0.a aVar = new je0.a();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        aVar.c(0L);
                        ie0.a.d(dVar, aVar.b(), "com/tencent/mm/plugin/sns/ui/PicWidget", "onActivityResult", "(IILandroid/content/Intent;)Z", "Undefined", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;");
                        je0.c.f279565a.set(aVar);
                        long jLongValue = ((Long) aVar.a(0)).longValue();
                        je0.c.a();
                        frameAtTime = dVar.getFrameAtTime(jLongValue);
                        ie0.a.e(dVar, frameAtTime, "com/tencent/mm/plugin/sns/ui/PicWidget", "onActivityResult", "(IILandroid/content/Intent;)Z", "Undefined", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;");
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PicWidget", "savebitmap error %s", e16.getMessage());
                    }
                    if (frameAtTime == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PicWidget", "get bitmap error", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "getBitmap1 %d %d", Integer.valueOf(frameAtTime.getWidth()), Integer.valueOf(frameAtTime.getHeight()));
                        com.tencent.mm.sdk.platformtools.x.z0(frameAtTime, 80, Bitmap.CompressFormat.JPEG, str2, true);
                        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str2);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "getBitmap2 %d %d", Integer.valueOf(optionsJ0.outWidth), Integer.valueOf(optionsJ0.outHeight));
                        try {
                            dVar.release();
                        } catch (Exception unused) {
                        }
                        stringExtra3 = str2;
                    }
                } finally {
                    try {
                        dVar.release();
                    } catch (Exception unused2) {
                    }
                    SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "video path %s thumb path %s and %s %s ", stringExtra2, stringExtra3, Long.valueOf(com.tencent.mm.vfs.w6.l(stringExtra2)), Long.valueOf(com.tencent.mm.vfs.w6.l(stringExtra3)));
            String strQ = com.tencent.mm.vfs.w6.q(stringExtra2);
            if (mMActivity instanceof SnsUploadUI) {
                pw3.x0.B0(intent.getStringExtra("KSEGMENTMEDIAEDITID"));
                SnsUploadUI snsUploadUI = (SnsUploadUI) mMActivity;
                snsUploadUI.k7(stringExtra2, stringExtra3, strQ, null, false, false);
                snsUploadUI.e7(null);
            }
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return true;
        }
        if (intExtra == 11) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "onActivityResult REQUEST_CODE_MMSIGHT_CAPTURE", null);
            SightCaptureResult sightCaptureResult2 = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
            if (sightCaptureResult2 != null) {
                if (!sightCaptureResult2.f140004e) {
                    mMActivity.getIntent().putExtra("key_extra_data", intent.getBundleExtra("key_extra_data"));
                    ((SnsUploadUI) mMActivity).h7(sightCaptureResult2);
                    SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                    return true;
                }
                String str3 = sightCaptureResult2.f140012p;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_clear_sns_tmp_file, true)) {
                        kk3.c0.f290904a.v(str3);
                    }
                    o(Collections.singletonList(str3), 0, true);
                    SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.PicWidget");
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(com.tencent.mm.plugin.sns.model.h8 r26) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.o7.p(com.tencent.mm.plugin.sns.model.h8):void");
    }

    public void q() {
        SnsMethodCalculate.markStartTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.PicWidget");
        int iC = this.f160086g.c();
        int i16 = this.f160104y;
        int i17 = i16 - iC;
        if (i17 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PicWidget", "has select the max image count", null);
            SnsMethodCalculate.markEndTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return;
        }
        SightParams sightParams = new SightParams(2, 0);
        String strK = s63.d.k(aw0.m2.fa().da());
        String strM = s63.d.m(strK);
        com.tencent.mm.plugin.sns.statistics.k kVar = com.tencent.mm.plugin.sns.statistics.k.f155107a;
        VideoTransPara videoTransPara = sightParams.f140016f;
        RecordConfigProvider recordConfigProviderB = kVar.b(strK, strM, videoTransPara, videoTransPara.f66757h * 1000, 49);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_ignore_remux_without_edit, false)) {
            recordConfigProviderB.f146455d = 2;
        }
        VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
        videoCaptureReportInfo.f146476d = 7;
        recordConfigProviderB.I = videoCaptureReportInfo;
        long jC = nt0.kc.c();
        if (i17 < i16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 1, 2, pw3.x0.l(), Long.valueOf(jC));
            recordConfigProviderB.f146468t = Boolean.FALSE;
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 1, 2, pw3.x0.l(), Long.valueOf(jC));
        }
        e80.w0 w0Var = (e80.w0) bv4.n0.c(e80.w0.class);
        ((d80.d2) w0Var).aa(this.f159994d, recordConfigProviderB, new t7(this));
        v(1);
        SnsMethodCalculate.markEndTimeMs("doCaptureMMSight", "com.tencent.mm.plugin.sns.ui.PicWidget");
    }

    public final mw5 r(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsMediaEcsInfo", "com.tencent.mm.plugin.sns.ui.PicWidget");
        Map map = this.E;
        if (map != null) {
            mw5 mw5Var = (mw5) ((HashMap) map).get(str);
            SnsMethodCalculate.markEndTimeMs("getSnsMediaEcsInfo", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return mw5Var;
        }
        mw5 mw5Var2 = this.D;
        SnsMethodCalculate.markEndTimeMs("getSnsMediaEcsInfo", "com.tencent.mm.plugin.sns.ui.PicWidget");
        return mw5Var2;
    }

    public View s(View view, View view2, DynamicGridView dynamicGridView, View view3, View view4) {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.PicWidget");
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.PicWidget");
        return null;
    }

    public void t(com.tencent.mm.plugin.sns.model.h8 h8Var) {
        SnsMethodCalculate.markStartTimeMs("onPrepareCommitPack", "com.tencent.mm.plugin.sns.ui.PicWidget");
        SnsMethodCalculate.markEndTimeMs("onPrepareCommitPack", "com.tencent.mm.plugin.sns.ui.PicWidget");
    }

    public final void u() {
        SnsMethodCalculate.markStartTimeMs("openGallery", "com.tencent.mm.plugin.sns.ui.PicWidget");
        int iC = this.f160086g.c();
        int i16 = this.f160104y;
        int iSa = i16 - iC;
        if (iSa <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PicWidget", "has select the max image count", null);
            SnsMethodCalculate.markEndTimeMs("openGallery", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return;
        }
        String strE = com.tencent.mm.sdk.platformtools.a3.e();
        MMActivity mMActivity = this.f159994d;
        String string = mMActivity.getSharedPreferences(strE, 0).getString("gallery", "1");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 2, 2, pw3.x0.l(), Long.valueOf(nt0.kc.c()));
        if (string.equalsIgnoreCase("0")) {
            com.tencent.mm.pluginsdk.ui.tools.g7.c(mMActivity, 2, 1, 0, 1, false, null);
        } else if (iSa < i16) {
            Intent intent = new Intent();
            intent.putExtra("key_can_select_video_and_pic", true);
            com.tencent.mm.pluginsdk.ui.tools.g7.c(this.f159994d, 9, iSa, 4, 1, SnsTimeLineUI.x7(), intent);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("key_edit_video_max_time_length", mu0.r.Ka().Ra().f66757h);
            intent2.putExtra("key_can_select_video_and_pic", !(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_TOP_STORY_VLOG_ENABLE_INT, 0) == 1 || ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_enable_vlog, false)));
            ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
            boolean zH = ps0.o.f330478a.h();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "enableSnsTemplate:%b", Boolean.valueOf(zH));
            if (zH) {
                intent2.putExtra("key_sns_publish_template", true);
                iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_publish_template_media_num, 20);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishTemplateMediaNum: " + iSa, null);
            }
            intent2.putExtra("key_can_select_video_and_pic", false);
            com.tencent.mm.pluginsdk.ui.tools.g7.c(this.f159994d, 9, iSa, 4, 3, SnsTimeLineUI.x7(), intent2);
        }
        v(2);
        SnsMethodCalculate.markEndTimeMs("openGallery", "com.tencent.mm.plugin.sns.ui.PicWidget");
    }

    public final void v(int i16) {
        SnsMethodCalculate.markStartTimeMs("rptPostImageInfo", "com.tencent.mm.plugin.sns.ui.PicWidget");
        SnsBeforePostImageInfoStruct snsBeforePostImageInfoStruct = new SnsBeforePostImageInfoStruct();
        snsBeforePostImageInfoStruct.f57546f = snsBeforePostImageInfoStruct.i();
        snsBeforePostImageInfoStruct.f57544d = i16;
        snsBeforePostImageInfoStruct.f57545e = snsBeforePostImageInfoStruct.b("SessionId", this.f160095p, true);
        snsBeforePostImageInfoStruct.k();
        SnsMethodCalculate.markEndTimeMs("rptPostImageInfo", "com.tencent.mm.plugin.sns.ui.PicWidget");
    }

    public final boolean w(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("tryGetLatLongListFromExtra", "com.tencent.mm.plugin.sns.ui.PicWidget");
        if (bundle == null) {
            SnsMethodCalculate.markEndTimeMs("tryGetLatLongListFromExtra", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return false;
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("sns_media_latlong_list");
        if (stringArrayList == null) {
            SnsMethodCalculate.markEndTimeMs("tryGetLatLongListFromExtra", "com.tencent.mm.plugin.sns.ui.PicWidget");
            return false;
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            String[] strArrSplit = it.next().split("\n");
            if (3 != strArrSplit.length) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PicWidget", "invalid params", null);
                SnsMethodCalculate.markEndTimeMs("tryGetLatLongListFromExtra", "com.tencent.mm.plugin.sns.ui.PicWidget");
                return true;
            }
            try {
                ((HashMap) this.f160089j).put(strArrSplit[0].trim(), new eo.n(com.tencent.mm.sdk.platformtools.x8.F(strArrSplit[1], 0.0d), com.tencent.mm.sdk.platformtools.x8.F(strArrSplit[2], 0.0d), 0.0d));
            } catch (NumberFormatException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PicWidget", e16.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("tryGetLatLongListFromExtra", "com.tencent.mm.plugin.sns.ui.PicWidget");
        return true;
    }
}
