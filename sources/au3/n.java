package au3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import bv4.n0;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.finder.service.t1;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.model.k4;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Collections;
import mt3.a1;
import pp2.i5;
import pw3.l0;
import pw3.x0;
import vr.v1;
import yy0.o1;

/* loaded from: classes4.dex */
public class n {

    /* renamed from: a */
    public int f9333a;

    /* renamed from: b */
    public final int f9334b;

    /* renamed from: c */
    public int f9335c;

    /* renamed from: d */
    public SnsInfo f9336d;

    /* renamed from: e */
    public final Context f9337e;

    /* renamed from: f */
    public k4 f9338f;

    /* renamed from: h */
    public AdClickActionInfo f9340h;

    /* renamed from: i */
    public final a1 f9341i;

    /* renamed from: j */
    public k f9342j;

    /* renamed from: k */
    public x f9343k;

    /* renamed from: l */
    public l f9344l;

    /* renamed from: s */
    public qu3.d f9351s;

    /* renamed from: t */
    public m f9352t;

    /* renamed from: g */
    public boolean f9339g = false;

    /* renamed from: m */
    public int f9345m = 0;

    /* renamed from: n */
    public boolean f9346n = true;

    /* renamed from: o */
    public zt3.d f9347o = null;

    /* renamed from: p */
    public hw3.f f9348p = null;

    /* renamed from: q */
    public int f9349q = Integer.MAX_VALUE;

    /* renamed from: r */
    public final k f9350r = new d(this);

    public n(Context context, int i16, a1 a1Var, k kVar, l lVar) {
        this.f9337e = context;
        this.f9334b = i16;
        this.f9341i = a1Var;
        this.f9342j = kVar;
        this.f9344l = lVar;
    }

    public static /* synthetic */ AdClickActionInfo a(n nVar) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        AdClickActionInfo adClickActionInfo = nVar.f9340h;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        return adClickActionInfo;
    }

    public static /* synthetic */ SnsInfo b(n nVar) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        SnsInfo snsInfo = nVar.f9336d;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        return snsInfo;
    }

    public static int f(SnsInfo snsInfo, AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("getIndirectClickAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        int i16 = 0;
        if (adClickActionInfo == null) {
            m2.e("AdClickActionHandler", "getIndirectClickAction, clickInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("getIndirectClickAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            return 0;
        }
        switch (adClickActionInfo.A0) {
            case 0:
                if (adClickActionInfo.f152825d == 1) {
                    i16 = 59;
                    break;
                }
                break;
            case 1:
                i16 = 11;
                break;
            case 3:
            case 20:
            case 25:
                i16 = 21;
                break;
            case 4:
                i16 = 31;
                break;
            case 5:
                if (adClickActionInfo.f152825d != 1) {
                    i16 = 32;
                    break;
                } else {
                    i16 = 61;
                    break;
                }
            case 6:
                i16 = 33;
                break;
            case 8:
                i16 = 42;
                break;
            case 10:
                if (!mt3.x.i(mt3.x.g(adClickActionInfo, snsInfo == null ? "" : x0.t0(snsInfo.field_snsId)))) {
                    i16 = 44;
                    break;
                } else {
                    i16 = 68;
                    break;
                }
            case 11:
                i16 = 46;
                break;
            case 12:
                i16 = 37;
                break;
            case 14:
                i16 = 41;
                break;
            case 16:
                i16 = 50;
                break;
            case 17:
                i16 = 51;
                break;
            case 18:
                i16 = 52;
                break;
            case 19:
                i16 = 39;
                break;
            case 21:
                i16 = 53;
                break;
            case 22:
                if (adClickActionInfo.f152825d != 1) {
                    i16 = 54;
                    break;
                } else {
                    i16 = 58;
                    break;
                }
            case 23:
                i16 = 56;
                break;
            case 24:
                i16 = 57;
                break;
            case 26:
                i16 = 60;
                break;
            case 27:
                i16 = 65;
                break;
        }
        m2.j("AdClickActionHandler", "getIndirectClickAction, originClickType=" + adClickActionInfo.A0 + ", clickAction=" + i16 + ", jumpStyle=" + adClickActionInfo.f152825d, null);
        SnsMethodCalculate.markEndTimeMs("getIndirectClickAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        return i16;
    }

    public static int g(int i16) {
        SnsMethodCalculate.markStartTimeMs("getNativeLandingPageSource", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        int i17 = 2;
        if (i16 == 2) {
            i17 = 16;
        } else if (i16 != 1) {
            i17 = 1;
        }
        SnsMethodCalculate.markEndTimeMs("getNativeLandingPageSource", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        return i17;
    }

    public static void q(Activity activity, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("jumpCardDetail", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        m2.j("AdClickActionHandler", "jumpCardDetail, cardTpId=" + str + ", cardExt=" + str2, null);
        Intent intent = new Intent();
        intent.putExtra("key_card_id", str);
        intent.putExtra("key_card_ext", str2);
        intent.putExtra("key_from_scene", 21);
        intent.putExtra("key_stastic_scene", 15);
        oq4.l.j(activity, "card", ".ui.CardDetailUI", intent, null);
        SnsMethodCalculate.markEndTimeMs("jumpCardDetail", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
    }

    public static boolean s(SnsInfo snsInfo, SnsAdClick snsAdClick, int i16, Context context) {
        SnsMethodCalculate.markStartTimeMs("jumpUpdateWebUI", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        try {
            String adInfoLink = snsInfo.getAdInfoLink();
            if (TextUtils.isEmpty(adInfoLink)) {
                adInfoLink = snsInfo.getAdLink();
            }
            if (TextUtils.isEmpty(adInfoLink)) {
                m2.e("AdClickActionHandler", "jumpUpdateWebUI both url is empty", null);
                SnsMethodCalculate.markEndTimeMs("jumpUpdateWebUI", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
                return false;
            }
            t(adInfoLink, snsInfo, snsAdClick, i16, context);
            SnsMethodCalculate.markEndTimeMs("jumpUpdateWebUI", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            return true;
        } catch (Throwable th6) {
            m2.e("AdClickActionHandler", "jumpUpdateWebUI, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("jumpUpdateWebUI", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            return false;
        }
    }

    public static void t(String str, SnsInfo snsInfo, SnsAdClick snsAdClick, int i16, Context context) {
        ADInfo adInfo;
        SnsMethodCalculate.markStartTimeMs("jumpWebUI", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        m2.j("AdClickActionHandler", "jumpWebUI, url=" + str + ", source=" + i16 + ", snsInfo=" + snsInfo, null);
        if (TextUtils.isEmpty(str) || snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("jumpWebUI", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            return;
        }
        Intent intent = new Intent();
        boolean z16 = o1.f440474x ? false : snsInfo.getAdXml().webrightBar == 0;
        if (snsInfo.isAd() && (adInfo = snsInfo.getAdInfo(i16)) != null) {
            intent.putExtra("KsnsViewId", adInfo.viewId);
            str = hr3.a.e(x0.b(str, adInfo.uxInfo));
            x0.c(intent, adInfo.uxInfo);
        }
        intent.putExtra("KRightBtn", z16);
        Bundle bundle = new Bundle();
        if (snsAdClick != null) {
            bundle.putParcelable("KSnsAdTag", snsAdClick);
        }
        bundle.putString("key_snsad_statextstr", snsInfo.getTimeLine().statExtStr);
        intent.putExtra("jsapiargs", bundle);
        intent.putExtra("rawUrl", str);
        intent.putExtra("useJs", true);
        intent.putExtra("srcUsername", snsInfo.field_userName);
        intent.putExtra("stastic_scene", 15);
        intent.putExtra("KPublisherId", "sns_" + x0.t0(snsInfo.field_snsId));
        intent.putExtra("pre_username", snsInfo.field_userName);
        intent.putExtra("prePublishId", "sns_" + x0.t0(snsInfo.field_snsId));
        intent.putExtra("preUsername", snsInfo.field_userName);
        if (i16 == 0) {
            x0.a(intent, 81);
        } else {
            x0.a(intent, 82);
        }
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.z(intent, context);
        SnsMethodCalculate.markEndTimeMs("jumpWebUI", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
    }

    public int c(int i16) {
        SnsAdClick snsAdClick;
        SnsMethodCalculate.markStartTimeMs("convertSceneToClickPos", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        int i17 = 26;
        if (i16 != 1) {
            if (i16 == 2) {
                i17 = 33;
            } else if (i16 == 3) {
                i17 = 34;
            } else if (i16 == 4) {
                i17 = 35;
            } else if (i16 == 5) {
                i17 = 1001;
            } else if (i16 == 6) {
                i17 = 1002;
            } else if (i16 == 7 || i16 == 8) {
                i17 = 21;
            } else if (i16 == 9) {
                i17 = 37;
            } else if (i16 == 10) {
                i17 = 3;
            } else if (i16 == 11) {
                i17 = 39;
            } else if (i16 == 12) {
                i17 = 40;
            } else if (i16 == 14 || i16 == 13) {
                i17 = 22;
            } else if (i16 == 15) {
                i17 = 44;
            } else if (i16 == 16) {
                i17 = 25;
            } else if (i16 == 17) {
                i17 = 28;
            } else if (i16 == 19) {
                i17 = 45;
            } else if (i16 == 27) {
                i17 = 56;
            } else if (i16 == 18) {
                i17 = 46;
            } else if (i16 == 20) {
                i17 = 47;
            } else if (i16 == 21) {
                i17 = 48;
            } else if (i16 == 22) {
                i17 = 49;
            } else if (i16 == 23) {
                i17 = 50;
            } else if (i16 == 24) {
                i17 = 53;
            } else if (i16 == 25) {
                i17 = 54;
            } else if (i16 == 26) {
                i17 = 55;
            } else if (i16 == 28) {
                i17 = 57;
            } else if (i16 == 29) {
                zt3.d dVar = this.f9347o;
                i17 = (dVar == null || (snsAdClick = (SnsAdClick) dVar.a("ext_sns_ad_click", null)) == null) ? 1 : snsAdClick.f67323g;
            } else if (i16 == 30) {
                i17 = 58;
            } else if (i16 == 31) {
                i17 = 59;
            } else if (i16 == 32) {
                i17 = 60;
            }
        }
        m2.j("AdClickActionHandler", "convertSceneToClickPos, scene=" + i16 + ", clickPos=" + i17, null);
        SnsMethodCalculate.markEndTimeMs("convertSceneToClickPos", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        return i17;
    }

    public final void d(Intent intent, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("createContinuePlayIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        a1 a1Var = this.f9341i;
        if (a1Var == null || intent == null || snsInfo == null) {
            m2.e("AdClickActionHandler", "snsAdStatistic or intent or info is null", null);
            SnsMethodCalculate.markEndTimeMs("createContinuePlayIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            return;
        }
        if (pp.p(snsInfo) != 9 && pp.p(snsInfo) != 19) {
            m2.j("AdClickActionHandler", "viewType is not TYPE_SIGHT and is not TYPE_AD_SIGHT", null);
        } else if (snsInfo.getAdXml().adVideoContinuePlay) {
            long jI = a1Var.i(snsInfo.field_snsId);
            m2.j("AdClickActionHandler", "snsId = " + snsInfo.field_snsId + ", adSightVideoSeekTime = " + jI, null);
            intent.putExtra("sns_landing_page_sight_video_seek_time", jI);
        }
        SnsMethodCalculate.markEndTimeMs("createContinuePlayIntent", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("determineShouldCanvasOpenVoice", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        if (this.f9345m != 0) {
            SnsMethodCalculate.markEndTimeMs("determineShouldCanvasOpenVoice", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            return;
        }
        if (this.f9336d.getAdXml().isSlideFullCard() || this.f9336d.getAdXml().isLookbookCardAd() || l0.R(this.f9336d)) {
            this.f9345m = 1;
        } else {
            this.f9345m = 2;
        }
        SnsMethodCalculate.markEndTimeMs("determineShouldCanvasOpenVoice", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.content.Intent h(com.tencent.mm.plugin.sns.storage.SnsInfo r22, android.app.Activity r23, int r24, android.view.View r25, int r26) {
        /*
            Method dump skipped, instructions count: 825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: au3.n.h(com.tencent.mm.plugin.sns.storage.SnsInfo, android.app.Activity, int, android.view.View, int):android.content.Intent");
    }

    public final int i() {
        SnsMethodCalculate.markStartTimeMs("getOpenAppOrigin", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        int i16 = this.f9333a;
        if (i16 == 1) {
            SnsMethodCalculate.markEndTimeMs("getOpenAppOrigin", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            return 0;
        }
        if (i16 == 2) {
            SnsMethodCalculate.markEndTimeMs("getOpenAppOrigin", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            return 3;
        }
        SnsMethodCalculate.markEndTimeMs("getOpenAppOrigin", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001c A[Catch: all -> 0x00a4, TryCatch #0 {all -> 0x00a4, blocks: (B:32:0x000b, B:34:0x0011, B:35:0x001c, B:37:0x0050, B:39:0x0054, B:42:0x005d, B:44:0x0089, B:48:0x009c, B:45:0x0091, B:47:0x0095, B:49:0x00a0), top: B:55:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(com.tencent.mm.storage.h7 r16, com.tencent.mm.storage.d3 r17, com.tencent.mm.modelsns.SnsAdClick r18) {
        /*
            r15 = this;
            r1 = r15
            java.lang.String r2 = "handleAddBrand"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            if (r17 == 0) goto L1c
            boolean r0 = r17.u2()     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L1c
            android.content.Context r0 = r1.f9337e     // Catch: java.lang.Throwable -> La4
            com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo r5 = r1.f9340h     // Catch: java.lang.Throwable -> La4
            java.lang.String r5 = r5.M     // Catch: java.lang.Throwable -> La4
            hw3.f.f(r0, r5)     // Catch: java.lang.Throwable -> La4
            goto Lae
        L1c:
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE     // Catch: java.lang.Throwable -> La4
            r5 = 1612(0x64c, float:2.259E-42)
            r6 = 167(0xa7, float:2.34E-43)
            r0.y(r5, r6)     // Catch: java.lang.Throwable -> La4
            hw3.f r5 = new hw3.f     // Catch: java.lang.Throwable -> La4
            r5.<init>()     // Catch: java.lang.Throwable -> La4
            r1.f9348p = r5     // Catch: java.lang.Throwable -> La4
            android.content.Context r6 = r1.f9337e     // Catch: java.lang.Throwable -> La4
            com.tencent.mm.plugin.sns.storage.SnsInfo r7 = r1.f9336d     // Catch: java.lang.Throwable -> La4
            com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo r8 = r1.f9340h     // Catch: java.lang.Throwable -> La4
            int r9 = r1.f9334b     // Catch: java.lang.Throwable -> La4
            au3.k r12 = r1.f9350r     // Catch: java.lang.Throwable -> La4
            r10 = r16
            r11 = r17
            r5.g(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> La4
            hw3.f r0 = r1.f9348p     // Catch: java.lang.Throwable -> La4
            int r5 = r1.f9334b     // Catch: java.lang.Throwable -> La4
            r0.getClass()     // Catch: java.lang.Throwable -> La4
            java.lang.String r6 = "sendAddBrandFromTimeline"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.controller.HalfScreenAddBrandController"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)     // Catch: java.lang.Throwable -> La4
            android.content.Context r8 = r0.f265465c     // Catch: java.lang.Throwable -> La4
            if (r8 == 0) goto La0
            pw3.j r8 = r0.f265469g     // Catch: java.lang.Throwable -> La4
            if (r8 == 0) goto La0
            java.lang.String r8 = r8.f331498a     // Catch: java.lang.Throwable -> La4
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r8)     // Catch: java.lang.Throwable -> La4
            if (r8 == 0) goto L5d
            goto La0
        L5d:
            android.content.Context r9 = r0.f265465c     // Catch: java.lang.Throwable -> La4
            r8 = 2131756318(0x7f10051e, float:1.914354E38)
            java.lang.String r10 = r9.getString(r8)     // Catch: java.lang.Throwable -> La4
            android.content.Context r8 = r0.f265465c     // Catch: java.lang.Throwable -> La4
            r11 = 2131776754(0x7f1054f2, float:1.918499E38)
            java.lang.String r11 = r8.getString(r11)     // Catch: java.lang.Throwable -> La4
            r12 = 1
            r13 = 1
            r14 = 0
            com.tencent.mm.ui.widget.dialog.r3 r8 = tw4.e1.P(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> La4
            r0.f265468f = r8     // Catch: java.lang.Throwable -> La4
            pw3.j r8 = r0.f265469g     // Catch: java.lang.Throwable -> La4
            java.lang.String r8 = r8.f331498a     // Catch: java.lang.Throwable -> La4
            hw3.c r9 = new hw3.c     // Catch: java.lang.Throwable -> La4
            r9.<init>(r0, r5, r4)     // Catch: java.lang.Throwable -> La4
            com.tencent.mm.modelbase.n1 r0 = com.tencent.mm.plugin.sns.model.y.a(r8, r9, r5)     // Catch: java.lang.Throwable -> La4
            boolean r5 = r0 instanceof o60.s     // Catch: java.lang.Throwable -> La4
            if (r5 == 0) goto L91
            com.tencent.mm.modelbase.s1 r5 = rg0.j1.d()     // Catch: java.lang.Throwable -> La4
            r5.g(r0)     // Catch: java.lang.Throwable -> La4
            goto L9c
        L91:
            boolean r5 = r0 instanceof gr.l     // Catch: java.lang.Throwable -> La4
            if (r5 == 0) goto L9c
            com.tencent.mm.modelbase.s1 r5 = rg0.j1.d()     // Catch: java.lang.Throwable -> La4
            r5.g(r0)     // Catch: java.lang.Throwable -> La4
        L9c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)     // Catch: java.lang.Throwable -> La4
            goto Lae
        La0:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)     // Catch: java.lang.Throwable -> La4
            goto Lae
        La4:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            java.lang.String r5 = "AdClickActionHandler"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r0, r4)
        Lae:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: au3.n.j(com.tencent.mm.storage.h7, com.tencent.mm.storage.d3, com.tencent.mm.modelsns.SnsAdClick):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:450:0x00e0. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:713:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x0906 A[PHI: r1 r2 r3 r13 r35 r36 r37 r38
  0x0906: PHI (r1v151 android.content.Context) = 
  (r1v142 android.content.Context)
  (r1v152 android.content.Context)
  (r1v152 android.content.Context)
  (r1v152 android.content.Context)
  (r1v152 android.content.Context)
 binds: [B:699:0x0827, B:720:0x0881, B:722:0x0885, B:724:0x0889, B:726:0x0893] A[DONT_GENERATE, DONT_INLINE]
  0x0906: PHI (r2v98 java.lang.String) = 
  (r2v90 java.lang.String)
  (r2v99 java.lang.String)
  (r2v99 java.lang.String)
  (r2v99 java.lang.String)
  (r2v99 java.lang.String)
 binds: [B:699:0x0827, B:720:0x0881, B:722:0x0885, B:724:0x0889, B:726:0x0893] A[DONT_GENERATE, DONT_INLINE]
  0x0906: PHI (r3v94 com.tencent.mm.modelsns.SnsAdClick) = 
  (r3v87 com.tencent.mm.modelsns.SnsAdClick)
  (r3v95 com.tencent.mm.modelsns.SnsAdClick)
  (r3v95 com.tencent.mm.modelsns.SnsAdClick)
  (r3v95 com.tencent.mm.modelsns.SnsAdClick)
  (r3v95 com.tencent.mm.modelsns.SnsAdClick)
 binds: [B:699:0x0827, B:720:0x0881, B:722:0x0885, B:724:0x0889, B:726:0x0893] A[DONT_GENERATE, DONT_INLINE]
  0x0906: PHI (r13v49 ??) = (r13v45 ??), (r13v51 ??), (r13v51 ??), (r13v51 ??), (r13v51 ??) binds: [B:699:0x0827, B:720:0x0881, B:722:0x0885, B:724:0x0889, B:726:0x0893] A[DONT_GENERATE, DONT_INLINE]
  0x0906: PHI (r35v62 java.lang.String) = 
  (r35v56 java.lang.String)
  (r35v63 java.lang.String)
  (r35v63 java.lang.String)
  (r35v63 java.lang.String)
  (r35v63 java.lang.String)
 binds: [B:699:0x0827, B:720:0x0881, B:722:0x0885, B:724:0x0889, B:726:0x0893] A[DONT_GENERATE, DONT_INLINE]
  0x0906: PHI (r36v55 java.lang.String) = 
  (r36v49 java.lang.String)
  (r36v56 java.lang.String)
  (r36v56 java.lang.String)
  (r36v56 java.lang.String)
  (r36v56 java.lang.String)
 binds: [B:699:0x0827, B:720:0x0881, B:722:0x0885, B:724:0x0889, B:726:0x0893] A[DONT_GENERATE, DONT_INLINE]
  0x0906: PHI (r37v51 java.lang.String) = 
  (r37v45 java.lang.String)
  (r37v52 java.lang.String)
  (r37v52 java.lang.String)
  (r37v52 java.lang.String)
  (r37v52 java.lang.String)
 binds: [B:699:0x0827, B:720:0x0881, B:722:0x0885, B:724:0x0889, B:726:0x0893] A[DONT_GENERATE, DONT_INLINE]
  0x0906: PHI (r38v12 java.lang.String) = 
  (r38v8 java.lang.String)
  (r38v13 java.lang.String)
  (r38v13 java.lang.String)
  (r38v13 java.lang.String)
  (r38v13 java.lang.String)
 binds: [B:699:0x0827, B:720:0x0881, B:722:0x0885, B:724:0x0889, B:726:0x0893] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:778:0x0958 A[Catch: Exception -> 0x0999, TryCatch #20 {Exception -> 0x0999, blocks: (B:778:0x0958, B:780:0x095c, B:782:0x0961, B:783:0x098a, B:784:0x098d, B:786:0x0991, B:776:0x0941), top: B:835:0x0941 }] */
    /* JADX WARN: Removed duplicated region for block: B:786:0x0991 A[Catch: Exception -> 0x0999, TRY_LEAVE, TryCatch #20 {Exception -> 0x0999, blocks: (B:778:0x0958, B:780:0x095c, B:782:0x0961, B:783:0x098a, B:784:0x098d, B:786:0x0991, B:776:0x0941), top: B:835:0x0941 }] */
    /* JADX WARN: Removed duplicated region for block: B:823:0x08d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.tencent.mm.plugin.report.service.g0] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v24, types: [com.tencent.mm.modelsns.SnsAdClick] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v48, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v50 */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v56, types: [au3.a] */
    /* JADX WARN: Type inference failed for: r13v58 */
    /* JADX WARN: Type inference failed for: r13v59 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v60 */
    /* JADX WARN: Type inference failed for: r13v62 */
    /* JADX WARN: Type inference failed for: r13v65 */
    /* JADX WARN: Type inference failed for: r13v66 */
    /* JADX WARN: Type inference failed for: r13v67 */
    /* JADX WARN: Type inference failed for: r13v68 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v1, types: [com.tencent.mm.modelsns.SnsAdClick, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r1v104, types: [com.tencent.mm.plugin.sns.storage.SnsInfo] */
    /* JADX WARN: Type inference failed for: r1v125, types: [bu3.l] */
    /* JADX WARN: Type inference failed for: r1v29, types: [com.tencent.mm.plugin.sns.storage.SnsInfo] */
    /* JADX WARN: Type inference failed for: r1v61, types: [iu3.g] */
    /* JADX WARN: Type inference failed for: r1v70, types: [com.tencent.mm.plugin.sns.storage.SnsInfo] */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v112 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v114 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v44, types: [com.tencent.mm.plugin.sns.storage.SnsInfo] */
    /* JADX WARN: Type inference failed for: r2v61, types: [com.tencent.mm.modelsns.SnsAdClick] */
    /* JADX WARN: Type inference failed for: r2v62, types: [com.tencent.mm.modelsns.SnsAdClick] */
    /* JADX WARN: Type inference failed for: r2v63, types: [com.tencent.mm.modelsns.SnsAdClick] */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v70, types: [com.tencent.mm.modelsns.SnsAdClick] */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77, types: [com.tencent.mm.modelsns.SnsAdClick] */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r40v0, types: [au3.n] */
    /* JADX WARN: Type inference failed for: r4v101 */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v110 */
    /* JADX WARN: Type inference failed for: r4v111 */
    /* JADX WARN: Type inference failed for: r4v112 */
    /* JADX WARN: Type inference failed for: r4v115 */
    /* JADX WARN: Type inference failed for: r4v116 */
    /* JADX WARN: Type inference failed for: r4v117 */
    /* JADX WARN: Type inference failed for: r4v118 */
    /* JADX WARN: Type inference failed for: r4v119 */
    /* JADX WARN: Type inference failed for: r4v120 */
    /* JADX WARN: Type inference failed for: r4v121 */
    /* JADX WARN: Type inference failed for: r4v122 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v130 */
    /* JADX WARN: Type inference failed for: r4v131 */
    /* JADX WARN: Type inference failed for: r4v132 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v53, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v54, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v85 */
    /* JADX WARN: Type inference failed for: r4v87 */
    /* JADX WARN: Type inference failed for: r4v94, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v50, types: [com.tencent.mm.plugin.sns.storage.SnsInfo] */
    /* JADX WARN: Type inference failed for: r6v58, types: [com.tencent.mm.plugin.sns.storage.SnsInfo] */
    /* JADX WARN: Type inference failed for: r6v61, types: [zt3.d] */
    /* JADX WARN: Type inference failed for: r7v34, types: [zt3.c] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v19, types: [pr3.p] */
    /* JADX WARN: Type inference failed for: r9v3, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(android.view.View r41) {
        /*
            Method dump skipped, instructions count: 2576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: au3.n.k(android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:439:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x07ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int l(android.view.View r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, com.tencent.mm.modelsns.SnsAdClick r47, int r48) {
        /*
            Method dump skipped, instructions count: 2481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: au3.n.l(android.view.View, java.lang.String, java.lang.String, java.lang.String, com.tencent.mm.modelsns.SnsAdClick, int):int");
    }

    public void m(SnsAdClick snsAdClick) {
        SnsMethodCalculate.markStartTimeMs("handleQuickAddFinder", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        m2.j("AdClickActionHandler", "onClick handleQuickAddFinder", null);
        ((t1) ((i5) n0.c(i5.class))).ya(this.f9340h.finderUsername, new i(this, snsAdClick), 4);
        SnsMethodCalculate.markEndTimeMs("handleQuickAddFinder", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
    }

    public void n(c cVar) {
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        cVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        SnsMethodCalculate.markEndTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        this.f9340h = cVar.f9309a;
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        this.f9336d = cVar.f9310b;
        AdClickActionInfo adClickActionInfo = this.f9340h;
        if (adClickActionInfo != null) {
            this.f9333a = adClickActionInfo.f152819a;
        }
        SnsMethodCalculate.markStartTimeMs("getSubClickPos", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        SnsMethodCalculate.markEndTimeMs("getSubClickPos", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        this.f9335c = cVar.f9311c;
        SnsMethodCalculate.markStartTimeMs("getSnsContext", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        SnsMethodCalculate.markEndTimeMs("getSnsContext", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        this.f9338f = cVar.f9312d;
        SnsMethodCalculate.markStartTimeMs("getForceUseNormalAnim", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        SnsMethodCalculate.markEndTimeMs("getForceUseNormalAnim", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        this.f9339g = cVar.f9313e;
        SnsMethodCalculate.markStartTimeMs("getNativeSightType", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        SnsMethodCalculate.markEndTimeMs("getNativeSightType", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        this.f9345m = cVar.f9314f;
        SnsMethodCalculate.markStartTimeMs("getUseExternalClickType", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        SnsMethodCalculate.markEndTimeMs("getUseExternalClickType", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        this.f9346n = cVar.f9315g;
        SnsMethodCalculate.markStartTimeMs("getExt", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        SnsMethodCalculate.markEndTimeMs("getExt", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdActionClickContext");
        this.f9347o = cVar.f9316h;
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
    }

    public void o(AdClickActionInfo adClickActionInfo, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        n(new c(adClickActionInfo, snsInfo));
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
    }

    public void p(AdClickActionInfo adClickActionInfo, SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        n(new c(adClickActionInfo, snsInfo, i16, null));
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
    }

    public void r(SnsInfo snsInfo, Activity activity, int i16, View view, SnsAdClick snsAdClick, int i17) {
        String str;
        String str2;
        l lVar;
        m mVar;
        SnsMethodCalculate.markStartTimeMs("jumpNativeLandingPageUI", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        StringBuilder sb6 = new StringBuilder("jumpNativeLandingPageUI, snsId=");
        sb6.append(snsInfo == null ? 0L : snsInfo.field_snsId);
        m2.j("AdClickActionHandler", sb6.toString(), null);
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("jumpNativeLandingPageUI", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            return;
        }
        Intent intentH = h(snsInfo, activity, i16, view, i17);
        if (intentH != null) {
            boolean z16 = snsInfo.getAdXml().forbiddenCustomAnimation;
            if (this.f9343k == null && (mVar = this.f9352t) != null) {
                this.f9343k = mVar.a();
            }
            x xVar = this.f9343k;
            if (!((xVar == null || xVar.i() == null) ? false : this.f9343k.i().V(this.f9343k, z16)) && (lVar = this.f9344l) != null) {
                lVar.a();
            }
            if (this.f9349q == 2 && this.f9333a == 1) {
                intentH.putExtra("sns_landing_pages_auto_download_for_action_btn", true);
            }
            x.f(intentH, this.f9343k, z16);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentH);
            Collections.reverse(arrayList);
            str = "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler";
            str2 = "jumpNativeLandingPageUI";
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/clicker/actionbutton/AdClickActionHandler", "jumpNativeLandingPageUI", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Landroid/app/Activity;ILandroid/view/View;Lcom/tencent/mm/modelsns/SnsAdClick;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/sns/ad/timeline/clicker/actionbutton/AdClickActionHandler", "jumpNativeLandingPageUI", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Landroid/app/Activity;ILandroid/view/View;Lcom/tencent/mm/modelsns/SnsAdClick;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            x xVar2 = this.f9343k;
            if (xVar2 == null || xVar2.l() == 0) {
                int i18 = this.f9333a;
                if (i18 == 10) {
                    SnsMethodCalculate.markEndTimeMs(str2, str);
                    return;
                }
                if (i18 == 7 || i18 == 8 || i18 == 13 || i18 == 14) {
                    if (!z16) {
                        activity.overridePendingTransition(0, 0);
                    }
                } else if (i18 != 18 && i18 != 22) {
                    activity.overridePendingTransition(0, 0);
                }
            } else if (!z16 && x.g(this.f9343k)) {
                activity.overridePendingTransition(0, 0);
            }
        } else {
            str = "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler";
            str2 = "jumpNativeLandingPageUI";
            s(this.f9336d, snsAdClick, this.f9334b, this.f9337e);
        }
        SnsMethodCalculate.markEndTimeMs(str2, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(android.view.View r48, com.tencent.mm.modelsns.SnsAdClick r49) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: au3.n.u(android.view.View, com.tencent.mm.modelsns.SnsAdClick):void");
    }

    public final void v(Context context, AdClickActionInfo adClickActionInfo, SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("sendSubscribeInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        x3.h(new f(this, context, adClickActionInfo, snsInfo, i16));
        SnsMethodCalculate.markEndTimeMs("sendSubscribeInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
    }

    public void w(k kVar) {
        SnsMethodCalculate.markStartTimeMs("setAdClickActionStateChangeListener", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        this.f9342j = kVar;
        SnsMethodCalculate.markEndTimeMs("setAdClickActionStateChangeListener", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
    }

    public void x(x xVar) {
        SnsMethodCalculate.markStartTimeMs("setAdLandingPageJumpAnimInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        this.f9343k = xVar;
        SnsMethodCalculate.markEndTimeMs("setAdLandingPageJumpAnimInfo", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
    }
}
