package ec3;

import ah0.b0;
import android.content.Context;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.finder.extension.reddot.f2;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase;
import com.tencent.wechat.aff.newlife.EntranceReportSwitch;
import com.tencent.wechat.aff.newlife.FinderCmdItem;
import com.tencent.wechat.aff.newlife.FinderRedDotCtrlInfo;
import com.tencent.wechat.aff.newlife.NewLifeRequestSyncActionResult;
import com.tencent.wechat.aff.newlife.NewLifeSyncRequest;
import com.tencent.wechat.aff.newlife.SearchSyncClientCustomInfo;
import com.tencent.wechat.aff.newlife.WebSearchRequestSyncConfig;
import dz0.w6;
import f60.x;
import i40.g0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import k42.m0;
import kotlin.jvm.internal.o;
import oh5.n;
import org.json.JSONException;
import ph5.c0;
import pp2.f5;
import pp2.z8;
import sb0.a3;
import tb0.a1;
import tb0.y0;
import tq4.ci;
import ub0.q;
import wa0.w;
import wb3.v;
import wq4.bk4;
import wq4.fl2;
import wq4.ih0;
import wq4.jk2;
import wq4.jq2;
import wq4.kr2;
import wq4.lk2;
import wq4.mj4;
import wq4.mq2;
import wq4.ms0;
import xa0.e0;

/* loaded from: classes9.dex */
public final class c implements AffSyncCppToNativeManagerBase {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f220448a = oh5.h.a(b.f220447d);

    @Override // com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase
    public String debugInfo(NewLifeSyncRequest newLifeSyncRequest) {
        String string;
        if (newLifeSyncRequest != null) {
            bk4 bk4Var = new bk4();
            bk4Var.parseFrom(newLifeSyncRequest.toByteArray());
            string = bk4Var.toJSON().toString();
        } else {
            string = null;
        }
        return string == null ? "" : string;
    }

    @Override // com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase
    public String debugSwitchInfo(EntranceReportSwitch entranceReportSwitch) {
        String string;
        if (entranceReportSwitch != null) {
            ih0 ih0Var = new ih0();
            ih0Var.parseFrom(entranceReportSwitch.toByteArray());
            string = ih0Var.toJSON().toString();
        } else {
            string = null;
        }
        return string == null ? "" : string;
    }

    @Override // com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase
    public boolean enableSync(int i16, int i17) {
        boolean z16 = true;
        if (i16 != 4) {
            if (i16 != 9) {
                m2.e("MicroMsg.NewLife.AffSyncCppToNativeManagerImpl", "check enableSync, unsupported businessType: " + i16 + ", syncScene: " + i17, null);
                z16 = false;
            } else {
                ((a1) n0.c(a1.class)).getClass();
            }
        } else if (!((v) ((f60.v) n0.c(f60.v.class))).aa() || !((w) ((e0) n0.c(e0.class))).aa()) {
            z16 = false;
        }
        m2.j("MicroMsg.NewLife.AffSyncCppToNativeManagerImpl", "check enableSync, businessType: " + i16 + ", syncScene: " + i17 + ", canSync: " + z16, null);
        return z16;
    }

    @Override // com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase
    public ArrayList getConfigSyncKeyPathList(int i16) {
        if (i16 == 4) {
            a20 a20Var = a20.f118939a;
            return new ArrayList(wk5.n0.b0((CharSequence) ((o32.g) ((n) a20.f119003e3).getValue()).p(), new String[]{";"}, false, 0, 6, null));
        }
        if (i16 == 9) {
            a20 a20Var2 = a20.f118939a;
            return new ArrayList(wk5.n0.b0((CharSequence) ((o32.g) ((n) a20.f119018f3).getValue()).p(), new String[]{";"}, false, 0, 6, null));
        }
        m2.e("MicroMsg.NewLife.AffSyncCppToNativeManagerImpl", "getConfigSyncKeyPathList, unsupported businessType: " + i16, null);
        return new ArrayList();
    }

    @Override // com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase
    public SearchSyncClientCustomInfo getLiteAppVersionInfo() {
        ArrayList arrayListD = c0.d("wxalite2fd372f050eecd471a4392786dfae78c", "wxalite71e155e932f19de48da8333a8f225708", "wxalite15eb964a6d8b6f8943f9a2881c5ebdfa");
        g0 g0Var = (g0) n0.c(g0.class);
        LinkedList<SearchSyncClientCustomInfo.LiteAppVersionInfo> linkedList = new LinkedList<>();
        Iterator it = arrayListD.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            com.tencent.mm.feature.lite.i iVar = (com.tencent.mm.feature.lite.i) g0Var;
            WxaLiteAppInfo wxaLiteAppInfoZb = iVar.Zb(str);
            if (wxaLiteAppInfoZb == null) {
                m2.j("MicroMsg.NewLife.AffSyncCppToNativeManagerImpl", "For %s, info is null", str);
            } else {
                String strHc = iVar.hc(wxaLiteAppInfoZb.path, str, wxaLiteAppInfoZb.signatureKey);
                m2.j("MicroMsg.NewLife.AffSyncCppToNativeManagerImpl", "For %s, version is %s", str, strHc);
                SearchSyncClientCustomInfo.LiteAppVersionInfo liteAppVersionInfo = new SearchSyncClientCustomInfo.LiteAppVersionInfo();
                liteAppVersionInfo.appid = str;
                liteAppVersionInfo.version = strHc;
                linkedList.add(liteAppVersionInfo);
            }
        }
        SearchSyncClientCustomInfo searchSyncClientCustomInfo = new SearchSyncClientCustomInfo();
        searchSyncClientCustomInfo.setLiteappVersionList(linkedList);
        return searchSyncClientCustomInfo;
    }

    @Override // com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase
    public NewLifeRequestSyncActionResult getNewLifeRequestSyncResult() {
        NewLifeRequestSyncActionResult newLifeRequestSyncActionResultNewBuilder = NewLifeRequestSyncActionResult.newBuilder();
        newLifeRequestSyncActionResultNewBuilder.isPrefetchFreqLimit = true;
        newLifeRequestSyncActionResultNewBuilder.lastPrefetchTime = 0L;
        NewLifeRequestSyncActionResult newLifeRequestSyncActionResultBuild = newLifeRequestSyncActionResultNewBuilder.build();
        o.f(newLifeRequestSyncActionResultBuild, "build(...)");
        return newLifeRequestSyncActionResultBuild;
    }

    @Override // com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase
    public WebSearchRequestSyncConfig getWebSearchRequestSyncConfig() {
        lk2 lk2Var;
        byte[] bArrInitialProtobufBytes;
        a3 a3Var = (a3) ((a1) n0.c(a1.class));
        a3Var.getClass();
        q.I3(a3Var);
        z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        o.f(context, "getContext(...)");
        ra raVar = (ra) ph5.n0.X(z8VarKe.v0("Search.Entrance", np2.c.e(context), true, true));
        WebSearchRequestSyncConfig webSearchRequestSyncConfigNewBuilder = WebSearchRequestSyncConfig.newBuilder();
        webSearchRequestSyncConfigNewBuilder.hasEntranceReddot = raVar != null;
        if (raVar != null && (lk2Var = raVar.field_ctrInfo) != null && (bArrInitialProtobufBytes = lk2Var.initialProtobufBytes()) != null) {
            webSearchRequestSyncConfigNewBuilder.addElementWaitWebSearchCtrlInfoList(new FinderRedDotCtrlInfo().parseFrom(bArrInitialProtobufBytes));
        }
        WebSearchRequestSyncConfig webSearchRequestSyncConfigBuild = webSearchRequestSyncConfigNewBuilder.build();
        o.f(webSearchRequestSyncConfigBuild, "build(...)");
        return webSearchRequestSyncConfigBuild;
    }

    @Override // com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase
    public void handleCmd(int i16, FinderCmdItem finderCmdItem, int i17, boolean z16) throws JSONException {
        boolean z17;
        LinkedList<kr2> linkedList;
        int i18;
        kr2 kr2VarP0;
        LinkedList linkedList2;
        boolean z18;
        LinkedList linkedList3;
        HashMap map;
        if (finderCmdItem != null) {
            int i19 = 0;
            if (i16 != 4) {
                if (i16 != 9) {
                    m2.e("MicroMsg.NewLife.AffSyncCppToNativeManagerImpl", "handleCmd, unsupported businessType: " + i16, null);
                } else {
                    a3 a3Var = (a3) ((a1) n0.c(a1.class));
                    a3Var.getClass();
                    q qVarI3 = q.I3(a3Var);
                    int i26 = finderCmdItem.cmdId;
                    m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "onHandleSyncCmdItem, cmdId: " + i26 + ", scene: " + i17, null);
                    if (!q.f371789n) {
                        m2.s("MicroMsg.WebSearchCommonSyncRedDotFSC", "onHandleSyncCmdItem, CommonSyncRedDot not enabled, ignored.", null);
                    }
                    y0 y0Var = qVarI3.f371792h;
                    if (i26 == 30000) {
                        m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "onHandleTabRedDotCmdItem, cmdId: " + finderCmdItem.cmdId + ", scene: " + i17, null);
                        if (finderCmdItem.cmdBuf == null) {
                            m2.s("MicroMsg.WebSearchCommonSyncRedDotFSC", "onHandleTabRedDotCmdItem, finderCmdItem.cmdBuf is null.", null);
                        } else {
                            jq2 jq2Var = new jq2();
                            com.tencent.mm.protobuf.g gVar = finderCmdItem.cmdBuf;
                            jq2Var.parseFrom(gVar != null ? gVar.g() : null);
                            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "onHandleTabRedDotCmdItem, tabTips: " + jq2Var, null);
                            z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
                            LinkedList list = jq2Var.getList(0);
                            if (list != null) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    lk2 lk2Var = (lk2) ((mq2) it.next()).getCustom(i19);
                                    if (lk2Var != null && (linkedList3 = lk2Var.f404137g) != null) {
                                        Iterator it5 = linkedList3.iterator();
                                        while (it5.hasNext()) {
                                            if ("Search.Entrance".equals(((kr2) it5.next()).f403377i)) {
                                                ra raVarI0 = z8VarKe.I0("Search.Entrance");
                                                kr2 kr2VarP02 = raVarI0 != null ? raVarI0.P0("Search.Entrance") : null;
                                                vb0.a aVar = (vb0.a) y0Var;
                                                aVar.getClass();
                                                if (raVarI0 == null || kr2VarP02 == null) {
                                                    m2.s("MicroMsg.WebSearchRedDotReporter", "reportCovered, invalid params, ctrInfo: " + raVarI0 + ", showInfo: " + kr2VarP02, null);
                                                } else {
                                                    String str = kr2VarP02.f403377i;
                                                    kr2 kr2VarG0 = str != null ? ((w6) ((f5) n0.c(f5.class))).ke().G0(str) : null;
                                                    if (kr2VarG0 != null) {
                                                        map = new HashMap();
                                                        map.put("base64_cover_reddot_info", kr2VarG0.toJSON().toString());
                                                    } else {
                                                        map = null;
                                                    }
                                                    aVar.a("red_dot_covered", raVarI0, kr2VarP02, map);
                                                }
                                                i19 = 0;
                                            }
                                        }
                                    }
                                }
                            }
                            ((f2) z8VarKe).Z0(jq2Var, "processTabRedDot");
                        }
                    } else if (i26 != 30001) {
                        m2.e("MicroMsg.WebSearchCommonSyncRedDotFSC", "onHandleSyncCmdItem, unsupported cmdId: " + i26, null);
                        z18 = false;
                    } else {
                        try {
                            fl2 fl2Var = new fl2();
                            com.tencent.mm.protobuf.g gVar2 = finderCmdItem.cmdBuf;
                            if (gVar2 != null) {
                                fl2Var.parseFrom(gVar2.g());
                            }
                            ((w6) ((f5) n0.c(f5.class))).ke().H0(fl2Var);
                            ((vb0.a) y0Var).c(fl2Var);
                        } catch (Exception e16) {
                            m2.m("MicroMsg.WebSearchCommonSyncRedDotFSC", "", e16);
                        }
                    }
                }
                z18 = true;
            } else {
                dc3.h hVar = new dc3.h();
                int i27 = finderCmdItem.cmdId;
                m2.j("MicroMsg.NewLife.NewLifeSyncHandler", "cmdId=" + i27 + "  scene=" + i17, null);
                switch (i27) {
                    case 10001:
                        z17 = true;
                        mj4 mj4Var = new mj4();
                        com.tencent.mm.protobuf.g gVar3 = finderCmdItem.cmdBuf;
                        mj4Var.parseFrom(gVar3 != null ? gVar3.g() : null);
                        m2.j("MicroMsg.NewLife.NewLifeSyncHandler", "getMentionCount username: " + mj4Var.getString(4) + " interactionTabTotalCount:" + mj4Var.getInteger(6) + " commentTabTotalCount:" + mj4Var.getInteger(7), null);
                        if (mj4Var.getInteger(7) <= 0 && mj4Var.getInteger(6) <= 0) {
                            m2.j("MicroMsg.NewLife.NewLifeSyncHandler", "[processGetMentionCount] server error.", null);
                            break;
                        }
                        break;
                    case 10002:
                        jk2 jk2Var = new jk2();
                        com.tencent.mm.protobuf.g gVar4 = finderCmdItem.cmdBuf;
                        jk2Var.parseFrom(gVar4 != null ? gVar4.g() : null);
                        m2.j("MicroMsg.NewLife.NewLifeSyncHandler", "redDotEvent get red dot, showRed:" + jk2Var.getInteger(0), null);
                        lk2 lk2Var2 = (lk2) jk2Var.getCustom(1);
                        if (lk2Var2 != null && (linkedList = lk2Var2.f404137g) != null) {
                            for (kr2 kr2Var : linkedList) {
                                if (o.b(kr2Var.f403377i, "NewLife.Entrance")) {
                                    ra raVarI02 = ((w6) ((f5) n0.c(f5.class))).ke().I0("NewLife.Entrance");
                                    if (raVarI02 != null) {
                                        kr2VarP0 = raVarI02.P0("NewLife.Entrance");
                                        i18 = 1;
                                    } else {
                                        i18 = 1;
                                        kr2VarP0 = null;
                                    }
                                    ((fc3.n0) ((x) n0.c(x.class))).Ia(raVarI02, kr2VarP0, hVar.a((lk2) jk2Var.getCustom(i18), kr2Var), false, 2);
                                }
                            }
                        }
                        z17 = true;
                        ((w6) n0.c(w6.class)).ke().G(jk2Var);
                        break;
                    case CodecError.CONFIG_SURFACE_NULL /* 10003 */:
                        boolean z19 = x8.f182599a;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        jq2 jq2Var2 = new jq2();
                        com.tencent.mm.protobuf.g gVar5 = finderCmdItem.cmdBuf;
                        if (gVar5 != null) {
                            jq2Var2.parseFrom(gVar5.g());
                            int i28 = 0;
                            LinkedList<mq2> list2 = jq2Var2.getList(0);
                            if (list2 != null) {
                                for (mq2 mq2Var : list2) {
                                    lk2 lk2Var3 = (lk2) mq2Var.getCustom(i28);
                                    if (lk2Var3 != null && (linkedList2 = lk2Var3.f404137g) != null) {
                                        Iterator it6 = linkedList2.iterator();
                                        while (it6.hasNext()) {
                                            kr2 kr2Var2 = (kr2) it6.next();
                                            Iterator it7 = it6;
                                            if (o.b(kr2Var2.f403377i, "NewLife.Entrance")) {
                                                String strA = hVar.a((lk2) mq2Var.getCustom(0), kr2Var2);
                                                ra raVarI03 = ((w6) ((f5) n0.c(f5.class))).ke().I0("NewLife.Entrance");
                                                ((fc3.n0) ((x) n0.c(x.class))).Ia(raVarI03, raVarI03 != null ? raVarI03.P0("NewLife.Entrance") : null, strA, false, 3);
                                            }
                                            it6 = it7;
                                        }
                                    }
                                    i28 = 0;
                                }
                            }
                            ((f2) ((w6) n0.c(w6.class)).ke()).Z0(jq2Var2, "processTabRedDot");
                        } else {
                            m2.j("MicroMsg.NewLife.NewLifeSyncHandler", "NewLifeTabTips is null", null);
                        }
                        m2.j("MicroMsg.NewLife.NewLifeSyncHandler", "process tab red dot scene:" + i17 + "  cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
                        z17 = true;
                        break;
                    case CodecError.CONFIG_SURFACE_NOT_VALID /* 10004 */:
                        try {
                            fl2 fl2Var2 = new fl2();
                            com.tencent.mm.protobuf.g gVar6 = finderCmdItem.cmdBuf;
                            fl2Var2.parseFrom(gVar6 != null ? gVar6.g() : null);
                            ((fc3.n0) ((x) n0.c(x.class))).Pa(fl2Var2);
                            ((w6) n0.c(w6.class)).ke().H0(fl2Var2);
                        } catch (Exception e17) {
                            m2.m("MicroMsg.NewLife.NewLifeSyncHandler", "", e17);
                        }
                        z17 = true;
                        break;
                    default:
                        z17 = true;
                        if (z16) {
                            ms0 ms0Var = new ms0();
                            ms0Var.parseFrom(finderCmdItem.toByteArray());
                            ((m0) ((n) hVar.f209969a).getValue()).e1(ms0Var, 0, i17);
                            break;
                        }
                        break;
                }
                z18 = z17;
            }
            if (z16 && !z18) {
                ms0 ms0Var2 = new ms0();
                ms0Var2.parseFrom(finderCmdItem.toByteArray());
                ((m0) ((n) this.f220448a).getValue()).e1(ms0Var2, 0, i17);
            }
        }
    }

    @Override // com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase
    public boolean isShowLookOneLookEntry() {
        return ((w) ((e0) n0.c(e0.class))).aa();
    }

    @Override // com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase
    public boolean isShowWebSearchEntry() {
        ((a1) n0.c(a1.class)).getClass();
        return true;
    }

    @Override // com.tencent.wechat.aff.newlife.AffSyncCppToNativeManagerBase
    public String mergeSyncKey(String str, String str2) {
        byte[] bytes;
        byte[] bytes2;
        com.tencent.mm.protobuf.g gVarH;
        String strI = null;
        if (str != null) {
            bytes = str.getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        if (str2 != null) {
            bytes2 = str2.getBytes(wk5.c.f393260a);
            o.f(bytes2, "getBytes(...)");
        } else {
            bytes2 = null;
        }
        byte[] bArrC = ci.c(bytes, bytes2);
        if (bArrC != null && (gVarH = b0.h(bArrC)) != null) {
            strI = gVarH.i();
        }
        return strI == null ? "" : strI;
    }
}
