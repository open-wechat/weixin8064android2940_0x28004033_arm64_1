package com.tencent.mm.plugin.game.protobuf;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import vv2.a;
import vv2.a3;
import vv2.a4;
import vv2.b4;
import vv2.c0;
import vv2.c4;
import vv2.c5;
import vv2.d0;
import vv2.d6;
import vv2.e1;
import vv2.e6;
import vv2.i5;
import vv2.j;
import vv2.l1;
import vv2.n;
import vv2.o1;
import vv2.p0;
import vv2.q0;
import vv2.q1;
import vv2.r0;
import vv2.r1;
import vv2.t1;
import vv2.v;
import vv2.v0;
import vv2.v3;
import vv2.w0;
import vv2.x0;
import vv2.z3;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes8.dex */
public class GetGameCenterGlobalSettingResponse extends yf5 {
    public a A8Key;
    public String AppStoreGoodsId;
    public j AppStorePreload;
    public n AutoRunTaskSetting;
    public v CommJsLib;
    public c0 DownloadIntercept;
    public w0 DownloadStrategy;
    public p0 GameBanner;
    public q0 GameCenterTabSetting;
    public r0 GameCommunityInfo;
    public v0 GameDetailSetting;
    public x0 GameDyeReportSetting;
    public e1 GameIndexSetting;
    public l1 GameLifeSetting;
    public o1 GameReport;
    public q1 GameSight;
    public r1 GameSimpleDns;
    public t1 GeneralJumpInfo;
    public a3 GlobalLiteAppStore;
    public v3 LiteApp;
    public z3 MessageDBStrategy;
    public a4 MessageExposureStrategy;
    public b4 MessagePullStrategy;
    public c4 MessageVerifyStrategy;
    public c5 ResourcePreload;
    public boolean ShowEntrance;
    public i5 StatusBarStyle;
    public d6 WebViewControl;
    public e6 WepkgControl;
    public d0 downloaderApp;

    public static final GetGameCenterGlobalSettingResponse create() {
        return new GetGameCenterGlobalSettingResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetGameCenterGlobalSettingResponse)) {
            return false;
        }
        GetGameCenterGlobalSettingResponse getGameCenterGlobalSettingResponse = (GetGameCenterGlobalSettingResponse) fVar;
        return oy0.f.a(this.BaseResponse, getGameCenterGlobalSettingResponse.BaseResponse) && oy0.f.a(Boolean.valueOf(this.ShowEntrance), Boolean.valueOf(getGameCenterGlobalSettingResponse.ShowEntrance)) && oy0.f.a(this.GameIndexSetting, getGameCenterGlobalSettingResponse.GameIndexSetting) && oy0.f.a(this.AppStoreGoodsId, getGameCenterGlobalSettingResponse.AppStoreGoodsId) && oy0.f.a(this.GameDetailSetting, getGameCenterGlobalSettingResponse.GameDetailSetting) && oy0.f.a(this.AppStorePreload, getGameCenterGlobalSettingResponse.AppStorePreload) && oy0.f.a(this.StatusBarStyle, getGameCenterGlobalSettingResponse.StatusBarStyle) && oy0.f.a(this.CommJsLib, getGameCenterGlobalSettingResponse.CommJsLib) && oy0.f.a(this.WepkgControl, getGameCenterGlobalSettingResponse.WepkgControl) && oy0.f.a(this.downloaderApp, getGameCenterGlobalSettingResponse.downloaderApp) && oy0.f.a(this.WebViewControl, getGameCenterGlobalSettingResponse.WebViewControl) && oy0.f.a(this.DownloadIntercept, getGameCenterGlobalSettingResponse.DownloadIntercept) && oy0.f.a(this.A8Key, getGameCenterGlobalSettingResponse.A8Key) && oy0.f.a(this.AutoRunTaskSetting, getGameCenterGlobalSettingResponse.AutoRunTaskSetting) && oy0.f.a(this.GameCenterTabSetting, getGameCenterGlobalSettingResponse.GameCenterTabSetting) && oy0.f.a(this.GameLifeSetting, getGameCenterGlobalSettingResponse.GameLifeSetting) && oy0.f.a(this.GeneralJumpInfo, getGameCenterGlobalSettingResponse.GeneralJumpInfo) && oy0.f.a(this.GameCommunityInfo, getGameCenterGlobalSettingResponse.GameCommunityInfo) && oy0.f.a(this.GameBanner, getGameCenterGlobalSettingResponse.GameBanner) && oy0.f.a(this.GameSight, getGameCenterGlobalSettingResponse.GameSight) && oy0.f.a(this.GameReport, getGameCenterGlobalSettingResponse.GameReport) && oy0.f.a(this.ResourcePreload, getGameCenterGlobalSettingResponse.ResourcePreload) && oy0.f.a(this.MessageExposureStrategy, getGameCenterGlobalSettingResponse.MessageExposureStrategy) && oy0.f.a(this.GameSimpleDns, getGameCenterGlobalSettingResponse.GameSimpleDns) && oy0.f.a(this.LiteApp, getGameCenterGlobalSettingResponse.LiteApp) && oy0.f.a(this.DownloadStrategy, getGameCenterGlobalSettingResponse.DownloadStrategy) && oy0.f.a(this.GameDyeReportSetting, getGameCenterGlobalSettingResponse.GameDyeReportSetting) && oy0.f.a(this.MessagePullStrategy, getGameCenterGlobalSettingResponse.MessagePullStrategy) && oy0.f.a(this.MessageDBStrategy, getGameCenterGlobalSettingResponse.MessageDBStrategy) && oy0.f.a(this.GlobalLiteAppStore, getGameCenterGlobalSettingResponse.GlobalLiteAppStore) && oy0.f.a(this.MessageVerifyStrategy, getGameCenterGlobalSettingResponse.MessageVerifyStrategy);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.a(2, this.ShowEntrance);
            e1 e1Var = this.GameIndexSetting;
            if (e1Var != null) {
                aVar.i(3, e1Var.computeSize());
                this.GameIndexSetting.writeFields(aVar);
            }
            String str = this.AppStoreGoodsId;
            if (str != null) {
                aVar.j(4, str);
            }
            v0 v0Var = this.GameDetailSetting;
            if (v0Var != null) {
                aVar.i(6, v0Var.computeSize());
                this.GameDetailSetting.writeFields(aVar);
            }
            j jVar = this.AppStorePreload;
            if (jVar != null) {
                aVar.i(7, jVar.computeSize());
                this.AppStorePreload.writeFields(aVar);
            }
            i5 i5Var = this.StatusBarStyle;
            if (i5Var != null) {
                aVar.i(8, i5Var.computeSize());
                this.StatusBarStyle.writeFields(aVar);
            }
            v vVar = this.CommJsLib;
            if (vVar != null) {
                aVar.i(11, vVar.computeSize());
                this.CommJsLib.writeFields(aVar);
            }
            e6 e6Var = this.WepkgControl;
            if (e6Var != null) {
                aVar.i(12, e6Var.computeSize());
                this.WepkgControl.writeFields(aVar);
            }
            d0 d0Var = this.downloaderApp;
            if (d0Var != null) {
                aVar.i(13, d0Var.computeSize());
                this.downloaderApp.writeFields(aVar);
            }
            d6 d6Var = this.WebViewControl;
            if (d6Var != null) {
                aVar.i(14, d6Var.computeSize());
                this.WebViewControl.writeFields(aVar);
            }
            c0 c0Var = this.DownloadIntercept;
            if (c0Var != null) {
                aVar.i(15, c0Var.computeSize());
                this.DownloadIntercept.writeFields(aVar);
            }
            a aVar2 = this.A8Key;
            if (aVar2 != null) {
                aVar.i(16, aVar2.computeSize());
                this.A8Key.writeFields(aVar);
            }
            n nVar = this.AutoRunTaskSetting;
            if (nVar != null) {
                aVar.i(17, nVar.computeSize());
                this.AutoRunTaskSetting.writeFields(aVar);
            }
            q0 q0Var = this.GameCenterTabSetting;
            if (q0Var != null) {
                aVar.i(18, q0Var.computeSize());
                this.GameCenterTabSetting.writeFields(aVar);
            }
            l1 l1Var = this.GameLifeSetting;
            if (l1Var != null) {
                aVar.i(19, l1Var.computeSize());
                this.GameLifeSetting.writeFields(aVar);
            }
            t1 t1Var = this.GeneralJumpInfo;
            if (t1Var != null) {
                aVar.i(20, t1Var.computeSize());
                this.GeneralJumpInfo.writeFields(aVar);
            }
            r0 r0Var = this.GameCommunityInfo;
            if (r0Var != null) {
                aVar.i(21, r0Var.computeSize());
                this.GameCommunityInfo.writeFields(aVar);
            }
            p0 p0Var = this.GameBanner;
            if (p0Var != null) {
                aVar.i(22, p0Var.computeSize());
                this.GameBanner.writeFields(aVar);
            }
            q1 q1Var = this.GameSight;
            if (q1Var != null) {
                aVar.i(23, q1Var.computeSize());
                this.GameSight.writeFields(aVar);
            }
            o1 o1Var = this.GameReport;
            if (o1Var != null) {
                aVar.i(24, o1Var.computeSize());
                this.GameReport.writeFields(aVar);
            }
            c5 c5Var = this.ResourcePreload;
            if (c5Var != null) {
                aVar.i(25, c5Var.computeSize());
                this.ResourcePreload.writeFields(aVar);
            }
            a4 a4Var = this.MessageExposureStrategy;
            if (a4Var != null) {
                aVar.i(26, a4Var.computeSize());
                this.MessageExposureStrategy.writeFields(aVar);
            }
            r1 r1Var = this.GameSimpleDns;
            if (r1Var != null) {
                aVar.i(27, r1Var.computeSize());
                this.GameSimpleDns.writeFields(aVar);
            }
            v3 v3Var = this.LiteApp;
            if (v3Var != null) {
                aVar.i(28, v3Var.computeSize());
                this.LiteApp.writeFields(aVar);
            }
            w0 w0Var = this.DownloadStrategy;
            if (w0Var != null) {
                aVar.i(29, w0Var.computeSize());
                this.DownloadStrategy.writeFields(aVar);
            }
            x0 x0Var = this.GameDyeReportSetting;
            if (x0Var != null) {
                aVar.i(30, x0Var.computeSize());
                this.GameDyeReportSetting.writeFields(aVar);
            }
            b4 b4Var = this.MessagePullStrategy;
            if (b4Var != null) {
                aVar.i(31, b4Var.computeSize());
                this.MessagePullStrategy.writeFields(aVar);
            }
            z3 z3Var = this.MessageDBStrategy;
            if (z3Var != null) {
                aVar.i(32, z3Var.computeSize());
                this.MessageDBStrategy.writeFields(aVar);
            }
            a3 a3Var = this.GlobalLiteAppStore;
            if (a3Var != null) {
                aVar.i(33, a3Var.computeSize());
                this.GlobalLiteAppStore.writeFields(aVar);
            }
            c4 c4Var = this.MessageVerifyStrategy;
            if (c4Var != null) {
                aVar.i(34, c4Var.computeSize());
                this.MessageVerifyStrategy.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.a(2, this.ShowEntrance);
            e1 e1Var2 = this.GameIndexSetting;
            if (e1Var2 != null) {
                i17 += gl5.a.i(3, e1Var2.computeSize());
            }
            String str2 = this.AppStoreGoodsId;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            v0 v0Var2 = this.GameDetailSetting;
            if (v0Var2 != null) {
                i17 += gl5.a.i(6, v0Var2.computeSize());
            }
            j jVar2 = this.AppStorePreload;
            if (jVar2 != null) {
                i17 += gl5.a.i(7, jVar2.computeSize());
            }
            i5 i5Var2 = this.StatusBarStyle;
            if (i5Var2 != null) {
                i17 += gl5.a.i(8, i5Var2.computeSize());
            }
            v vVar2 = this.CommJsLib;
            if (vVar2 != null) {
                i17 += gl5.a.i(11, vVar2.computeSize());
            }
            e6 e6Var2 = this.WepkgControl;
            if (e6Var2 != null) {
                i17 += gl5.a.i(12, e6Var2.computeSize());
            }
            d0 d0Var2 = this.downloaderApp;
            if (d0Var2 != null) {
                i17 += gl5.a.i(13, d0Var2.computeSize());
            }
            d6 d6Var2 = this.WebViewControl;
            if (d6Var2 != null) {
                i17 += gl5.a.i(14, d6Var2.computeSize());
            }
            c0 c0Var2 = this.DownloadIntercept;
            if (c0Var2 != null) {
                i17 += gl5.a.i(15, c0Var2.computeSize());
            }
            a aVar3 = this.A8Key;
            if (aVar3 != null) {
                i17 += gl5.a.i(16, aVar3.computeSize());
            }
            n nVar2 = this.AutoRunTaskSetting;
            if (nVar2 != null) {
                i17 += gl5.a.i(17, nVar2.computeSize());
            }
            q0 q0Var2 = this.GameCenterTabSetting;
            if (q0Var2 != null) {
                i17 += gl5.a.i(18, q0Var2.computeSize());
            }
            l1 l1Var2 = this.GameLifeSetting;
            if (l1Var2 != null) {
                i17 += gl5.a.i(19, l1Var2.computeSize());
            }
            t1 t1Var2 = this.GeneralJumpInfo;
            if (t1Var2 != null) {
                i17 += gl5.a.i(20, t1Var2.computeSize());
            }
            r0 r0Var2 = this.GameCommunityInfo;
            if (r0Var2 != null) {
                i17 += gl5.a.i(21, r0Var2.computeSize());
            }
            p0 p0Var2 = this.GameBanner;
            if (p0Var2 != null) {
                i17 += gl5.a.i(22, p0Var2.computeSize());
            }
            q1 q1Var2 = this.GameSight;
            if (q1Var2 != null) {
                i17 += gl5.a.i(23, q1Var2.computeSize());
            }
            o1 o1Var2 = this.GameReport;
            if (o1Var2 != null) {
                i17 += gl5.a.i(24, o1Var2.computeSize());
            }
            c5 c5Var2 = this.ResourcePreload;
            if (c5Var2 != null) {
                i17 += gl5.a.i(25, c5Var2.computeSize());
            }
            a4 a4Var2 = this.MessageExposureStrategy;
            if (a4Var2 != null) {
                i17 += gl5.a.i(26, a4Var2.computeSize());
            }
            r1 r1Var2 = this.GameSimpleDns;
            if (r1Var2 != null) {
                i17 += gl5.a.i(27, r1Var2.computeSize());
            }
            v3 v3Var2 = this.LiteApp;
            if (v3Var2 != null) {
                i17 += gl5.a.i(28, v3Var2.computeSize());
            }
            w0 w0Var2 = this.DownloadStrategy;
            if (w0Var2 != null) {
                i17 += gl5.a.i(29, w0Var2.computeSize());
            }
            x0 x0Var2 = this.GameDyeReportSetting;
            if (x0Var2 != null) {
                i17 += gl5.a.i(30, x0Var2.computeSize());
            }
            b4 b4Var2 = this.MessagePullStrategy;
            if (b4Var2 != null) {
                i17 += gl5.a.i(31, b4Var2.computeSize());
            }
            z3 z3Var2 = this.MessageDBStrategy;
            if (z3Var2 != null) {
                i17 += gl5.a.i(32, z3Var2.computeSize());
            }
            a3 a3Var2 = this.GlobalLiteAppStore;
            if (a3Var2 != null) {
                i17 += gl5.a.i(33, a3Var2.computeSize());
            }
            c4 c4Var2 = this.MessageVerifyStrategy;
            return c4Var2 != null ? i17 + gl5.a.i(34, c4Var2.computeSize()) : i17;
        }
        if (i16 == 2) {
            hl5.a aVar4 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        GetGameCenterGlobalSettingResponse getGameCenterGlobalSettingResponse = (GetGameCenterGlobalSettingResponse) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    getGameCenterGlobalSettingResponse.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                getGameCenterGlobalSettingResponse.ShowEntrance = aVar5.c(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    e1 e1Var3 = new e1();
                    if (bArr2 != null && bArr2.length > 0) {
                        e1Var3.parseFrom(bArr2);
                    }
                    getGameCenterGlobalSettingResponse.GameIndexSetting = e1Var3;
                }
                return 0;
            case 4:
                getGameCenterGlobalSettingResponse.AppStoreGoodsId = aVar5.k(iIntValue);
                return 0;
            case 5:
            case 9:
            case 10:
            default:
                return -1;
            case 6:
                LinkedList linkedListJ3 = aVar5.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    v0 v0Var3 = new v0();
                    if (bArr3 != null && bArr3.length > 0) {
                        v0Var3.parseFrom(bArr3);
                    }
                    getGameCenterGlobalSettingResponse.GameDetailSetting = v0Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar5.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    j jVar3 = new j();
                    if (bArr4 != null && bArr4.length > 0) {
                        jVar3.parseFrom(bArr4);
                    }
                    getGameCenterGlobalSettingResponse.AppStorePreload = jVar3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar5.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    i5 i5Var3 = new i5();
                    if (bArr5 != null && bArr5.length > 0) {
                        i5Var3.parseFrom(bArr5);
                    }
                    getGameCenterGlobalSettingResponse.StatusBarStyle = i5Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ6 = aVar5.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    v vVar3 = new v();
                    if (bArr6 != null && bArr6.length > 0) {
                        vVar3.parseFrom(bArr6);
                    }
                    getGameCenterGlobalSettingResponse.CommJsLib = vVar3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ7 = aVar5.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    e6 e6Var3 = new e6();
                    if (bArr7 != null && bArr7.length > 0) {
                        e6Var3.parseFrom(bArr7);
                    }
                    getGameCenterGlobalSettingResponse.WepkgControl = e6Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ8 = aVar5.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    d0 d0Var3 = new d0();
                    if (bArr8 != null && bArr8.length > 0) {
                        d0Var3.parseFrom(bArr8);
                    }
                    getGameCenterGlobalSettingResponse.downloaderApp = d0Var3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ9 = aVar5.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    d6 d6Var3 = new d6();
                    if (bArr9 != null && bArr9.length > 0) {
                        d6Var3.parseFrom(bArr9);
                    }
                    getGameCenterGlobalSettingResponse.WebViewControl = d6Var3;
                }
                return 0;
            case 15:
                LinkedList linkedListJ10 = aVar5.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    c0 c0Var3 = new c0();
                    if (bArr10 != null && bArr10.length > 0) {
                        c0Var3.parseFrom(bArr10);
                    }
                    getGameCenterGlobalSettingResponse.DownloadIntercept = c0Var3;
                }
                return 0;
            case 16:
                LinkedList linkedListJ11 = aVar5.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    a aVar6 = new a();
                    if (bArr11 != null && bArr11.length > 0) {
                        aVar6.parseFrom(bArr11);
                    }
                    getGameCenterGlobalSettingResponse.A8Key = aVar6;
                }
                return 0;
            case 17:
                LinkedList linkedListJ12 = aVar5.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    n nVar3 = new n();
                    if (bArr12 != null && bArr12.length > 0) {
                        nVar3.parseFrom(bArr12);
                    }
                    getGameCenterGlobalSettingResponse.AutoRunTaskSetting = nVar3;
                }
                return 0;
            case 18:
                LinkedList linkedListJ13 = aVar5.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    q0 q0Var3 = new q0();
                    if (bArr13 != null && bArr13.length > 0) {
                        q0Var3.parseFrom(bArr13);
                    }
                    getGameCenterGlobalSettingResponse.GameCenterTabSetting = q0Var3;
                }
                return 0;
            case 19:
                LinkedList linkedListJ14 = aVar5.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                    l1 l1Var3 = new l1();
                    if (bArr14 != null && bArr14.length > 0) {
                        l1Var3.parseFrom(bArr14);
                    }
                    getGameCenterGlobalSettingResponse.GameLifeSetting = l1Var3;
                }
                return 0;
            case 20:
                LinkedList linkedListJ15 = aVar5.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i56);
                    t1 t1Var3 = new t1();
                    if (bArr15 != null && bArr15.length > 0) {
                        t1Var3.parseFrom(bArr15);
                    }
                    getGameCenterGlobalSettingResponse.GeneralJumpInfo = t1Var3;
                }
                return 0;
            case 21:
                LinkedList linkedListJ16 = aVar5.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i57);
                    r0 r0Var3 = new r0();
                    if (bArr16 != null && bArr16.length > 0) {
                        r0Var3.parseFrom(bArr16);
                    }
                    getGameCenterGlobalSettingResponse.GameCommunityInfo = r0Var3;
                }
                return 0;
            case 22:
                LinkedList linkedListJ17 = aVar5.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i58);
                    p0 p0Var3 = new p0();
                    if (bArr17 != null && bArr17.length > 0) {
                        p0Var3.parseFrom(bArr17);
                    }
                    getGameCenterGlobalSettingResponse.GameBanner = p0Var3;
                }
                return 0;
            case 23:
                LinkedList linkedListJ18 = aVar5.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i59 = 0; i59 < size18; i59++) {
                    byte[] bArr18 = (byte[]) linkedListJ18.get(i59);
                    q1 q1Var3 = new q1();
                    if (bArr18 != null && bArr18.length > 0) {
                        q1Var3.parseFrom(bArr18);
                    }
                    getGameCenterGlobalSettingResponse.GameSight = q1Var3;
                }
                return 0;
            case 24:
                LinkedList linkedListJ19 = aVar5.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i66 = 0; i66 < size19; i66++) {
                    byte[] bArr19 = (byte[]) linkedListJ19.get(i66);
                    o1 o1Var3 = new o1();
                    if (bArr19 != null && bArr19.length > 0) {
                        o1Var3.parseFrom(bArr19);
                    }
                    getGameCenterGlobalSettingResponse.GameReport = o1Var3;
                }
                return 0;
            case 25:
                LinkedList linkedListJ20 = aVar5.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i67 = 0; i67 < size20; i67++) {
                    byte[] bArr20 = (byte[]) linkedListJ20.get(i67);
                    c5 c5Var3 = new c5();
                    if (bArr20 != null && bArr20.length > 0) {
                        c5Var3.parseFrom(bArr20);
                    }
                    getGameCenterGlobalSettingResponse.ResourcePreload = c5Var3;
                }
                return 0;
            case 26:
                LinkedList linkedListJ21 = aVar5.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i68 = 0; i68 < size21; i68++) {
                    byte[] bArr21 = (byte[]) linkedListJ21.get(i68);
                    a4 a4Var3 = new a4();
                    if (bArr21 != null && bArr21.length > 0) {
                        a4Var3.parseFrom(bArr21);
                    }
                    getGameCenterGlobalSettingResponse.MessageExposureStrategy = a4Var3;
                }
                return 0;
            case 27:
                LinkedList linkedListJ22 = aVar5.j(iIntValue);
                int size22 = linkedListJ22.size();
                for (int i69 = 0; i69 < size22; i69++) {
                    byte[] bArr22 = (byte[]) linkedListJ22.get(i69);
                    r1 r1Var3 = new r1();
                    if (bArr22 != null && bArr22.length > 0) {
                        r1Var3.parseFrom(bArr22);
                    }
                    getGameCenterGlobalSettingResponse.GameSimpleDns = r1Var3;
                }
                return 0;
            case 28:
                LinkedList linkedListJ23 = aVar5.j(iIntValue);
                int size23 = linkedListJ23.size();
                for (int i76 = 0; i76 < size23; i76++) {
                    byte[] bArr23 = (byte[]) linkedListJ23.get(i76);
                    v3 v3Var3 = new v3();
                    if (bArr23 != null && bArr23.length > 0) {
                        v3Var3.parseFrom(bArr23);
                    }
                    getGameCenterGlobalSettingResponse.LiteApp = v3Var3;
                }
                return 0;
            case 29:
                LinkedList linkedListJ24 = aVar5.j(iIntValue);
                int size24 = linkedListJ24.size();
                for (int i77 = 0; i77 < size24; i77++) {
                    byte[] bArr24 = (byte[]) linkedListJ24.get(i77);
                    w0 w0Var3 = new w0();
                    if (bArr24 != null && bArr24.length > 0) {
                        w0Var3.parseFrom(bArr24);
                    }
                    getGameCenterGlobalSettingResponse.DownloadStrategy = w0Var3;
                }
                return 0;
            case 30:
                LinkedList linkedListJ25 = aVar5.j(iIntValue);
                int size25 = linkedListJ25.size();
                for (int i78 = 0; i78 < size25; i78++) {
                    byte[] bArr25 = (byte[]) linkedListJ25.get(i78);
                    x0 x0Var3 = new x0();
                    if (bArr25 != null && bArr25.length > 0) {
                        x0Var3.parseFrom(bArr25);
                    }
                    getGameCenterGlobalSettingResponse.GameDyeReportSetting = x0Var3;
                }
                return 0;
            case 31:
                LinkedList linkedListJ26 = aVar5.j(iIntValue);
                int size26 = linkedListJ26.size();
                for (int i79 = 0; i79 < size26; i79++) {
                    byte[] bArr26 = (byte[]) linkedListJ26.get(i79);
                    b4 b4Var3 = new b4();
                    if (bArr26 != null && bArr26.length > 0) {
                        b4Var3.parseFrom(bArr26);
                    }
                    getGameCenterGlobalSettingResponse.MessagePullStrategy = b4Var3;
                }
                return 0;
            case 32:
                LinkedList linkedListJ27 = aVar5.j(iIntValue);
                int size27 = linkedListJ27.size();
                for (int i86 = 0; i86 < size27; i86++) {
                    byte[] bArr27 = (byte[]) linkedListJ27.get(i86);
                    z3 z3Var3 = new z3();
                    if (bArr27 != null && bArr27.length > 0) {
                        z3Var3.parseFrom(bArr27);
                    }
                    getGameCenterGlobalSettingResponse.MessageDBStrategy = z3Var3;
                }
                return 0;
            case 33:
                LinkedList linkedListJ28 = aVar5.j(iIntValue);
                int size28 = linkedListJ28.size();
                for (int i87 = 0; i87 < size28; i87++) {
                    byte[] bArr28 = (byte[]) linkedListJ28.get(i87);
                    a3 a3Var3 = new a3();
                    if (bArr28 != null && bArr28.length > 0) {
                        a3Var3.parseFrom(bArr28);
                    }
                    getGameCenterGlobalSettingResponse.GlobalLiteAppStore = a3Var3;
                }
                return 0;
            case 34:
                LinkedList linkedListJ29 = aVar5.j(iIntValue);
                int size29 = linkedListJ29.size();
                for (int i88 = 0; i88 < size29; i88++) {
                    byte[] bArr29 = (byte[]) linkedListJ29.get(i88);
                    c4 c4Var3 = new c4();
                    if (bArr29 != null && bArr29.length > 0) {
                        c4Var3.parseFrom(bArr29);
                    }
                    getGameCenterGlobalSettingResponse.MessageVerifyStrategy = c4Var3;
                }
                return 0;
        }
    }

    public GetGameCenterGlobalSettingResponse setA8Key(a aVar) {
        this.A8Key = aVar;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setAppStoreGoodsId(String str) {
        this.AppStoreGoodsId = str;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setAppStorePreload(j jVar) {
        this.AppStorePreload = jVar;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setAutoRunTaskSetting(n nVar) {
        this.AutoRunTaskSetting = nVar;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setCommJsLib(v vVar) {
        this.CommJsLib = vVar;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setDownloadIntercept(c0 c0Var) {
        this.DownloadIntercept = c0Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setDownloadStrategy(w0 w0Var) {
        this.DownloadStrategy = w0Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setDownloaderApp(d0 d0Var) {
        this.downloaderApp = d0Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGameBanner(p0 p0Var) {
        this.GameBanner = p0Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGameCenterTabSetting(q0 q0Var) {
        this.GameCenterTabSetting = q0Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGameCommunityInfo(r0 r0Var) {
        this.GameCommunityInfo = r0Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGameDetailSetting(v0 v0Var) {
        this.GameDetailSetting = v0Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGameDyeReportSetting(x0 x0Var) {
        this.GameDyeReportSetting = x0Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGameIndexSetting(e1 e1Var) {
        this.GameIndexSetting = e1Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGameLifeSetting(l1 l1Var) {
        this.GameLifeSetting = l1Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGameReport(o1 o1Var) {
        this.GameReport = o1Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGameSight(q1 q1Var) {
        this.GameSight = q1Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGameSimpleDns(r1 r1Var) {
        this.GameSimpleDns = r1Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGeneralJumpInfo(t1 t1Var) {
        this.GeneralJumpInfo = t1Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setGlobalLiteAppStore(a3 a3Var) {
        this.GlobalLiteAppStore = a3Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setLiteApp(v3 v3Var) {
        this.LiteApp = v3Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setMessageDBStrategy(z3 z3Var) {
        this.MessageDBStrategy = z3Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setMessageExposureStrategy(a4 a4Var) {
        this.MessageExposureStrategy = a4Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setMessagePullStrategy(b4 b4Var) {
        this.MessagePullStrategy = b4Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setMessageVerifyStrategy(c4 c4Var) {
        this.MessageVerifyStrategy = c4Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setResourcePreload(c5 c5Var) {
        this.ResourcePreload = c5Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setShowEntrance(boolean z16) {
        this.ShowEntrance = z16;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setStatusBarStyle(i5 i5Var) {
        this.StatusBarStyle = i5Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setWebViewControl(d6 d6Var) {
        this.WebViewControl = d6Var;
        return this;
    }

    public GetGameCenterGlobalSettingResponse setWepkgControl(e6 e6Var) {
        this.WepkgControl = e6Var;
        return this;
    }
}
