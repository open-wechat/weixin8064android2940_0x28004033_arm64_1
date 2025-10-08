package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.Activity;
import android.app.ProgressDialog;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.nfc.NfcAdapter;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import androidx.activity.ComponentActivity;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.dynamite.ProviderConstants;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.AddDownloadTaskEvent;
import com.tencent.mm.autogen.events.BizAudioPlayerEvent;
import com.tencent.mm.autogen.events.ChangePayActivityViewEvent;
import com.tencent.mm.autogen.events.ECardJsApiCheckEvent;
import com.tencent.mm.autogen.events.ExDeviceConnectDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceConnectLanDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceGetCurrentSSIDEvent;
import com.tencent.mm.autogen.events.ExDeviceGetDeviceInfosEvent;
import com.tencent.mm.autogen.events.ExDeviceGetLanDeviceInfosEvent;
import com.tencent.mm.autogen.events.ExDeviceGetTicketEvent;
import com.tencent.mm.autogen.events.ExDeviceScanDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSendDataToDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSendDataToLanDeviceEvent;
import com.tencent.mm.autogen.events.ExDeviceSetSendDataDirectionEvent;
import com.tencent.mm.autogen.events.ExDeviceStartScanLanDeviceEvent;
import com.tencent.mm.autogen.events.FTSEmojiDownloadedEvent;
import com.tencent.mm.autogen.events.GameCenterOperationEvent;
import com.tencent.mm.autogen.events.GameDebugSettingEvent;
import com.tencent.mm.autogen.events.GameDownloadReport4WebViewEvent;
import com.tencent.mm.autogen.events.GameJsApiCommandEvent;
import com.tencent.mm.autogen.events.GameWatchReportEvent;
import com.tencent.mm.autogen.events.GetIsSupportFaceEvent;
import com.tencent.mm.autogen.events.GetIsSupportSoterEvent;
import com.tencent.mm.autogen.events.HaoKanActionEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.autogen.events.NavigateBackH5Event;
import com.tencent.mm.autogen.events.OnPrivacyPolicyAgreedEvent;
import com.tencent.mm.autogen.events.OpenCanvasEvent;
import com.tencent.mm.autogen.events.PayUProceedPayEvent;
import com.tencent.mm.autogen.events.PreEmotionSearchEvent;
import com.tencent.mm.autogen.events.RcptRecentAddrEvent;
import com.tencent.mm.autogen.events.ReportAdClickEvent;
import com.tencent.mm.autogen.events.RequestFaceVerifyForPayEvent;
import com.tencent.mm.autogen.events.RequestInternalFaceVerifyEvent;
import com.tencent.mm.autogen.events.RequestStartFaceDetectEvent;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.autogen.events.SnsImageDownloadedEvent;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.autogen.events.StartVoipCSResultEvent;
import com.tencent.mm.autogen.events.WCPayWalletBufferEvent;
import com.tencent.mm.autogen.events.WalletGetPaidOrderDetailEvent;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyMoreEvent;
import com.tencent.mm.autogen.events.WebViewCloseWindowEvent;
import com.tencent.mm.autogen.events.WebViewExWindowCloseEvent;
import com.tencent.mm.autogen.events.WebViewWillCloseWindowEvent;
import com.tencent.mm.autogen.events.WepkgNotifyEvent;
import com.tencent.mm.autogen.events.WxPayGdprResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCTopicSearchContentActionStruct;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.plugin.appbrand.jsapi.o9;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.downloader_app.api.DownloadWidgetTaskInfo;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.stub.WebViewStubTempUI;
import com.tencent.mm.plugin.webview.ui.tools.WebViewDownloadUI;
import com.tencent.mm.plugin.wxpaysdk.api.ResendMsgInfo;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.ba;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tc;
import com.tencent.mm.ui.v9;
import com.tencent.mm.ui.y9;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.tav.core.AssetExtension;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportParams;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import com.tencent.wxmm.v2helper;
import dl.au;
import dl.cg;
import dl.d10;
import dl.dg;
import dl.hh;
import dl.ik;
import dl.j10;
import dl.je;
import dl.jx;
import dl.kr;
import dl.lk;
import dl.ln;
import dl.lr;
import dl.me;
import dl.mp;
import dl.mr;
import dl.ne;
import dl.nr;
import dl.oe;
import dl.p20;
import dl.p9;
import dl.pr;
import dl.qr;
import dl.ro;
import dl.wv;
import dl.x20;
import dl.ye;
import gf5.kb0;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import nt0.ea;
import nt0.kc;
import org.chromium.net.NetError;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import pp2.i9;
import tq4.bi;
import tq4.jf;
import tq4.kf;
import tq4.lf;
import urgen.ur_2BA9.UR_A847;
import vj.ka;
import vj.r9;
import wq4.a74;
import wq4.fa0;
import wq4.gm;
import wq4.gt5;
import wq4.gu6;
import wq4.hk5;
import wq4.hu6;
import wq4.hx6;
import wq4.i00;
import wq4.ik5;
import wq4.iu6;
import wq4.j00;
import wq4.ja6;
import wq4.jn4;
import wq4.ju6;
import wq4.ma6;
import wq4.oa6;
import wq4.pj5;
import wq4.pw2;
import wq4.q84;
import wq4.qj5;
import wq4.r27;
import wq4.rh4;
import wq4.rx6;
import wq4.sv3;
import wq4.t20;
import wq4.tk5;
import wq4.uk5;
import wq4.vh4;
import wq4.wd6;
import wq4.xd6;
import wq4.yt3;
import wq4.yx6;
import wq4.zt3;

/* loaded from: classes.dex */
public class y0 implements v9 {
    public static final String A1;
    public static final String B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final int F1;
    public static final int G1;
    public static final int H1;
    public static final int I1;
    public static final LinkedList J1;
    public static boolean K1;
    public static final b8 L1;

    /* renamed from: t1 */
    public static final char[] f175424t1 = {'<', '>', '\"', '\'', '&', ' ', '\''};

    /* renamed from: u1 */
    public static final String[] f175425u1 = {"&lt;", "&gt;", "&quot;", "&apos;", "&amp;", "&nbsp;", "&#39;"};

    /* renamed from: v1 */
    public static final HashSet f175426v1;

    /* renamed from: w1 */
    public static final String f175427w1;

    /* renamed from: x1 */
    public static final String f175428x1;

    /* renamed from: y1 */
    public static final String f175429y1;

    /* renamed from: z1 */
    public static final String f175430z1;
    public final int A;
    public final r8 C;
    public final com.tencent.mm.plugin.webview.modeltools.t D;
    public final com.tencent.mm.plugin.webview.modeltools.i1 E;
    public final vk4.d0 F;
    public int I;
    public IListener M;
    public com.tencent.mm.sdk.platformtools.q3 Q;
    public boolean R;
    public boolean S;
    public gj4.y2 V;
    public final IListener W;
    public final Map X;
    public String Y;
    public final IListener Z;

    /* renamed from: d */
    public Context f175432d;

    /* renamed from: e */
    public gj4.y2 f175433e;

    /* renamed from: f */
    public WXMediaMessage f175434f;

    /* renamed from: i */
    public final HashSet f175437i;

    /* renamed from: l1 */
    public final IListener f175438l1;

    /* renamed from: m */
    public final HashSet f175439m;

    /* renamed from: n */
    public Bundle f175440n;

    /* renamed from: p0 */
    public final Map f175443p0;

    /* renamed from: p1 */
    public final IListener f175444p1;

    /* renamed from: q1 */
    public boolean f175446q1;

    /* renamed from: r1 */
    public boolean f175448r1;

    /* renamed from: s1 */
    public boolean f175450s1;

    /* renamed from: u */
    public boolean f175452u;

    /* renamed from: x */
    public com.tencent.mm.plugin.webview.stub.z0 f175455x;

    /* renamed from: x0 */
    public int f175456x0;

    /* renamed from: y */
    public com.tencent.mm.plugin.webview.stub.z0 f175457y;

    /* renamed from: y0 */
    public IListener f175458y0;

    /* renamed from: z */
    public final r f175459z;

    /* renamed from: g */
    public ProgressDialog f175435g = null;

    /* renamed from: h */
    public boolean f175436h = true;

    /* renamed from: o */
    public String f175441o = null;

    /* renamed from: p */
    public String f175442p = null;

    /* renamed from: q */
    public HashMap f175445q = null;

    /* renamed from: r */
    public HashMap f175447r = null;

    /* renamed from: s */
    public String f175449s = null;

    /* renamed from: t */
    public boolean f175451t = false;

    /* renamed from: v */
    public String f175453v = null;

    /* renamed from: w */
    public boolean f175454w = false;
    public boolean B = false;
    public final gj4.l G = new gj4.l();
    public long H = 0;

    /* renamed from: J */
    public boolean f175431J = false;
    public boolean K = false;
    public int L = -1;
    public ru0.e N = null;
    public ru0.d P = null;
    public Map T = null;
    public long U = 0;

    static {
        HashSet hashSet = new HashSet();
        f175426v1 = hashSet;
        hashSet.add("gcj02");
        hashSet.add("wgs84");
        f175427w1 = "https://" + w9.a(R.string.fyn) + "/security/";
        f175428x1 = "https://" + w9.a(R.string.fym) + "/security/";
        f175429y1 = "https://" + w9.a(R.string.fys) + "/security/";
        f175430z1 = "https://" + w9.a(R.string.fyo) + "/security/";
        A1 = "https://" + w9.a(R.string.fy0) + "/security/";
        B1 = "https://" + w9.a(R.string.fy8) + "/security/";
        C1 = 1;
        D1 = 2;
        E1 = 3;
        F1 = 1;
        G1 = 2;
        H1 = 3;
        I1 = 4;
        J1 = new LinkedList();
        K1 = false;
        L1 = new y1();
    }

    public y0(int i16) {
        this.f175452u = false;
        this.f175459z = null;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.W = new IListener<StartVoipCSResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.jsapi.MsgHandler$62
            {
                this.__eventId = -689945029;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StartVoipCSResultEvent startVoipCSResultEvent = (StartVoipCSResultEvent) iEvent;
                if (startVoipCSResultEvent == null) {
                    return false;
                }
                int i17 = startVoipCSResultEvent.f52199g.f213722a;
                y0 y0Var = this.f174840d;
                if (i17 == 1) {
                    y0Var.j5(y0Var.V, "startVoipCall:cancel", null);
                    return false;
                }
                if (i17 == 2) {
                    y0Var.j5(y0Var.V, "startVoipCall:hangup", null);
                    return false;
                }
                if (i17 == 3) {
                    y0Var.j5(y0Var.V, "startVoipCall:network error", null);
                    return false;
                }
                if (i17 == 4) {
                    y0Var.j5(y0Var.V, "startVoipCall:param not match", null);
                    return false;
                }
                y0Var.j5(y0Var.V, "startVoipCall:unknow", null);
                return false;
            }
        };
        this.X = new HashMap();
        this.Z = new IListener<WebViewWillCloseWindowEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.jsapi.MsgHandler$89
            {
                this.__eventId = -410575635;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WebViewWillCloseWindowEvent webViewWillCloseWindowEvent = (WebViewWillCloseWindowEvent) iEvent;
                y0 y0Var = this.f174841d;
                if (y0Var.f175455x == null) {
                    return false;
                }
                try {
                    Bundle bundle = new Bundle();
                    bundle.putInt("closeWindow. result: %d", webViewWillCloseWindowEvent.f52335g.f214203a);
                    y0Var.f175455x.Ta();
                    y0Var.f175455x.b(bundle);
                    int i17 = webViewWillCloseWindowEvent.f52335g.f214203a;
                } catch (RemoteException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
                }
                if (webViewWillCloseWindowEvent.f52335g.f214203a == -1) {
                    y0Var.j5(y0Var.f175433e, "get_h5_transaction_request:ok", null);
                } else {
                    y0Var.j5(y0Var.f175433e, "get_h5_transaction_request:cancel", null);
                }
                dead();
                return true;
            }
        };
        this.f175443p0 = new HashMap();
        this.f175456x0 = 1000;
        this.f175438l1 = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.jsapi.MsgHandler$153
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ik ikVar = ((MusicPlayerEvent) iEvent).f51857g;
                String str = ikVar.f213159e;
                int i17 = ikVar.f213155a;
                boolean z16 = ikVar.f213160f;
                iv0.r rVar = ikVar.f213156b;
                long j16 = ikVar.f213158d;
                int i18 = ikVar.f213164j;
                String str2 = ikVar.f213165k;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "backgroundAudioListener callback in, state:%s, action: %s", str, Integer.valueOf(i17));
                return y0.O3(this.f174835d, str, z16, rVar, 0, j16, i18, str2);
            }
        };
        this.f175444p1 = new IListener<BizAudioPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.jsapi.MsgHandler$154
            {
                this.__eventId = -1202145914;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                dl.s0 s0Var = ((BizAudioPlayerEvent) iEvent).f51348g;
                String str = s0Var.f214037e;
                int i17 = s0Var.f214034b;
                iv0.r rVar = s0Var.f214035c;
                int i18 = s0Var.f214033a;
                long j16 = s0Var.f214036d;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "backgroundBizAudioListener callback in, state:%s, action: %s", str, Integer.valueOf(i17));
                return y0.O3(this.f174836d, str, false, rVar, i18, j16, 0, null);
            }
        };
        this.f175446q1 = false;
        this.f175448r1 = false;
        this.f175450s1 = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "MsgHandler init: %d", Integer.valueOf(i16));
        this.A = i16;
        this.f175452u = false;
        this.f175437i = new HashSet();
        this.f175439m = new HashSet();
        this.f175459z = new r(i16);
        this.C = new r8();
        this.D = new com.tencent.mm.plugin.webview.modeltools.t();
        this.E = new com.tencent.mm.plugin.webview.modeltools.i1();
        this.F = new vk4.d0();
    }

    public static boolean A(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "gestrueOnPressBackControl", null);
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        ((com.tencent.mm.plugin.websearch.r0) s0VarSa).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "gestrueOnPressBackControl %s", map);
        try {
            ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).ga(com.tencent.mm.plugin.websearch.o1.d(map, "webview_instance_id", -1), com.tencent.mm.plugin.websearch.o1.c(map, "enabled", true));
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:75|77|148|78|(6:138|79|80|142|81|82)|(23:140|84|85|144|86|(1:88)|93|(1:95)(2:96|(1:98))|99|(1:101)|102|(1:104)(1:105)|106|(2:108|(1:110)(1:111))(1:112)|(1:114)(1:115)|116|117|146|118|(1:120)(1:121)|122|136|137)(1:91)|92|93|(0)(0)|99|(0)|102|(0)(0)|106|(0)(0)|(0)(0)|116|117|146|118|(0)(0)|122|136|137|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0263, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x018f A[Catch: Exception -> 0x0265, TryCatch #3 {Exception -> 0x0265, blocks: (B:86:0x0109, B:88:0x0152, B:93:0x0162, B:95:0x0166, B:99:0x0174, B:101:0x018f, B:102:0x0197, B:106:0x01bf, B:108:0x01ff, B:110:0x0203, B:116:0x0213, B:115:0x0211, B:112:0x0209, B:96:0x0169, B:98:0x0172), top: B:144:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ff A[Catch: Exception -> 0x0265, TryCatch #3 {Exception -> 0x0265, blocks: (B:86:0x0109, B:88:0x0152, B:93:0x0162, B:95:0x0166, B:99:0x0174, B:101:0x018f, B:102:0x0197, B:106:0x01bf, B:108:0x01ff, B:110:0x0203, B:116:0x0213, B:115:0x0211, B:112:0x0209, B:96:0x0169, B:98:0x0172), top: B:144:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0209 A[Catch: Exception -> 0x0265, TryCatch #3 {Exception -> 0x0265, blocks: (B:86:0x0109, B:88:0x0152, B:93:0x0162, B:95:0x0166, B:99:0x0174, B:101:0x018f, B:102:0x0197, B:106:0x01bf, B:108:0x01ff, B:110:0x0203, B:116:0x0213, B:115:0x0211, B:112:0x0209, B:96:0x0169, B:98:0x0172), top: B:144:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0211 A[Catch: Exception -> 0x0265, TryCatch #3 {Exception -> 0x0265, blocks: (B:86:0x0109, B:88:0x0152, B:93:0x0162, B:95:0x0166, B:99:0x0174, B:101:0x018f, B:102:0x0197, B:106:0x01bf, B:108:0x01ff, B:110:0x0203, B:116:0x0213, B:115:0x0211, B:112:0x0209, B:96:0x0169, B:98:0x0172), top: B:144:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0243 A[Catch: Exception -> 0x0263, TryCatch #4 {Exception -> 0x0263, blocks: (B:118:0x021d, B:120:0x0243, B:122:0x024b), top: B:146:0x021d }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0166 A[Catch: Exception -> 0x0265, TryCatch #3 {Exception -> 0x0265, blocks: (B:86:0x0109, B:88:0x0152, B:93:0x0162, B:95:0x0166, B:99:0x0174, B:101:0x018f, B:102:0x0197, B:106:0x01bf, B:108:0x01ff, B:110:0x0203, B:116:0x0213, B:115:0x0211, B:112:0x0209, B:96:0x0169, B:98:0x0172), top: B:144:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0169 A[Catch: Exception -> 0x0265, TryCatch #3 {Exception -> 0x0265, blocks: (B:86:0x0109, B:88:0x0152, B:93:0x0162, B:95:0x0166, B:99:0x0174, B:101:0x018f, B:102:0x0197, B:106:0x01bf, B:108:0x01ff, B:110:0x0203, B:116:0x0213, B:115:0x0211, B:112:0x0209, B:96:0x0169, B:98:0x0172), top: B:144:0x0109 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean A0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r24, gj4.y2 r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 677
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.A0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean A1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "hy: start do check is support face detect", null);
        GetIsSupportFaceEvent getIsSupportFaceEvent = new GetIsSupportFaceEvent();
        getIsSupportFaceEvent.e();
        cg cgVar = getIsSupportFaceEvent.f51747g;
        boolean z16 = cgVar.f212493a;
        int i16 = cgVar.f212494b;
        String str = cgVar.f212495c;
        int i17 = cgVar.f212496d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "hy: is support: %b, errCode: %d, errMsg: %s, ilbVersion: %d", Boolean.valueOf(z16), Integer.valueOf(i16), str, Integer.valueOf(i17));
        HashMap map = new HashMap();
        map.put("err_code", "" + i16);
        map.put("err_msg", str);
        map.put("lib_version_code", "" + i17);
        y0Var.j5(y2Var, "doCheckIsSupportFaceDetect: ok", map);
        return true;
    }

    public static boolean A2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        Bundle bundleB = gj4.y2.b(y2Var.f247333a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "update video player  params %s", y2Var.f247333a);
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = y0Var.f175455x;
            if (z0Var != null) {
                z0Var.callback(200001, bundleB);
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doInsertVideoPlayer exception" + e16.getMessage(), null);
        }
        y0Var.j5(y2Var, "updateVideoPlayer:ok", null);
        return true;
    }

    public static boolean A3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        HashMap map = new HashMap();
        String string = (String) y2Var.f247333a.get("desc");
        if (string == null || "".equals(string)) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fb2);
        }
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            map.put("ret", 0);
            y0Var.j5(y2Var, "requestOverlayPermission:ok", map);
        } else {
            m3 m3Var = new m3(y0Var, map, y2Var);
            h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            String strA = po4.a.a();
            ((g70.f) iVar).getClass();
            RequestFloatWindowPermissionDialog.J6(context, string, m3Var, true, strA);
        }
        return true;
    }

    public static boolean A4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws JSONException {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("jsApiList");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "checkJsApi:param is empty", null);
        } else {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() == 0) {
                    y0Var.j5(y2Var, "checkJsApi:param is empty", null);
                } else {
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        String string = jSONArray.getString(i16);
                        jSONObject.put(string, com.tencent.mm.plugin.webview.core.u3.f171966a.a(string) != null || jf.a(string));
                    }
                    HashMap map = new HashMap();
                    map.put("checkResult", jSONObject.toString());
                    y0Var.j5(y2Var, "checkJsApi:ok", map);
                }
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "JSONException : %s", e16.getMessage());
                y0Var.j5(y2Var, "checkJsApi:param is empty", null);
            }
        }
        return true;
    }

    public static boolean B(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "showNavBarShadow", null);
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        ((com.tencent.mm.plugin.websearch.r0) s0VarSa).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "showNavBarShadow %s", map);
        try {
            int iD = com.tencent.mm.plugin.websearch.o1.d(map, "webview_instance_id", -1);
            String strE = com.tencent.mm.plugin.websearch.o1.e(map, "color");
            double dDoubleValue = Double.valueOf(map.get("alpha").toString()).doubleValue();
            String strSubstring = strE.substring(1, strE.length());
            int i16 = Integer.parseInt(strSubstring, 16);
            ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).Ia(iD, i16, (int) (dDoubleValue * 255.0d));
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean B0(final y0 y0Var, final gj4.y2 y2Var) {
        int i16;
        int i17;
        y0Var.getClass();
        String strE = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "businessType");
        String strO6 = y0Var.o6();
        String strK6 = y0Var.k6(strO6);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strK6)) {
            strK6 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "referrerAppId");
        }
        String str = strK6;
        final HashMap map = new HashMap();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
            map.put("err_code", -4);
            y0Var.j5(y2Var, "openBusinessView:fail invalid businessType", map);
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            map.put("err_code", -1);
            y0Var.j5(y2Var, "openBusinessView:fail invalid referrerAppId", map);
        } else {
            String strE2 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "envVersion");
            if (strE2 == null) {
                strE2 = "";
            }
            if (strE2.equals("trial")) {
                i16 = 2;
            } else if (strE2.equals("develop")) {
                i17 = 1;
                String strE3 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "queryString");
                ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ma(y0Var.f175432d, strO6, str, strE, strE3, i17, y0Var.h6());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenBusinessView appid:%s, businessType:%s, queryString:%s, referrerUrl:%s", str, strE, strE3, strO6);
                final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                IListener<NavigateBackH5Event> iListener = new IListener<NavigateBackH5Event>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.jsapi.MsgHandler$143
                    {
                        this.__eventId = 123962501;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) {
                        NavigateBackH5Event navigateBackH5Event = (NavigateBackH5Event) iEvent;
                        y0 y0Var2 = this.f174834f;
                        y0Var2.f175458y0.dead();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenBusinessView errCode %d", Integer.valueOf(navigateBackH5Event.f51860g.f213521a));
                        lk lkVar = navigateBackH5Event.f51860g;
                        Integer numValueOf = Integer.valueOf(lkVar.f213521a);
                        Map map2 = map;
                        map2.put("err_code", numValueOf);
                        int i18 = lkVar.f213521a;
                        gj4.y2 y2Var2 = y2Var;
                        if (i18 == -4) {
                            y0Var2.j5(y2Var2, "openBusinessView:fail invalid businessType", map2);
                            return false;
                        }
                        if (i18 == -3) {
                            y0Var2.j5(y2Var2, "openBusinessView:fail cancel", map2);
                            return false;
                        }
                        if (i18 == -2) {
                            y0Var2.j5(y2Var2, "openBusinessView:fail request CGI error", map2);
                            return false;
                        }
                        if (i18 != 0) {
                            y0Var2.j5(y2Var2, "openBusinessView:fail system error", map2);
                            return false;
                        }
                        map2.put(WxaLiteAppInfo.KEY_EXTRA_DATA, lkVar.f213522b);
                        y0Var2.j5(y2Var2, "openBusinessView:ok", map2);
                        return false;
                    }
                };
                y0Var.f175458y0 = iListener;
                iListener.alive();
            } else {
                i16 = 0;
            }
            i17 = i16;
            String strE32 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "queryString");
            ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ma(y0Var.f175432d, strO6, str, strE, strE32, i17, y0Var.h6());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenBusinessView appid:%s, businessType:%s, queryString:%s, referrerUrl:%s", str, strE, strE32, strO6);
            final androidx.lifecycle.y b0Var2 = com.tencent.mm.app.b0.f50648d;
            IListener<NavigateBackH5Event> iListener2 = new IListener<NavigateBackH5Event>(b0Var2) { // from class: com.tencent.mm.plugin.webview.ui.tools.jsapi.MsgHandler$143
                {
                    this.__eventId = 123962501;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    NavigateBackH5Event navigateBackH5Event = (NavigateBackH5Event) iEvent;
                    y0 y0Var2 = this.f174834f;
                    y0Var2.f175458y0.dead();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenBusinessView errCode %d", Integer.valueOf(navigateBackH5Event.f51860g.f213521a));
                    lk lkVar = navigateBackH5Event.f51860g;
                    Integer numValueOf = Integer.valueOf(lkVar.f213521a);
                    Map map2 = map;
                    map2.put("err_code", numValueOf);
                    int i18 = lkVar.f213521a;
                    gj4.y2 y2Var2 = y2Var;
                    if (i18 == -4) {
                        y0Var2.j5(y2Var2, "openBusinessView:fail invalid businessType", map2);
                        return false;
                    }
                    if (i18 == -3) {
                        y0Var2.j5(y2Var2, "openBusinessView:fail cancel", map2);
                        return false;
                    }
                    if (i18 == -2) {
                        y0Var2.j5(y2Var2, "openBusinessView:fail request CGI error", map2);
                        return false;
                    }
                    if (i18 != 0) {
                        y0Var2.j5(y2Var2, "openBusinessView:fail system error", map2);
                        return false;
                    }
                    map2.put(WxaLiteAppInfo.KEY_EXTRA_DATA, lkVar.f213522b);
                    y0Var2.j5(y2Var2, "openBusinessView:ok", map2);
                    return false;
                }
            };
            y0Var.f175458y0 = iListener2;
            iListener2.alive();
        }
        return true;
    }

    public static boolean B1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) ((HashMap) y2Var.f247333a).get("operationType");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOperateBackgroundAudio(), optype:%s", str);
        gj4.e3.a(y2Var.f247563h, false, null, y0Var.j6());
        if (!y0Var.u6(y2Var)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOperateBackgroundAudio getMusicPermission is false", null);
            y0Var.j5(y2Var, "operateBackgroundAudio:fail", null);
            return true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOperateBackgroundAudio optype is empty", null);
            y0Var.j5(y2Var, "operateBackgroundAudio:fail", null);
            return true;
        }
        y0Var.f175438l1.alive();
        y0Var.f175444p1.alive();
        if (str.equalsIgnoreCase(AssetExtension.SCENE_PLAY)) {
            if (iv0.n.c()) {
                y0Var.j5(y2Var, "operateBackgroundAudio:ok", null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "operateBackgroundAudio play fail", null);
            y0Var.j5(y2Var, "operateBackgroundAudio:fail", null);
            return true;
        }
        if (str.equalsIgnoreCase("resume")) {
            if (iv0.n.c()) {
                y0Var.j5(y2Var, "operateBackgroundAudio:ok", null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "operateBackgroundAudio resume fail", null);
            y0Var.j5(y2Var, "operateBackgroundAudio:fail", null);
            return true;
        }
        if (str.equalsIgnoreCase("pause")) {
            if (iv0.n.b()) {
                com.tencent.mm.sdk.platformtools.x3.h(new iv0.i());
                y0Var.j5(y2Var, "operateBackgroundAudio:ok", null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "operateBackgroundAudio pause fail", null);
            y0Var.j5(y2Var, "operateBackgroundAudio:fail", null);
            return true;
        }
        if (str.equalsIgnoreCase("seek")) {
            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("currentTime"), -1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "currentTime:%d", Integer.valueOf(iO));
            if (iO < 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "currentTime is invalid!", null);
                y0Var.j5(y2Var, "operateBackgroundAudio:fail", null);
                return true;
            }
            if (iv0.m.h(iO * 1000)) {
                y0Var.j5(y2Var, "operateBackgroundAudio:ok", null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "operateBackgroundAudio seek fail", null);
            y0Var.j5(y2Var, "operateBackgroundAudio:fail", null);
            return true;
        }
        if (str.equalsIgnoreCase("stop")) {
            if (iv0.n.d()) {
                y0Var.j5(y2Var, "operateBackgroundAudio:ok", null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "operateBackgroundAudio stop fail", null);
            y0Var.j5(y2Var, "operateBackgroundAudio:fail", null);
            return true;
        }
        if (str.equalsIgnoreCase("next")) {
            com.tencent.mm.sdk.platformtools.x3.h(new iv0.g());
            y0Var.j5(y2Var, "operateBackgroundAudio:ok", null);
            return true;
        }
        if (str.equalsIgnoreCase("pre")) {
            com.tencent.mm.sdk.platformtools.x3.h(new iv0.h());
            y0Var.j5(y2Var, "operateBackgroundAudio:ok", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "operateBackgroundAudio fail, invalid opeType", null);
        y0Var.j5(y2Var, "operateBackgroundAudio:fail", null);
        return true;
    }

    public static boolean B2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        Bundle bundleB = gj4.y2.b(y2Var.f247333a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "remove video player   params %s", y2Var.f247333a);
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = y0Var.f175455x;
            if (z0Var != null) {
                z0Var.callback(200002, bundleB);
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doRemoveVideoPlayer exception" + e16.getMessage(), null);
        }
        y0Var.j5(y2Var, "removeVideoPlayer:ok", null);
        return true;
    }

    public static void B3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        if (!y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.appdownload.q.NAME) || y0Var.f175432d == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new i4(y0Var));
    }

    public static boolean B4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        boolean z16;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("appId");
        String str2 = (String) y2Var.f247333a.get(gl.d4.COL_LOCALID);
        Object obj = y2Var.f247333a.get("isShowProgressTips");
        if (obj != null) {
            try {
                z16 = com.tencent.mm.sdk.platformtools.x8.O(obj.toString(), 0) == 1;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "Exception has occured : %s", e16.getMessage());
            }
        } else {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "isShowProgressTips(%s)", Boolean.valueOf(z16));
        gj4.e3.a(y2Var.f247563h, false, null, str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "The localId(%s) is null or appId(%s) is null.", str2, str);
            y0Var.j5(y2Var, "translateVoice:fail_missing arguments", null);
        } else {
            WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str2);
            if (webViewJSSDKFileItemB != null) {
                com.tencent.mm.sdk.platformtools.x3.h(new z6(y0Var, z16, y2Var, str2, webViewJSSDKFileItemB));
            } else {
                y0Var.j5(y2Var, "translateVoice:fail_arguments error", null);
            }
        }
        return true;
    }

    public static boolean C(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "hideNavBarShadow", null);
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        ((com.tencent.mm.plugin.websearch.r0) s0VarSa).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "hideNavBarShadow", null);
        try {
            ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).da(com.tencent.mm.plugin.websearch.o1.d(map, "webview_instance_id", -1));
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean C0(y0 y0Var, gj4.y2 y2Var) {
        ArrayList arrayList;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("idKeyDataInfo");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "idkey data is null", null);
            y0Var.j5(y2Var, "reportIDKey:fail_invaild_parms", null);
        } else {
            try {
                JSONArray jSONArray = new JSONArray(str);
                arrayList = new ArrayList();
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                    IDKey iDKey = new IDKey();
                    iDKey.SetID(com.tencent.mm.sdk.platformtools.x8.O(jSONObjectOptJSONObject.optString(gl.d4.COL_ID), 0));
                    iDKey.SetKey(com.tencent.mm.sdk.platformtools.x8.O(jSONObjectOptJSONObject.optString("key"), 0));
                    iDKey.SetValue(com.tencent.mm.sdk.platformtools.x8.O(jSONObjectOptJSONObject.optString("value"), 0));
                    arrayList.add(iDKey);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "parse json array faild : %s", e16.getMessage());
            }
            if (arrayList.size() > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, true, false);
                y0Var.j5(y2Var, "reportIDKey:ok", null);
            } else {
                y0Var.j5(y2Var, "reportIDKey:fail", null);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:337:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x03b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.webview.ui.tools.jsapi.y0] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r2v0, types: [gj4.a, gj4.y2] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v46, types: [com.tencent.mm.plugin.webview.ui.tools.media.b1] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r39v11 */
    /* JADX WARN: Type inference failed for: r39v12 */
    /* JADX WARN: Type inference failed for: r39v16 */
    /* JADX WARN: Type inference failed for: r39v18 */
    /* JADX WARN: Type inference failed for: r39v19 */
    /* JADX WARN: Type inference failed for: r39v2, types: [int] */
    /* JADX WARN: Type inference failed for: r39v20 */
    /* JADX WARN: Type inference failed for: r39v21 */
    /* JADX WARN: Type inference failed for: r39v22 */
    /* JADX WARN: Type inference failed for: r39v23 */
    /* JADX WARN: Type inference failed for: r39v24 */
    /* JADX WARN: Type inference failed for: r39v25 */
    /* JADX WARN: Type inference failed for: r39v27 */
    /* JADX WARN: Type inference failed for: r39v28 */
    /* JADX WARN: Type inference failed for: r39v29 */
    /* JADX WARN: Type inference failed for: r39v32 */
    /* JADX WARN: Type inference failed for: r39v33 */
    /* JADX WARN: Type inference failed for: r39v34 */
    /* JADX WARN: Type inference failed for: r39v35 */
    /* JADX WARN: Type inference failed for: r39v5 */
    /* JADX WARN: Type inference failed for: r39v7 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [int] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [int] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r4v11, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v8, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Object[], java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r80v0, types: [com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean C1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r80, gj4.y2 r81, com.tencent.mm.protocal.JsapiPermissionWrapper r82) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1897
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.C1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean C2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        Bundle bundleB = gj4.y2.b(y2Var.f247333a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "operate video player  params %s", y2Var.f247333a);
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = y0Var.f175455x;
            if (z0Var != null) {
                z0Var.callback(200003, bundleB);
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doOperateVideoPlayer exception" + e16.getMessage(), null);
        }
        y0Var.j5(y2Var, "operateVideoPlayer:ok", null);
        return true;
    }

    public static /* synthetic */ boolean C4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws Resources.NotFoundException, UnsupportedEncodingException {
        y0Var.U5(y2Var, jsapiPermissionWrapper);
        return true;
    }

    public static boolean D(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", com.tencent.mm.plugin.appbrand.jsapi.finder.g0.NAME, null);
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        ((com.tencent.mm.plugin.websearch.r0) s0VarSa).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "openFinderProfile %s", map);
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "userName");
        String strE2 = com.tencent.mm.plugin.websearch.o1.e(map, "reportExtraInfo");
        Intent intent = new Intent();
        intent.putExtra("finder_username", strE);
        intent.putExtra("report_scene", 14);
        boolean z16 = true;
        intent.putExtra("key_enter_profile_type", 1);
        intent.putExtra("key_extra_info", strE2);
        if (com.tencent.mm.plugin.websearch.o1.d(map, "isInsideFinder", 0) != 1 && !com.tencent.mm.plugin.websearch.o1.c(map, "isInsideFinder", false)) {
            z16 = false;
        }
        int iD = com.tencent.mm.plugin.websearch.o1.d(map, "commentScene", 0);
        intent.putExtra("key_is_in_finder", z16);
        intent.putExtra("key_entry_type", iD);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(6, 2, 32, intent);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1.f11528a.t(com.tencent.mm.sdk.platformtools.a3.f181960a, intent);
        return false;
    }

    public static boolean D0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        ((l20.e) ((m20.e) bv4.n0.c(m20.e.class))).getClass();
        if (com.tencent.mm.model.gdpr.g.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "eu user just return fail", null);
            y0Var.j5(y2Var, "add_contact:fail EU user failed", null);
            return true;
        }
        String str = (String) y2Var.f247333a.get(gl.d4.COL_USERNAME);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "user name is null or nil", null);
            y0Var.j5(y2Var, "add_contact:fail", null);
            return false;
        }
        String str2 = (String) y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        String str3 = (String) y2Var.f247333a.get("profileReportInfo");
        String str4 = (String) y2Var.f247333a.get("scenenote");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doQuicklyAddContact scene = %s, sceneNote = %s", str2, str4);
        int iO = com.tencent.mm.sdk.platformtools.x8.O(str2, 91);
        qo4.a aVar = new qo4.a();
        aVar.f338453a = str3;
        aVar.f338454b = 4;
        aVar.f338455c = str4;
        aVar.f338456d = (String) y2Var.f247333a.get("finderBuffer");
        aVar.f338457e = (String) y2Var.f247333a.get("searchClickId");
        aVar.f338459g = false;
        com.tencent.mm.sdk.platformtools.x3.h(new a1(y0Var, ((xp4.p) ((qo4.m1) bv4.n0.c(qo4.m1.class))).aa(y0Var.f175432d, str, iO, new z0(y0Var, y2Var), aVar)));
        return true;
    }

    public static boolean D1(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        if (y2Var == null || y2Var.f247333a == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "wcpaySecurityCrosscutBack fail", null);
            y0Var.j5(y2Var, "wcpay_security_crosscut_back:fail", null);
        }
        ((mq4.p) bv4.n0.c(mq4.p.class)).startJSApiWCPaySecurityCrosscut(y2Var.f247333a);
        try {
            Bundle bundle = new Bundle();
            y0Var.f175455x.Ta();
            y0Var.f175455x.b(bundle);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        y0Var.j5(y2Var, "wcpay_security_crosscut_back:ok", null);
        y0Var.f175452u = false;
        return false;
    }

    public static boolean D2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa();
        r0Var.getClass();
        int i16 = y0Var.A;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "getSearchHistory count %d, webviewId %d", 20, Integer.valueOf(i16));
        com.tencent.mm.plugin.websearch.p0 p0Var = new com.tencent.mm.plugin.websearch.p0(r0Var, null);
        p0Var.f233111c = "";
        p0Var.f233117i = 20;
        p0Var.f233121m = r0Var.f171592e;
        p0Var.f171584s = i16;
        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(8, p0Var);
        return false;
    }

    public static boolean D4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("desc");
        String str2 = (String) y2Var.f247333a.get("img_url");
        String currentUrl = (String) y2Var.f247333a.get("link");
        try {
            if (com.tencent.mm.sdk.platformtools.x8.K0(currentUrl)) {
                currentUrl = y0Var.f175455x.getCurrentUrl();
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "Get current url fail. exception : %s", e16.getMessage());
        }
        String strY6 = y0Var.y6(currentUrl);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strY6)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "link is null or nil.", null);
            y0Var.j5(y2Var, "shareWeiboApp:fail", null);
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                str = ((String) y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) + " " + strY6;
            }
            HashMap map = new HashMap();
            map.put("type", 0);
            map.put("openLBS", 0);
            com.tencent.mm.sdk.platformtools.m6 m6Var = com.tencent.mm.pluginsdk.ui.tools.z8.f181549a;
            map.put("content", ba.a(str));
            map.put("url", ba.a(str2));
            map.put("thumbnailurl", ba.a(str2));
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("weibo://t.qq.com/proxy/write"));
            StringBuilder sb6 = new StringBuilder("TencentWeibo://Edit?from=weixin&");
            sb6.append(com.tencent.mm.pluginsdk.ui.tools.z8.c(map));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "Uri : %s", sb6.toString());
            intent.putExtra("microblog.intent.extra.ACTION", sb6.toString());
            intent.setFlags(268435456);
            if (com.tencent.mm.sdk.platformtools.x8.I0(y0Var.f175432d, intent, true, false)) {
                try {
                    Context context = y0Var.f175432d;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler", "doShareWeiboApp", "(Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Lcom/tencent/mm/protocal/JsapiPermissionWrapper;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler", "doShareWeiboApp", "(Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Lcom/tencent/mm/protocal/JsapiPermissionWrapper;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    y0Var.j5(y2Var, "shareWeiboApp:ok", null);
                } catch (Exception e17) {
                    y0Var.j5(y2Var, "shareWeiboApp:fail", null);
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e17, "", new Object[0]);
                }
            } else {
                y0Var.j5(y2Var, "shareWeiboApp:fail", null);
            }
        }
        return true;
    }

    public static boolean E(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.f175452u = false;
        ((com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa()).f(y2Var.f247333a);
        return false;
    }

    public static boolean E0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("consumedCardId");
        String str2 = (String) y2Var.f247333a.get("consumedCode");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doConsumedShareCard consumedCardId is " + str, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doConsumedShareCard failed, illegal params (id : %s, code : %s)", str, str2);
            y0Var.j5(y2Var, "consumedShareCard:fail", null);
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("key_from_scene", 1);
        intent.putExtra("key_consumed_card_id", str);
        intent.putExtra("key_consumed_Code", str2);
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        oq4.l.n(y0Var.f175432d, "card", ".sharecard.ui.CardConsumeSuccessUI", intent, 29);
        return true;
    }

    public static boolean E1(y0 y0Var, gj4.y2 y2Var) {
        String strC;
        int i16;
        int i17;
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetBackgroundAudioState()", null);
        String str = (String) ((HashMap) y2Var.f247333a).get("albumId");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("needLastPlayInfo"), 0);
        String str2 = (String) ((HashMap) y2Var.f247333a).get("url");
        String strC2 = !com.tencent.mm.sdk.platformtools.x8.K0(str2) ? qj4.b.c(str2) : null;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            strC = null;
        } else {
            if (com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l == null) {
                synchronized (com.tencent.mm.plugin.webview.ui.tools.media.b1.class) {
                    if (com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l == null) {
                        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        com.tencent.mm.plugin.webview.ui.tools.media.b1 b1Var = new com.tencent.mm.plugin.webview.ui.tools.media.b1(context, null);
                        com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l = b1Var;
                        IListener iListener = b1Var.f175694f;
                        if (iListener != null) {
                            iListener.alive();
                        }
                    }
                }
            }
            strC = com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l.c(str, strC2);
        }
        if (y0Var.u6(y2Var)) {
            y0Var.H6(false);
            iv0.r rVarB = iv0.m.b();
            if (rVarB != null) {
                iv0.o oVarA = iv0.m.a();
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    com.tencent.mm.plugin.webview.ui.tools.media.z0 z0Var = com.tencent.mm.plugin.webview.ui.tools.media.b1.f175687k;
                    yx6 yx6VarE = z0Var.a().e(rVarB.f272608e);
                    String str3 = yx6VarE != null ? yx6VarE.f415617g : null;
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str3) || iO == 1) {
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                            com.tencent.mm.plugin.webview.ui.tools.media.b1 b1VarA = z0Var.a();
                            synchronized (b1VarA) {
                                strC = b1VarA.c(com.tencent.mm.sdk.platformtools.y3.t(b1VarA.f175693e, "currentAlbumIdKey_" + strC2 + '}', null, 2, null), strC2);
                            }
                        } else {
                            strC = z0Var.a().c(str3, strC2);
                        }
                    }
                    str = str3;
                }
                if (com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l == null) {
                    synchronized (com.tencent.mm.plugin.webview.ui.tools.media.b1.class) {
                        if (com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l == null) {
                            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                            kotlin.jvm.internal.o.f(context2, "getContext(...)");
                            com.tencent.mm.plugin.webview.ui.tools.media.b1 b1Var2 = new com.tencent.mm.plugin.webview.ui.tools.media.b1(context2, null);
                            com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l = b1Var2;
                            IListener iListener2 = b1Var2.f175694f;
                            if (iListener2 != null) {
                                iListener2.alive();
                            }
                        }
                    }
                }
                yx6 yx6VarE2 = com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l.e(rVarB.f272608e);
                String str4 = yx6VarE2 != null ? yx6VarE2.f415616f : null;
                if (oVarA != null) {
                    i16 = oVarA.f272599a;
                    i17 = oVarA.f272600b;
                } else {
                    i16 = -1;
                    i17 = -1;
                }
                if (oVarA != null && !"stop".equals(oVarA.f272603e) && i16 >= 0 && i17 >= 0) {
                    int i18 = i16 / 1000;
                    int i19 = i17 / 1000;
                    int i26 = oVarA.f272601c;
                    int i27 = i18 > 0 ? (oVarA.f272602d * i18) / 100 : 0;
                    HashMap map = new HashMap();
                    map.put("duration", Integer.valueOf(i18));
                    map.put("currentTime", Integer.valueOf(i19));
                    map.put("paused", Integer.valueOf(i26 == 1 ? 0 : 1));
                    map.put("src", rVarB.f272614n);
                    map.put("buffered", Integer.valueOf(i27));
                    map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, rVarB.f272610g);
                    map.put("epname", rVarB.f272612i);
                    map.put("singer", rVarB.f272611h);
                    map.put("coverImgUrl", rVarB.f272613m);
                    map.put("isLive", 0);
                    map.put("startTime", Integer.valueOf(rVarB.D / 1000));
                    map.put("srcId", rVarB.E);
                    String str5 = rVarB.F;
                    if (str5 == null) {
                        str5 = "";
                    }
                    map.put("protocol", str5);
                    map.put("webUrl", rVarB.f272616p);
                    map.put("playState", oVarA.f272603e);
                    map.put("songLyric", rVarB.f272617q);
                    map.put("playbackRate", Double.valueOf(rVarB.K));
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
                        map.put("audioListState", strC);
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                        map.put("audioId", str4);
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        map.put("albumId", str);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "getBackgroundAudioState ok", null);
                    y0Var.j5(y2Var, "getBackgroundAudioState:ok", map);
                } else if (!y0Var.u5(strC, iO, strC2)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "return parameter is invalid", null);
                    y0Var.j5(y2Var, "getBackgroundAudioState:fail", null);
                }
            } else if (!y0Var.u5(strC, iO, strC2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "currentWrapper is null", null);
                y0Var.j5(y2Var, "getBackgroundAudioState:fail", null);
            }
        } else if (iv0.m.b() != null || !y0Var.u5(strC, iO, strC2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "no permission to do get state", null);
            y0Var.j5(y2Var, "getBackgroundAudioState:fail", null);
        }
        return true;
    }

    public static boolean E2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        ((com.tencent.mm.plugin.websearch.r0) s0VarSa).getClass();
        int iD = com.tencent.mm.plugin.websearch.o1.d(map, "showType", 0);
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "query");
        if (com.tencent.mm.plugin.websearch.o1.d(map, "isDeleteAll", 0) == 1) {
            com.tencent.mm.plugin.fts.d0 d0Var = (com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class));
            if (d0Var.Ra()) {
                SparseArray sparseArray = d0Var.f129200x;
                if (sparseArray.indexOfKey(8) >= 0) {
                    ((es2.w) sparseArray.get(8)).a();
                }
            }
        } else {
            String str = strE + "\u200b" + iD;
            com.tencent.mm.plugin.fts.d0 d0Var2 = (com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class));
            if (d0Var2.Ra()) {
                SparseArray sparseArray2 = d0Var2.f129200x;
                if (sparseArray2.indexOfKey(8) >= 0) {
                    ((es2.w) sparseArray2.get(8)).e(str);
                }
            }
        }
        return false;
    }

    public static boolean E3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        iv4.a.a(new b5(y0Var, y2Var));
        return true;
    }

    public static boolean E4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        if (y0Var.f175432d instanceof MMActivity) {
            String str = (String) y2Var.f247333a.get("key");
            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("procint"), 0);
            int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("dataint"), 0);
            Intent intent = new Intent();
            intent.putExtra("encryptKey", str);
            intent.putExtra("procInterval", iO);
            intent.putExtra("dataInterval", iO2);
            intent.putExtra("exdevice_airkiss_open_type", 1);
            ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
            oq4.l.n(y0Var.f175432d, "exdevice", ".ui.ExdeviceConnectWifiUI", intent, 19);
        } else {
            y0Var.j5(y2Var, "configWXDeviceWiFi:fail", null);
        }
        return true;
    }

    public static boolean F(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws Throwable {
        mh4.a2 a2Var;
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) s0VarSa;
        r0Var.getClass();
        int iD = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 201);
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(((HashMap) map).get("webview_instance_id"), -1);
        HashMap map2 = (HashMap) r0Var.f171597m;
        if (map2.get(Integer.valueOf(iD)) == null) {
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(lh3.l.a(), mh4.a2.a(iD));
            byte[] bArrO = com.tencent.mm.vfs.w6.O(r6Var.o(), 0, (int) r6Var.z());
            try {
                a74 a74Var = new a74();
                a74Var.parseFrom(bArrO);
                a2Var = new mh4.a2();
                try {
                    a2Var.f305008a = a74Var.f394500d;
                    a2Var.f305009b = a74Var.f394501e;
                    a2Var.f305010c = a74Var.f394502f;
                    a2Var.f305011d = a74Var.f394503g;
                    a2Var.f305012e = a74Var.f394504h;
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                a2Var = null;
            }
            if (a2Var != null) {
                map2.put(Integer.valueOf(iD), a2Var);
            }
        }
        mh4.a2 a2Var2 = (mh4.a2) map2.get(Integer.valueOf(iD));
        boolean z16 = true;
        if (a2Var2 != null) {
            ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).ya(iO1, a2Var2.f305009b, 1, a2Var2.f305011d + a2Var2.f305010c <= System.currentTimeMillis() / 1000 ? 1 : 0, a2Var2.f305012e);
            if (a2Var2.f305011d + a2Var2.f305010c > System.currentTimeMillis() / 1000) {
                z16 = false;
            }
        }
        if (z16) {
            rg0.j1.d().a(1866, r0Var);
            mh4.p1 p1Var = new mh4.p1(map, iD, 0);
            p1Var.f305262h = com.tencent.mm.plugin.websearch.o1.d(map, "webview_instance_id", -1);
            rg0.j1.d().g(p1Var);
        }
        return false;
    }

    public static boolean F0(y0 y0Var, gj4.y2 y2Var) {
        String string;
        y0Var.getClass();
        String str = (String) ((HashMap) y2Var.f247333a).get("key");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "getLocalData:fail_key_is_null", null);
            return true;
        }
        try {
            String currentUrl = y0Var.f175455x.getCurrentUrl();
            String str2 = new String(Base64.encode(str.getBytes(), 0));
            String strC = y0Var.f175459z.c(currentUrl);
            com.tencent.mm.plugin.webview.model.n4 n4VarFa = com.tencent.mm.plugin.webview.modeltools.z.Fa();
            n4VarFa.getClass();
            String strE = com.tencent.mm.sdk.platformtools.x8.E(currentUrl);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLocalDataStorage", "get value by key = %s, appid = %s, domin = %s", str2, strC, strE);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || com.tencent.mm.sdk.platformtools.x8.K0(strC) || com.tencent.mm.sdk.platformtools.x8.K0(currentUrl) || com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
                string = null;
            } else {
                int iHashCode = (strC + strE + str2).hashCode();
                StringBuilder sb6 = new StringBuilder("select value from WebviewLocalData where recordId = ");
                sb6.append(iHashCode);
                String string2 = sb6.toString();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLocalDataStorage", string2, null);
                Cursor cursorRawQuery = n4VarFa.rawQuery(string2, new String[0]);
                if (cursorRawQuery == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLocalDataStorage", "get cursor is null", null);
                    string = null;
                } else {
                    string = cursorRawQuery.moveToFirst() ? cursorRawQuery.getString(0) : null;
                    cursorRawQuery.close();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLocalDataStorage", "get value : %s for key : %s", string, str2);
                }
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                y0Var.j5(y2Var, "getLocalData:fail", null);
                return true;
            }
            String str3 = new String(Base64.decode(string.getBytes(), 0));
            HashMap map = new HashMap();
            map.put("data", str3);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "get local data, key = %s, value = %s", str2, str3);
            y0Var.j5(y2Var, "getLocalData:ok", map);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "get url failed : %s", e16.getMessage());
            y0Var.j5(y2Var, "getLocalData:fail", null);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object[], java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    public static boolean F1(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        String str;
        ?? r66;
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doSetBackgroundAudioStateMV()", null);
        y0Var.H6(false);
        String strC = (String) y2Var.f247333a.get("appId");
        if (y0Var.f175440n != null) {
            if (TextUtils.isEmpty(strC)) {
                strC = y0Var.f175440n.getString("jsapi_args_appid");
            }
            if (TextUtils.isEmpty(strC)) {
                strC = y0Var.f175459z.c(y0Var.o6());
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "appId:%s", strC);
        gj4.e3.a(y2Var.f247563h, false, null, strC);
        String str2 = (String) y2Var.f247333a.get("url");
        String strC2 = !com.tencent.mm.sdk.platformtools.x8.K0(str2) ? qj4.b.c(str2) : null;
        String str3 = (String) y2Var.f247333a.get("src");
        String str4 = (String) y2Var.f247333a.get("lowbandSrc");
        String str5 = (String) y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String str6 = (String) y2Var.f247333a.get("epname");
        String str7 = (String) y2Var.f247333a.get("singer");
        String str8 = (String) y2Var.f247333a.get("coverImgUrl");
        String str9 = (String) y2Var.f247333a.get("webUrl");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("startTime"), 0);
        String str10 = (String) y2Var.f247333a.get("srcId");
        String str11 = (String) y2Var.f247333a.get("protocol");
        String str12 = (String) y2Var.f247333a.get("musicbar_url");
        boolean zF = jsapiPermissionWrapper.f(ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR);
        String str13 = strC;
        String str14 = (String) y2Var.f247333a.get("songLyric");
        String str15 = (String) y2Var.f247333a.get("src_username");
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("needStartMusicUI"), 0);
        double dK = com.tencent.mm.sdk.platformtools.x8.K((String) y2Var.f247333a.get("playbackRate"), 1.0f);
        double dK2 = com.tencent.mm.sdk.platformtools.x8.K((String) y2Var.f247333a.get("volume"), 1.0f);
        if (dK < 0.5d || dK > 2.0d) {
            dK = 1.0d;
        }
        if (TextUtils.isEmpty(str14)) {
            str = strC2;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "songLyric is empty", null);
        } else {
            str = strC2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "songLyric:%s", str14);
        }
        String str16 = str8 == null ? "" : str8;
        String str17 = (String) y2Var.f247333a.get("mid");
        String str18 = (String) y2Var.f247333a.get("mvMusicGenre");
        String str19 = (String) y2Var.f247333a.get("mvIdentification");
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) y2Var.f247333a.get("mvIssueDate"), 0L);
        long jU2 = com.tencent.mm.sdk.platformtools.x8.U((String) y2Var.f247333a.get("mvDuration"), 0L);
        String str20 = (String) y2Var.f247333a.get(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO);
        String str21 = (String) y2Var.f247333a.get("mvObjectId");
        String str22 = (String) y2Var.f247333a.get("mvNonceId");
        String str23 = (String) y2Var.f247333a.get("mvCoverUrl");
        String str24 = (String) y2Var.f247333a.get("mvMakerFinderNickname");
        String str25 = (String) y2Var.f247333a.get("musicOperationUrl");
        String str26 = (String) y2Var.f247333a.get("sceneNote");
        String str27 = (String) y2Var.f247333a.get("musicAppId");
        String str28 = !TextUtils.isEmpty(str27) ? str27 : str13;
        double d16 = dK;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "src : %s, title : %s, singer : %s, coverImgUrl : %s, webUrl : %s, startTime:%d, protocol:%s, barBackToWebView:%b, musicbar_url:%s, playbackRate:%f, volume:%f", str3, str5, str7, str16, str9, Integer.valueOf(iO), str11, Boolean.valueOf(zF), str12, Double.valueOf(dK), Double.valueOf(dK2));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "genre:%s, identification:%s, issueDate:%d, duration:%d, extraInfo:%s, mvObjectId:%s, mvNonceId:%s, mvCoverUrl:%s, mvMakerFinderNickname:%s, sceneNote:%s, musicAppId:%s", str18, str19, Long.valueOf(jU), Long.valueOf(jU2), str20, str21, str22, str23, str24, str26, str27);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3) || com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "setBackgroundAudioStateMv fail, src or title is null", null);
            y0Var.j5(y2Var, "setBackgroundAudioStateMv:fail, src or title is null", null);
            return true;
        }
        if (str14 != null && str14.length() > 32768) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "setBackgroundAudioState fail, src or title is null", null);
            y0Var.j5(y2Var, "setBackgroundAudioStateMv:fail", null);
            return true;
        }
        String str29 = "" + str3.hashCode();
        iv0.r rVarA = iv0.s.a(10, str16, str5, str7, str9, str4, str3, "" + str3.hashCode(), vj0.b.D(), py2.a.a() + str16.hashCode(), str6, str28);
        rVarA.C = str;
        rVarA.D = iO * 1000;
        rVarA.E = str10;
        rVarA.F = str11;
        rVarA.H = str12;
        rVarA.f272617q = str14;
        rVarA.I = str15;
        rVarA.K = d16;
        rVarA.L = (float) dK2;
        rVarA.P = str17;
        rh4 rh4Var = new rh4();
        rh4Var.set(0, str21);
        rh4Var.set(1, str22);
        rh4Var.set(2, str23);
        rh4Var.set(3, str24);
        rh4Var.set(14, str5);
        rh4Var.set(4, str7);
        rh4Var.set(16, str16);
        rh4Var.set(5, str6);
        rh4Var.set(8, Long.valueOf(jU));
        int i16 = (int) jU2;
        rh4Var.set(10, Integer.valueOf(i16));
        rh4Var.set(9, str19);
        rh4Var.set(6, str20);
        rh4Var.set(15, str14);
        rh4Var.set(7, str18);
        rh4Var.set(11, str17);
        iv0.t tVarA = iv0.t.a(str29, rh4Var);
        ((g50.e) ((h50.e) bv4.n0.c(h50.e.class))).getClass();
        iv0.u.d(rVarA, tVarA);
        boolean z16 = rVarA.b(iv0.m.b()) && iv0.m.c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "needStartMusicUI :%d", Integer.valueOf(iO2));
        if (z16) {
            r66 = 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "The same music is playing", null);
            iv0.m.k(rVarA);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "play the music", null);
            iv0.m.i(rVarA);
            if (iO2 == 1) {
                Intent intent = new Intent();
                intent.putExtra("key_scene", 8);
                oq4.l.j(y0Var.f175432d, "music", ".ui.MusicMainUI", intent, null);
                r66 = 0;
            } else if (iO2 == 2) {
                Intent intent2 = new Intent();
                intent2.putExtra("key_mv_song_name", str5);
                intent2.putExtra("key_mv_song_lyric", str14);
                intent2.putExtra("key_mv_album_cover_url", str16);
                intent2.putExtra("key_mv_feed_id", str21);
                intent2.putExtra("key_mv_nonce_id", str22);
                intent2.putExtra("key_mv_cover_url", str23);
                intent2.putExtra("key_mv_poster", str24);
                intent2.putExtra("key_mv_singer_name", str7);
                intent2.putExtra("key_mv_album_name", str6);
                intent2.putExtra("key_mv_music_genre", str18);
                intent2.putExtra("key_mv_issue_date", jU + "");
                intent2.putExtra("key_mv_identification", str19);
                intent2.putExtra("key_mv_extra_info", str20);
                intent2.putExtra("key_mv_music_duration", i16);
                intent2.putExtra("key_mv_music_operation_url", str25);
                intent2.putExtra("key_mv_song_mid", str17);
                intent2.putExtra("key_mv_scene_note", str26);
                vh4 vh4Var = new vh4();
                String string = UUID.randomUUID().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                vh4Var.f412525e = string;
                vh4Var.f412524d = 22;
                vh4Var.f412527g = str29;
                try {
                    intent2.putExtra("key_mv_report_data", vh4Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
                }
                intent2.setFlags(268435456);
                r66 = 0;
                oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "mv", ".ui.MusicMvMainUI", intent2, null);
            } else {
                r66 = 0;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "setBackgroundAudioStateMV ok", r66);
        y0Var.j5(y2Var, "setBackgroundAudioStateMv:ok", r66);
        return true;
    }

    public static boolean F2(y0 y0Var, gj4.y2 y2Var) throws JSONException {
        y0Var.f175452u = false;
        xa0.z zVar = (xa0.z) bv4.n0.c(xa0.z.class);
        Map map = y2Var.f247333a;
        ((wa0.u) zVar).getClass();
        ja6 ja6Var = new ja6();
        ja6Var.f402226n = com.tencent.mm.plugin.websearch.o1.e(map, "query");
        ja6Var.f402224i = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 21);
        ja6Var.f402230r = UUID.randomUUID().toString();
        ja6Var.f402225m = com.tencent.mm.plugin.websearch.o1.e(map, "searchId");
        if (com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a) && !com.tencent.mm.sdk.platformtools.w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            ja6Var.f402232t = true;
        }
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "videoId");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(com.tencent.mm.plugin.websearch.o1.e(map, "videoUrls"));
            if (jSONArray.length() > 0) {
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    oa6 oa6Var = new oa6();
                    oa6Var.f406399d = jSONArray.getString(i16);
                    arrayList.add(oa6Var);
                }
            }
        } catch (JSONException unused) {
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
            ma6 ma6Var = new ma6();
            ja6Var.f402227o = ma6Var;
            ma6Var.f404802d = com.tencent.mm.plugin.websearch.o1.e(map, FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            ja6Var.f402227o.f404804f = com.tencent.mm.plugin.websearch.o1.e(map, "thumbUrl");
            ja6Var.f402227o.f404805g = com.tencent.mm.plugin.websearch.o1.d(map, "mediaDuration", 0);
            ma6 ma6Var2 = ja6Var.f402227o;
            ma6Var2.f404806h = strE;
            ma6Var2.f404821y = com.tencent.mm.plugin.websearch.o1.e(map, "strPlayCount");
            ja6Var.f402227o.f404809n = com.tencent.mm.plugin.websearch.o1.e(map, "shareUrl");
            ja6Var.f402227o.f404810o = com.tencent.mm.plugin.websearch.o1.e(map, "shareTitle");
            ja6Var.f402227o.f404822z = com.tencent.mm.plugin.websearch.o1.e(map, "titleUrl");
            ja6Var.f402227o.f404811p = com.tencent.mm.plugin.websearch.o1.e(map, "shareDesc");
            ja6Var.f402227o.f404813q = com.tencent.mm.plugin.websearch.o1.e(map, "shareImgUrl");
            ja6Var.f402227o.f404814r = com.tencent.mm.plugin.websearch.o1.e(map, "shareString");
            ja6Var.f402227o.f404815s = com.tencent.mm.plugin.websearch.o1.e(map, "shareStringUrl");
            ja6Var.f402227o.f404816t = com.tencent.mm.plugin.websearch.o1.e(map, oa.b.SOURCE);
            ja6Var.f402227o.f404817u = com.tencent.mm.plugin.websearch.o1.e(map, "sourceUrl");
            ma6 ma6Var3 = ja6Var.f402227o;
            String strE2 = com.tencent.mm.plugin.websearch.o1.e(map, "relevant_category");
            long jLongValue = -1;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strE2)) {
                try {
                    jLongValue = Long.valueOf(strE2).longValue();
                } catch (Exception unused2) {
                }
            }
            ma6Var3.f404818v = jLongValue;
            ja6Var.f402227o.f404819w = com.tencent.mm.plugin.websearch.o1.e(map, "shareOpenId");
            ja6Var.f402227o.G = com.tencent.mm.plugin.websearch.o1.e(map, "docID");
            ma6 ma6Var4 = ja6Var.f402227o;
            String strE3 = com.tencent.mm.plugin.websearch.o1.e(map, "videoSize");
            long jLongValue2 = 0;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strE3)) {
                try {
                    jLongValue2 = Long.valueOf(strE3).longValue();
                } catch (Exception unused3) {
                }
            }
            ma6Var4.f404801J = jLongValue2;
            ja6Var.f402227o.E = SystemClock.elapsedRealtime();
            ja6Var.f402227o.A = com.tencent.mm.plugin.websearch.o1.d(map, "itemType", 0);
            ja6Var.f402227o.L = com.tencent.mm.plugin.websearch.o1.d(map, "switchFlag", 0);
            if (com.tencent.mm.sdk.platformtools.x8.K0(ja6Var.f402227o.f404804f)) {
                ja6Var.f402227o.f404804f = "http://shp.qpic.cn/qqvideo_ori/0/" + ja6Var.f402227o.f404806h + String.format("_%s_%s/0", Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX), Integer.valueOf(CdnLogic.kAppTypeNewLife));
            }
            try {
                JSONObject jSONObject = new JSONObject(com.tencent.mm.plugin.websearch.o1.e(map, "block"));
                ja6Var.f402227o.H = jSONObject.optLong("resultType");
                ja6Var.f402227o.I = jSONObject.optLong("type");
            } catch (JSONException unused4) {
            }
            ja6Var.f402227o.f404820x = com.tencent.mm.plugin.websearch.o1.e(map, "expand");
            ja6Var.f402227o.K.addAll(arrayList);
            oa6 oa6VarF = h94.b0.f(arrayList);
            if (oa6VarF != null) {
                ma6 ma6Var5 = ja6Var.f402227o;
                ma6Var5.f404803e = oa6VarF.f406399d;
                ma6Var5.U = oa6VarF.f406400e;
            }
            String strE4 = com.tencent.mm.plugin.websearch.o1.e(map, "show_tag_list");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strE4)) {
                try {
                    ja6Var.f402227o.D.addAll(h94.b0.b(new JSONArray(strE4)));
                } catch (JSONException unused5) {
                }
            }
            ja6Var.f402223h = ja6Var.f402227o.f404818v;
            ja6Var.f402220e = com.tencent.mm.plugin.websearch.o1.e(map, "expand");
            ja6Var.f402221f = ja6Var.f402225m;
            ma6 ma6Var6 = ja6Var.f402227o;
            ja6Var.f402219d = ma6Var6.f404806h;
            if (ja6Var.f402223h == 100203) {
                ma6Var6.f404807i = v2helper.VOIP_ENC_HEIGHT_LV1;
                ma6Var6.f404808m = 640;
            } else {
                ma6Var6.f404807i = com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX;
                ma6Var6.f404808m = CdnLogic.kAppTypeNewLife;
            }
            String strE5 = com.tencent.mm.plugin.websearch.o1.e(map, "videoChannelTitle");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(ja6Var.f402227o.f404814r)) {
                long j16 = ja6Var.f402223h;
                if (j16 == 100202 || j16 == 100204 || j16 == 100205) {
                    gt5 gt5Var = new gt5();
                    ja6Var.f402228p = gt5Var;
                    gt5Var.f400290i = strE5;
                }
            }
            String strE6 = com.tencent.mm.plugin.websearch.o1.e(map, "extReqParams");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strE6)) {
                try {
                    JSONArray jSONArray2 = new JSONArray(strE6);
                    for (int i17 = 0; i17 < jSONArray2.length(); i17++) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i17);
                        t20 t20Var = new t20();
                        t20Var.f410410d = jSONObject2.optString("key", "");
                        t20Var.f410411e = jSONObject2.optInt("uintValue", 0);
                        t20Var.f410412f = jSONObject2.optString("textValue", "");
                        ja6Var.f402229q.add(t20Var);
                    }
                } catch (Exception unused6) {
                }
            }
        }
        tb0.u0 u0Var = (tb0.u0) bv4.n0.c(tb0.u0.class);
        Context context = y0Var.f175432d;
        ((sb0.e3) u0Var).getClass();
        mh4.l2.r(context, ja6Var);
        HashMap map2 = new HashMap();
        map2.put("ret", 0);
        y0Var.j5(y2Var, "0", map2);
        return false;
    }

    public static Map F3(y0 y0Var, JSONObject jSONObject) {
        y0Var.getClass();
        HashMap map = new HashMap();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    public static boolean F4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        HashMap map = new HashMap();
        try {
            ExDeviceGetCurrentSSIDEvent exDeviceGetCurrentSSIDEvent = new ExDeviceGetCurrentSSIDEvent();
            exDeviceGetCurrentSSIDEvent.f51479g.f214144a = true;
            exDeviceGetCurrentSSIDEvent.e();
            dl.u5 u5Var = exDeviceGetCurrentSSIDEvent.f51480h;
            if (u5Var.f214210a) {
                map.put("currentSSID", u5Var.f214211b);
                y0Var.j5(y2Var, "getCurrentSSID:ok", map);
            } else {
                map.put("err_desc", "not on wifi");
                y0Var.j5(y2Var, "getCurrentSSID:fail", map);
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getCurrentSSID:fail", null);
            map.put("err_desc", "not on wifi");
            y0Var.j5(y2Var, "getCurrentSSID:fail", map);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean G(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r17, gj4.y2 r18, com.tencent.mm.protocal.JsapiPermissionWrapper r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.G(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean G0(y0 y0Var, gj4.y2 y2Var) {
        String str;
        y0Var.getClass();
        String str2 = (String) ((HashMap) y2Var.f247333a).get("key");
        String str3 = (String) ((HashMap) y2Var.f247333a).get("data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "set local data, key = %s, data = %s", str2, str3);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            y0Var.j5(y2Var, "setLocalData:fail_param_should_not_null", null);
            return true;
        }
        if (str2.length() > 1024 || str3.length() > 1024) {
            y0Var.j5(y2Var, "setLocalData:fail_param_lenght_too_long", null);
            return true;
        }
        try {
            String currentUrl = y0Var.f175455x.getCurrentUrl();
            byte[] bArrEncode = Base64.encode(str2.getBytes(), 0);
            byte[] bArrEncode2 = Base64.encode(str3.getBytes(), 0);
            String str4 = new String(bArrEncode);
            String str5 = new String(bArrEncode2);
            String strC = y0Var.f175459z.c(currentUrl);
            com.tencent.mm.plugin.webview.model.n4 n4VarFa = com.tencent.mm.plugin.webview.modeltools.z.Fa();
            n4VarFa.getClass();
            String strE = com.tencent.mm.sdk.platformtools.x8.E(currentUrl);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLocalDataStorage", "set data, key = %s, value = %s, url = %s, appId = %s, domin = %s", str4, str5, currentUrl, strC, strE);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str4) || com.tencent.mm.sdk.platformtools.x8.K0(currentUrl) || com.tencent.mm.sdk.platformtools.x8.K0(strC) || com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
                str = "fail_params_invalid";
            } else {
                int iHashCode = (strC + strE + str4).hashCode();
                String str6 = "select count(*) from WebviewLocalData where appId = '" + strC + "' and domin = '" + strE + "'";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLocalDataStorage", str6, null);
                Cursor cursorRawQuery = n4VarFa.rawQuery(str6, new String[0]);
                if (cursorRawQuery == null) {
                    com.tencent.mm.plugin.webview.model.m4 m4Var = new com.tencent.mm.plugin.webview.model.m4();
                    m4Var.field_appId = strC;
                    m4Var.field_domin = strE;
                    m4Var.field_key = str4;
                    m4Var.field_value = str5;
                    m4Var.field_recordId = iHashCode;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLocalDataStorage", "insert data, ret = %b", Boolean.valueOf(n4VarFa.insert(m4Var)));
                } else {
                    if (cursorRawQuery.moveToFirst()) {
                        int i16 = cursorRawQuery.getInt(0);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLocalDataStorage", "now count = %d", Integer.valueOf(i16));
                        cursorRawQuery.close();
                        if (i16 >= 5) {
                            str = "fail_exceed_max_count";
                        } else {
                            String str7 = "select count(*) from WebviewLocalData where recordId =" + iHashCode;
                            Cursor cursorRawQuery2 = n4VarFa.rawQuery(str7, new String[0]);
                            if (cursorRawQuery2 != null) {
                                if (cursorRawQuery2.moveToFirst()) {
                                    int i17 = cursorRawQuery2.getInt(0);
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLocalDataStorage", "sql = %s, count = %d", str7, Integer.valueOf(i17));
                                    cursorRawQuery2.close();
                                    if (i17 > 0) {
                                        String str8 = "update WebviewLocalData set value = '" + str5 + "' where recordId =" + iHashCode;
                                        boolean zExecSQL = n4VarFa.execSQL("WebviewLocalData", str8);
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLocalDataStorage", "sql = %s, ret = %b", str8, Boolean.valueOf(zExecSQL));
                                        str = zExecSQL ? "ok" : "fail";
                                    }
                                }
                                cursorRawQuery2.close();
                            }
                            cursorRawQuery = cursorRawQuery2;
                        }
                    }
                    cursorRawQuery.close();
                    com.tencent.mm.plugin.webview.model.m4 m4Var2 = new com.tencent.mm.plugin.webview.model.m4();
                    m4Var2.field_appId = strC;
                    m4Var2.field_domin = strE;
                    m4Var2.field_key = str4;
                    m4Var2.field_value = str5;
                    m4Var2.field_recordId = iHashCode;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLocalDataStorage", "insert data, ret = %b", Boolean.valueOf(n4VarFa.insert(m4Var2)));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doSetLocalData retValue = %s", str);
            y0Var.j5(y2Var, "setLocalData:".concat(str), null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "get url failed : %s", e16.getMessage());
            y0Var.j5(y2Var, "setLocalData:fail", null);
            return true;
        }
    }

    public static boolean G1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.H6(true);
        if (com.tencent.mm.plugin.webview.ui.tools.media.h1.f175726c == null) {
            synchronized (com.tencent.mm.plugin.webview.ui.tools.media.h1.class) {
                if (com.tencent.mm.plugin.webview.ui.tools.media.h1.f175726c == null) {
                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    com.tencent.mm.plugin.webview.ui.tools.media.h1.f175726c = new com.tencent.mm.plugin.webview.ui.tools.media.h1(context, null);
                }
            }
        }
        com.tencent.mm.plugin.webview.ui.tools.media.h1 h1Var = com.tencent.mm.plugin.webview.ui.tools.media.h1.f175726c;
        y0Var.u6(y2Var);
        synchronized (h1Var) {
            HashMap map = new HashMap();
            r9 r9Var = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("sourceType"), 0) == 1 ? r9.f383294e : null;
            map.put("bizAudioPlayerEnable", Boolean.valueOf(((Boolean) ((oh5.n) ((ht.k0) ((yt.d3) bv4.n0.c(yt.d3.class))).f264736e).getValue()).booleanValue()));
            vj.o6 o6VarA = h1Var.a();
            kotlin.jvm.internal.o.f(o6VarA, "<get-audioService>(...)");
            kb0 kb0VarT1 = vj.o6.t1(o6VarA, r9Var, null, null, null, 14, null);
            if (kb0VarT1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewTingHelper", "no playing item", null);
                map.put("status", "idle");
                map.put("err_code", 0);
                y0Var.j5(y2Var, y2Var.f247564i + ":ok", map);
                return false;
            }
            vj.o6 o6VarA2 = h1Var.a();
            kotlin.jvm.internal.o.f(o6VarA2, "<get-audioService>(...)");
            ka kaVarGa = ((f74.a) o6VarA2).ga(r9Var, null, null, null);
            String strE = kb0VarT1.d().e();
            vj.o6 o6VarA3 = h1Var.a();
            kotlin.jvm.internal.o.f(o6VarA3, "<get-audioService>(...)");
            float fB2 = vj.o6.b2(o6VarA3, r9Var, null, null, null, 14, null);
            vj.o6 o6VarA4 = h1Var.a();
            kotlin.jvm.internal.o.f(o6VarA4, "<get-audioService>(...)");
            float fDa = ((f74.a) o6VarA4).da(r9Var, null, null, null);
            if (kaVarGa == ka.f383151f || fB2 < 0.0f || fDa < 0.0f) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewTingHelper", "getTingAudioState audio is stop duration=" + fB2 + ", position=" + fDa, null);
            }
            float f16 = fB2 / 1000.0f;
            float f17 = fDa / 1000.0f;
            kotlin.jvm.internal.o.f(h1Var.a(), "<get-audioService>(...)");
            float fAa = f16 > 0.0f ? (((f74.a) r5).aa(r9Var, null, null, null) * f16) / 100 : 0.0f;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
                kotlin.jvm.internal.o.d(strE);
                map.put("categoryId", strE);
            }
            map.put("currentTime", Float.valueOf(f17));
            map.put("buffered", Float.valueOf(fAa));
            map.put("duration", Float.valueOf(f16));
            map.put("status", f74.m.f226833a.a(kaVarGa));
            vj.o6 o6VarA5 = h1Var.a();
            kotlin.jvm.internal.o.f(o6VarA5, "<get-audioService>(...)");
            float fMd = vj.o6.md(o6VarA5, r9Var, null, null, null, 14, null);
            if (fMd < 0.5f || fMd > 2.0f) {
                fMd = 1.0f;
            }
            map.put("playRate", Float.valueOf(fMd));
            vj.o6 o6VarA6 = h1Var.a();
            kotlin.jvm.internal.o.f(o6VarA6, "<get-audioService>(...)");
            String string = ((f74.a) o6VarA6).ma(kb0VarT1, f16, null, null, null, null).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            map.put("item", string);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("item");
            String string2 = jSONArray.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            map.put("__json_key_set", string2);
            Objects.toString(map.get("status"));
            kb0VarT1.b();
            Objects.toString(map.get("item"));
            map.put("err_code", 0);
            vj.o6 o6VarA7 = h1Var.a();
            kotlin.jvm.internal.o.f(o6VarA7, "<get-audioService>(...)");
            do5.v vVarUd = vj.o6.ud(o6VarA7, r9Var, null, null, null, 14, null);
            if (vVarUd != null) {
                do5.t tVarA = do5.t.f215197d.a(UR_A847.UR_DD9F(((do5.w) vVarUd).getCppPointer()));
                JSONObject jSONObject = new JSONObject();
                if (tVarA == do5.t.f215200g) {
                    jSONObject.put("shutdownType", "whenEnd");
                } else if (tVarA == do5.t.f215199f) {
                    jSONObject.put("shutdownType", "afterMins");
                    jSONObject.put("time", UR_A847.UR_AA3C(((do5.w) vVarUd).getCppPointer()));
                    long jUR_E76F = UR_A847.UR_E76F(((do5.w) vVarUd).getCppPointer()) - System.currentTimeMillis();
                    if (jUR_E76F < 0) {
                        jUR_E76F = 0;
                    }
                    jSONObject.put("leftTime", jUR_E76F);
                }
                if (jSONObject.length() > 0) {
                    map.put("shutdown", jSONObject);
                }
            }
            y0Var.j5(y2Var, y2Var.f247564i + ":ok", map);
            return true;
        }
    }

    public static boolean G2(final y0 y0Var, final gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        String str;
        String strK6;
        String str2;
        String str3;
        y0Var.getClass();
        if (com.tencent.mm.sdk.platformtools.a0.c()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddDownloadTask fail, GP Version not allowed to download", null);
            y0Var.j5(y2Var, "system:access_denied", null);
            return true;
        }
        String str4 = (String) ((HashMap) y2Var.f247333a).get("task_name");
        String str5 = (String) ((HashMap) y2Var.f247333a).get("task_url");
        String str6 = (String) ((HashMap) y2Var.f247333a).get("alternative_url");
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) ((HashMap) y2Var.f247333a).get("task_size"), 0L);
        String str7 = (String) ((HashMap) y2Var.f247333a).get("file_md5");
        String str8 = (String) ((HashMap) y2Var.f247333a).get("extInfo");
        String str9 = (String) ((HashMap) y2Var.f247333a).get("fileType");
        String str10 = (String) ((HashMap) y2Var.f247333a).get("appid");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str10)) {
            str = "appid";
            strK6 = y0Var.k6((String) ((HashMap) y2Var.f247333a).get("url"));
        } else {
            str = "appid";
            strK6 = str10;
        }
        String str11 = (String) ((HashMap) y2Var.f247333a).get("package_name");
        String str12 = (String) ((HashMap) y2Var.f247333a).get("thumb_url");
        String str13 = (String) ((HashMap) y2Var.f247333a).get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("download_type"), 0);
        boolean zIsTeenMode = ((vj.w6) rg0.j1.s(vj.w6.class)).isTeenMode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddDownloadTask, md5 = " + str7 + ", url = " + str5 + ", extinfo = " + str8 + ", fileType = " + str9 + ", isTeenMode = " + zIsTeenMode, null);
        if (zIsTeenMode) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(y0Var.f175432d);
            y0Var.j5(y2Var, "add_download_task:cancel", null);
            return true;
        }
        Bundle bundle = y0Var.f175440n;
        if (bundle != null) {
            int i16 = bundle.getInt("key_download_restrict", 0);
            str3 = str9;
            String string = y0Var.f175440n.getString("key_function_id", "");
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                str2 = str7;
            } else {
                str2 = str7;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14596, string, Integer.valueOf(i16), 0);
            }
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "not allow to download file", null);
                y0Var.j5(y2Var, "add_download_task:fail", null);
                return true;
            }
        } else {
            str2 = str7;
            str3 = str9;
        }
        if (!com.tencent.mm.sdk.platformtools.w4.s(y0Var.f175432d)) {
            y0Var.j5(y2Var, "add_download_task:fail_network_not_connected", null);
            com.tencent.mm.sdk.platformtools.x3.h(new o4(y0Var));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddDownloadTask fail, network not ready", null);
            y0Var.S6(strK6, 803, str8);
            return true;
        }
        if (!rg0.j1.u().l()) {
            y0Var.j5(y2Var, "add_download_task:fail_sdcard_not_ready", null);
            com.tencent.mm.sdk.platformtools.x3.h(new p4(y0Var));
            y0Var.S6(strK6, 804, str8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddDownloadTask fail, sdcard not ready", null);
            return true;
        }
        if (jU > 0) {
            ((gx.t1) ((hx.u1) bv4.n0.c(hx.u1.class))).getClass();
            if (!com.tencent.mm.plugin.downloader.model.u0.a(jU)) {
                ((gx.t1) ((hx.u1) bv4.n0.c(hx.u1.class))).getClass();
                if (!com.tencent.mm.plugin.downloader.model.u0.c(jU)) {
                    y0Var.j5(y2Var, "add_download_task:fail_sdcard_has_not_enough_space", null);
                    com.tencent.mm.sdk.platformtools.x3.h(new q4(y0Var));
                    y0Var.S6(strK6, 804, str8);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddDownloadTask fail, not enough space, require size = " + jU, null);
                    return true;
                }
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddDownloadTask fail, url is null", null);
            y0Var.j5(y2Var, "add_download_task:fail_invalid_url", null);
            y0Var.S6(strK6, 700, str8);
            return true;
        }
        Intent intent = new Intent();
        intent.setClass(y0Var.f175432d, WebViewDownloadUI.class);
        intent.putExtra("task_name", str4);
        intent.putExtra("task_download_type", iO);
        intent.putExtra("app_developer", (String) ((HashMap) y2Var.f247333a).get("developer"));
        intent.putExtra("app_version", (String) ((HashMap) y2Var.f247333a).get("app_version"));
        intent.putExtra("app_desc", (String) ((HashMap) y2Var.f247333a).get("app_desc"));
        intent.putExtra("app_privacy_url", (String) ((HashMap) y2Var.f247333a).get("privacy_agreement_url"));
        intent.putExtra("app_permission_url", (String) ((HashMap) y2Var.f247333a).get("permission_url"));
        intent.putExtra("task_url", str5);
        intent.putExtra("alternative_url", str6);
        intent.putExtra("task_size", jU);
        intent.putExtra("file_md5", str2);
        intent.putExtra("extInfo", str8);
        intent.putExtra("fileType", str3);
        intent.putExtra(str, strK6);
        intent.putExtra("package_name", str11);
        intent.putExtra("thumb_url", str12);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str13);
        intent.putExtra("page_url", (String) ((HashMap) y2Var.f247333a).get("url"));
        intent.putExtra("page_scene", 0);
        intent.addFlags(268435456);
        Context context = y0Var.f175432d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler", "doAddDownloadTask", "(Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Lcom/tencent/mm/protocal/JsapiPermissionWrapper;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler", "doAddDownloadTask", "(Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Lcom/tencent/mm/protocal/JsapiPermissionWrapper;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<AddDownloadTaskEvent> iListener = new IListener<AddDownloadTaskEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.jsapi.MsgHandler$38
            {
                this.__eventId = 1058823164;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AddDownloadTaskEvent addDownloadTaskEvent = (AddDownloadTaskEvent) iEvent;
                HashMap map = null;
                if (!(addDownloadTaskEvent instanceof AddDownloadTaskEvent)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "mismatched event", null);
                    return false;
                }
                dl.j jVar = addDownloadTaskEvent.f51316g;
                if (jVar.f213203a != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "not jsapi api callback", null);
                    return false;
                }
                boolean z16 = jVar.f213204b;
                gj4.y2 y2Var2 = y2Var;
                y0 y0Var2 = this.f174838e;
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddDownloadTask callback, cancel", null);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(jVar.f213206d)) {
                        map = new HashMap();
                        map.put("detail_err_msg", jVar.f213206d);
                    }
                    y0Var2.j5(y2Var2, "add_download_task:cancel", map);
                    return false;
                }
                if (jVar.f213205c > 0) {
                    HashMap map2 = new HashMap();
                    map2.put("download_id", Long.valueOf(jVar.f213205c));
                    map2.put("detail_err_msg", jVar.f213206d);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddDownloadTask callback, ok", null);
                    y0Var2.j5(y2Var2, "add_download_task:ok", map2);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddDownloadTask callback, failed", null);
                    y0Var2.j5(y2Var2, "add_download_task:fail", null);
                }
                y0Var2.M.dead();
                return false;
            }
        };
        y0Var.M = iListener;
        iListener.alive();
        return true;
    }

    public static boolean G3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) y2Var.f247333a.get("download_id"), -1L);
        com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 1000);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doInstallDownloadTask, downloadId = " + jU, null);
        if (jU <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doInstallDownloadTask fail, invalid downloadId = " + jU, null);
            y0Var.j5(y2Var, "install_download_task:fail", null);
            return true;
        }
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jU);
        if (aVarC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doInstallDownloadTask fail, info is null", null);
            y0Var.j5(y2Var, "install_download_task:fail", null);
            return true;
        }
        int i16 = aVarC.field_status;
        if (i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doInstallDownloadTask fail, apilevel not supported", null);
            y0Var.j5(y2Var, "install_download_task:fail_apilevel_too_low", null);
            return true;
        }
        if (i16 != 3) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doInstallDownloadTask fail, invalid status = " + aVarC.field_status, null);
            y0Var.j5(y2Var, "install_download_task:fail", null);
            return true;
        }
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        os1.a aVarC2 = com.tencent.mm.plugin.downloader.model.m0.c(jU);
        if (aVarC2 != null) {
            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0);
            int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("uiarea"), 0);
            int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("notice_id"), 0);
            int iO4 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get(TPDownloadProxyEnum.USER_SSID), 0);
            aVarC2.field_scene = iO;
            aVarC2.field_uiarea = iO2;
            aVarC2.field_noticeId = iO3;
            aVarC2.field_ssid = iO4;
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.m0.k(aVarC2);
        }
        String str = (String) y2Var.f247333a.get("sourceInfo");
        String str2 = (String) y2Var.f247333a.get("bizInfo");
        m70.a.f302915a.b(aVarC.field_downloadUrl, str2);
        hx.f1 f1Var = (hx.f1) bv4.n0.c(hx.f1.class);
        long j16 = aVarC.field_downloadId;
        c5 c5Var = new c5(y0Var, str2, str, y2Var);
        ((gx.a) f1Var).getClass();
        rs1.l.a(j16, false, c5Var);
        return true;
    }

    public static boolean G4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws JSONException, NumberFormatException, UnsupportedEncodingException {
        if (y0Var.f175432d instanceof MMActivity) {
            new WalletJsapiData(y2Var.f247333a);
            PayUProceedPayEvent payUProceedPayEvent = new PayUProceedPayEvent();
            payUProceedPayEvent.f51959g.getClass();
            payUProceedPayEvent.e();
            y0Var.mmOnActivityResult(21, -1, null);
        }
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        return true;
    }

    public static List G6(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            linkedList.add(jSONArray.optString(i16));
        }
        return linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:510:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x05a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean H(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r34, gj4.y2 r35, com.tencent.mm.protocal.JsapiPermissionWrapper r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.H(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean H0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r9, gj4.y2 r10) {
        /*
            r9.getClass()
            java.lang.String r0 = "MicroMsg.MsgHandler"
            r1 = 0
            com.tencent.mm.plugin.webview.stub.z0 r2 = r9.f175455x     // Catch: java.lang.Exception -> L76
            java.lang.String r2 = r2.getCurrentUrl()     // Catch: java.lang.Exception -> L76
            com.tencent.mm.plugin.webview.model.n4 r3 = com.tencent.mm.plugin.webview.modeltools.z.Fa()
            com.tencent.mm.plugin.webview.ui.tools.jsapi.r r4 = r9.f175459z
            java.lang.String r4 = r4.c(r2)
            r3.getClass()
            java.lang.String r5 = com.tencent.mm.sdk.platformtools.x8.E(r2)
            java.lang.Object[] r6 = new java.lang.Object[]{r4, r2, r5}
            java.lang.String r7 = "MicroMsg.WebViewLocalDataStorage"
            java.lang.String r8 = "appid = %s, url = %s, domin = %s"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r6)
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r6 != 0) goto L61
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto L61
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r2 == 0) goto L3b
            goto L61
        L3b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "delete from WebviewLocalData where appId = '"
            r2.<init>(r6)
            r2.append(r4)
            java.lang.String r4 = "' and domin = '"
            r2.append(r4)
            r2.append(r5)
            java.lang.String r4 = "'"
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "WebviewLocalData"
            boolean r2 = r3.execSQL(r4, r2)
            if (r2 == 0) goto L61
            java.lang.String r2 = "ok"
            goto L63
        L61:
            java.lang.String r2 = "fail"
        L63:
            java.lang.String r3 = "doClearLocalData retValue = %s"
            java.lang.Object[] r4 = new java.lang.Object[]{r2}
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r4)
            java.lang.String r0 = "clearLocalData:"
            java.lang.String r0 = r0.concat(r2)
            r9.j5(r10, r0, r1)
            goto L89
        L76:
            r2 = move-exception
            java.lang.String r2 = r2.getMessage()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "get url failed : %s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r2)
            java.lang.String r0 = "clearLocalData:fail"
            r9.j5(r10, r0, r1)
        L89:
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.H0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:391:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x082b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean H1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r54, gj4.y2 r55) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.H1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean H2(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r14, gj4.y2 r15) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.H2(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean H3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("specificview");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenSpecificView fail, invalid specificview", null);
            y0Var.j5(y2Var, "specific_view:fail", null);
            return true;
        }
        Bundle bundle = new Bundle();
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("webview_scene"), 0);
        String str2 = (String) y2Var.f247333a.get("url");
        String str3 = (String) y2Var.f247333a.get("extinfo");
        bundle.putInt("webview_scene", iO);
        bundle.putString("url", str2);
        bundle.putString("extinfo", str3);
        ((com.tencent.mm.app.p7) wi4.a.f392260a).getClass();
        boolean zD = ((com.tencent.mm.app.plugin.j) qo4.x1.a()).d(y0Var.f175432d, str, bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenSpecificView, targetView = %s, ret = %b", str, Boolean.valueOf(zD));
        if (zD) {
            y0Var.j5(y2Var, "specific_view:ok", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenSpecificView, targetView not supported in current wechat version", null);
        y0Var.j5(y2Var, "specific_view:not_supported", null);
        return true;
    }

    public static boolean H4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doVerifyWCPayPassword JSOAUTH", null);
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        if (y0Var.f175432d instanceof MMActivity) {
            WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
            Intent intent = new Intent();
            intent.putExtra("appId", walletJsapiData.f181669d);
            intent.putExtra("timeStamp", walletJsapiData.f181673h);
            intent.putExtra("nonceStr", walletJsapiData.f181672g);
            intent.putExtra("packageExt", walletJsapiData.f181674i);
            intent.putExtra("signtype", walletJsapiData.f181671f);
            intent.putExtra("paySignature", walletJsapiData.f181678p);
            intent.putExtra("url", walletJsapiData.f181680r);
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
            intent.putExtra("pay_channel", walletJsapiData.f181684v);
            ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
            oq4.l.o(y0Var.f175432d, "wallet_core", ".ui.WalletCheckPwdUI", intent, 20, false);
        }
        return true;
    }

    public static boolean I(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws JSONException {
        y0Var.f175452u = false;
        mh4.r0 r0VarMa = com.tencent.mm.plugin.webview.modeltools.z.ma();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.e0 e0Var = (com.tencent.mm.plugin.websearch.e0) r0VarMa;
        e0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewImageLogic", "getSearchSnsImageList", null);
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "data");
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(map.get("webview_instance_id"), -1);
        try {
            JSONArray jSONArray = new JSONArray(strE);
            JSONArray jSONArray2 = new JSONArray();
            String str = null;
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                String string = jSONObject.getString(gl.d4.COL_ID);
                String string2 = jSONObject.getString("objectXmlDesc");
                int i17 = jSONObject.getInt(oa.b.INDEX);
                TimeLineObject timeLineObjectDa = ((pq3.u4) ((cw3.o0) bv4.n0.c(cw3.o0.class))).da(string2);
                if (timeLineObjectDa.ContentObj.f408750h.size() > i17) {
                    q84 q84Var = (q84) timeLineObjectDa.ContentObj.f408750h.get(i17);
                    SnsImageDownloadedEvent snsImageDownloadedEvent = new SnsImageDownloadedEvent();
                    wv wvVar = snsImageDownloadedEvent.f52156g;
                    wvVar.f214502a = 3;
                    wvVar.f214504c = q84Var.f408099d;
                    snsImageDownloadedEvent.e();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewImageLogic", "generatePath: %s", snsImageDownloadedEvent.f52156g.f214505d);
                    if (com.tencent.mm.vfs.w6.k(snsImageDownloadedEvent.f52156g.f214505d)) {
                        str = "weixin://fts/sns?path=" + com.tencent.mm.vfs.w6.i(snsImageDownloadedEvent.f52156g.f214505d, false);
                    } else {
                        synchronized (e0Var.f171508e) {
                            HashSet hashSet = e0Var.f171508e.containsKey(q84Var.f408099d) ? (HashSet) e0Var.f171508e.get(q84Var.f408099d) : new HashSet();
                            hashSet.add(string);
                            e0Var.f171508e.put(q84Var.f408099d, hashSet);
                            e0Var.f171511h.put(q84Var.f408099d, Integer.valueOf(iO1));
                        }
                        SnsImageDownloadedEvent snsImageDownloadedEvent2 = new SnsImageDownloadedEvent();
                        wv wvVar2 = snsImageDownloadedEvent2.f52156g;
                        wvVar2.f214502a = 1;
                        wvVar2.f214503b = q84Var;
                        snsImageDownloadedEvent2.e();
                    }
                    if (str != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(gl.d4.COL_ID, string);
                        jSONObject2.put("src", str);
                        jSONArray2.put(jSONObject2);
                        str = null;
                    }
                }
            }
            if (jSONArray2.length() > 0) {
                ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).Ba(iO1, 0, jSONArray2.toString());
            }
        } catch (JSONException unused) {
        }
        return false;
    }

    public static boolean I0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("selectMode"), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doSelectSingleContact selectedMode:%d", Integer.valueOf(iO));
        Intent intent = new Intent();
        if (iO == 1) {
            intent.putExtra("Select_Conv_Type", TPReportParams.LIVE_STEP_PLAY);
            intent.putExtra("jsapi_select_mode", 1);
        } else {
            intent.putExtra("Select_Conv_Type", 259);
        }
        intent.putExtra("select_is_ret", true);
        intent.putExtra("Select_block_List", nt0.w1.s());
        intent.putExtra("scene_from", 4);
        Context context = y0Var.f175432d;
        if (context instanceof MMActivity) {
            oq4.l.w((MMActivity) context, ".ui.transmit.SelectConversationUI", intent, 30, y0Var);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:669:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:794:0x090e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean I1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r28, gj4.y2 r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.I1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean I2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "do open offline pay view", null);
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        ob0.o oVar = (ob0.o) bv4.n0.c(ob0.o.class);
        Context context = y0Var.f175432d;
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        ((nb0.q) oVar).getClass();
        Intent intent = new Intent();
        intent.putExtra("appId", walletJsapiData.f181669d);
        intent.putExtra("timeStamp", walletJsapiData.f181673h);
        intent.putExtra("nonceStr", walletJsapiData.f181672g);
        intent.putExtra("packageExt", walletJsapiData.f181674i);
        intent.putExtra("signtype", walletJsapiData.f181671f);
        intent.putExtra("paySignature", walletJsapiData.f181678p);
        intent.putExtra("url", walletJsapiData.f181680r);
        intent.putExtra("key_from_scene", 6);
        intent.putExtra("pay_channel", walletJsapiData.f181684v);
        oq4.l.n(context, "offline", ".ui.WalletOfflineEntranceUI", intent, 60);
        return true;
    }

    public static void I3(y0 y0Var) {
        y0Var.getClass();
        try {
            y0Var.f175455x.f1(12, new Bundle(0));
            y0Var.f175455x.f1(11, new Bundle(0));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "clearCloseWindowConfirmDialogInfo, exception = %s", e16);
        }
    }

    public static boolean I4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper, int[] iArr) {
        y0Var.j5(y2Var, "startMonitoringBeacons:ok", null);
        return true;
    }

    public static boolean J(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws JSONException {
        y0Var.f175452u = false;
        mh4.r0 r0VarMa = com.tencent.mm.plugin.webview.modeltools.z.ma();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.e0 e0Var = (com.tencent.mm.plugin.websearch.e0) r0VarMa;
        e0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewImageLogic", "getSearchImageList", null);
        int iD = com.tencent.mm.plugin.websearch.o1.d(map, "requestType", 0);
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "data");
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(map.get("webview_instance_id"), -1);
        boolean zY = com.tencent.mm.sdk.platformtools.w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a);
        try {
            if (iD != 1) {
                JSONArray jSONArray = new JSONArray(strE);
                JSONArray jSONArray2 = new JSONArray();
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    JSONObject jSONObject2 = new JSONObject();
                    String string = jSONObject.getString(gl.d4.COL_ID);
                    String string2 = jSONObject.getString("imageUrl");
                    jSONObject2.put(gl.d4.COL_ID, string);
                    jSONObject2.put("src", string2);
                    jSONArray2.put(jSONObject2);
                }
                ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).Ba(iO1, 0, jSONArray2.toString());
            } else {
                JSONArray jSONArray3 = new JSONArray(strE);
                JSONArray jSONArray4 = new JSONArray();
                String strOptString = null;
                for (int i17 = 0; i17 < jSONArray3.length(); i17++) {
                    JSONObject jSONObject3 = jSONArray3.getJSONObject(i17);
                    int iOptInt = jSONObject3.optInt("emojiType");
                    String strOptString2 = jSONObject3.optString(gl.d4.COL_ID);
                    if (iOptInt == 2) {
                        FTSEmojiDownloadedEvent fTSEmojiDownloadedEvent = new FTSEmojiDownloadedEvent();
                        p9 p9Var = fTSEmojiDownloadedEvent.f51579g;
                        p9Var.f213819a = 3;
                        p9Var.f213825g = jSONObject3.optString("md5");
                        fTSEmojiDownloadedEvent.f51579g.f213820b = jSONObject3.optString("designerId");
                        fTSEmojiDownloadedEvent.f51579g.f213823e = jSONObject3.optString("aesKey");
                        fTSEmojiDownloadedEvent.f51579g.f213824f = jSONObject3.optString("encryptUrl");
                        fTSEmojiDownloadedEvent.f51579g.f213826h = jSONObject3.optString("productID");
                        fTSEmojiDownloadedEvent.f51579g.f213822d = jSONObject3.optString("express");
                        fTSEmojiDownloadedEvent.f51579g.f213821c = jSONObject3.optString("imageUrl");
                        fTSEmojiDownloadedEvent.e();
                        if (com.tencent.mm.vfs.w6.k(fTSEmojiDownloadedEvent.f51580h.f213907a)) {
                            strOptString = "weixin://fts/emoji?path=" + fTSEmojiDownloadedEvent.f51580h.f213907a;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewImageLogic", "path=%s", fTSEmojiDownloadedEvent.f51580h.f213907a);
                        } else if (zY) {
                            synchronized (e0Var.f171509f) {
                                HashSet hashSet = e0Var.f171509f.containsKey(fTSEmojiDownloadedEvent.f51579g.f213825g) ? (HashSet) e0Var.f171509f.get(fTSEmojiDownloadedEvent.f51579g.f213825g) : new HashSet();
                                hashSet.add(strOptString2);
                                e0Var.f171509f.put(fTSEmojiDownloadedEvent.f51579g.f213825g, hashSet);
                                e0Var.f171512i.put(fTSEmojiDownloadedEvent.f51579g.f213825g, Integer.valueOf(iO1));
                            }
                            fTSEmojiDownloadedEvent.f51579g.f213819a = 1;
                            fTSEmojiDownloadedEvent.e();
                        } else {
                            strOptString = jSONObject3.optString("imageUrl");
                        }
                        if (strOptString != null) {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put(gl.d4.COL_ID, strOptString2);
                            jSONObject4.put("src", strOptString);
                            jSONArray4.put(jSONObject4);
                            strOptString = null;
                        }
                    } else if (iOptInt == 4) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put(gl.d4.COL_ID, strOptString2);
                        if (zY) {
                            jSONObject5.put("src", jSONObject3.optString(ShareConstants.DEXMODE_RAW));
                        } else {
                            jSONObject5.put("src", jSONObject3.optString("imageUrl"));
                        }
                        jSONArray4.put(jSONObject5);
                    } else {
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put(gl.d4.COL_ID, strOptString2);
                        jSONObject6.put("src", jSONObject3.optString("imageUrl"));
                        jSONArray4.put(jSONObject6);
                    }
                }
                if (jSONArray4.length() > 0) {
                    ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).Ba(iO1, 0, jSONArray4.toString());
                }
            }
        } catch (JSONException | Exception unused) {
        }
        return false;
    }

    public static boolean J0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doSendAppMsgToSpecifiedContact", null);
        String str = (String) y2Var.f247333a.get(Scopes.OPEN_ID);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSendAppMsgToSpecifiedContact openid is null", null);
            y0Var.j5(y2Var, "sendAppMessageToSpecifiedContact:fail", null);
            return true;
        }
        String string = (String) y2Var.f247333a.get("appId");
        if (y0Var.f175440n != null && TextUtils.isEmpty(string)) {
            string = y0Var.f175440n.getString("jsapi_args_appid");
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSendAppMsgToSpecifiedContact appid is null", null);
            y0Var.j5(y2Var, "sendAppMessageToSpecifiedContact:fail", null);
            return true;
        }
        y0Var.f175434f = y0Var.p5(y2Var, false);
        com.tencent.mm.plugin.webview.model.o1 o1Var = new com.tencent.mm.plugin.webview.model.o1(string, str);
        rg0.j1.d().a(q81.c.CTRL_INDEX, new l1(y0Var, y2Var, string));
        rg0.j1.d().g(o1Var);
        Context context = y0Var.f175432d;
        y0Var.f175435g = tw4.e1.P(context, js4.m.a(context).getString(R.string.yv), js4.m.a(y0Var.f175432d).getString(R.string.zq), true, true, new m1(y0Var, o1Var));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean J1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r24, gj4.y2 r25, com.tencent.mm.protocal.JsapiPermissionWrapper r26) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.J1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean J2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        Object[] objArr = new Object[5];
        String str = (String) y2Var.f247333a.get("appid");
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = walletJsapiData.f181673h;
        objArr[2] = walletJsapiData.f181672g;
        objArr[3] = walletJsapiData.f181674i;
        objArr[4] = walletJsapiData.f181671f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "appid %s timeStamp %s nonceStr %s packageExt %s signType %s", objArr);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "isKindaBankCardManagerEnable", null);
        ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("bankCard", ITransmitKvData.create(), new w2(y0Var));
        y0Var.j5(y2Var, "openWCPayCardList:ok", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, mq4.x.f306284a, "openWCPayCardList:ok");
        return true;
    }

    public static void J3(y0 y0Var, String str, String str2, String str3) {
        y0Var.getClass();
        com.tencent.mm.feature.emoji.api.x5 x5Var = (com.tencent.mm.feature.emoji.api.x5) bv4.n0.c(com.tencent.mm.feature.emoji.api.x5.class);
        ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
        String strG = ru1.m.g();
        ((com.tencent.mm.feature.emoji.o0) x5Var).getClass();
        String strP = EmojiLogic.p(strG, "", str);
        IEmojiInfo iEmojiInfoFa = ((com.tencent.mm.feature.emoji.k0) ((com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class))).fa(str);
        if (iEmojiInfoFa == null && com.tencent.mm.vfs.w6.k(strP)) {
            int i16 = com.tencent.mm.sdk.platformtools.y1.c(strP) ? 2 : 1;
            ((com.tencent.mm.feature.emoji.k0) ((com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class))).getClass();
            EmojiInfo emojiInfo = new EmojiInfo();
            emojiInfo.field_md5 = str;
            emojiInfo.field_catalog = 65;
            emojiInfo.field_type = i16;
            emojiInfo.field_size = (int) com.tencent.mm.vfs.w6.l(strP);
            emojiInfo.field_temp = 1;
            emojiInfo.field_thumbUrl = str2;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                emojiInfo.field_activityid = str3;
            }
            ((com.tencent.mm.feature.emoji.k0) ((com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class))).aa(emojiInfo);
            iEmojiInfoFa = emojiInfo;
        }
        if (iEmojiInfoFa == null) {
            y0Var.j5(y0Var.f175433e, "addToEmoticon:fail", null);
            return;
        }
        boolean zAa = ((com.tencent.mm.feature.emoji.s0) ((com.tencent.mm.feature.emoji.api.y5) bv4.n0.c(com.tencent.mm.feature.emoji.api.y5.class))).aa(y0Var.f175432d, iEmojiInfoFa, 18, nt0.w1.s());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddAction %b", Boolean.valueOf(zAa));
        if (zAa) {
            y0Var.j5(y0Var.f175433e, "addToEmoticon:ok", null);
        } else {
            y0Var.j5(y0Var.f175433e, "addToEmoticon:fail", null);
        }
    }

    public static boolean J4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper, int[] iArr) {
        y0Var.j5(y2Var, "stopMonitoringBeacons:ok", null);
        return true;
    }

    public static boolean K(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws JSONException {
        y0Var.getClass();
        HashMap map = new HashMap();
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map2 = y2Var.f247333a;
        ((com.tencent.mm.plugin.websearch.r0) s0VarSa).getClass();
        try {
            JSONArray jSONArray = new JSONArray(com.tencent.mm.plugin.websearch.o1.e(map2, "data"));
            JSONArray jSONArray2 = new JSONArray();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                String string = jSONObject.has(gl.d4.COL_ID) ? jSONObject.getString(gl.d4.COL_ID) : "";
                String string2 = jSONObject.has("userName") ? jSONObject.getString("userName") : "";
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                String strC = nt0.x1.c(string2);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(gl.d4.COL_ID, string);
                jSONObject2.put("userName", string2);
                jSONObject2.put("displayName", strC);
                jSONArray2.put(jSONObject2);
            }
            map.put("ret", 0);
            map.put("data", jSONArray2.toString());
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.FTSWebViewLogic", e16, "", new Object[0]);
        }
        y0Var.j5(y2Var, "getSearchDisplayName:ok", map);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean K0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r17, gj4.y2 r18, com.tencent.mm.protocal.JsapiPermissionWrapper r19) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.K0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean K1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r6, gj4.y2 r7) {
        /*
            r6.getClass()
            java.lang.String r0 = "setScreenOrientation:fail"
            java.util.Map r1 = r7.f247333a
            java.lang.String r2 = "orientation"
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r1 != 0) goto L16
            java.lang.String r1 = ""
        L16:
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            r3 = 1
            if (r2 != 0) goto L54
            java.lang.String r2 = "horizontal"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L27
            r1 = 0
            goto L55
        L27:
            java.lang.String r2 = "vertical"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L32
            r1 = r3
            goto L55
        L32:
            java.lang.String r2 = "sensor"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L3d
            r1 = 4
            goto L55
        L3d:
            java.lang.String r2 = "horizontal_unforced"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L48
            r1 = 1001(0x3e9, float:1.403E-42)
            goto L55
        L48:
            java.lang.String r2 = "vertical_unforced"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L54
            r1 = 1002(0x3ea, float:1.404E-42)
            goto L55
        L54:
            r1 = -1
        L55:
            r2 = 0
            com.tencent.mm.plugin.webview.stub.z0 r4 = r6.f175455x     // Catch: java.lang.Exception -> L76
            if (r4 == 0) goto L72
            android.os.Bundle r4 = new android.os.Bundle     // Catch: java.lang.Exception -> L76
            r4.<init>()     // Catch: java.lang.Exception -> L76
            java.lang.String r5 = "screen_orientation"
            r4.putInt(r5, r1)     // Catch: java.lang.Exception -> L76
            com.tencent.mm.plugin.webview.stub.z0 r1 = r6.f175455x     // Catch: java.lang.Exception -> L76
            r5 = 1009(0x3f1, float:1.414E-42)
            r1.f1(r5, r4)     // Catch: java.lang.Exception -> L76
            java.lang.String r1 = "setScreenOrientation:ok"
            r6.j5(r7, r1, r2)     // Catch: java.lang.Exception -> L76
            goto L91
        L72:
            r6.j5(r7, r0, r2)     // Catch: java.lang.Exception -> L76
            goto L91
        L76:
            r1 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "doSetScreenOrientation exception, "
            r4.<init>(r5)
            java.lang.String r1 = r1.getMessage()
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.lang.String r4 = "MicroMsg.MsgHandler"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r1, r2)
            r6.j5(r7, r0, r2)
        L91:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.K1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean K2(y0 y0Var, gj4.y2 y2Var) {
        Context context = y0Var.f175432d;
        if (context == null || !(context instanceof MMActivity)) {
            return true;
        }
        ((MMActivity) context).mmSetOnActivityResultCallback(y0Var);
        oq4.l.m(y0Var.f175432d, "setting", ".ui.setting.SettingsModifyEmailAddrUI", 58);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean K3(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r12, gj4.y2 r13, com.tencent.mm.protocal.JsapiPermissionWrapper r14) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.K3(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean K4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.plugin.webview.modeltools.g1 g1Var = new com.tencent.mm.plugin.webview.modeltools.g1();
        g1Var.f173201b = (String) ((HashMap) y2Var.f247333a).get("link");
        g1Var.f173200a = (String) ((HashMap) y2Var.f247333a).get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        g1Var.f173203d = (String) ((HashMap) y2Var.f247333a).get("imgUrl");
        g1Var.f173202c = (String) ((HashMap) y2Var.f247333a).get("desc");
        String str = (String) ((HashMap) y2Var.f247333a).get("floatBallTitle");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            Bundle bundle = new Bundle();
            bundle.putString("key_title", str);
            try {
                y0Var.f175455x.callback(72, bundle);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doUpdateAppMsgData remote ex, %s", e16.getMessage());
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(g1Var.f173201b)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doUpdateAppMsgData link not allow to share %s", g1Var.f173201b);
            y0Var.j5(y2Var, "updateAppMessageShareData:fail, link is needed.", null);
            return true;
        }
        if (y0Var.X6(jsapiPermissionWrapper, y2Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doUpdateAppMsgData link not allow to share %s", g1Var.f173201b);
            y0Var.j5(y2Var, "updateAppMessageShareData:fail, link must be in JS secure domain list", null);
            return true;
        }
        String str2 = (String) ((HashMap) y2Var.f247333a).get("url");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doUpdateAppMsgData url %s, imgUrl:%s", str2, g1Var.f173203d);
        com.tencent.mm.plugin.webview.modeltools.i1 i1Var = y0Var.E;
        i1Var.f173234a.put(str2, g1Var);
        String strN6 = y0Var.n6();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strN6)) {
            i1Var.f173234a.put(strN6, g1Var);
        }
        y0Var.j5(y2Var, "updateAppMessageShareData:ok", null);
        return true;
    }

    public static boolean L(y0 y0Var, gj4.y2 msg, JsapiPermissionWrapper jsapiPermissionWrapper) {
        String str;
        boolean z16;
        int color;
        boolean z17;
        boolean z18 = false;
        y0Var.f175452u = false;
        com.tencent.mm.plugin.webview.stub.z0 z0Var = y0Var.f175455x;
        kotlin.jvm.internal.o.g(msg, "msg");
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
        if (com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.e(5)) {
            int iOptInt = msg.f247559d.optInt("itemType", -1);
            Bundle bundle = new Bundle();
            if (iOptInt >= 0) {
                String strOptString = msg.f247559d.optString("jumpUrl");
                kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                bundle.putString("url", strOptString);
                bundle.putInt("item_show_type", iOptInt);
                bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, msg.f247559d.optInt("openScene"));
                bundle.putInt("openType", -1);
                bundle.putString("KPublisherId", msg.f247559d.optString("publishId"));
                bundle.putInt("geta8key_scene", 65);
                bundle.putInt("KPageScene", 1);
                String strE = ((com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa()).e(strOptString);
                if (strE == null) {
                    strE = "";
                }
                String strG = ((com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa()).g(strE);
                if (strG == null) {
                    strG = "";
                }
                bundle.putString("KPageInfo", strG);
                if (iOptInt == 5) {
                    if (msg.f247559d.has("currentInfo")) {
                        bundle.putString("currentInfo", msg.f247559d.optString("currentInfo"));
                    }
                    if (msg.f247559d.has("openScene")) {
                        bundle.putInt("biz_video_scene", msg.f247559d.optInt("openScene"));
                    }
                    bundle.putInt("subscene", msg.f247559d.optInt("subScene", 10000));
                    bundle.putInt("biz_video_session_id", com.tencent.mm.storage.i1.f183472b);
                    bundle.putBoolean("isNativePage", true);
                    JSONObject rawParams = msg.f247559d;
                    kotlin.jvm.internal.o.f(rawParams, "rawParams");
                    if (iOptInt == 5 || iOptInt == 16) {
                        rn0.f1 f1Var = new rn0.f1();
                        f1Var.f347360m = rawParams.optString("srcUserName");
                        f1Var.f347361n = rawParams.optString("srcDisplayName");
                        if (rawParams.has("url")) {
                            f1Var.f347364q.f347509e = rawParams.optString("url");
                        } else if (rawParams.has("jumpUrl")) {
                            f1Var.f347364q.f347509e = rawParams.optString("jumpUrl");
                        }
                        f1Var.f347364q.f347508d = rawParams.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        f1Var.f347364q.f347515n = rawParams.optString("digest");
                        f1Var.f347364q.f347513i = rawParams.optString("cover");
                        rn0.q0 q0Var = f1Var.f347364q;
                        q0Var.f347516o = iOptInt;
                        str = "srcUserName";
                        q0Var.f347512h = rawParams.optInt("pubTime");
                        f1Var.f347364q.f347519q = rawParams.optInt("duration");
                        f1Var.f347364q.E = rawParams.optInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
                        f1Var.f347364q.F = rawParams.optInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
                        f1Var.f347364q.G = rawParams.optString(TPReportKeys.Common.COMMON_VID);
                        f1Var.b(bundle);
                    } else {
                        str = "srcUserName";
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1061L, 20L, 1L, false);
                } else {
                    str = "srcUserName";
                }
                Bundle bundleF1 = z0Var != null ? z0Var.f1(200, bundle) : null;
                if (bundleF1 != null && bundleF1.getBoolean(oa.b.SUCCESS)) {
                    z18 = true;
                }
            } else {
                str = "srcUserName";
            }
            z18 = false;
        } else {
            str = "srcUserName";
        }
        if (z18) {
            return true;
        }
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = msg.f247333a;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) s0VarSa;
        r0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "startSearchItemDetailPage %s", map.toString());
        r0Var.f171598n.f305225d = true;
        boolean zC = com.tencent.mm.plugin.websearch.o1.c(map, "isTeachPage", false);
        boolean zC2 = com.tencent.mm.plugin.websearch.o1.c(map, "isMoreButton", false);
        String str2 = str;
        boolean z19 = com.tencent.mm.plugin.websearch.o1.d(map, "isFeedBack", 0) == 1;
        String strE2 = com.tencent.mm.plugin.websearch.o1.e(map, str2);
        String strE3 = com.tencent.mm.plugin.websearch.o1.e(map, "sessionId");
        HashMap map2 = (HashMap) map;
        String str3 = (String) map2.get("navBarColor");
        int iD = com.tencent.mm.plugin.websearch.o1.d(map, "subType", 0);
        com.tencent.mm.plugin.websearch.o1.e(map, "searchPlaceHolder");
        String strE4 = com.tencent.mm.plugin.websearch.o1.e(map, "jumpUrl");
        String strE5 = com.tencent.mm.plugin.websearch.o1.e(map, "searchClickId");
        int i16 = (com.tencent.mm.sdk.platformtools.x8.K0(strE4) || !(strE4.contains("http://mp.weixin.qq.com/imgretrieval") || strE4.contains("https://mp.weixin.qq.com/imgretrieval"))) ? -1 : 3;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            color = 0;
        } else {
            try {
                color = Color.parseColor(str3);
            } catch (IllegalArgumentException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.FTSWebViewLogic", "startSearchItemDetailPage: " + e16.getMessage(), null);
                z16 = true;
            }
        }
        String str4 = (String) map2.get("statusBarStyle");
        int i17 = y0Var.A;
        if (z19) {
            r0Var.p(com.tencent.mm.plugin.websearch.o1.e(map, "jumpUrl"), i17 != -1 ? ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).aa(i17) : null, 0, "", "", 0, "", 0, 0, "");
        } else {
            int iD2 = com.tencent.mm.plugin.websearch.o1.d(map, "type", 0);
            int iD3 = com.tencent.mm.plugin.websearch.o1.d(map, "opType", 0);
            if (iD3 > 0) {
                if (iD3 == 2) {
                    r0Var.m(r0Var.j(map), zC);
                } else if (iD3 == 3) {
                    mh4.d dVarJ = r0Var.j(map);
                    if (nt0.b2.H(dVarJ.f305057a)) {
                        String strE6 = com.tencent.mm.plugin.websearch.o1.e(map, "url");
                        mh4.n2.a(dVarJ.f305057a);
                        Intent intent = new Intent();
                        intent.putExtra("Chat_User", dVarJ.f305057a);
                        intent.putExtra("finish_direct", true);
                        intent.putExtra("key_temp_session_show_type", 0);
                        intent.putExtra("preChatTYPE", 9);
                        int iO = 7;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(strE6) && !com.tencent.mm.sdk.platformtools.x8.K0(strE6)) {
                            try {
                                iO = com.tencent.mm.sdk.platformtools.x8.O(Uri.parse(strE6).getQueryParameter("openArticleScene"), 7);
                            } catch (Exception e17) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "getOpenArticleSceneFromUrl exp:%s", e17);
                            }
                        }
                        intent.putExtra("KOpenArticleSceneFromScene", iO);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "startSearchItemDetailPageBizChatting openArticleScene:%d", Integer.valueOf(iO));
                        intent.putExtra("specific_chat_from_scene", 3);
                        if (Objects.equals(dVarJ.f305057a, "gh_25d9ac85a4bc") && ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).ya()) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "startSearchItemDetailPageBizChatting with GamePlugin and LiteApp!", null);
                            intent.putExtra("game_plugun_click_time", System.currentTimeMillis());
                            ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).Ka(com.tencent.mm.sdk.platformtools.a3.f181960a, intent);
                        } else {
                            oq4.l.u(com.tencent.mm.sdk.platformtools.a3.f181960a, ".ui.chatting.ChattingUI", intent, null);
                        }
                    } else {
                        r0Var.m(dVarJ, zC);
                    }
                } else if (iD3 == 4) {
                    r0Var.p(com.tencent.mm.plugin.websearch.o1.e(map, "jumpUrl"), i17 != -1 ? ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).aa(i17) : null, 0, "", "", 0, "", 0, 0, "");
                }
            } else {
                if (!zC2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "doStartSearchItemDetailPage: type=%d link=%s", Integer.valueOf(iD2), (String) map2.get("url"));
                    if (iD2 == 1) {
                        z17 = false;
                        r0Var.m(r0Var.j(map), false);
                    } else if (iD2 == 8) {
                        z17 = false;
                        r0Var.o(com.tencent.mm.plugin.websearch.o1.e(map, "snsid"), com.tencent.mm.plugin.websearch.o1.e(map, "objectXmlDesc"), com.tencent.mm.plugin.websearch.o1.e(map, "userName"), com.tencent.mm.plugin.websearch.o1.c(map, "fromMusicItem", false));
                    } else if (iD2 != 32) {
                        String strE7 = com.tencent.mm.plugin.websearch.o1.e(map, "jumpUrl");
                        String strE8 = com.tencent.mm.plugin.websearch.o1.e(map, "publishId");
                        int iD4 = com.tencent.mm.plugin.websearch.o1.d(map, "payScene", 0);
                        int iD5 = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "jump url = %s, publishId = %s, payScene = %d", strE7, strE8, Integer.valueOf(iD4));
                        String strE9 = com.tencent.mm.plugin.websearch.o1.e(map, "cookie");
                        Bundle bundleAa = i17 != -1 ? ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).aa(i17) : null;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(strE7)) {
                            r0Var.q(strE7, bundleAa, color, str4, strE8, iD4, strE2, iD5, iD, strE9, i16, strE5);
                        }
                    } else {
                        r0Var.n(r0Var.i(map));
                    }
                    z16 = z17;
                    return z16;
                }
                String strE10 = com.tencent.mm.plugin.websearch.o1.e(map, "query");
                int iD6 = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
                String strE11 = com.tencent.mm.plugin.websearch.o1.e(map, "searchId");
                Intent intent2 = new Intent();
                intent2.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                intent2.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
                intent2.putExtra("neverGetA8Key", true);
                intent2.putExtra("key_load_js_without_delay", true);
                intent2.putExtra("ftsQuery", strE10);
                intent2.putExtra("ftsType", iD2);
                intent2.putExtra("sessionId", strE3);
                Map mapC = mh4.l2.c(iD6, false, iD2, "");
                try {
                    ((HashMap) mapC).put("query", eo.r0.b(strE10, rv.f32703b));
                } catch (Exception unused) {
                    ((HashMap) mapC).put("query", strE10);
                }
                HashMap map3 = (HashMap) mapC;
                map3.put("searchId", strE11);
                map3.put("sessionId", strE3);
                String strF = mh4.l2.f(com.tencent.mm.sdk.platformtools.x8.D1((String) map3.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0));
                map3.put("subSessionId", strF);
                intent2.putExtra("subSessionId", strF);
                intent2.putExtra("rawUrl", mh4.l2.e(mapC, 0));
                intent2.putExtra("key_session_id", strE3);
                intent2.putExtra("searchId", strE11);
                if (iD6 == 20 || iD6 == 22 || iD6 == 24 || iD6 == 33) {
                    oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "webview", ".ui.tools.fts.MMFTSSOSMoreWebViewUI", intent2, null);
                } else {
                    oq4.l.z(com.tencent.mm.sdk.platformtools.a3.f181960a, intent2, null);
                }
            }
        }
        z17 = false;
        z16 = z17;
        return z16;
    }

    public static boolean L0(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        try {
            Bundle bundle = new Bundle(1);
            bundle.putString("place_holder", "place_holder");
            y0Var.f175455x.Ta();
            y0Var.f175455x.b(bundle);
        } catch (Exception unused) {
        }
        return true;
    }

    public static boolean L1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("base64DataString");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str2 = str == null ? "" : str;
        String str3 = (String) y2Var.f247333a.get("thumbUrl");
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) y2Var.f247333a.get("url");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = (String) y2Var.f247333a.get("activityId");
        String str7 = str6 == null ? "" : str6;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            wi4.a.a(new d1(y0Var, str2, y2Var, str4, str7));
            return true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddToEmoticon base64DataString is null and url is null", null);
            y0Var.j5(y2Var, "addToEmoticon:fail_base64DataString_and_url_is_null", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddToEmoticon use url:%s", str5);
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(y0Var.f175432d.getCacheDir(), rj.k.g(str5.getBytes()));
        if (r6Var.m()) {
            rg0.j1.e().j(new e1(y0Var, r6Var, str4, str7));
            return true;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417285f = r6Var.o();
        fVar.f417304y = new Object[]{r6Var.o()};
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).ga().j(str5, null, fVar.a(), new f1(y0Var, str5, str4, str7, y2Var));
        return true;
    }

    public static boolean L2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        HashMap map = new HashMap();
        map.put("osVersion", Integer.valueOf(Build.VERSION.SDK_INT));
        map.put("cpuCores", Integer.valueOf(q7.b.d()));
        map.put("cpuFreqHz", Integer.valueOf(q7.b.b()));
        map.put("memory", Long.valueOf(q7.b.e(com.tencent.mm.sdk.platformtools.a3.f181960a)));
        map.put("brand", Build.BRAND);
        map.put("model", vn.w0.m());
        y0Var.j5(y2Var, "getSystemInfo:ok", map);
        return true;
    }

    public static void L3(y0 y0Var, boolean z16, Bundle bundle, int i16) {
        y0Var.getClass();
        if (z16) {
            try {
                byte[] byteArray = bundle.getByteArray("key_webview_secret_msg_info");
                if (byteArray != null) {
                    hx6 hx6Var = new hx6();
                    hx6Var.parseFrom(byteArray);
                    hx6Var.f401142i = 3;
                    hx6Var.f401143m = i16;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23341, Integer.valueOf(hx6Var.f401137d), hx6Var.f401138e, Integer.valueOf(hx6Var.f401142i), hx6Var.f401139f, Integer.valueOf(hx6Var.f401140g), hx6Var.f401141h, Integer.valueOf(hx6Var.f401143m));
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "reportSecretMsgLaunchAppResult exception", new Object[0]);
            }
        }
    }

    public static boolean L4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenWCPaySpecificView JSOAUTH", null);
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        if (!(y0Var.f175432d instanceof MMActivity)) {
            return true;
        }
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        Intent intent = new Intent();
        intent.putExtra("appId", walletJsapiData.f181669d);
        intent.putExtra("timeStamp", walletJsapiData.f181673h);
        intent.putExtra("nonceStr", walletJsapiData.f181672g);
        intent.putExtra("packageExt", walletJsapiData.f181674i);
        intent.putExtra("signtype", walletJsapiData.f181671f);
        intent.putExtra("paySignature", walletJsapiData.f181678p);
        intent.putExtra("url", walletJsapiData.f181680r);
        intent.putExtra("pay_channel", walletJsapiData.f181684v);
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        oq4.l.o(y0Var.f175432d, "wallet_index", ".ui.WalletSendC2CMsgUI", intent, 210, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean M(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r16, gj4.y2 r17, com.tencent.mm.protocal.JsapiPermissionWrapper r18) {
        /*
            Method dump skipped, instructions count: 819
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.M(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean M0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doChooseVideo()", null);
        y0Var.z5(y2Var, 0);
        return true;
    }

    public static boolean M1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("base64DataString");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = (String) y2Var.f247333a.get("url");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) y2Var.f247333a.get("activityId");
        String str4 = str3 != null ? str3 : "";
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            wi4.a.a(new g1(y0Var, str, y2Var, str4));
            return true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doShareEmoticon base64DataString is null and url is null", null);
            y0Var.j5(y2Var, "shareEmoticon:fail_base64DataString_and_url_is_null", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doShareEmoticon use url:%s", str2);
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(y0Var.f175432d.getCacheDir(), rj.k.g(str2.getBytes()));
        if (r6Var.m()) {
            rg0.j1.e().j(new h1(y0Var, r6Var, str4));
            return true;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417285f = r6Var.o();
        fVar.f417304y = new Object[]{r6Var.o()};
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).ga().j(str2, null, fVar.a(), new i1(y0Var, str2, str4, y2Var));
        return true;
    }

    public static boolean M2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        try {
            String str = (String) y2Var.f247333a.get("tid");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doServiceClick, tid = %s", str);
            Bundle bundle = new Bundle();
            bundle.putString("service_click_tid", str);
            y0Var.f175455x.callback(70, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        y0Var.f175452u = false;
        return false;
    }

    public static boolean M3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doJumpToMall", null);
        String str = (String) y2Var.f247333a.get("appId");
        String str2 = (String) y2Var.f247333a.get("funcId");
        String str3 = (String) y2Var.f247333a.get("url");
        gj4.e3.a(y2Var.f247563h, false, null, str);
        Intent intent = new Intent();
        intent.putExtra("key_app_id", str);
        intent.putExtra("key_func_id", str2);
        intent.putExtra("key_url", str3);
        Context context = y0Var.f175432d;
        if (!(context instanceof MMActivity)) {
            return true;
        }
        ((MMActivity) context).mmSetOnActivityResultCallback(y0Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", " walletMallV2 switch is \uff1a%s", Boolean.TRUE);
        oq4.l.o(y0Var.f175432d, "mall", ".ui.MallIndexUIv2", intent, 5, false);
        return true;
    }

    public static boolean M4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doBatchViewCard JSOAUTH", null);
        String str = (String) y2Var.f247333a.get("card_list");
        String str2 = (String) y2Var.f247333a.get("tempalate_id");
        String str3 = (String) y2Var.f247333a.get("appId");
        Intent intent = new Intent();
        intent.putExtra("key_app_id", str3);
        intent.putExtra("card_list", str);
        intent.putExtra("key_template_id", str2);
        intent.putExtra("key_from_scene", 7);
        Context context = y0Var.f175432d;
        if (context instanceof MMActivity) {
            ((MMActivity) context).mmSetOnActivityResultCallback(y0Var);
            oq4.l.o(y0Var.f175432d, "card", ".ui.CardViewEntranceUI", intent, 23, false);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doBatchViewCard invalid context", null);
        y0Var.j5(y2Var, "batch_view_card:fail", null);
        return true;
    }

    public static boolean N(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        ((com.tencent.mm.plugin.websearch.r0) s0VarSa).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "reportSearchStatistics: %s", map.toString());
        int iD = com.tencent.mm.plugin.websearch.o1.d(map, "logId", 0);
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "logString");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "reportSearchStatistics reporting %d, logString %s", Integer.valueOf(iD), strE);
        ql3.f.INSTANCE.kvStat(iD, strE);
        return false;
    }

    public static boolean N0(y0 y0Var, gj4.y2 y2Var) {
        boolean z16;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("appId");
        String str2 = (String) y2Var.f247333a.get(gl.d4.COL_LOCALID);
        Object obj = y2Var.f247333a.get("isShowProgressTips");
        if (obj != null) {
            try {
                z16 = com.tencent.mm.sdk.platformtools.x8.O(obj.toString(), 0) == 1;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "Exception has occurred : %s", e16.getMessage());
            }
        } else {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "upload local video, appId = %s, localId = %s, isShowProgressTips(%s)", str, str2, Boolean.valueOf(z16));
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "appId or localId is null or nil.", null);
            y0Var.j5(y2Var, "uploadVideo:fail_missing arguments", null);
        } else {
            y0Var.f7(y2Var, str, str2, 5, 0, 0, "uploadVideo", z16);
        }
        return true;
    }

    public static boolean N1(y0 y0Var, gj4.y2 y2Var) {
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        Bundle bundle = new Bundle();
        bundle.putBoolean("k_need_signature", true);
        bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        bundle.putBoolean("needVideo", false);
        bundle.putBoolean("is_check_dyncfg", false);
        bundle.putString("k_ticket", (String) y2Var.f247333a.get("request_ticket"));
        bundle.putInt("check_alive_type", 0);
        RequestStartFaceDetectEvent requestStartFaceDetectEvent = new RequestStartFaceDetectEvent();
        Context context = y0Var.f175432d;
        pr prVar = requestStartFaceDetectEvent.f52046g;
        prVar.f213868a = context;
        prVar.f213870c = 50;
        prVar.f213869b = bundle;
        requestStartFaceDetectEvent.e();
        qr qrVar = requestStartFaceDetectEvent.f52047h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "hy: start face register rsa event result: %b", Boolean.valueOf(qrVar.f213945a));
        if (!qrVar.f213945a) {
            ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(null);
            y0Var.j5(y2Var, "requestWxFaceRegisterInternal:fail", gj4.a.a(qrVar.f213946b));
        }
        return true;
    }

    public static boolean N2(y0 y0Var, gj4.y2 y2Var) {
        String strK6 = y0Var.k6(y0Var.o6());
        if (com.tencent.mm.sdk.platformtools.x8.K0(strK6)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "[doOpenRealnameAuth]appid is null, return", null);
            y0Var.j5(y2Var, "openRealnameAuth:fail appid is null", null);
            return false;
        }
        String str = (String) y2Var.f247333a.get("categoryId");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "[doOpenRealnameAuth]categoryId is null, return", null);
            y0Var.j5(y2Var, "openRealnameAuth:fail categoryId is null", null);
            return false;
        }
        Intent intentPutExtra = new Intent().putExtra("intent_appid", strK6).putExtra("intent_category_id", str);
        Context context = y0Var.f175432d;
        if (context instanceof MMActivity) {
            ((MMActivity) context).mmSetOnActivityResultCallback(y0Var);
            oq4.l.n(y0Var.f175432d, "appbrand", ".ui.autofill.AppBrandIDCardUI", intentPutExtra, 62);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "[doOpenRealnameAuth]context is err, return", null);
        y0Var.j5(y2Var, "openRealnameAuth:fail context is err", null);
        return false;
    }

    public static void N3(y0 y0Var, com.tencent.mm.plugin.webview.stub.z0 z0Var, gj4.y2 y2Var, String str, Map map, boolean z16, boolean z17) {
        String str2;
        y0Var.f175452u = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "callback ret:%s, make isBusy=false", str);
        if (y2Var == null) {
            str2 = null;
        } else {
            try {
                str2 = y2Var.f247558c;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "onHandleEnd, ex = " + e16.getMessage(), null);
                return;
            }
        }
        z0Var.rh(str2, str, gj4.y2.b(map), z16);
    }

    public static boolean N4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        try {
            String str = (String) y2Var.f247333a.get("userName");
            String str2 = (String) y2Var.f247333a.get("nickName");
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                y0Var.j5(y2Var, "setPageOwner:missing_arguments", null);
            } else {
                y0Var.f175455x.Y2(str, str2);
                y0Var.j5(y2Var, "setPageOwner:ok", null);
            }
            return false;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "setPageOwner, Exception: %s", e16.getMessage());
            return false;
        }
    }

    public static boolean O(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.f175452u = false;
        ((com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa()).l(y2Var.f247333a);
        return false;
    }

    public static boolean O0(y0 y0Var, gj4.y2 y2Var, boolean z16) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("designerId");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("designerUin"), 0);
        String str2 = (String) y2Var.f247333a.get("tagId");
        String str3 = (String) y2Var.f247333a.get("tagDesc");
        String str4 = (String) y2Var.f247333a.get("keyword");
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("tid"), 0);
        String str5 = (String) y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (str5 == null) {
            str5 = "";
        }
        String str6 = (String) y2Var.f247333a.get("desc");
        if (str6 == null) {
            str6 = "";
        }
        String str7 = (String) y2Var.f247333a.get("iconUrl");
        if (str7 == null) {
            str7 = "";
        }
        String str8 = (String) y2Var.f247333a.get("secondUrl");
        String str9 = str8 != null ? str8 : "";
        int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("pageType"), 0);
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) y2Var.f247333a.get("searchID"), 0L);
        Intent intent = new Intent();
        intent.putExtra("uin", iO);
        intent.putExtra("headurl", str9);
        intent.putExtra("set_iconURL", str7);
        intent.putExtra("set_desc", str6);
        intent.putExtra("pageType", iO3);
        intent.putExtra("set_title", str5);
        intent.putExtra("set_id", iO2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "openDesignerEmojiView event: designerID:%s tagID:%s tagDesc:%s keyword:%s", str, str2, str3, str4);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            intent.putExtra("keyword", str4);
            intent.putExtra("searchID", jU);
            oq4.l.j(y0Var.f175432d, "emoji", ".ui.v2.EmojiStoreV2SingleProductUI", intent, null);
            y0Var.j5(y2Var, "openDesignerEmojiView:ok" + str4, null);
            if (!z16) {
                return true;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            ((com.tencent.mm.feature.emoji.t1) ((com.tencent.mm.feature.emoji.api.h6) bv4.n0.c(com.tencent.mm.feature.emoji.api.h6.class))).getClass();
            g0Var.c(13055, 2, "", "", "", Integer.valueOf(ou0.e.a()), Long.valueOf(jU));
            return true;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            intent.putExtra(gl.d4.COL_ID, str);
            intent.putExtra("searchID", jU);
            oq4.l.j(y0Var.f175432d, "emoji", ".ui.v2.EmojiStoreV2SingleProductUI", intent, null);
            y0Var.j5(y2Var, "openDesignerEmojiView:ok" + str, null);
            return true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            oq4.l.j(y0Var.f175432d, "emoji", ".ui.v2.EmojiStoreV2SingleProductUI", intent, null);
            y0Var.j5(y2Var, "openDesignerEmojiView:ok", null);
            return true;
        }
        intent.putExtra("tag_id", str2);
        intent.putExtra("tag_desc", str3);
        oq4.l.j(y0Var.f175432d, "emoji", ".ui.v2.EmojiStoreV2SingleProductUI", intent, null);
        y0Var.j5(y2Var, "openDesignerEmojiView:ok" + str2, null);
        return true;
    }

    public static boolean O1(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doEditAddress", null);
        Intent intent = new Intent();
        intent.putExtra("req_url", (String) y2Var.f247333a.get("url"));
        intent.putExtra("req_app_id", (String) y2Var.f247333a.get("appId"));
        intent.putExtra("launch_from_webview", true);
        Context context = y0Var.f175432d;
        if (context instanceof MMActivity) {
            ((MMActivity) context).mmSetOnActivityResultCallback(y0Var);
            oq4.l.o(y0Var.f175432d, "address", ".ui.WalletSelectAddrUI", intent, 3, false);
        }
        return true;
    }

    public static boolean O2(y0 y0Var, gj4.y2 y2Var) {
        WXMediaMessage wXMediaMessageP5 = y0Var.p5(y2Var, false);
        y0Var.f175434f = wXMediaMessageP5;
        if (wXMediaMessageP5 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSendSingleAppMessage fail, appmsg is null", null);
            y0Var.j5(y2Var, "sendSingleAppMessage:fail", null);
        } else {
            HashMap map = new HashMap();
            String str = (String) y2Var.f247333a.get("img_url");
            map.put("img_url", str);
            map.put("desc", (String) y2Var.f247333a.get("desc"));
            map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, (String) y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
            map.put("url", (String) y2Var.f247333a.get("link"));
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_Type", 39);
            intent.putExtra("select_is_ret", true);
            intent.putExtra("Select_block_List", nt0.w1.s());
            intent.putExtra("Select_block_List", "filehelper," + nt0.w1.s());
            intent.putExtra("scene_from", 10);
            intent.putExtra("webview_params", map);
            intent.putExtra("Retr_Msg_Type", 2);
            Context context = y0Var.f175432d;
            if (!(context instanceof MMActivity)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSendSingleAppMessage context is not activity", null);
                return false;
            }
            oq4.l.w((MMActivity) context, ".ui.transmit.SelectConversationUI", intent, 61, y0Var);
            c9.a(str);
        }
        return true;
    }

    public static boolean O3(y0 y0Var, String str, boolean z16, iv0.r rVar, int i16, long j16, int i17, String str2) {
        vj.e9 e9VarFa;
        y0Var.getClass();
        boolean z17 = rVar != null && rVar.U;
        if (z16 || z17) {
            r9 r9Var = i16 == 1 ? r9.f383294e : null;
            try {
                Bundle bundle = new Bundle();
                bundle.putString("background_audio_state_player_state", str);
                float f16 = (j16 * 1.0f) / 1000.0f;
                bundle.putFloat("background_audio_state_player_duration", f16);
                bundle.putFloat("background_audio_state_current_time", (((f74.a) ((vj.o6) bv4.n0.c(vj.o6.class))).da(r9Var, null, null, null) * 1.0f) / 1000.0f);
                if (rVar != null) {
                    bundle.putString("background_audio_state_player_src", rVar.f272614n);
                    bundle.putString("background_audio_state_player_src_id", rVar.E);
                }
                bundle.putInt("background_audio_state_player_err_code", i17);
                bundle.putString("background_audio_state_player_err_msg", TextUtils.isEmpty(str2) ? "" : str2);
                iv0.r rVarB = iv0.m.b();
                if (rVarB == null) {
                    rVarB = rVar;
                }
                String str3 = rVarB != null ? rVarB.f272608e : null;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    if (y0Var.f175446q1) {
                        f74.a aVar = (f74.a) ((vj.o6) bv4.n0.c(vj.o6.class));
                        kb0 kb0VarFa = aVar.Fa(r9Var, null, null, null);
                        if (kb0VarFa == null && (e9VarFa = aVar.fa(r9Var, null, null, null)) != null && e9VarFa.o() != null) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "backgroundAudioListener callback playingItem and get by activePlayer", null);
                            a84.c cVarO0 = ((z74.b0) e9VarFa.o()).o0();
                            kb0VarFa = cVarO0 != null ? cVarO0.i() : null;
                        }
                        if (kb0VarFa != null) {
                            bundle.putString("background_audio_state_player_state", f74.m.f226833a.a(aVar.ga(r9Var, null, null, null)));
                            bundle.putString("background_audio_state_listen_item", aVar.ma(kb0VarFa, f16, r9Var, null, null, null).toString());
                            String strE = kb0VarFa.d().e();
                            if (strE == null) {
                                strE = "";
                            }
                            bundle.putString("background_audio_state_category_id", strE);
                            bundle.putFloat("background_audio_state_buffered", ((aVar.aa(r9Var, null, null, null) * f16) * 1.0f) / 100.0f);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "backgroundAudioListener callback playingItem is null", null);
                        }
                    } else {
                        if (com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l == null) {
                            synchronized (com.tencent.mm.plugin.webview.ui.tools.media.b1.class) {
                                if (com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l == null) {
                                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                                    com.tencent.mm.plugin.webview.ui.tools.media.b1 b1Var = new com.tencent.mm.plugin.webview.ui.tools.media.b1(context, null);
                                    com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l = b1Var;
                                    IListener iListener = b1Var.f175694f;
                                    if (iListener != null) {
                                        iListener.alive();
                                    }
                                }
                            }
                        }
                        yx6 yx6VarE = com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l.e(str3);
                        String str4 = yx6VarE != null ? yx6VarE.f415616f : null;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                            bundle.putString("background_audio_state_player_audio_id", str4);
                        }
                    }
                }
                bundle.putBoolean("background_audio_state_is_ting", y0Var.f175446q1);
                if (y0Var.f175455x == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "backgroundAudioListener callbacker is null", null);
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "onBackgroundAudioStateChange musicId=%s, isTing=%b", str3, Boolean.valueOf(y0Var.f175446q1));
                y0Var.f175455x.callback(2100, bundle);
                return true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "" + e16.getMessage(), null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "is not from QQMusicPlayer or TingMusicPlayer, don't callback!", null);
        }
        return false;
    }

    public static boolean O4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        try {
            String str = (String) y2Var.f247333a.get("appId");
            String str2 = (String) y2Var.f247333a.get("signature");
            gj4.e3.a(y2Var.f247563h, false, null, str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                y0Var.j5(y2Var, "get_wechat_verify_ticket:fail ticket", null);
            } else {
                rg0.j1.d().a(1097, new j7(y0Var, y2Var));
                rg0.j1.d().g(new com.tencent.mm.plugin.webview.model.y0(str, str2));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "getWechatVerifyTicket, Exception: %s", e16.getMessage());
        }
        return false;
    }

    public static boolean P(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        String str;
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) s0VarSa;
        r0Var.getClass();
        boolean zC = com.tencent.mm.plugin.websearch.o1.c(map, "hasResult", false);
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "query");
        int iD = com.tencent.mm.plugin.websearch.o1.d(map, "type", 0);
        int iD2 = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        mh4.m0 m0Var = r0Var.f171598n;
        if (m0Var.f305227f == iD2 && (str = m0Var.f305223b) != null && str.equals(strE) && m0Var.f305226e == iD) {
            m0Var.f305224c = zC;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebSearch.FTSLogObj", "setHasResultNotSame: %s VS %s | %d VS %d | %d VS %d", m0Var.f305223b, strE, Integer.valueOf(m0Var.f305226e), Integer.valueOf(iD), Integer.valueOf(m0Var.f305227f), Integer.valueOf(iD2));
        }
        return false;
    }

    public static boolean P0(y0 y0Var, gj4.y2 y2Var, boolean z16) {
        int iO0;
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "openDesignerProfile", null);
        String str = (String) y2Var.f247333a.get("designerId");
        String str2 = (String) y2Var.f247333a.get("searchID");
        int iN = com.tencent.mm.sdk.platformtools.x8.N(y2Var.f247333a.get("operationScene"), 12);
        Object obj = y2Var.f247333a.get("designerUin");
        if (obj == null) {
            iO0 = 0;
        } else {
            try {
                iO0 = com.tencent.mm.sdk.platformtools.x8.o0(obj.toString(), 0);
            } catch (NumberFormatException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Util", e16, "", new Object[0]);
            }
        }
        String str3 = (String) y2Var.f247333a.get("oldRedirectUrl");
        String str4 = (String) y2Var.f247333a.get("designerName");
        String str5 = (String) y2Var.f247333a.get("designerHeadUrl");
        boolean zContainsKey = y2Var.f247333a.containsKey("finderUserName");
        String str6 = (String) y2Var.f247333a.get("finderUserName");
        String str7 = (String) y2Var.f247333a.get("finderNickName");
        String str8 = (String) y2Var.f247333a.get("finderHeadimgUrl");
        Boolean boolValueOf = Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.y((String) y2Var.f247333a.get("needJumpToSingleEmoji"), false));
        Boolean boolValueOf2 = Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.y((String) y2Var.f247333a.get("needJumpToEmoticonTab"), false));
        String str9 = (String) y2Var.f247333a.get("requestID");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) && iO0 == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "openDesignerProfile failed designer id and designerUin is null.", null);
            y0Var.j5(y2Var, "openDesignerProfile", null);
        } else {
            vj.v vVar = new vj.v();
            if (iO0 == 0) {
                vVar.f383015g = str == null ? "" : str;
            } else {
                vVar.f383014f = com.tencent.mm.sdk.platformtools.x8.q1(Integer.valueOf(iO0));
            }
            vVar.f383170a = com.tencent.mm.sdk.platformtools.x8.q1(Integer.valueOf(iN));
            vVar.f383024p = str2 == null ? "" : str2;
            if (str3 == null) {
                str3 = "";
            }
            vVar.f383023o = str3;
            if (str4 == null) {
                str4 = "";
            }
            vVar.f383017i = str4;
            if (str5 == null) {
                str5 = "";
            }
            vVar.f383018j = str5;
            if (str6 == null) {
                str6 = "";
            }
            vVar.f383019k = str6;
            if (str7 == null) {
                str7 = "";
            }
            vVar.f383020l = str7;
            if (str8 == null) {
                str8 = "";
            }
            vVar.f383021m = str8;
            vVar.f383022n = zContainsKey;
            vVar.f383033y = boolValueOf2.booleanValue();
            vVar.f383032x = boolValueOf.booleanValue();
            vVar.f383171b = true;
            vVar.f383172c = str9 == null ? "" : str9;
            com.tencent.mm.feature.emoji.api.q6 q6Var = (com.tencent.mm.feature.emoji.api.q6) bv4.n0.c(com.tencent.mm.feature.emoji.api.q6.class);
            if (q6Var != null) {
                ((com.tencent.mm.feature.emoji.v3) q6Var).aa(y0Var.f175432d, vVar);
                y0Var.j5(y2Var, "openDesignerProfile", null);
                if (z16) {
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    ((com.tencent.mm.feature.emoji.t1) ((com.tencent.mm.feature.emoji.api.h6) bv4.n0.c(com.tencent.mm.feature.emoji.api.h6.class))).getClass();
                    g0Var.c(13055, 3, "", str, "", Integer.valueOf(ou0.e.a()), str2);
                }
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "emoticon page service not found", null);
        }
        return false;
    }

    public static boolean P1(y0 y0Var, gj4.y2 y2Var) {
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        Bundle bundle = new Bundle();
        bundle.putBoolean("k_need_signature", true);
        bundle.putString("k_user_name", nt0.l8.f314322c.a("login_user_name", ""));
        bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 4);
        bundle.putBoolean("needVideo", false);
        bundle.putBoolean("is_check_dyncfg", false);
        bundle.putString("k_ticket", (String) y2Var.f247333a.get("request_ticket"));
        bundle.putInt("check_alive_type", 0);
        RequestStartFaceDetectEvent requestStartFaceDetectEvent = new RequestStartFaceDetectEvent();
        Context context = y0Var.f175432d;
        pr prVar = requestStartFaceDetectEvent.f52046g;
        prVar.f213868a = context;
        prVar.f213870c = 51;
        prVar.f213869b = bundle;
        requestStartFaceDetectEvent.e();
        qr qrVar = requestStartFaceDetectEvent.f52047h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "hy: start face verify rsa event result: %b", Boolean.valueOf(qrVar.f213945a));
        if (!qrVar.f213945a) {
            ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(null);
            y0Var.j5(y2Var, "requestWxFaceVerifyInternal:fail", gj4.a.a(qrVar.f213946b));
        }
        return true;
    }

    public static boolean P2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        HashMap map = new HashMap();
        int iD = com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "actionType", 0);
        if (iD == 1) {
            String strE = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "jumpUrl");
            String strE2 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "publishId");
            Intent intent = new Intent();
            intent.putExtra("rawUrl", strE);
            intent.putExtra("KPublisherId", strE2);
            oq4.l.j(y0Var.f175432d, "webview", ".ui.tools.WebViewUI", intent, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenWebSearchOutLinkItemClick actionType %d publishId %s url %s", Integer.valueOf(iD), strE2, strE);
            map.put("ret", 0);
        } else {
            map.put("ret", -1);
        }
        y0Var.j5(y2Var, "0", map);
        return true;
    }

    public static boolean P3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doWriteCommData fail, packageName is null", null);
            y0Var.j5(y2Var, "write_comm_data:fail", null);
        } else {
            String str2 = (String) y2Var.f247333a.get("data");
            boolean zCommit = y0Var.f175432d.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.f181961b + "_comm_preferences", 0).edit().putString(str, str2).commit();
            Object[] objArr = new Object[3];
            objArr[0] = Boolean.valueOf(zCommit);
            objArr[1] = str;
            objArr[2] = Integer.valueOf(str2 != null ? str2.length() : 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doWriteCommData, ret = %b, packageName = %s, data length = %d", objArr);
            if (zCommit) {
                y0Var.j5(y2Var, "write_comm_data:ok", null);
            } else {
                y0Var.j5(y2Var, "write_comm_data:fail", null);
            }
        }
        return true;
    }

    public static boolean P4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        vj.n nVarK0;
        String str;
        int iV6 = y0Var.v6();
        int iW6 = y0Var.w6();
        String strM6 = y0Var.m6();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "Key Scene(%d)", Integer.valueOf(iW6));
        if (iW6 != 27) {
            if (iV6 != 8 && iV6 != -1) {
                String str2 = (String) y2Var.f247333a.get("brandUserName");
                y0Var.f175441o = str2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "BrandUserName from H5(%s)", str2);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strM6) && !com.tencent.mm.sdk.platformtools.x8.K0(y0Var.f175441o)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "Chat name(%s)", strM6);
                    vj.o oVarB = bu0.z.b(strM6);
                    if (oVarB != null && (nVarK0 = oVarB.K0(false)) != null && nVarK0.e() != null && nVarK0.e().a() && !strM6.equals(y0Var.f175441o)) {
                        y0Var.j5(y2Var, "openWXDeviceLib:fail_UsernameError", null);
                    }
                }
            }
            return true;
        }
        String str3 = (String) y2Var.f247333a.get("brandUserName");
        y0Var.f175442p = str3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "BrandUserName from shake(%s)", str3);
        String strZ6 = y0Var.z6(y2Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "srcUsername(%s)", strZ6);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strZ6)) {
            y0Var.j5(y2Var, "openWXDeviceLib:fail_UsernameError", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ6, "openWXDeviceLib");
            str = "on";
            if ((y2Var.f247333a.containsKey("connType") ? (String) y2Var.f247333a.get("connType") : "").equalsIgnoreCase("lan")) {
                if (y0Var.f175447r == null) {
                    y0Var.f175447r = new HashMap();
                }
                try {
                    com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d().e(y0Var.f175455x, strZ6);
                    com.tencent.mm.pluginsdk.ui.tools.m8.a(com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d());
                    str = com.tencent.mm.sdk.platformtools.w4.y(y0Var.f175432d) ? "on" : "off";
                    HashMap map = new HashMap();
                    map.put("minVersion", 1);
                    map.put("maxVersion", 1);
                    map.put("lanState", str);
                    y0Var.j5(y2Var, "openWXDeviceLib:ok", map);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "openWXDeviceLib failed : %s", e16.getMessage());
                    y0Var.j5(y2Var, "openWXDeviceLib:fail_exception", null);
                }
            } else {
                if (y0Var.f175445q == null) {
                    y0Var.f175445q = new HashMap();
                }
                try {
                    com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().e(y0Var.f175455x, strZ6);
                    com.tencent.mm.pluginsdk.ui.tools.m8.a(com.tencent.mm.plugin.webview.jsapi.exdevice.b.d());
                    BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                    String str4 = "unknow";
                    if (defaultAdapter != null) {
                        switch (defaultAdapter.getState()) {
                            case 10:
                                str = "off";
                                break;
                            case 11:
                                str = "resetting";
                                break;
                            case 12:
                                break;
                            default:
                                str = "unknow";
                                break;
                        }
                        str4 = str;
                    }
                    boolean zHasSystemFeature = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.ExDeviceBluetoothUtil", "isBLESupported, ret = %b", Boolean.valueOf(zHasSystemFeature));
                    HashMap map2 = new HashMap();
                    map2.put("minVersion", 1);
                    map2.put("maxVersion", 1);
                    map2.put("bluetoothState", str4);
                    map2.put("isSupportBLE", zHasSystemFeature ? "yes" : "no");
                    if (iV6 == 1) {
                        map2.put("OS", Platform.ANDROID);
                    }
                    y0Var.j5(y2Var, "openWXDeviceLib:ok", map2);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "openWXDeviceLib failed : %s", e17.getMessage());
                    y0Var.j5(y2Var, "openWXDeviceLib:fail_exception", null);
                }
            }
        }
        return true;
    }

    public static String P6(String str) {
        String[] strArr;
        int i16;
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        int length2 = 0;
        while (length2 < length) {
            int i17 = 0;
            while (true) {
                strArr = f175425u1;
                if (i17 >= 7) {
                    break;
                }
                String str2 = strArr[i17];
                int i18 = 0;
                while (i18 < str2.length() && (i16 = length2 + i18) < length && str2.charAt(i18) == str.charAt(i16)) {
                    i18++;
                }
                if (i18 == str2.length()) {
                    break;
                }
                i17++;
            }
            if (i17 != 7) {
                stringBuffer.append(f175424t1[i17]);
                length2 += strArr[i17].length();
            } else {
                stringBuffer.append(str.charAt(length2));
                length2++;
            }
        }
        return stringBuffer.toString();
    }

    public static boolean Q(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws JSONException {
        y0Var.f175452u = false;
        mh4.q0 q0VarGa = com.tencent.mm.plugin.webview.modeltools.z.ga();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.d0 d0Var = (com.tencent.mm.plugin.websearch.d0) q0VarGa;
        d0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "getSuggestionData %s", map);
        mh4.l1 l1Var = new mh4.l1();
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "query");
        l1Var.f305195b = strE;
        try {
            l1Var.f305195b = URLDecoder.decode(strE, rv.f32703b);
        } catch (UnsupportedEncodingException unused) {
        }
        l1Var.f305197d = com.tencent.mm.plugin.websearch.o1.d(map, "type", 0);
        l1Var.f305199f = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        l1Var.f305194a = com.tencent.mm.plugin.websearch.o1.c(map, "isHomePage", false) ? 1 : 0;
        l1Var.f305210q = com.tencent.mm.sdk.platformtools.x8.o1(map.get("webview_instance_id"), -1);
        l1Var.f305205l.add(com.tencent.mm.plugin.websearch.o1.e(map, "prefixQuery"));
        int iD = com.tencent.mm.plugin.websearch.o1.d(map, "requestType", 0);
        com.tencent.mm.plugin.websearch.o1.d(map, "subtype", 0);
        l1Var.f305212s = com.tencent.mm.plugin.websearch.o1.d(map, "isWeAppMore", 0);
        l1Var.f305215v = com.tencent.mm.plugin.websearch.o1.e(map, "sessionId");
        l1Var.H = com.tencent.mm.plugin.websearch.o1.d(map, ProviderConstants.API_COLNAME_FEATURE_VERSION, 0);
        String strE2 = com.tencent.mm.plugin.websearch.o1.e(map, "extReqParams");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strE2)) {
            try {
                JSONArray jSONArray = new JSONArray(strE2);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    t20 t20Var = new t20();
                    t20Var.f410410d = jSONObject.optString("key", "");
                    t20Var.f410411e = jSONObject.optInt("uintValue", 0);
                    t20Var.f410412f = jSONObject.optString("textValue", "");
                    l1Var.f305208o.add(t20Var);
                }
            } catch (Exception unused2) {
            }
        }
        if (l1Var.f305212s == 1) {
            r27 r27Var = new r27();
            l1Var.f305213t = r27Var;
            r27Var.f408670d = com.tencent.mm.plugin.websearch.o1.a(3);
            r27 r27Var2 = l1Var.f305213t;
            r27Var2.f408673g = vt0.l.f385984a;
            r27Var2.f408671e = com.tencent.mm.plugin.websearch.o1.d(map, "subType", 0);
            l1Var.f305213t.f408672f = null;
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WXA_SEARCH_INPUT_HINT_CONTENT_ID_STRING_SYNC, null);
            if (objM != null && (objM instanceof String)) {
                l1Var.f305213t.f408674h = (String) objM;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "getSearchData, webviewID = %d", Integer.valueOf(l1Var.f305210q));
        if (iD == 0) {
            com.tencent.mm.plugin.websearch.c0 c0Var = d0Var.f171504r;
            mh4.b bVar = c0Var.f171471a;
            com.tencent.mm.plugin.websearch.d0 d0Var2 = c0Var.f171472b;
            if (bVar != null) {
                com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
                c0Var.f171471a.getClass();
                s1VarD.s(1161, d0Var2);
                rg0.j1.d().d(c0Var.f171471a);
                c0Var.f171471a = null;
            }
            if (c0Var.f171471a == null) {
                c0Var.f171471a = new mh4.v1(l1Var);
                com.tencent.mm.modelbase.s1 s1VarD2 = rg0.j1.d();
                c0Var.f171471a.getClass();
                s1VarD2.a(1161, d0Var2);
                rg0.j1.d().g(c0Var.f171471a);
            }
        } else if (iD == 1) {
            String str = l1Var.f305195b;
            int i17 = l1Var.f305197d;
            int i18 = l1Var.f305210q;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                if (d0Var.f171505s != null) {
                    ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(d0Var.f171505s);
                    d0Var.f171505s = null;
                }
                int[] iArr = i17 == 8 ? new int[]{131072} : null;
                if (iArr != null) {
                    fs2.t tVar = new fs2.t();
                    tVar.f233110b = 16;
                    tVar.f233111c = str;
                    tVar.f233115g = iArr;
                    tVar.f233117i = 5;
                    tVar.f233120l = hs2.b.f264699d;
                    tVar.f233118j = new HashSet();
                    tVar.f233121m = d0Var.f171506t;
                    fs2.c cVarOb = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
                    d0Var.f171505s = cVarOb;
                    cVarOb.f233043m = Integer.valueOf(i18);
                }
            }
        } else if (iD == 2) {
            int i19 = l1Var.f305210q;
            yb0.g3 g3Var = (yb0.g3) bv4.n0.c(yb0.g3.class);
            ik5 ik5VarA = mh4.j2.a();
            int size = ik5VarA.f401681d.size();
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray2 = new JSONArray();
                JSONObject jSONObject3 = new JSONObject();
                JSONArray jSONArray3 = new JSONArray();
                int i26 = 0;
                while (true) {
                    LinkedList linkedList = ik5VarA.f401681d;
                    if (i26 >= linkedList.size() || i26 >= size) {
                        break;
                    }
                    hk5 hk5Var = (hk5) linkedList.get(i26);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("word", hk5Var.f400856d);
                    jSONArray3.put(jSONObject4);
                    i26++;
                }
                jSONObject3.put("items", jSONArray3);
                jSONObject3.put("count", jSONArray3.length());
                jSONObject3.put("type", 4);
                jSONArray2.put(jSONObject3);
                jSONObject2.put("data", jSONArray2);
                jSONObject2.put("ret", 0);
            } catch (JSONException unused3) {
            }
            ((cj4.e) g3Var).Ca(i19, jSONObject2.toString());
        }
        return false;
    }

    public static boolean Q0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "openEmoticonTopicList", null);
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("tid"), 0);
        String str = (String) y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String str2 = (String) y2Var.f247333a.get("desc");
        String str3 = (String) y2Var.f247333a.get("iconUrl");
        String str4 = (String) y2Var.f247333a.get("secondUrl");
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("pageScene"), 61);
        String str5 = (String) y2Var.f247333a.get("setKey");
        int iN = com.tencent.mm.sdk.platformtools.x8.N(y2Var.f247333a.get("emotionScene"), 12);
        Intent intent = new Intent();
        intent.putExtra("topic_id", iO);
        intent.putExtra("topic_name", str);
        intent.putExtra("topic_desc", str2);
        intent.putExtra("topic_icon_url", str3);
        intent.putExtra("topic_ad_url", str4);
        intent.putExtra("entrance_scene", iN);
        if (str5 != null) {
            fa0 fa0Var = new fa0();
            fa0Var.f398914d = str5;
            fa0Var.f398916f = str;
            fa0Var.f398917g = str2;
            fa0Var.f398915e = str3;
            vj.a0 a0Var = new vj.a0(fa0Var);
            a0Var.f383127h = iO2;
            com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
            if (p6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "unable to get emoticon liteapp feature service", null);
            } else {
                ((com.tencent.mm.feature.emoji.t3) p6Var).aa(y0Var.f175432d, a0Var);
            }
        } else {
            oq4.l.j(y0Var.f175432d, "emoji", ".ui.EmojiStoreTopicUI", intent, null);
        }
        y0Var.j5(y2Var, "openEmoticonTopicList", null);
        return true;
    }

    public static boolean Q1(y0 y0Var, gj4.y2 y2Var, int i16) {
        String str;
        String str2;
        int i17;
        int i18;
        int i19;
        long j16;
        int i26;
        gj4.y2 y2Var2;
        boolean z16;
        int iD1;
        boolean z17;
        int iD12;
        boolean zA;
        y0Var.getClass();
        String string = ((HashMap) y2Var.f247333a).containsKey("canvasId") ? ((HashMap) y2Var.f247333a).get("canvasId").toString() : "";
        int iD13 = ((HashMap) y2Var.f247333a).containsKey("preLoad") ? com.tencent.mm.sdk.platformtools.x8.D1(((HashMap) y2Var.f247333a).get("preLoad").toString(), 0) : 0;
        int iD14 = ((HashMap) y2Var.f247333a).containsKey("noStore") ? com.tencent.mm.sdk.platformtools.x8.D1(((HashMap) y2Var.f247333a).get("noStore").toString(), 0) : 0;
        int iD15 = ((HashMap) y2Var.f247333a).containsKey("openFirstSightVoice") ? com.tencent.mm.sdk.platformtools.x8.D1(((HashMap) y2Var.f247333a).get("openFirstSightVoice").toString(), 0) : 0;
        long jE1 = ((HashMap) y2Var.f247333a).containsKey("outPlaybackTimeMs") ? com.tencent.mm.sdk.platformtools.x8.E1(((HashMap) y2Var.f247333a).get("outPlaybackTimeMs").toString()) : 0L;
        int iD16 = ((HashMap) y2Var.f247333a).containsKey("fromOuterIndex") ? com.tencent.mm.sdk.platformtools.x8.D1(((HashMap) y2Var.f247333a).get("fromOuterIndex").toString(), 0) : 0;
        if (((HashMap) y2Var.f247333a).containsKey("gesturePoints") && ((HashMap) y2Var.f247333a).containsKey("samplePoints") && ((HashMap) y2Var.f247333a).containsKey("targetDistance")) {
            String string2 = ((HashMap) y2Var.f247333a).get("gesturePoints").toString();
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (string2 == null) {
                string2 = "";
            }
            String string3 = ((HashMap) y2Var.f247333a).get("samplePoints").toString();
            if (string3 == null) {
                string3 = "";
                str2 = string3;
            } else {
                str2 = "";
            }
            float fB1 = com.tencent.mm.sdk.platformtools.x8.B1(((HashMap) y2Var.f247333a).get("targetDistance").toString());
            i26 = iD16;
            j16 = jE1;
            float fB12 = ((HashMap) y2Var.f247333a).containsKey("radius") ? com.tencent.mm.sdk.platformtools.x8.B1(((HashMap) y2Var.f247333a).get("radius").toString()) : 0.0f;
            i19 = iD15;
            int iD17 = ((HashMap) y2Var.f247333a).containsKey("basicWidth") ? com.tencent.mm.sdk.platformtools.x8.D1(((HashMap) y2Var.f247333a).get("basicWidth").toString(), 1280) : 1280;
            i18 = iD14;
            i17 = iD13;
            int iD18 = ((HashMap) y2Var.f247333a).containsKey("basicHeight") ? com.tencent.mm.sdk.platformtools.x8.D1(((HashMap) y2Var.f247333a).get("basicHeight").toString(), TAVPlayer.VIDEO_PLAYER_HEIGHT) : 960;
            if (((HashMap) y2Var.f247333a).containsKey("realWidth")) {
                str = string;
                iD12 = com.tencent.mm.sdk.platformtools.x8.D1(((HashMap) y2Var.f247333a).get("realWidth").toString(), 0);
            } else {
                str = string;
                iD12 = 0;
            }
            int iD19 = ((HashMap) y2Var.f247333a).containsKey("realHeight") ? com.tencent.mm.sdk.platformtools.x8.D1(((HashMap) y2Var.f247333a).get("realHeight").toString(), 0) : 0;
            Intent intent = new Intent();
            intent.putExtra("gesturePoints", string2);
            intent.putExtra("samplePoints", string3);
            intent.putExtra("targetDistance", fB1);
            intent.putExtra("radius", fB12);
            intent.putExtra("basicWidth", iD17);
            intent.putExtra("basicHeight", iD18);
            intent.putExtra("realWidth", iD12);
            intent.putExtra("realHeight", iD19);
            ((q90.x3) ((r90.z3) bv4.n0.c(r90.z3.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("checkGestureDraw", "com.tencent.mm.feature.sns.GestureHelperService");
            SnsMethodCalculate.markStartTimeMs("checkGestureDraw", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
            try {
                List listF = nr3.p5.f(intent.getStringExtra("gesturePoints"));
                uq3.k0 k0Var = new uq3.k0();
                k0Var.f374969e = intent.getStringExtra("samplePoints");
                k0Var.f374967c = intent.getFloatExtra("targetDistance", 0.0f);
                k0Var.f374972h = intent.getFloatExtra("radius", 0.0f);
                k0Var.f374973i = intent.getIntExtra("basicWidth", 1280);
                k0Var.f374974j = intent.getIntExtra("basicHeight", TAVPlayer.VIDEO_PLAYER_HEIGHT);
                zA = nr3.p5.a(null, listF, k0Var, -1, intent.getIntExtra("realWidth", 0), intent.getIntExtra("realHeight", 0));
                SnsMethodCalculate.markEndTimeMs("checkGestureDraw", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("GestureHelper", e16, "recog gesture error!", new Object[0]);
                SnsMethodCalculate.markEndTimeMs("checkGestureDraw", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
                zA = false;
            }
            SnsMethodCalculate.markEndTimeMs("checkGestureDraw", "com.tencent.mm.feature.sns.GestureHelperService");
            z16 = !zA;
            y2Var2 = y2Var;
        } else {
            str = string;
            str2 = "";
            i17 = iD13;
            i18 = iD14;
            i19 = iD15;
            j16 = jE1;
            i26 = iD16;
            y2Var2 = y2Var;
            z16 = false;
        }
        String string4 = ((HashMap) y2Var2.f247333a).containsKey(WxaLiteAppInfo.KEY_EXTRA_DATA) ? ((HashMap) y2Var2.f247333a).get(WxaLiteAppInfo.KEY_EXTRA_DATA).toString() : str2;
        String string5 = ((HashMap) y2Var2.f247333a).containsKey("adInfoXml") ? ((HashMap) y2Var2.f247333a).get("adInfoXml").toString() : str2;
        String string6 = ((HashMap) y2Var2.f247333a).containsKey("sessionId") ? ((HashMap) y2Var2.f247333a).get("sessionId").toString() : str2;
        String string7 = ((HashMap) y2Var2.f247333a).containsKey("adBuffer") ? ((HashMap) y2Var2.f247333a).get("adBuffer").toString() : str2;
        String string8 = ((HashMap) y2Var2.f247333a).containsKey("canvasExt") ? ((HashMap) y2Var2.f247333a).get("canvasExt").toString() : str2;
        String string9 = ((HashMap) y2Var2.f247333a).containsKey("twistCardId") ? ((HashMap) y2Var2.f247333a).get("twistCardId").toString() : str2;
        String string10 = ((HashMap) y2Var2.f247333a).containsKey("eggCardExtInfo") ? ((HashMap) y2Var2.f247333a).get("eggCardExtInfo").toString() : str2;
        if (((HashMap) y2Var2.f247333a).containsKey(oa.b.SOURCE)) {
            iD1 = com.tencent.mm.sdk.platformtools.x8.D1(((HashMap) y2Var2.f247333a).get(oa.b.SOURCE).toString(), 0);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenCanvas, no source param, use default", null);
            iD1 = 13;
        }
        ((rq3.t) ((cw3.c0) bv4.n0.c(cw3.c0.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("checkDecodeUxInfoInAdInfoXml", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        String strA = qu3.f2.a(string5, iD1);
        SnsMethodCalculate.markEndTimeMs("checkDecodeUxInfoInAdInfoXml", "com.tencent.mm.plugin.sns.ad.SnsAdService");
        String string11 = ((HashMap) y2Var2.f247333a).containsKey("canvasDynamicInfo") ? ((HashMap) y2Var2.f247333a).get("canvasDynamicInfo").toString() : str2;
        boolean zY = ((HashMap) y2Var2.f247333a).containsKey("halfScreen") ? com.tencent.mm.sdk.platformtools.x8.y(((HashMap) y2Var2.f247333a).get("halfScreen").toString(), false) : false;
        int iD110 = ((HashMap) y2Var2.f247333a).containsKey("halfScreenHeight") ? com.tencent.mm.sdk.platformtools.x8.D1(((HashMap) y2Var2.f247333a).get("halfScreenHeight").toString(), 0) : 0;
        boolean zY2 = ((HashMap) y2Var2.f247333a).containsKey("isHalfScreenForbidSlideToTop") ? com.tencent.mm.sdk.platformtools.x8.y(((HashMap) y2Var2.f247333a).get("isHalfScreenForbidSlideToTop").toString(), false) : false;
        StringBuilder sb6 = new StringBuilder("doOpenCanvas, canvasId=");
        String str3 = str;
        sb6.append(str3);
        int i27 = iD110;
        sb6.append(", getCanvasSource=");
        sb6.append(i16);
        String str4 = string10;
        sb6.append(", preLoad=");
        int i28 = i17;
        sb6.append(i28);
        String str5 = string9;
        sb6.append(", noStore=");
        int i29 = i18;
        sb6.append(i29);
        sb6.append(", extra=");
        sb6.append(string4);
        sb6.append(", sessionId=");
        sb6.append(string6);
        sb6.append(", adBuffer=");
        sb6.append(string7);
        sb6.append(", canvasExt=");
        sb6.append(string8);
        sb6.append(", source=");
        sb6.append(iD1);
        sb6.append(", canvasDynamicInfo=");
        sb6.append(string11);
        sb6.append(", adInfoXml=");
        sb6.append(strA);
        sb6.append(", isHalfScreen=");
        sb6.append(zY);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", sb6.toString(), null);
        HashMap map = new HashMap();
        boolean z19 = zY;
        String str6 = string7;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3) || "0".equals(str3)) {
            map.put("ret", -1);
            map.put("ret_msg", "invalid page id = " + str3);
            y0Var.j5(y2Var2, "doOpenCanvas:fail", map);
            return false;
        }
        if (z16) {
            map.put("ret", -2);
            map.put("ret_msg", "gesture open canvas failed, id = " + str3);
            y0Var.j5(y2Var2, "doOpenCanvas:fail", map);
            return false;
        }
        OpenCanvasEvent openCanvasEvent = new OpenCanvasEvent();
        ln lnVar = openCanvasEvent.f51938g;
        lnVar.f213525a = str3;
        lnVar.f213526b = string8;
        lnVar.f213527c = i28;
        lnVar.f213528d = i29;
        lnVar.f213530f = i16;
        lnVar.f213529e = iD1;
        lnVar.f213531g = strA;
        lnVar.f213532h = string11;
        openCanvasEvent.e();
        if (i28 != 1) {
            String str7 = openCanvasEvent.f51939h.f213598a;
            Intent intent2 = new Intent();
            if (str7 == null) {
                str7 = str2;
            }
            intent2.putExtra("sns_landing_pages_xml", str7);
            if (i16 == 1) {
                intent2.putExtra("sns_landing_pages_canvasid", str3);
                intent2.putExtra("sns_landig_pages_from_source", 15);
                intent2.putExtra("sns_landing_pages_search_extra", string4);
                intent2.putExtra("sns_landing_pages_sessionId", string6);
                intent2.putExtra("sns_landing_pages_ad_buffer", str6);
                intent2.putExtra("sns_landing_pages_canvas_ext", string8);
            } else {
                intent2.putExtra("sns_landing_pages_pageid", com.tencent.mm.sdk.platformtools.x8.E1(str3));
                intent2.putExtra("sns_landig_pages_from_source", iD1);
                intent2.putExtra("sns_landing_pages_extra", string4);
            }
            intent2.putExtra("sns_landing_pages_need_enter_and_exit_animation", false);
            z17 = true;
            intent2.putExtra("sns_landing_pages_is_from_jspi", true);
            intent2.putExtra("sns_landing_pages_no_store", i29);
            intent2.putExtra("sns_landing_pages_ad_info", strA);
            intent2.putExtra("sns_landing_is_native_sight_ad", i19 == 1);
            intent2.putExtra("sns_landing_page_canvas_dynamicinfo", string11);
            intent2.putExtra("sns_landing_page_sight_video_seek_time", j16);
            if (!TextUtils.isEmpty(str5)) {
                intent2.putExtra("sns_landing_page_egg_card_id", str5);
            }
            if (!TextUtils.isEmpty(str4)) {
                intent2.putExtra("sns_landing_page_egg_card_ext_info", str4);
            }
            intent2.putExtra("sns_landing_pages_from_outer_index", i26);
            intent2.putExtra("sns_landing_page_half_screen_mode", z19);
            intent2.putExtra("sns_landing_page_half_screen_height", i27);
            intent2.putExtra("sns_landing_page_half_screen_forbid_slide_top", zY2);
            oq4.l.j(y0Var.f175432d, "sns", ".ui.SnsAdNativeLandingPagesPreviewUI", intent2, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1676, 13);
        } else {
            z17 = true;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1676, 14);
        }
        map.put("ret", 0);
        y0Var.j5(y2Var2, "doOpenCanvas:succ", map);
        return z17;
    }

    public static boolean Q2(y0 y0Var, gj4.y2 y2Var) throws JSONException {
        long jE1;
        JSONObject jSONObject;
        y0Var.getClass();
        String str = (String) ((HashMap) y2Var.f247333a).get("opcode");
        String str2 = (String) ((HashMap) y2Var.f247333a).get("business");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "business %s,opcode %s", str2, str);
        if (!com.tencent.mm.sdk.platformtools.x8.N0(str, str2)) {
            if (!str2.equals("regLogin")) {
                if (com.tencent.mm.model.gdpr.a.a(str2) != null) {
                    if ("setIsAgree".equals(str)) {
                        boolean z16 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("isAgree"), 0) == 1;
                        Bundle bundle = new Bundle(1);
                        bundle.putBoolean("OnMPGdprPolicyAgreement_KIsAgree", z16);
                        try {
                            y0Var.f175455x.callback(200, bundle);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "wcPrivacyPolicyResult, [mp_gdpr], callback ex = %s", e16);
                        }
                    }
                    y0Var.j5(y2Var, "wcPrivacyPolicyResult:ok", null);
                } else if (str2.equals(oa.a.SEARCH)) {
                    str.getClass();
                    if (str.equals("closeSearch")) {
                        com.tencent.mm.plugin.websearch.r1 r1Var = (com.tencent.mm.plugin.websearch.r1) ((mh4.b1) bv4.n0.c(mh4.b1.class));
                        r1Var.getClass();
                        com.tencent.mm.sdk.platformtools.m2.j("WebSearchPrivacyMgr", "closeSearch ", null);
                        r1Var.aa();
                        r1Var.aa();
                        com.tencent.mm.sdk.platformtools.m2.j("WebSearchPrivacyMgr", " sp name %s ", com.tencent.mm.plugin.websearch.r1.f171604d);
                        com.tencent.mm.sdk.platformtools.o4.c(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.plugin.websearch.r1.f171604d, 0, false).edit().putBoolean("websearch_confirmed", false).commit();
                        pj5 pj5Var = new pj5();
                        pj5Var.f407402d = 1;
                        pj5Var.f407403e = (int) (System.currentTimeMillis() / 1000);
                        pj5Var.f407404f = 2;
                        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                        lVar.f66574a = pj5Var;
                        lVar.f66575b = new qj5();
                        lVar.f66576c = "/cgi-bin/mmsearch-bin/searchconfirm";
                        lVar.f66577d = 2957;
                        com.tencent.mm.modelbase.c3.d(lVar.a(), new com.tencent.mm.plugin.websearch.q1(r1Var), false);
                        com.tencent.mm.plugin.fts.d0 d0Var = (com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class));
                        if (d0Var.Ra()) {
                            SparseArray sparseArray = d0Var.f129200x;
                            if (sparseArray.indexOfKey(8) >= 0) {
                                ((es2.w) sparseArray.get(8)).a();
                            }
                        }
                        if (mh4.n2.f305243a != null) {
                            mh4.n2.f305243a = null;
                        }
                        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("fts_recent_biz_sp", 0).edit().remove(mh4.n2.b()).commit();
                    } else if (str.equals("openSearch")) {
                        com.tencent.mm.plugin.websearch.r1 r1Var2 = (com.tencent.mm.plugin.websearch.r1) ((mh4.b1) bv4.n0.c(mh4.b1.class));
                        r1Var2.getClass();
                        com.tencent.mm.sdk.platformtools.m2.j("WebSearchPrivacyMgr", "openSearch ", null);
                        r1Var2.aa();
                        r1Var2.aa();
                        com.tencent.mm.sdk.platformtools.m2.j("WebSearchPrivacyMgr", " sp name %s ", com.tencent.mm.plugin.websearch.r1.f171604d);
                        com.tencent.mm.sdk.platformtools.o4.c(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.plugin.websearch.r1.f171604d, 0, false).edit().putBoolean("websearch_confirmed", true).commit();
                        pj5 pj5Var2 = new pj5();
                        pj5Var2.f407402d = 1;
                        pj5Var2.f407403e = (int) (System.currentTimeMillis() / 1000);
                        pj5Var2.f407404f = 1;
                        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
                        lVar2.f66574a = pj5Var2;
                        lVar2.f66575b = new qj5();
                        lVar2.f66576c = "/cgi-bin/mmsearch-bin/searchconfirm";
                        lVar2.f66577d = 2957;
                        com.tencent.mm.modelbase.c3.d(lVar2.a(), new com.tencent.mm.plugin.websearch.p1(r1Var2), false);
                    }
                    try {
                        y0Var.f175455x.b(null);
                    } catch (Exception unused) {
                    }
                    new WebViewCloseWindowEvent().e();
                    y0Var.j5(y2Var, "wcPrivacyPolicyResult:ok", null);
                } else if (str2.equals("walletIndexGDPR")) {
                    if (str.equals("setIsAgree")) {
                        try {
                            Bundle bundle2 = new Bundle();
                            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("isAgree"), 0);
                            if (iO == 1) {
                                bundle2.putString("go_next", "agree_privacy");
                            }
                            WxPayGdprResultEvent wxPayGdprResultEvent = new WxPayGdprResultEvent();
                            wxPayGdprResultEvent.f52341g.f212277a = "agree_privacy";
                            wxPayGdprResultEvent.e();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "walletIndexGDPR agreement %s", Integer.valueOf(iO));
                            y0Var.f175455x.Ta();
                            y0Var.f175455x.b(bundle2);
                            new WebViewCloseWindowEvent().e();
                            y0Var.j5(y2Var, "set walletIndexGDPR wc privacy policy result:ok", null);
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "setwalletIndexGDPR WcPrivacyPolicyResult, ex = " + e17.getMessage(), null);
                        }
                    }
                } else if (str2.equals(oa.b.LOCATION) && str.equals("setIsAgree")) {
                    try {
                        Bundle bundle3 = new Bundle();
                        if (com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("isAgree"), 0) == 1) {
                            bundle3.putString("go_next", "gdpr_auth_location");
                        }
                        y0Var.f175455x.Ta();
                        y0Var.f175455x.b(bundle3);
                        new WebViewCloseWindowEvent().e();
                        y0Var.j5(y2Var, "hint location permission use scene result:ok", null);
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "setLocationPermissionUseScene Result, ex = " + e18.getMessage(), null);
                    }
                }
            } else if (str.equals("setIsAgree")) {
                try {
                    Bundle bundle4 = new Bundle();
                    if (com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("isAgree"), 0) == 1) {
                        bundle4.putString("go_next", "agree_privacy");
                        vn.w0.f384951a = true;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeviceInfo", "allowGetSensitiveDataFromSys", null);
                        new OnPrivacyPolicyAgreedEvent().e();
                    }
                    y0Var.f175455x.Ta();
                    y0Var.f175455x.b(bundle4);
                    new WebViewCloseWindowEvent().e();
                    y0Var.j5(y2Var, "set wc privacy policy result:ok", null);
                } catch (Exception e19) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "setWcPrivacyPolicyResult, ex = " + e19.getMessage(), null);
                }
            } else {
                String strA = "";
                if (str.equals("setBirthday")) {
                    String str3 = (String) ((HashMap) y2Var.f247333a).get("birthday");
                    String str4 = (String) ((HashMap) y2Var.f247333a).get("mobile");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "mobile %s,birthday %s", str4, str3);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str4) && rg0.j1.a()) {
                        rg0.j1.i();
                        str4 = (String) rg0.j1.u().d().l(6, null);
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.N0(str4, str3)) {
                        HashMap map = new HashMap();
                        map.put("birthday", str3);
                        map.put("last_update_birthday_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        SharedPreferences sharedPreferences = ea.f314201b.f314202a;
                        try {
                            if (map.isEmpty()) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegisterAccountInfo", "kv map is null or empty!", null);
                            } else {
                                if (sharedPreferences.contains(str4)) {
                                    String string = sharedPreferences.getString(str4, "");
                                    jSONObject = !com.tencent.mm.sdk.platformtools.x8.K0(string) ? new JSONObject(new String(Base64.decode(string, 0))) : new JSONObject();
                                } else {
                                    jSONObject = new JSONObject();
                                }
                                for (String str5 : map.keySet()) {
                                    jSONObject.put(str5, map.get(str5));
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegisterAccountInfo", "put json str %s", jSONObject.toString());
                                sharedPreferences.edit().putString(str4, Base64.encodeToString(jSONObject.toString().getBytes(), 0)).commit();
                            }
                        } catch (Exception e26) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RegisterAccountInfo", "save account info about %s failed, error: %s", str4, e26.getMessage());
                        }
                    }
                    y0Var.j5(y2Var, "setBirthday OK", null);
                } else if (str.equals("getBirthday")) {
                    HashMap map2 = new HashMap();
                    String str6 = (String) ((HashMap) y2Var.f247333a).get("mobile");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "getBirthday of %s", str6);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str6) && rg0.j1.a()) {
                        rg0.j1.i();
                        str6 = (String) rg0.j1.u().d().l(6, null);
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str6)) {
                        jE1 = 0;
                    } else {
                        ea eaVar = ea.f314201b;
                        strA = eaVar.a(str6, "birthday");
                        jE1 = com.tencent.mm.sdk.platformtools.x8.E1(eaVar.a(str6, "last_update_birthday_time"));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "updateTime %s", Long.valueOf(jE1));
                    map2.put("birthday", strA);
                    map2.put("updatetime", Long.valueOf(jE1));
                    y0Var.j5(y2Var, "getBirthday OK", map2);
                } else if (str.equals("birthdayComfirmOK")) {
                    try {
                        Bundle bundle5 = new Bundle();
                        bundle5.putString("go_next", "birthdayComfirmOK");
                        y0Var.f175455x.Ta();
                        y0Var.f175455x.b(bundle5);
                        new WebViewCloseWindowEvent().e();
                        y0Var.j5(y2Var, "birthdayConfirmOK", null);
                    } catch (Exception e27) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "setWcPrivacyPolicyResult, ex = " + e27.getMessage(), null);
                    }
                } else if (str.equals("continue")) {
                    try {
                        Bundle bundle6 = new Bundle();
                        bundle6.putString("go_next", "gdpr_confirm_continue");
                        y0Var.f175455x.Ta();
                        y0Var.f175455x.b(bundle6);
                        new WebViewCloseWindowEvent().e();
                        y0Var.j5(y2Var, "h5 confirm continue OK", null);
                    } catch (Exception e28) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "setWcPrivacyPolicyResult, ex = " + e28.getMessage(), null);
                    }
                } else if (str.equals("setPolicyListIsAgree")) {
                    int iD = com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "isAgree", 0);
                    String strE = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "customInfo");
                    String strE2 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "policyTicket");
                    String strE3 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "policyList");
                    zz0.c cVar = new zz0.c(zz0.b.f448309d, iD, strE, strE2, strE3);
                    ((zz0.a) com.tencent.mm.sdk.event.q.f181913a.a(zz0.a.class)).B3(cVar);
                    Iterator it = ((zq.e) ((zq.c) zq.g.f(zz0.h.class)).all()).iterator();
                    while (true) {
                        zq.f fVar = (zq.f) it;
                        if (!fVar.hasNext()) {
                            break;
                        }
                        zq.q qVar = (zq.q) fVar.next();
                        if (zq.g.d(zq.g.f446839c, qVar)) {
                            ((b01.i) ((zz0.h) ((zq.n) qVar.get()))).onChanged(cVar);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "isAgree:%s customInfo:%s ticket:%s policyList:%s", Integer.valueOf(iD), strE, strE2, strE3);
                    try {
                        y0Var.f175455x.b(null);
                    } catch (Exception unused2) {
                    }
                    y0Var.j5(y2Var, "setPolicyListIsAgree:ok", null);
                } else if (str.equals("onPrivacyPolicyAgree")) {
                    if (com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("isAgree"), 0) == 1) {
                        vn.w0.f384951a = true;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeviceInfo", "allowGetSensitiveDataFromSys", null);
                        new OnPrivacyPolicyAgreedEvent().e();
                    }
                    y0Var.j5(y2Var, "set wc privacy policy result:ok", null);
                }
            }
            return true;
        }
        return true;
    }

    public static boolean Q3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenProductView", null);
        String str = (String) y2Var.f247333a.get("productInfo");
        String str2 = (String) y2Var.f247333a.get("url");
        int iValueOf = 0;
        try {
            iValueOf = Integer.valueOf(new JSONObject(str).getInt("product_type"));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        Intent intent = new Intent();
        intent.putExtra("key_product_info", str);
        intent.putExtra("key_source_url", str2);
        y0Var.M6(iValueOf, 3, 0, null, intent);
        return true;
    }

    public static boolean Q4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        if ((y2Var.f247333a.containsKey("connType") ? (String) y2Var.f247333a.get("connType") : "").equalsIgnoreCase("lan")) {
            try {
                String strZ6 = y0Var.z6(y2Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ6, "closeWXDeviceLib");
                com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d().c(y0Var.f175432d);
                y0Var.j5(y2Var, "closeWXDeviceLib:ok", null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "closeWXDeviceLib failed : %s", e16.getMessage());
                y0Var.j5(y2Var, "closeWXDeviceLib:fail_exception", null);
            }
        } else {
            try {
                String strZ62 = y0Var.z6(y2Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ62, "closeWXDeviceLib");
                com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().c(y0Var.f175432d);
                y0Var.j5(y2Var, "closeWXDeviceLib:ok", null);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "closeWXDeviceLib failed : %s", e17.getMessage());
                y0Var.j5(y2Var, "closeWXDeviceLib:fail_exception", null);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean R(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r27, gj4.y2 r28, com.tencent.mm.protocal.JsapiPermissionWrapper r29) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.R(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean R0(y0 y0Var, gj4.y2 y2Var, boolean z16) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "openEmotionDetailView", null);
        String str = (String) y2Var.f247333a.get("ProductId");
        String str2 = (String) y2Var.f247333a.get("searchID");
        int iN = com.tencent.mm.sdk.platformtools.x8.N(y2Var.f247333a.get("emotionScene"), 12);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "openEmotionDetailView failed product id is null.", null);
            y0Var.j5(y2Var, "openEmotionDetailView", null);
            return false;
        }
        vj.c0 c0Var = new vj.c0(str == null ? "" : str);
        c0Var.f383170a = com.tencent.mm.sdk.platformtools.x8.q1(Integer.valueOf(iN));
        c0Var.f383223f = 12;
        c0Var.f383226i = str2 != null ? str2 : "";
        if (y0Var.B) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "had start emoji stroe detail ui.", null);
        } else {
            com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
            if (p6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "emoticon liteapp service not found", null);
                return false;
            }
            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(y0Var.f175432d, c0Var);
            y0Var.B = true;
        }
        y0Var.j5(y2Var, "openEmotionDetailView", null);
        if (z16) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            ((com.tencent.mm.feature.emoji.t1) ((com.tencent.mm.feature.emoji.api.h6) bv4.n0.c(com.tencent.mm.feature.emoji.api.h6.class))).getClass();
            g0Var.c(13055, 0, str, "", "", Integer.valueOf(ou0.e.a()), str2);
        }
        return true;
    }

    public static boolean R1(y0 y0Var, gj4.y2 y2Var) {
        String string = "";
        y0Var.f175452u = false;
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1(y2Var.f247333a.get("voteResultIndex").toString(), 0);
        try {
            JSONArray jSONArray = new JSONArray();
            Object obj = y2Var.f247333a.get("leftVoteInfo");
            Object obj2 = y2Var.f247333a.get("rightVoteInfo");
            String string2 = obj == null ? "" : obj.toString();
            String string3 = obj2 == null ? "" : obj2.toString();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpVoteAdData, leftInfo=" + string2 + ", rightInfo=" + string3, null);
            if (!TextUtils.isEmpty(string2)) {
                jSONArray.put(new JSONObject(string2));
            }
            if (!TextUtils.isEmpty(string3)) {
                jSONArray.put(new JSONObject(string3));
            }
            string = jSONArray.toString();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpVoteAdData, exp:" + e16.toString(), null);
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpVoteAdData, voteIndex=" + iD1 + ", voteResultInfo=" + string, null);
            Bundle bundle = new Bundle();
            bundle.putInt("sns_landing_pages_ad_vote_index", iD1);
            bundle.putString("sns_landing_pages_ad_vote_result", string);
            y0Var.f175455x.callback(150, bundle);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpVoteAdData, callback exp:" + e17.toString(), null);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object[], java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static boolean R2(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        String str;
        String str2;
        ?? r56;
        y0Var.getClass();
        if (com.tencent.mm.sdk.platformtools.a0.c()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "addDownloadApp fail, GP Version not allowed to download", null);
            y0Var.j5(y2Var, "system:access_denied", null);
            return true;
        }
        String str3 = (String) ((HashMap) y2Var.f247333a).get("targetAppid");
        String str4 = (String) ((HashMap) y2Var.f247333a).get("apk_url");
        String str5 = (String) ((HashMap) y2Var.f247333a).get("file_md5");
        String str6 = (String) ((HashMap) y2Var.f247333a).get("task_name");
        String str7 = (String) ((HashMap) y2Var.f247333a).get("alternative_url");
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) ((HashMap) y2Var.f247333a).get("task_size"), 0L);
        String str8 = (String) ((HashMap) y2Var.f247333a).get("extInfo");
        String str9 = (String) ((HashMap) y2Var.f247333a).get("package_name");
        String str10 = (String) ((HashMap) y2Var.f247333a).get("url");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("download_type"), 0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "addDownloadApp fail_invalid_appid", null);
            y0Var.j5(y2Var, "addDownloadApp:fail_invalid_appid", null);
            return true;
        }
        boolean zIsTeenMode = ((vj.w6) rg0.j1.s(vj.w6.class)).isTeenMode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "addDownloadApp, md5=%s, url=%s, appid=%s, currentUrl=%s, isTeenMode=%s", str5, str4, str3, str10, Boolean.valueOf(zIsTeenMode));
        if (zIsTeenMode) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(y0Var.f175432d);
            y0Var.j5(y2Var, "addDownloadApp:cancel", null);
            return true;
        }
        Bundle bundle = y0Var.f175440n;
        if (bundle != null) {
            int i16 = bundle.getInt("key_download_restrict", 0);
            String string = y0Var.f175440n.getString("key_function_id", "");
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                str = str7;
                str2 = str5;
            } else {
                str2 = str5;
                str = str7;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14596, string, Integer.valueOf(i16), 0);
            }
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "not allow to download file", null);
                y0Var.j5(y2Var, "addDownloadApp:fail", null);
                return true;
            }
            r56 = 0;
        } else {
            str = str7;
            str2 = str5;
            r56 = 0;
        }
        if (!com.tencent.mm.sdk.platformtools.w4.s(y0Var.f175432d)) {
            y0Var.j5(y2Var, "addDownloadApp:fail_network_not_connected", r56);
            com.tencent.mm.sdk.platformtools.x3.h(new r4(y0Var));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "addDownloadApp fail, network not ready", r56);
            y0Var.S6(str3, 803, "");
            return true;
        }
        if (!rg0.j1.u().l()) {
            y0Var.j5(y2Var, "addDownloadApp:fail_sdcard_not_ready", r56);
            com.tencent.mm.sdk.platformtools.x3.h(new t4(y0Var));
            y0Var.S6(str3, 804, "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "addDownloadApp fail, sdcard not ready", r56);
            return true;
        }
        if (jU > 0 && !eo.i.c(jU)) {
            ((gx.t1) ((hx.u1) bv4.n0.c(hx.u1.class))).getClass();
            if (!com.tencent.mm.plugin.downloader.model.u0.c(jU)) {
                y0Var.j5(y2Var, "addDownloadApp:fail_sdcard_has_not_enough_space", null);
                com.tencent.mm.sdk.platformtools.x3.h(new u4(y0Var));
                y0Var.S6(str3, 804, str8);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "addDownloadApp fail, not enough space, require size = " + jU, null);
                return true;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "addDownloadApp fail, url is null", null);
            y0Var.j5(y2Var, "addDownloadApp:fail_invalid_url", null);
            y0Var.S6(str3, 700, "");
            return true;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new i00();
        lVar.f66575b = new j00();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/check_yybmicrodownloadurl";
        lVar.f66577d = 2643;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        i00 i00Var = (i00) oVarA.f66620a.f66594a;
        i00Var.f401215e = str10;
        i00Var.f401214d = str3;
        com.tencent.mm.modelbase.n1 n1VarE = com.tencent.mm.modelbase.c3.e(oVarA, new v4(y0Var, y2Var, str6, str4, str, jU, str2, str8, str3, str9, str10, iO), true, null);
        Context context = y0Var.f175432d;
        y0Var.f175435g = tw4.e1.P(context, js4.m.a(context).getString(R.string.yv), js4.m.a(y0Var.f175432d).getString(R.string.zq), true, true, new w4(y0Var, n1VarE));
        return true;
    }

    public static boolean R3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenProductViewWithPid", null);
        String str = (String) y2Var.f247333a.get("pid");
        String str2 = (String) y2Var.f247333a.get("url");
        Integer numValueOf = Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("type"), 0));
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("view_type"), 0);
        String str3 = (String) y2Var.f247333a.get("ext_info");
        Intent intent = new Intent();
        intent.putExtra("key_product_id", str);
        intent.putExtra("key_source_url", str2);
        y0Var.M6(numValueOf, 8, iO, str3, intent);
        return true;
    }

    public static boolean R4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = "";
        if ((y2Var.f247333a.containsKey("connType") ? (String) y2Var.f247333a.get("connType") : "").equalsIgnoreCase("lan")) {
            if (!com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d().f174104b) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "startScanWXDevice not init", null);
                y0Var.j5(y2Var, "startScanWXDevice:fail_notInit", null);
                return true;
            }
            try {
                String strZ6 = y0Var.z6(y2Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "srcUsername(%s)", strZ6);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ6, "startScanWXDevice");
                if (com.tencent.mm.sdk.platformtools.x8.K0(strZ6)) {
                    y0Var.j5(y2Var, "startScanWXDevice:fail_UsernameError", null);
                } else {
                    ExDeviceStartScanLanDeviceEvent exDeviceStartScanLanDeviceEvent = new ExDeviceStartScanLanDeviceEvent();
                    exDeviceStartScanLanDeviceEvent.f51529g.f213981a = true;
                    exDeviceStartScanLanDeviceEvent.e();
                    com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d().f174105c = true;
                    y0Var.j5(y2Var, "startScanWXDevice:ok", null);
                }
                return true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "startScanWXDevice failed : %s", e16.getMessage());
                y0Var.j5(y2Var, "startScanWXDevice:fail_exception", null);
                return true;
            }
        }
        if (eo.h.c(23) && !com.tencent.mm.sdk.platformtools.l2.a()) {
            String str2 = Build.VERSION.RELEASE;
            if (!str2.equalsIgnoreCase("6.0") && !str2.equalsIgnoreCase("6.0.0")) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "ScannerInThisAndroidVersionRequireGPSServiceOn", null);
                y0Var.j5(y2Var, "startScanWXDevice:fail_ThisAndroidVersionRequireGPSServiceOn", null);
                return true;
            }
        }
        if (!com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172065b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "startScanWXDevice not init", null);
            y0Var.j5(y2Var, "startScanWXDevice:fail_notInit", null);
            return true;
        }
        try {
            String strZ62 = y0Var.z6(y2Var);
            String str3 = (String) y2Var.f247333a.get("btVersion");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "BtVersion(%s), srcUsername(%s)", str3, strZ62);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ62, "startScanWXDevice");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strZ62)) {
                y0Var.j5(y2Var, "startScanWXDevice:fail_UsernameError", null);
                return true;
            }
            ExDeviceScanDeviceEvent exDeviceScanDeviceEvent = new ExDeviceScanDeviceEvent();
            dl.s6 s6Var = exDeviceScanDeviceEvent.f51504g;
            s6Var.f214075b = true;
            s6Var.f214074a = strZ62;
            if ((str3 == null ? "" : str3).equals("ble")) {
                s6Var.f214076c = 0;
            } else {
                if (str3 != null) {
                    str = str3;
                }
                if (str.equals("bc")) {
                    s6Var.f214076c = 1;
                }
            }
            com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172067d = s6Var.f214076c;
            exDeviceScanDeviceEvent.e();
            if (!exDeviceScanDeviceEvent.f51505h.f214145a) {
                y0Var.j5(y2Var, "startScanWXDevice:fail", null);
                return true;
            }
            com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172068e = true;
            y0Var.j5(y2Var, "startScanWXDevice:ok", null);
            return true;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "startScanWXDevice failed : %s", e17.getMessage());
            y0Var.j5(y2Var, "startScanWXDevice:fail_exception", null);
            return true;
        }
    }

    public static boolean S(y0 y0Var) {
        y0Var.getClass();
        try {
            y0Var.f175455x.Wc(3003, null);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doShowOptionMenu, RemoteException : %s", e16.getMessage());
        }
        y0Var.f175452u = false;
        return false;
    }

    public static boolean S0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        com.tencent.mm.plugin.webview.emojistore.b bVarFa = com.tencent.mm.plugin.webview.modeltools.z.fa();
        Map map = y2Var.f247333a;
        bVarFa.getClass();
        ((com.tencent.mm.feature.emoji.t1) ((com.tencent.mm.feature.emoji.api.h6) bv4.n0.c(com.tencent.mm.feature.emoji.api.h6.class))).getClass();
        String strB = ou0.e.b();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiStoreWebViewLogic", "load emojiStore Template Path error", null);
            return false;
        }
        int iA = com.tencent.mm.plugin.webview.emojistore.b.a(map, "type", 0);
        String strB2 = com.tencent.mm.plugin.webview.emojistore.b.b(map, "pageName");
        String strB3 = com.tencent.mm.plugin.webview.emojistore.b.b(map, "keyword");
        int iA2 = com.tencent.mm.plugin.webview.emojistore.b.a(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        Intent intent = new Intent();
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        intent.putExtra("neverGetA8Key", true);
        StringBuilder sb6 = new StringBuilder("file://");
        sb6.append(strB);
        sb6.append("/");
        sb6.append(strB2);
        sb6.append("?type=");
        sb6.append(iA);
        sb6.append("&keyword=");
        sb6.append(strB3);
        sb6.append("&scene=");
        sb6.append(iA2);
        sb6.append("&lang=");
        sb6.append(com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a));
        sb6.append("&clientType=1&version=");
        ((com.tencent.mm.feature.emoji.t1) ((com.tencent.mm.feature.emoji.api.h6) bv4.n0.c(com.tencent.mm.feature.emoji.api.h6.class))).getClass();
        sb6.append(ou0.e.a());
        intent.putExtra("rawUrl", sb6.toString());
        intent.putExtra("keyword", strB3);
        intent.putExtra("type", iA);
        intent.putExtra("sence", iA2);
        oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "webview", ".ui.tools.emojistore.EmojiStoreSearchWebViewUI", intent, null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(iA);
        ((com.tencent.mm.feature.emoji.t1) ((com.tencent.mm.feature.emoji.api.h6) bv4.n0.c(com.tencent.mm.feature.emoji.api.h6.class))).getClass();
        g0Var.c(13055, 1, "", "", numValueOf, Integer.valueOf(ou0.e.a()), 0L);
        PreEmotionSearchEvent preEmotionSearchEvent = new PreEmotionSearchEvent();
        ro roVar = preEmotionSearchEvent.f51970g;
        roVar.f214005b = iA;
        roVar.f214004a = strB3;
        roVar.f214006c = "";
        preEmotionSearchEvent.e();
        return true;
    }

    public static boolean S1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        try {
            String string = y2Var.f247333a.get("jumpUrl").toString();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (string == null) {
                string = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpAdJump, jumpUrl=".concat(string), null);
            Bundle bundle = new Bundle();
            bundle.putString("sns_landing_pages_ad_jumpurl", string);
            y0Var.f175455x.callback(151, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpVoteAdData, callback exp:" + e16.toString(), null);
        }
        return false;
    }

    public static boolean S2(y0 y0Var, gj4.y2 y2Var) {
        y0 y0Var2;
        gj4.y2 y2Var2;
        y0Var.getClass();
        String str = (String) ((HashMap) y2Var.f247333a).get("brandIcon");
        String str2 = (String) ((HashMap) y2Var.f247333a).get("brandName");
        String str3 = (String) ((HashMap) y2Var.f247333a).get("desc");
        String str4 = (String) ((HashMap) y2Var.f247333a).get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String str5 = (String) ((HashMap) y2Var.f247333a).get("cover");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("forbidForward"), 0) == 1;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("disableShowFinderLiveTopBar"), 0) == 0;
        String str6 = (String) ((HashMap) y2Var.f247333a).get("alias");
        boolean zY = com.tencent.mm.sdk.platformtools.x8.y((String) ((HashMap) y2Var.f247333a).get("enableShareImageWatermark"), false);
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("imageWatermarkType"), 0);
        String str7 = (String) ((HashMap) y2Var.f247333a).get("shareImageWatermarkParams");
        boolean zY2 = com.tencent.mm.sdk.platformtools.x8.y((String) ((HashMap) y2Var.f247333a).get("showForwardMp"), false);
        com.tencent.mm.plugin.webview.modeltools.h1 h1Var = new com.tencent.mm.plugin.webview.modeltools.h1();
        boolean z18 = z17;
        h1Var.f173208c = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("itemShowType"), -1);
        h1Var.f173206a = (String) ((HashMap) y2Var.f247333a).get("userName");
        h1Var.f173207b = (String) ((HashMap) y2Var.f247333a).get("brandName");
        h1Var.f173209d = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("isPaySubscribe"), 0);
        String str8 = (String) ((HashMap) y2Var.f247333a).get("url");
        boolean z19 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("isMenuShowBrandInfo"), 0) == 1;
        boolean z26 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("showSourceInfo"), 0) == 1;
        h1Var.f173214i = z26;
        h1Var.f173213h = (String) ((HashMap) y2Var.f247333a).get(TPReportKeys.Common.COMMON_VID);
        h1Var.f173212g = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("duration"), 0);
        h1Var.f173210e = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH), 0);
        h1Var.f173211f = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT), 0);
        h1Var.f173215j = com.tencent.mm.sdk.platformtools.x8.y((String) ((HashMap) y2Var.f247333a).get("isDisableMenuHeader"), false);
        h1Var.f173216k = com.tencent.mm.sdk.platformtools.x8.y((String) ((HashMap) y2Var.f247333a).get("canReadArticle"), false);
        h1Var.f173218m = (String) ((HashMap) y2Var.f247333a).get("biz");
        boolean z27 = z19;
        h1Var.f173219n = com.tencent.mm.sdk.platformtools.x8.U((String) ((HashMap) y2Var.f247333a).get("mid"), 0L);
        h1Var.f173220o = com.tencent.mm.sdk.platformtools.x8.U((String) ((HashMap) y2Var.f247333a).get("idx"), 0L);
        h1Var.f173221p = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("hasFinderElement"), 0);
        h1Var.f173217l = com.tencent.mm.sdk.platformtools.x8.y((String) ((HashMap) y2Var.f247333a).get("sendArticleReadingBtnClicked"), false);
        h1Var.f173227v = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("brandServiceType"), 0);
        h1Var.f173229x = str6;
        h1Var.f173230y = str2;
        h1Var.f173228w = zY;
        h1Var.A = str7;
        h1Var.f173231z = iO;
        y0Var.E.f173237d.put(com.tencent.mm.pluginsdk.ui.tools.c9.a(str8), h1Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "Abe-Debug msg handler doCurrentMpInfo, %s", str8);
        boolean z28 = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doCurrentMpInfo brandName:%s, title:%s, brandIcon:%s, userName:%s, itemShowType:%d, isPaySubscribe:%d, forbidForward: %b, showMenuBrandInfo: %b, vid=%s, duration=%d, showSourceInfo: %b, hasFinderElement:%d", str2, str4, str, h1Var.f173206a, Integer.valueOf(h1Var.f173208c), Integer.valueOf(h1Var.f173209d), Boolean.valueOf(z16), Boolean.valueOf(z27), h1Var.f173213h, Integer.valueOf(h1Var.f173212g), Boolean.valueOf(z26), Integer.valueOf(h1Var.f173221p));
        try {
            Bundle bundle = new Bundle();
            bundle.putString("key_bag_icon", str);
            bundle.putString("key_brand_name", str2);
            bundle.putString("key_desc", str3);
            bundle.putString("key_url", str8);
            bundle.putString("key_brand_user_name", h1Var.f173206a);
            bundle.putString("key_title", str4);
            bundle.putString("key_cover", str5);
            bundle.putBoolean("key_show_menu_onfo", z27);
            bundle.putBoolean("key_forbidForward", z28);
            bundle.putBoolean("key_show_live_top_bar", z18);
            bundle.putInt("key_item_show_type", h1Var.f173208c);
            bundle.putBoolean("key_disable_menu_header", h1Var.f173215j);
            bundle.putBoolean("key_disable_can_read_articel", h1Var.f173216k);
            bundle.putBoolean("key_send_article_reading_btn_clicked", h1Var.f173217l);
            bundle.putString("key_biz_id", h1Var.f173218m);
            bundle.putLong("key_idx", h1Var.f173220o);
            bundle.putLong("key_mid", h1Var.f173219n);
            bundle.putString("key_mp_vid", h1Var.f173213h);
            y2Var2 = y2Var;
            try {
                bundle.putString("key_menu_recent_read_url", (String) ((HashMap) y2Var2.f247333a).get("interaction_url"));
                bundle.putString("key_menu_underline_url", (String) ((HashMap) y2Var2.f247333a).get("underline_url"));
                bundle.putBoolean("show_forward_mp", zY2);
                if (zY) {
                    bundle.putString("key_alias", str6);
                    bundle.putInt("key_brand_service_type", h1Var.f173227v);
                    bundle.putBoolean("key_enable_share_image_watermark", zY);
                    bundle.putString("key_share_image_watermark_params", str7);
                    bundle.putInt("key_image_watermark_type", iO);
                }
                y0Var2 = y0Var;
                try {
                    y0Var2.f175455x.callback(71, bundle);
                    y0Var2.j5(y2Var2, "doCurrentMpInfo:ok", null);
                } catch (Exception unused) {
                    y0Var2.j5(y2Var2, "doCurrentMpInfo:fail", null);
                    return true;
                }
            } catch (Exception unused2) {
                y0Var2 = y0Var;
            }
        } catch (Exception unused3) {
            y0Var2 = y0Var;
            y2Var2 = y2Var;
        }
        return true;
    }

    public static boolean S3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get(gl.d4.COL_USERNAME);
        y0Var.c7((String) y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE));
        return y0Var.N5(str, jsapiPermissionWrapper);
    }

    public static boolean S4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        if ((y2Var.f247333a.containsKey("connType") ? (String) y2Var.f247333a.get("connType") : "").equalsIgnoreCase("lan")) {
            if (com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d().f174104b) {
                try {
                    String strZ6 = y0Var.z6(y2Var);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ6, "stopScanWXDevice");
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strZ6)) {
                        y0Var.j5(y2Var, "stopScanWXDevice:fail_UsernameError", null);
                    } else {
                        ExDeviceStartScanLanDeviceEvent exDeviceStartScanLanDeviceEvent = new ExDeviceStartScanLanDeviceEvent();
                        exDeviceStartScanLanDeviceEvent.f51529g.f213981a = false;
                        exDeviceStartScanLanDeviceEvent.e();
                        com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d().f174105c = false;
                        y0Var.j5(y2Var, "stopScanWXDevice:ok", null);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "stopScanWXDevice failed : %s", e16.getMessage());
                    y0Var.j5(y2Var, "stopScanWXDevice:fail_exception", null);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "stopScanWXDevice not init", null);
                y0Var.j5(y2Var, "stopScanWXDevice:fail_notInit", null);
            }
        } else if (com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172065b) {
            try {
                String strZ62 = y0Var.z6(y2Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ62, "stopScanWXDevice");
                if (com.tencent.mm.sdk.platformtools.x8.K0(strZ62)) {
                    y0Var.j5(y2Var, "stopScanWXDevice:fail_UsernameError", null);
                } else {
                    ExDeviceScanDeviceEvent exDeviceScanDeviceEvent = new ExDeviceScanDeviceEvent();
                    dl.s6 s6Var = exDeviceScanDeviceEvent.f51504g;
                    s6Var.f214075b = false;
                    s6Var.f214074a = strZ62;
                    s6Var.f214076c = com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172067d;
                    exDeviceScanDeviceEvent.e();
                    if (exDeviceScanDeviceEvent.f51505h.f214145a) {
                        com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172068e = false;
                        y0Var.j5(y2Var, "stopScanWXDevice:ok", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "stopScanWXDevice fail", null);
                        y0Var.j5(y2Var, "stopScanWXDevice:fail", null);
                    }
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e17, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "stopScanWXDevice failed : %s", e17.getMessage());
                y0Var.j5(y2Var, "stopScanWXDevice:fail_exception", null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "stopScanWXDevice not init", null);
            y0Var.j5(y2Var, "stopScanWXDevice:fail_notInit", null);
        }
        return true;
    }

    public static boolean T(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        ((com.tencent.mm.plugin.websearch.r0) s0VarSa).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "setSearchInputWord %s", map);
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "word");
        boolean zC = com.tencent.mm.plugin.websearch.o1.c(map, "isInputChange", false);
        String strE2 = com.tencent.mm.plugin.websearch.o1.e(map, "custom");
        String strE3 = com.tencent.mm.plugin.websearch.o1.e(map, "tagList");
        boolean zC2 = com.tencent.mm.plugin.websearch.o1.c(map, "cache", false);
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(map.get("webview_instance_id"), -1);
        ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).getClass();
        y0 y0VarA = h8.a(iO1);
        y0VarA.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("fts_key_new_query", strE);
        bundle.putString("fts_key_custom_query", strE2);
        bundle.putBoolean("fts_key_need_keyboard", zC);
        bundle.putString("fts_key_tag_list", strE3);
        bundle.putBoolean("fts_key_cache", zC2);
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = y0VarA.f175455x;
            if (z0Var != null) {
                z0Var.callback(122, bundle);
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "onFTSSearchQueryChange exception" + e16.getMessage(), null);
        }
        return false;
    }

    public static boolean T0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        com.tencent.mm.plugin.webview.modeltools.z.fa().c(y2Var.f247333a);
        return false;
    }

    public static boolean T1(y0 y0Var, gj4.y2 y2Var) throws JSONException {
        y0Var.f175452u = false;
        try {
            Map map = y2Var.f247333a;
            JSONObject jSONObject = new JSONObject();
            try {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
            } catch (Exception unused) {
            }
            String string = jSONObject.toString();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpAdH5Func, params=" + string, null);
            Bundle bundle = new Bundle();
            bundle.putString("callbackId", y2Var.f247558c);
            bundle.putString("sns_landing_pages_h5_params", string);
            y0Var.f175455x.callback(152, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpAdH5Func, callback exp:" + e16.toString(), null);
        }
        return false;
    }

    public static boolean T2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doFaceDetectForPay", null);
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        int iO = y2Var.f247333a.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) ? com.tencent.mm.sdk.platformtools.x8.O(y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).toString(), 0) : 0;
        String string = y2Var.f247333a.containsKey("package") ? y2Var.f247333a.get("package").toString() : null;
        String string2 = y2Var.f247333a.containsKey("package_sign") ? y2Var.f247333a.get("package_sign").toString() : null;
        String string3 = y2Var.f247333a.containsKey("other_verify_title") ? y2Var.f247333a.get("other_verify_title").toString() : null;
        String string4 = y2Var.f247333a.containsKey("other_verify_title_front") ? y2Var.f247333a.get("other_verify_title_front").toString() : null;
        String string5 = y2Var.f247333a.containsKey("need_frontpage") ? y2Var.f247333a.get("need_frontpage").toString() : null;
        String string6 = y2Var.f247333a.containsKey("face_verify_title") ? y2Var.f247333a.get("face_verify_title").toString() : null;
        boolean zY = y2Var.f247333a.containsKey("useHttp") ? com.tencent.mm.sdk.platformtools.x8.y(y2Var.f247333a.get("useHttp").toString(), false) : false;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(917L, 34L, 1L, false);
        RequestFaceVerifyForPayEvent requestFaceVerifyForPayEvent = new RequestFaceVerifyForPayEvent();
        kr krVar = requestFaceVerifyForPayEvent.f52041g;
        krVar.f213434a = iO;
        krVar.f213435b = string;
        krVar.f213436c = string2;
        krVar.f213437d = string3;
        krVar.f213438e = string4;
        krVar.f213439f = string5;
        krVar.f213441h = 63;
        krVar.f213440g = string6;
        krVar.f213442i = zY;
        Context context = y0Var.f175432d;
        if (context instanceof Activity) {
            krVar.f213443j = (Activity) context;
        }
        requestFaceVerifyForPayEvent.e();
        lr lrVar = requestFaceVerifyForPayEvent.f52042h;
        if (lrVar.f213535a) {
            return true;
        }
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(null);
        y0Var.j5(y2Var, "faceVerifyForPay:fail", gj4.a.a(lrVar.f213536b));
        return true;
    }

    public static boolean T3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "dogetBrandWCPayBindCardRequest JSOAUTH", null);
        if (!(y0Var.f175432d instanceof MMActivity)) {
            return true;
        }
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        walletJsapiData.f181683u = 4;
        ((nb0.q) ((ob0.o) bv4.n0.c(ob0.o.class))).da((MMActivity) y0Var.f175432d, walletJsapiData, 7, y0Var);
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x0160 -> B:117:0x0172). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x00c8 -> B:120:0x0172). Please report as a decompilation issue!!! */
    public static boolean T4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        if ((y2Var.f247333a.containsKey("connType") ? (String) y2Var.f247333a.get("connType") : "").equalsIgnoreCase("lan")) {
            if (!com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d().f174104b) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "connectWXDevice not init", null);
                y0Var.j5(y2Var, "connectWXDevice:fail_notInit", null);
                return true;
            }
            String str = (String) y2Var.f247333a.get("deviceId");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doConnectWXDevice, deviceId : %s", str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "deviceId is null", null);
                y0Var.j5(y2Var, "connectWXDevice:fail_noDeviceId", null);
                return true;
            }
            String strZ6 = y0Var.z6(y2Var);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ6, "connectWXDevice");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strZ6)) {
                y0Var.j5(y2Var, "connectWXDevice:fail_UsernameError", null);
                return true;
            }
            HashMap map = y0Var.f175447r;
            if (map != null && !map.containsKey(strZ6)) {
                y0Var.f175447r.put(strZ6, str);
            }
            try {
                ExDeviceConnectLanDeviceEvent exDeviceConnectLanDeviceEvent = new ExDeviceConnectLanDeviceEvent();
                dl.n5 n5Var = exDeviceConnectLanDeviceEvent.f51473g;
                n5Var.f213649c = true;
                n5Var.f213648b = strZ6;
                n5Var.f213647a = str;
                exDeviceConnectLanDeviceEvent.e();
                if (exDeviceConnectLanDeviceEvent.f51474h.f213742a) {
                    y0Var.j5(y2Var, "connectWXDevice:ok", null);
                } else {
                    y0Var.j5(y2Var, "connectWXDevice:fail", null);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "connectWXDevice failed : %s", e16.getMessage());
                y0Var.j5(y2Var, "connectWXDevice:fail_exception", null);
            }
            return true;
        }
        if (!com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172065b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "connectWXDevice not init", null);
            y0Var.j5(y2Var, "connectWXDevice:fail_notInit", null);
            return true;
        }
        String str2 = (String) y2Var.f247333a.get("deviceId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doConnectWXDevice, deviceId : %s", str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "deviceId is null", null);
            y0Var.j5(y2Var, "connectWXDevice:fail_noDeviceId", null);
            return true;
        }
        String strZ62 = y0Var.z6(y2Var);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ62, "connectWXDevice");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strZ62)) {
            y0Var.j5(y2Var, "connectWXDevice:fail_UsernameError", null);
            return true;
        }
        HashMap map2 = y0Var.f175445q;
        if (map2 != null && !map2.containsValue(str2)) {
            y0Var.f175445q.put(strZ62, str2);
        }
        try {
            ExDeviceConnectDeviceEvent exDeviceConnectDeviceEvent = new ExDeviceConnectDeviceEvent();
            dl.l5 l5Var = exDeviceConnectDeviceEvent.f51471g;
            l5Var.f213486c = true;
            l5Var.f213484a = strZ62;
            l5Var.f213485b = str2;
            exDeviceConnectDeviceEvent.e();
            if (exDeviceConnectDeviceEvent.f51472h.f213573a) {
                y0Var.j5(y2Var, "connectWXDevice:ok", null);
            } else {
                y0Var.j5(y2Var, "connectWXDevice:fail", null);
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "connectWXDevice failed : %s", e17.getMessage());
            y0Var.j5(y2Var, "connectWXDevice:fail_exception", null);
        }
        return true;
    }

    public static boolean U(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.f175452u = false;
        ((com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa()).a(y2Var.f247333a);
        return false;
    }

    public static boolean U0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        com.tencent.mm.plugin.webview.emojistore.b bVarFa = com.tencent.mm.plugin.webview.modeltools.z.fa();
        Map map = y2Var.f247333a;
        bVarFa.getClass();
        String strB = com.tencent.mm.plugin.webview.emojistore.b.b(map, "urlString");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strB);
        oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
        return false;
    }

    public static boolean U1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("selected_user_name");
        Intent intent = new Intent();
        intent.putExtra("list_type", 15);
        intent.putExtra("already_select_contact", str);
        intent.putExtra("titile", js4.m.a(y0Var.f175432d).getString(R.string.fx));
        intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(16384, 1, 4, 1048576, 268435456));
        Context context = y0Var.f175432d;
        if (context instanceof MMActivity) {
            oq4.l.w((MMActivity) context, ".ui.contact.SelectContactUI", intent, 54, y0Var);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSelectContact invalid context", null);
            y0Var.j5(y2Var, "selectContact:fail", null);
        }
        return true;
    }

    public static boolean U2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("appid");
        Intent intent = new Intent();
        intent.putExtra("appId", str);
        intent.putExtra("view_task", true);
        intent.addFlags(67108864);
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).sa(y0Var.f175432d, intent, new g3(y0Var, y2Var));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean U3(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r7, gj4.y2 r8, com.tencent.mm.protocal.JsapiPermissionWrapper r9) {
        /*
            boolean r9 = r7.f175451t
            r0 = 1
            r1 = 0
            java.lang.String r2 = "MicroMsg.MsgHandler"
            if (r9 == 0) goto L1c
            com.tencent.mm.plugin.webview.modeltools.z r9 = com.tencent.mm.plugin.webview.modeltools.z.da()
            boolean r9 = r9.f173321n
            if (r9 != 0) goto L1c
            java.lang.String r9 = "geo_location:fail_background"
            r7.j5(r8, r9, r1)
            java.lang.String r7 = "doGeoLocation fail inBackGround"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r1)
            goto Lc6
        L1c:
            java.lang.Class<h70.j> r9 = h70.j.class
            bv4.m r9 = bv4.n0.c(r9)
            h70.j r9 = (h70.j) r9
            android.content.Context r3 = r7.f175432d
            g70.f r9 = (g70.f) r9
            r9.getClass()
            java.lang.String r9 = "android.permission.ACCESS_FINE_LOCATION"
            boolean r3 = pp4.u.d(r3, r9, r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "location perm: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r4)
            if (r3 != 0) goto L51
            android.content.Context r8 = r7.f175432d
            com.tencent.mm.plugin.webview.stub.z0 r1 = r7.f175455x
            java.lang.String[] r9 = new java.lang.String[]{r9}
            r2 = 75
            int r7 = r7.A
            com.tencent.mm.plugin.webview.stub.WebViewStubTempUI.K6(r8, r1, r9, r2, r7)
            goto Lc6
        L51:
            java.util.Map r8 = r8.f247333a
            java.lang.String r9 = "liteAppBusinessScene"
            java.lang.Object r8 = r8.get(r9)
            java.lang.String r8 = (java.lang.String) r8
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r8 != 0) goto L61
            java.lang.String r8 = ""
        L61:
            java.lang.String r9 = "doChooseVideo liteapp business scene:%s"
            java.lang.Object[] r3 = new java.lang.Object[]{r8}
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r3)
            boolean r9 = r8.isEmpty()
            if (r9 != 0) goto Lc3
            java.lang.Class<yt4.n0> r9 = yt4.n0.class
            bv4.m r3 = bv4.n0.c(r9)
            yt4.n0 r3 = (yt4.n0) r3
            yt4.e1 r3 = (yt4.e1) r3
            yt4.g0 r8 = r3.da(r8)
            if (r8 != 0) goto L86
            java.lang.String r8 = "business2enum return null"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r1)
            goto Lb8
        L86:
            bv4.m r3 = bv4.n0.c(r9)
            yt4.n0 r3 = (yt4.n0) r3
            yt4.g0 r4 = yt4.g0.R
            yt4.e1 r3 = (yt4.e1) r3
            r3.Ta(r4)
            bv4.m r3 = bv4.n0.c(r9)
            yt4.n0 r3 = (yt4.n0) r3
            yt4.h0 r5 = yt4.h0.LOCAION
            com.tencent.mm.plugin.webview.ui.tools.jsapi.g5 r6 = new com.tencent.mm.plugin.webview.ui.tools.jsapi.g5
            r6.<init>(r7)
            yt4.e1 r3 = (yt4.e1) r3
            boolean r8 = r3.ga(r5, r8, r6)
            if (r8 != 0) goto Lba
            java.lang.String r8 = "checkAndShowPermissionDialog return false, means business was already permitted, do not hava callback!"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r1)
            bv4.m r8 = bv4.n0.c(r9)
            yt4.n0 r8 = (yt4.n0) r8
            yt4.e1 r8 = (yt4.e1) r8
            r8.cb(r4)
        Lb8:
            r8 = r0
            goto Lc0
        Lba:
            java.lang.String r8 = "checkAndShowPermissionDialog return true, means business is no permitted, need to wait callback"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r1)
            r8 = 0
        Lc0:
            if (r8 != 0) goto Lc3
            goto Lc6
        Lc3:
            r7.F5()
        Lc6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.U3(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean U4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        if ((y2Var.f247333a.containsKey("connType") ? (String) y2Var.f247333a.get("connType") : "").equalsIgnoreCase("lan")) {
            if (!com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d().f174104b) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "disconnectWXDevice  not init", null);
                y0Var.j5(y2Var, "disconnectWXDevice:fail_notInit", null);
                return true;
            }
            String str = (String) y2Var.f247333a.get("deviceId");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doDisconnectWXDevice, deviceId : %s", str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "deviceId is null", null);
                y0Var.j5(y2Var, "disconnectWXDevice:fail_noDeviceId", null);
                return true;
            }
            String strZ6 = y0Var.z6(y2Var);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ6, "disconnectWXDevice");
            if (com.tencent.mm.sdk.platformtools.x8.K0(strZ6)) {
                y0Var.j5(y2Var, "disconnectWXDevice:fail_UsernameError", null);
                return true;
            }
            try {
                ExDeviceConnectLanDeviceEvent exDeviceConnectLanDeviceEvent = new ExDeviceConnectLanDeviceEvent();
                dl.n5 n5Var = exDeviceConnectLanDeviceEvent.f51473g;
                n5Var.f213649c = false;
                n5Var.f213648b = strZ6;
                n5Var.f213647a = str;
                exDeviceConnectLanDeviceEvent.e();
                if (exDeviceConnectLanDeviceEvent.f51474h.f213742a) {
                    y0Var.j5(y2Var, "disconnectWXDevice:ok", null);
                    HashMap map = y0Var.f175447r;
                    if (map != null && map.containsKey(strZ6)) {
                        y0Var.f175447r.remove(strZ6);
                    }
                } else {
                    y0Var.j5(y2Var, "disconnectWXDevice:fail", null);
                }
                return true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "disconnectWXDevice failed : %s", e16.getMessage());
                y0Var.j5(y2Var, "disconnectWXDevice:fail_exception", null);
                return true;
            }
        }
        if (!com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172065b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "disconnectWXDevice  not init", null);
            y0Var.j5(y2Var, "disconnectWXDevice:fail_notInit", null);
            return true;
        }
        String str2 = (String) y2Var.f247333a.get("deviceId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doDisconnectWXDevice, deviceId : %s", str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "deviceId is null", null);
            y0Var.j5(y2Var, "disconnectWXDevice:fail_noDeviceId", null);
            return true;
        }
        String strZ62 = y0Var.z6(y2Var);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ62, "disconnectWXDevice");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strZ62)) {
            y0Var.j5(y2Var, "disconnectWXDevice:fail_UsernameError", null);
            return true;
        }
        try {
            ExDeviceConnectDeviceEvent exDeviceConnectDeviceEvent = new ExDeviceConnectDeviceEvent();
            dl.l5 l5Var = exDeviceConnectDeviceEvent.f51471g;
            l5Var.f213486c = false;
            l5Var.f213484a = strZ62;
            l5Var.f213485b = str2;
            exDeviceConnectDeviceEvent.e();
            if (exDeviceConnectDeviceEvent.f51472h.f213573a) {
                y0Var.j5(y2Var, "disconnectWXDevice:ok", null);
                HashMap map2 = y0Var.f175445q;
                if (map2 != null && map2.containsKey(strZ62)) {
                    y0Var.f175445q.remove(strZ62);
                }
            } else {
                y0Var.j5(y2Var, "disconnectWXDevice:fail", null);
            }
            return true;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "disconnectWXDevice failed : %s", e17.getMessage());
            y0Var.j5(y2Var, "disconnectWXDevice:fail_exception", null);
            return true;
        }
    }

    public static boolean V(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws JSONException {
        y0Var.f175452u = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenWeAppPage %s", y2Var.f247333a);
        String strE = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "userName");
        String strE2 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "relativeURL");
        if (strE2.contains("render_data")) {
            try {
                JSONObject jSONObject = new JSONObject(Uri.parse(strE2).getQueryParameter("widgetData"));
                jSONObject.remove("render_data");
                strE2 = strE2.replaceAll("(widgetData=.*&)|(widgetData=.*$)", "&") + "&widgetData=" + jSONObject.toString();
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
            }
        }
        int iD = com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "appVersion", 0);
        String strE3 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "searchId");
        String strE4 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "docId");
        int iD2 = com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "position", 1);
        int iD3 = com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
        int iD4 = com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "debugMode", 0);
        String strE5 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "cookie");
        String strE6 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "appId");
        int iD5 = com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "startWeAppScene", 0);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("cookies", strE5);
        } catch (Exception unused) {
        }
        if (iD4 < 0) {
            iD4 = 0;
        }
        if (((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171494e != null) {
            iD4 = 1;
        }
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        Context context = y0Var.f175432d;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213341f = context;
        jxVar.f213336a = strE;
        jxVar.f213337b = strE2;
        jxVar.f213344i = iD;
        jxVar.f213361z = "sos";
        jxVar.A = jSONObject2.toString();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strE6)) {
            jxVar.f213360y = strE;
        } else {
            jxVar.f213360y = strE6;
        }
        jxVar.f213338c = iD4;
        String strE7 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "adUxInfo");
        jxVar.B = strE7;
        if (!TextUtils.isEmpty(strE7)) {
            he3.a.c("WebViewUI", "openWeAppPage", jxVar.B, oa.a.SEARCH);
        }
        if (iD5 > 0) {
            jxVar.f213339d = iD5;
        } else if (iD3 == 201 || iD3 == 14 || iD3 == 22) {
            jxVar.f213339d = 1006;
        } else if (iD3 == 3) {
            jxVar.f213339d = 1005;
        } else if (iD3 == 16) {
            jxVar.f213339d = 1042;
        } else if (iD3 == 20 || iD3 == 34 || iD3 == 67 || iD3 == 17 || iD3 == 100) {
            jxVar.f213339d = 1053;
        } else if (iD3 == 42 || iD3 == 52) {
            jxVar.f213339d = 1106;
        } else {
            jxVar.f213339d = 1000;
        }
        jxVar.f213340e = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "statSessionId") + ":" + com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "statKeywordId") + ":" + strE3 + ":" + strE4 + ":" + iD2 + ":" + com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "subScene");
        startAppBrandUIFromOuterEvent.e();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new iu6();
        lVar.f66575b = new ju6();
        lVar.f66576c = "/cgi-bin/mmux-bin/weappsearchadclick";
        lVar.f66577d = 1873;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        iu6 iu6Var = (iu6) oVarA.f66620a.f66594a;
        iu6Var.f401886d = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "statSessionId");
        iu6Var.f401887e = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "statKeywordId");
        iu6Var.f401888f = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "searchId");
        iu6Var.f401889g = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "docId");
        iu6Var.f401890h = com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "position", 1);
        iu6Var.f401891i = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "userName");
        iu6Var.f401892m = "" + com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "appVersion", 0);
        iu6Var.f401893n = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "adBuffer");
        iu6Var.f401894o = iD3;
        iu6Var.f401895p = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "clickExtInfo");
        tv0.x xVar = new tv0.x();
        xVar.a("20StatSessionId", iu6Var.f401886d + ",");
        xVar.a("21KeywordId", iu6Var.f401887e + ",");
        xVar.a("22SearchId", iu6Var.f401888f + ",");
        xVar.a("23DocId", iu6Var.f401889g + ",");
        xVar.a("24Pos", iu6Var.f401890h + ",");
        xVar.a("25AppUserName", iu6Var.f401891i + ",");
        xVar.a("26AppVersion", iu6Var.f401892m + ",");
        xVar.a("27AdBuffer", iu6Var.f401893n + ",");
        xVar.a("28AdClickBuffer", iu6Var.f401895p + ",");
        xVar.a("29scene", iD3 + ",");
        StringBuilder sb6 = new StringBuilder("doClickReportScene oreh");
        sb6.append(xVar.c());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", sb6.toString(), null);
        com.tencent.mm.modelbase.c3.d(oVarA, new a3(y0Var, xVar), false);
        y0Var.j5(y2Var, "openWeAppPage:ok", null);
        return true;
    }

    public static boolean V0(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doJumpToInstallUrl", null);
        String str = (String) y2Var.f247333a.get("url");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "jumpurl is null or nil", null);
            y0Var.f175452u = false;
        } else {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            if (com.tencent.mm.sdk.platformtools.x8.I0(y0Var.f175432d, intent, true, false)) {
                try {
                    Context context = y0Var.f175432d;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler", "doJumpToInstallUrl", "(Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Lcom/tencent/mm/protocal/JsapiPermissionWrapper;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler", "doJumpToInstallUrl", "(Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Lcom/tencent/mm/protocal/JsapiPermissionWrapper;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
                }
            }
            y0Var.f175452u = false;
        }
        return false;
    }

    public static boolean V1(y0 y0Var, gj4.y2 y2Var) throws Resources.NotFoundException {
        y0Var.getClass();
        String str = (String) ((HashMap) y2Var.f247333a).get("phoneNumber");
        if (TextUtils.isEmpty(str)) {
            y0Var.j5(y2Var, "makePhoneCall:fail", null);
            return true;
        }
        String string = js4.m.a(y0Var.f175432d).getString(R.string.bd7);
        String string2 = js4.m.a(y0Var.f175432d).getString(R.string.sg);
        ProgressDialog progressDialog = y0Var.f175435g;
        if (progressDialog != null) {
            progressDialog.dismiss();
            y0Var.f175435g = null;
        }
        tw4.e1.z(y0Var.f175432d, str, "", string, string2, new c6(y0Var, str, y2Var), new s6(y0Var, y2Var)).setOnDismissListener(new k7(y0Var, y2Var));
        return true;
    }

    public static boolean V2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("pkgIdList");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        arrayList.add(jSONArray.optString(i16));
                    }
                    if (!com.tencent.mm.sdk.platformtools.x8.L0(arrayList)) {
                        WepkgNotifyEvent wepkgNotifyEvent = new WepkgNotifyEvent();
                        x20 x20Var = wepkgNotifyEvent.f52338g;
                        x20Var.f214538a = 8;
                        x20Var.f214544g = 0;
                        x20Var.f214545h = arrayList;
                        wepkgNotifyEvent.e();
                        y0Var.j5(y2Var, y2Var.f247564i + ":ok", null);
                        return true;
                    }
                }
            } catch (JSONException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "data is not json", null);
            }
        }
        y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
        return false;
    }

    public static boolean V3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        if (!(y0Var.f175432d instanceof MMActivity)) {
            y0Var.j5(y2Var, "jump_to_biz_profile:fail", null);
            return true;
        }
        String str = (String) ((HashMap) y2Var.f247333a).get("tousername");
        String str2 = (String) ((HashMap) y2Var.f247333a).get("extmsg");
        String str3 = (String) ((HashMap) y2Var.f247333a).get("url");
        Intent intent = new Intent();
        intent.putExtra("toUserName", str);
        intent.putExtra("extInfo", str2);
        intent.putExtra("fromURL", str3);
        intent.putExtra(oa.b.SOURCE, 2);
        qo4.r1 r1Var = wi4.a.f392260a;
        MMActivity mMActivity = (MMActivity) y0Var.f175432d;
        ((com.tencent.mm.app.p7) r1Var).getClass();
        if (mMActivity == null) {
            return true;
        }
        intent.setClassName(mMActivity, "com.tencent.mm.ui.CheckCanSubscribeBizUI");
        mMActivity.mmStartActivityForResult((v9) y0Var, intent, 8);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00e3 A[Catch: Exception -> 0x0136, TryCatch #2 {Exception -> 0x0136, blocks: (B:71:0x007b, B:73:0x0083, B:75:0x0089, B:77:0x0104, B:81:0x012e, B:76:0x00e3), top: B:109:0x007b, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean V4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r16, gj4.y2 r17, com.tencent.mm.protocal.JsapiPermissionWrapper r18) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.V4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean W(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        int iD = com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "logId", 0);
        String strE = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "logString");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doSearchRailtime oreh id:%d, value:%s, params:%s", Integer.valueOf(iD), strE, y2Var.f247333a);
        sb0.a3 a3Var = (sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class));
        a3Var.getClass();
        zt3 zt3Var = new zt3();
        zt3Var.f416365d = iD;
        zt3Var.f416367f = (int) (System.currentTimeMillis() / 1000);
        zt3Var.f416368g = 1;
        zt3Var.f416366e = new com.tencent.mm.protobuf.g(strE.getBytes());
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.f3();
        lVar.f66575b = new wq4.g3();
        lVar.f66576c = "/cgi-bin/mmux-bin/adlog";
        lVar.f66577d = 1802;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        wq4.f3 f3Var = (wq4.f3) oVarA.f66620a.f66594a;
        yt3 yt3Var = new yt3();
        yt3Var.f415510d = lf.f366622c;
        yt3Var.f415511e = lf.f366621b;
        yt3Var.f415512f = lf.f366624e;
        yt3Var.f415513g = vn.q.f384897f;
        yt3Var.f415514h = com.tencent.mm.sdk.platformtools.k2.d();
        yt3Var.f415515i = (int) (System.currentTimeMillis() / 1000);
        f3Var.f398732d = yt3Var;
        f3Var.f398733e.add(zt3Var);
        com.tencent.mm.modelbase.c3.d(oVarA, new sb0.y2(a3Var), false);
        y0Var.j5(y2Var, "reportWeAppSearchRealtime:ok", null);
        return true;
    }

    public static boolean W0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) ((HashMap) y2Var.f247333a).get("operationType");
        String str2 = (String) ((HashMap) y2Var.f247333a).get("dataUrl");
        gj4.e3.a(y2Var.f247563h, false, null, "");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            y0Var.j5(y2Var, "operateMusicPlayer:fail", null);
        } else if (str.equalsIgnoreCase(AssetExtension.SCENE_PLAY)) {
            String str3 = (String) ((HashMap) y2Var.f247333a).get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String str4 = (String) ((HashMap) y2Var.f247333a).get("singer");
            String str5 = (String) ((HashMap) y2Var.f247333a).get("epname");
            String str6 = (String) ((HashMap) y2Var.f247333a).get("coverImgUrl");
            String str7 = (String) ((HashMap) y2Var.f247333a).get("lowbandUrl");
            String str8 = (String) ((HashMap) y2Var.f247333a).get("webUrl");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "title : %s, singer : %s, epName : %s, coverImgUrl : %s, dataUrl : %s, lowbandUrl : %s, webUrl : %s, appid : %s", str3, str4, str5, str6, str2, str7, str8, "");
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3) || com.tencent.mm.sdk.platformtools.x8.K0(str4) || com.tencent.mm.sdk.platformtools.x8.K0(str5) || com.tencent.mm.sdk.platformtools.x8.K0(str6) || com.tencent.mm.sdk.platformtools.x8.K0(str7) || com.tencent.mm.sdk.platformtools.x8.K0(str2) || com.tencent.mm.sdk.platformtools.x8.K0(str8)) {
                y0Var.j5(y2Var, "operateMusicPlayer:fail", null);
            } else {
                iv0.m.j();
                iv0.m.i(iv0.s.a(7, str6, str3, str4, str8, str7, str2, "" + str2.hashCode(), vj0.b.D(), py2.a.a() + str6.hashCode(), str5, ""));
                y0Var.j5(y2Var, "operateMusicPlayer:ok", null);
            }
        } else if (str.equalsIgnoreCase("resume")) {
            if (iv0.n.a(str2) && iv0.m.d() && !iv0.m.c()) {
                iv0.m.g();
                z = true;
            }
            if (z) {
                y0Var.j5(y2Var, "operateMusicPlayer:ok", null);
            } else {
                y0Var.j5(y2Var, "operateMusicPlayer:fail", null);
            }
        } else if (str.equalsIgnoreCase("pause")) {
            if (iv0.n.a(str2) && iv0.m.c()) {
                iv0.m.f();
                z = true;
            }
            if (z) {
                com.tencent.mm.sdk.platformtools.x3.h(new iv0.i());
                y0Var.j5(y2Var, "operateMusicPlayer:ok", null);
            } else {
                y0Var.j5(y2Var, "operateMusicPlayer:fail", null);
            }
        } else if (str.equalsIgnoreCase("seek")) {
            if (iv0.n.a(str2) ? iv0.m.h(com.tencent.mm.sdk.platformtools.x8.O(com.tencent.mm.sdk.platformtools.x8.f1(((HashMap) y2Var.f247333a).get("position")), -1) * 1000) : false) {
                y0Var.j5(y2Var, "operateMusicPlayer:ok", null);
            } else {
                y0Var.j5(y2Var, "operateMusicPlayer:fail", null);
            }
        } else if (str.equalsIgnoreCase("stop")) {
            if (iv0.n.a(str2) && iv0.m.d()) {
                iv0.m.j();
                z = true;
            }
            if (z) {
                y0Var.j5(y2Var, "operateMusicPlayer:ok", null);
            } else {
                y0Var.j5(y2Var, "operateMusicPlayer:fail", null);
            }
        } else {
            y0Var.j5(y2Var, "operateMusicPlayer:fail", null);
        }
        return true;
    }

    public static boolean W1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        Intent intent = new Intent();
        String str = (String) y2Var.f247333a.get("appid");
        if (str == null) {
            str = "";
        }
        intent.putExtra("appId", str);
        intent.putExtra("timeStamp", walletJsapiData.f181673h);
        intent.putExtra("nonceStr", walletJsapiData.f181672g);
        intent.putExtra("packageExt", walletJsapiData.f181674i);
        intent.putExtra("signtype", walletJsapiData.f181671f);
        intent.putExtra("paySignature", walletJsapiData.f181678p);
        intent.putExtra("url", walletJsapiData.f181680r);
        intent.putExtra("reset_pwd_token", walletJsapiData.B);
        intent.putExtra("pay_channel", walletJsapiData.f181684v);
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        oq4.l.n(y0Var.f175432d, "wallet", ".pwd.ui.WalletResetPwdAdapterUI", intent, 55);
        return true;
    }

    public static boolean W2(y0 y0Var, gj4.y2 y2Var) {
        boolean zOptBoolean;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("uuid");
        String str2 = (String) y2Var.f247333a.get("req_data");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            zOptBoolean = false;
        } else {
            try {
                zOptBoolean = new lf0.g(str2).optBoolean("disableAutoCloseWebview", false);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doPrivateOpenWeappFunctionalPage, parse failed e = %s, uuid = %s, json = %s", e16, str, str2);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "disableAutoCloseWebview:%b", Boolean.valueOf(zOptBoolean));
        if (zOptBoolean) {
            ((com.tencent.mm.plugin.appbrand.service.q4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.q4.class)).tf(str, str2, new j3(y0Var, y2Var));
        } else {
            ((com.tencent.mm.plugin.appbrand.service.q4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.q4.class)).tf(str, str2, null);
            try {
                y0Var.f175455x.f1(100000, Bundle.EMPTY);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doPrivateOpenWeappFunctionalPage, AC_FINISH_ON_RESUME e = %s", e17);
            }
        }
        return false;
    }

    public static boolean W3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        int iO;
        y0Var.getClass();
        try {
            float fK = com.tencent.mm.sdk.platformtools.x8.K((String) y2Var.f247333a.get("latitude"), 0.0f);
            float fK2 = com.tencent.mm.sdk.platformtools.x8.K((String) y2Var.f247333a.get("longitude"), 0.0f);
            String strP6 = P6((String) y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME));
            String strP62 = P6((String) y2Var.f247333a.get("address"));
            String strP63 = P6((String) y2Var.f247333a.get("infoUrl"));
            try {
                iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("scale"), 0);
            } catch (Exception unused) {
                iO = 0;
            }
            Intent intent = new Intent();
            if (com.tencent.mm.sdk.platformtools.x8.O((String) y0Var.f175433e.f247333a.get("webview_scene"), 0) == 25) {
                intent.putExtra("map_view_type", 9);
                intent.putExtra("kPoi_url", strP63);
            } else {
                intent.putExtra("map_view_type", 10);
            }
            intent.putExtra("kwebmap_slat", fK);
            intent.putExtra("kwebmap_lng", fK2);
            if (iO > 0) {
                intent.putExtra("kwebmap_scale", iO);
            }
            if (y2Var.f247333a.containsKey("poiId")) {
                intent.putExtra("kPoiid", P6((String) y2Var.f247333a.get("poiId")));
            }
            intent.putExtra("kPoiName", strP6);
            intent.putExtra("Kwebmap_locaion", strP62);
            if (y2Var.f247333a.containsKey("showHalfScreen") && com.tencent.mm.sdk.platformtools.x8.y((String) y2Var.f247333a.get("showHalfScreen"), false)) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                com.tencent.mm.plugin.finder.service.p3.f118731a.a(y0Var.f175432d, intent);
            } else {
                oq4.l.j(y0Var.f175432d, oa.b.LOCATION, ".ui.RedirectUI", intent, null);
            }
            y0Var.j5(y0Var.f175433e, "open_location:ok", null);
            return true;
        } catch (Exception unused2) {
            y0Var.j5(y0Var.f175433e, "open_location:invalid_coordinate", null);
            return true;
        }
    }

    public static boolean W4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        if (com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172065b || com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d().f174104b) {
            String str = (String) y2Var.f247333a.get("deviceId");
            String str2 = (String) y2Var.f247333a.get("type");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetWXDeviceTicket, deviceId : %s, type : %s", str, str2);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "deviceId or type is null", null);
                y0Var.j5(y2Var, "getWXDeviceTicket:fail_wrongParams", null);
            } else {
                try {
                    String strZ6 = y0Var.z6(y2Var);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ6, "getWXDeviceTicket");
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strZ6)) {
                        y0Var.j5(y2Var, "getWXDeviceTicket:fail_UsernameError", null);
                    } else {
                        ExDeviceGetTicketEvent exDeviceGetTicketEvent = new ExDeviceGetTicketEvent();
                        dl.b6 b6Var = exDeviceGetTicketEvent.f51487g;
                        b6Var.f212379c = com.tencent.mm.sdk.platformtools.x8.O(str2, 0);
                        b6Var.f212377a = strZ6;
                        b6Var.f212378b = str;
                        b6Var.f212380d = y2Var.f247558c;
                        exDeviceGetTicketEvent.f181874d = new o5(y0Var, exDeviceGetTicketEvent, y2Var);
                        exDeviceGetTicketEvent.b(Looper.getMainLooper());
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getWXDeviceTicket failed : %s", e16.getMessage());
                    y0Var.j5(y2Var, "getWXDeviceTicket:fail_exception", null);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getWXDeviceTicket not init", null);
            y0Var.j5(y2Var, "getWXDeviceTicket:fail_notInit", null);
        }
        return true;
    }

    public static boolean X(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws Throwable {
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) s0VarSa;
        r0Var.getClass();
        int iD = com.tencent.mm.plugin.websearch.o1.d(map, "action", 0);
        if (iD == 1) {
            if (mh4.j2.f305183a == null) {
                mh4.j2.a();
            }
            mh4.j2.f305183a.f401681d.clear();
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("fts_history_search_sp", 0);
            try {
                String str = "key_pb_history_list" + nt0.w1.s();
                String strEncodeToString = Base64.encodeToString(mh4.j2.f305183a.toByteArray(), 0);
                sharedPreferences.edit().putString(str, strEncodeToString).apply();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchHistoryLogic", "addHistory pbListString %s", strEncodeToString);
            } catch (IOException unused) {
            }
        } else if (iD == 2) {
            int iD2 = com.tencent.mm.plugin.websearch.o1.d(map, "type", 0);
            int iD3 = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            if (System.currentTimeMillis() - r0Var.f171593f > 1000) {
                r0Var.f171593f = System.currentTimeMillis();
                if (com.tencent.mm.plugin.websearch.o1.g(0)) {
                    boolean zAa = ((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).aa(iD3, iD2);
                    String strE = mh4.i2.e("searchID");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchReportLogic", "kvReportGlobalTabClick type:%s, scene:%s, searchId:%s, isTabGuide:%s,sessionId:%s, redDotMsgId:%s", Integer.valueOf(iD2), Integer.valueOf(iD3), strE, Boolean.FALSE, "", "");
                    ql3.f.INSTANCE.c(12845, Integer.valueOf(iD2), 0, Integer.valueOf(iD3), strE, 0, "", "");
                    Intent intentA = mh4.l2.a();
                    intentA.putExtra("ftsneedkeyboard", !zAa);
                    intentA.putExtra("ftsbizscene", iD3);
                    intentA.putExtra("ftsType", iD2);
                    intentA.putExtra("rawUrl", mh4.l2.e(mh4.l2.b(iD3, true, iD2), 0));
                    intentA.putExtra("key_load_js_without_delay", true);
                    intentA.putExtra("key_change_search_icon", true);
                    intentA.putExtra("key_from_whole_search", false);
                    intentA.putExtra("key_search_icon_and_hint_fix_default", true);
                    oq4.l.z(com.tencent.mm.sdk.platformtools.a3.f181960a, intentA, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.FTSWebViewLogic", "fts h5 template not avail", null);
                }
            }
        } else if (iD == 3) {
            int iD4 = com.tencent.mm.plugin.websearch.o1.d(map, "webview_instance_id", -1);
            ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).getClass();
            y0 y0VarA = h8.a(iD4);
            y0VarA.getClass();
            int iD5 = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            String strE2 = com.tencent.mm.plugin.websearch.o1.e(map, "query");
            if (iD5 != 20 || com.tencent.mm.sdk.platformtools.x8.K0(strE2)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doSearchHotWordOperation warning, scene=%d, query=%s", Integer.valueOf(iD5), strE2);
            } else {
                Bundle bundle = new Bundle();
                bundle.putString("fts_key_new_query", strE2);
                try {
                    com.tencent.mm.plugin.webview.stub.z0 z0Var = y0VarA.f175455x;
                    if (z0Var != null) {
                        z0Var.callback(136, bundle);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doSearchHotWordOperation exception" + e16.getMessage(), null);
                }
            }
        }
        return false;
    }

    public static boolean X0(y0 y0Var, gj4.y2 y2Var) {
        int i16;
        int i17;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("dataUrl");
        String str2 = (String) y2Var.f247333a.get("appId");
        gj4.e3.a(y2Var.f247563h, false, null, str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "getMusicPlayerState:fail_dataUrl_null", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "dataUrl : %s, appid : %s", str, str2);
        iv0.r rVarB = iv0.m.b();
        if (rVarB == null || !rVarB.f272614n.equals(str)) {
            y0Var.j5(y2Var, "getMusicPlayerState:failed_dataUrl_diff", null);
            return true;
        }
        iv0.o oVarA = iv0.m.a();
        if (oVarA != null) {
            i16 = oVarA.f272599a;
            i17 = oVarA.f272600b;
        } else {
            i16 = -1;
            i17 = -1;
        }
        if (oVarA == null || i16 < 0 || i17 < 0) {
            y0Var.j5(y2Var, "getMusicPlayerState:fail", null);
            return true;
        }
        int i18 = oVarA.f272601c;
        int i19 = oVarA.f272602d;
        HashMap map = new HashMap();
        map.put("duration", Integer.valueOf(i16 / 1000));
        map.put("currentPosition", Integer.valueOf(i17 / 1000));
        map.put("status", Integer.valueOf(i18));
        map.put("downloadPercent", Integer.valueOf(i19));
        y0Var.j5(y2Var, "getMusicPlayerState:ok", map);
        return true;
    }

    public static boolean X1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doChooseInvoiceTitle", null);
        Intent intent = new Intent();
        intent.putExtra("req_scene", 0);
        intent.putExtra("launch_from_webview", true);
        Context context = y0Var.f175432d;
        if (context instanceof MMActivity) {
            ((MMActivity) context).mmSetOnActivityResultCallback(y0Var);
            oq4.l.o(y0Var.f175432d, "address", ".ui.InvoiceListUI", intent, 56, false);
        }
        return true;
    }

    public static boolean X2(y0 y0Var, gj4.y2 msg) {
        String currentUrl;
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        Context context;
        y0Var.getClass();
        try {
            currentUrl = y0Var.f175455x.getCurrentUrl();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doPrivateCommonApi exception in get currentUrl" + e16.getMessage(), null);
            currentUrl = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doPrivateCommonApi currentUrl %s", currentUrl);
        if (!y0Var.E6(currentUrl) && !currentUrl.equals("liteapp://")) {
            y0Var.j5(msg, "privateCommonApi:fail access_denied", null);
            return false;
        }
        b9 b9Var = new b9(y0Var);
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get("opcode");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        y0 y0Var2 = b9Var.f174895a;
        if (zK0) {
            y0Var2.j5(msg, "privateCommonApi:fail, opcode is empty", null);
            return false;
        }
        if (kotlin.jvm.internal.o.b(str, "selectContact")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PrivateCommonApiHandler", "doPrivateSelectContact", null);
            Context context2 = y0Var2.f175432d;
            Intent intent = new Intent();
            intent.putExtra("list_type", 15);
            intent.putExtra("titile", js4.m.a(context2).getString(R.string.fx));
            intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(2, 16384, 1, 4));
            if (context2 instanceof MMActivity) {
                oq4.l.w((MMActivity) context2, ".ui.contact.SelectContactUI", intent, 65, y0Var2);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PrivateCommonApiHandler", "doSelectContact invalid context", null);
                y0Var2.j5(msg, "selectContact:fail", null);
            }
        } else if (kotlin.jvm.internal.o.b(str, "changeQQLoginType")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PrivateCommonApiHandler", "doPrivateChangeQQLoginType", null);
            Object obj2 = msg.f247333a.get("pwdMd5");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null) {
                y0Var2.j5(msg, "changeQQLoginType:fail", ph5.c1.j(new oh5.l("err_msg", "fail"), new oh5.l("errContent", "password empty")));
            } else {
                Object obj3 = msg.f247333a.get("loginName");
                String str3 = obj3 instanceof String ? (String) obj3 : null;
                if (str3 == null) {
                    str3 = "";
                }
                LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
                if (lifecycleScope != null) {
                    kotlinx.coroutines.l.d(lifecycleScope, null, null, new s8(str2, b9Var, msg, str3, null), 3, null);
                }
            }
        } else if (kotlin.jvm.internal.o.b(str, "forgetPassword")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PrivateCommonApiHandler", "doPrivateForgetPassword", null);
            LifecycleScope lifecycleScope2 = rg0.j1.b().f345549g.f345451e;
            if (lifecycleScope2 != null) {
                kotlinx.coroutines.l.d(lifecycleScope2, null, null, new w8(b9Var, msg, null), 3, null);
            }
        } else {
            if (!kotlin.jvm.internal.o.b(str, "setWXAlias")) {
                if (kotlin.jvm.internal.o.b(str, "uploadLog")) {
                    Object obj4 = msg.f247333a.get("dateOfDay");
                    oh5.f0 f0Var3 = oh5.f0.f319900a;
                    if (obj4 != null) {
                        Intent intent2 = new Intent();
                        Object obj5 = msg.f247333a.get("ccNum");
                        String str4 = obj5 instanceof String ? (String) obj5 : null;
                        if (str4 == null) {
                            str4 = "86";
                        }
                        Object obj6 = msg.f247333a.get("phoneNum");
                        String str5 = obj6 instanceof String ? (String) obj6 : null;
                        if (str5 == null) {
                            str5 = "";
                        }
                        intent2.setClassName(y0Var2.f175432d, "com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUpLogUploadingUI");
                        intent2.putExtra("KEY_CCNUM", str4);
                        intent2.putExtra("KEY_PHONENUM", str5);
                        intent2.putExtra("begin_hour", "0");
                        intent2.putExtra("end_hour", "24");
                        Object obj7 = msg.f247333a.get("dateOfDay");
                        String str6 = obj7 instanceof String ? (String) obj7 : null;
                        String str7 = str6 == null ? "" : str6;
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyyMMdd");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            jCurrentTimeMillis = simpleDateFormat.parse(str7).getTime();
                        } catch (ParseException unused) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PrivateCommonApiHandler", "dateToTimeStamp failed. date:%s, stack:%s", str7, new com.tencent.mm.sdk.platformtools.c4());
                        }
                        String str8 = simpleDateFormat2.format(new Date(jCurrentTimeMillis));
                        kotlin.jvm.internal.o.f(str8, "format(...)");
                        intent2.putExtra(FFmpegMetadataRetriever.METADATA_KEY_DATE, str8);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PrivateCommonApiHandler", "startUploadingUI", null);
                        Context context3 = y0Var2.f175432d;
                        MMFragmentActivity mMFragmentActivity = context3 instanceof MMFragmentActivity ? (MMFragmentActivity) context3 : null;
                        if (mMFragmentActivity != null) {
                            ((tc) mMFragmentActivity.startActivityForResult(intent2)).f196675a = new a9(b9Var, msg);
                            f0Var2 = f0Var3;
                        } else {
                            f0Var2 = null;
                        }
                        if (f0Var2 == null) {
                            y0Var2.j5(msg, "ok", ph5.c1.j(new oh5.l("err_msg", "ok"), new oh5.l("uploadResult", "uploadFail"), new oh5.l("totalSize", "0")));
                        }
                    } else {
                        Intent intent3 = new Intent();
                        intent3.setClassName(y0Var2.f175432d, "com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUplogUI");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PrivateCommonApiHandler", "startUploadUI", null);
                        Context context4 = y0Var2.f175432d;
                        MMFragmentActivity mMFragmentActivity2 = context4 instanceof MMFragmentActivity ? (MMFragmentActivity) context4 : null;
                        if (mMFragmentActivity2 != null) {
                            ((tc) mMFragmentActivity2.startActivityForResult(intent3)).f196675a = new z8(b9Var, msg);
                            f0Var = f0Var3;
                        } else {
                            f0Var = null;
                        }
                        if (f0Var == null) {
                            y0Var2.j5(msg, "ok", ph5.c1.j(new oh5.l("err_msg", "ok"), new oh5.l("uploadResult", "uploadFail"), new oh5.l("totalSize", "0")));
                        }
                    }
                } else if (kotlin.jvm.internal.o.b(str, "onFeedbackConfirm")) {
                    com.tencent.mm.app.n6.b();
                    y0Var2.j5(msg, "ok", ph5.b1.d(new oh5.l("err_msg", "ok")));
                } else if (kotlin.jvm.internal.o.b(str, "pickCountryCode")) {
                    Context context5 = y0Var2.f175432d;
                    if (context5 instanceof MMActivity) {
                        Intent intent4 = new Intent();
                        intent4.setClassName(y0Var2.f175432d, "com.tencent.mm.ui.tools.CountryCodeUI");
                        ((tc) ((MMActivity) context5).startActivityForResult(intent4)).f196675a = new x8(b9Var, msg);
                    } else {
                        y0Var2.j5(msg, "pickCountryCode:fail", null);
                    }
                } else {
                    if (!kotlin.jvm.internal.o.b(str, "accessLastUser")) {
                        y0Var2.j5(msg, "privateCommonApi:fail, opcode is invalid", null);
                        return false;
                    }
                    y0Var2.j5(msg, "ok", ph5.c1.j(new oh5.l("err_msg", "ok"), new oh5.l(gl.d4.COL_USERNAME, "login_weixin_username")));
                }
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PrivateCommonApiHandler", "doPrivateSetWxAlias", null);
            String strD = nt0.w1.d();
            if ((strD == null || strD.length() == 0) && (context = y0Var2.f175432d) != null) {
                Intent intent5 = new Intent();
                intent5.setClassName(context, "com.tencent.mm.plugin.setting.ui.setting.SettingsModifyAliasUI");
                Context context6 = y0Var2.f175432d;
                MMFragmentActivity mMFragmentActivity3 = context6 instanceof MMFragmentActivity ? (MMFragmentActivity) context6 : null;
                if (mMFragmentActivity3 != null) {
                    oq4.l.x(mMFragmentActivity3, "com.tencent.mm.plugin.setting.ui.setting.SettingsModifyAliasUI", intent5, 2, new y8(msg, b9Var));
                }
            } else {
                y0Var2.j5(msg, "fail", ph5.b1.d(new oh5.l("err_msg", "fail")));
            }
        }
        return true;
    }

    public static boolean X3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws NumberFormatException {
        int iIntValue;
        y0Var.getClass();
        try {
            String str = (String) y0Var.f175433e.f247333a.get("link");
            gj4.e3.a(y0Var.f175433e.f247563h, y0Var.q6(com.tencent.mm.plugin.appbrand.jsapi.share.d1.NAME), str, null);
            if (str != null && str.length() != 0) {
                y0Var.a7((String) y0Var.f175433e.f247333a.get("desc"));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "naerCheckIn, img_url = " + ((String) y0Var.f175433e.f247333a.get("img_url")) + ", title = " + ((String) y0Var.f175433e.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) + ", desc = " + ((String) y0Var.f175433e.f247333a.get("desc")), null);
                String str2 = (String) y0Var.f175433e.f247333a.get("img_width");
                String str3 = (String) y0Var.f175433e.f247333a.get("img_height");
                String str4 = (String) y0Var.f175433e.f247333a.get("link");
                String strY6 = y0Var.y6(str4);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "naerCheckIn, rawUrl:[%s], shareUrl:[%s]", str4, strY6);
                String str5 = (String) y0Var.f175433e.f247333a.get("type");
                y0Var.f175433e.f247333a.get("desc");
                String str6 = (String) y0Var.f175433e.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                String str7 = (String) y0Var.f175433e.f247333a.get("img_url");
                try {
                    iIntValue = Integer.valueOf(str2).intValue();
                    try {
                        Integer.valueOf(str3);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    iIntValue = -1;
                }
                Intent intent = new Intent();
                intent.putExtra("Ksnsupload_width", iIntValue);
                intent.putExtra("Ksnsupload_height", iIntValue);
                intent.putExtra("Ksnsupload_link", strY6);
                intent.putExtra("Ksnsupload_title", str6);
                intent.putExtra("Ksnsupload_imgurl", str7);
                intent.putExtra("Ksnsupload_type", 1);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str5) && str5.equals("music")) {
                    intent.putExtra("ksnsis_music", true);
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str5) && str5.equals("video")) {
                    intent.putExtra("ksnsis_video", true);
                }
                String str8 = (String) y0Var.f175433e.f247333a.get("poiId");
                String str9 = (String) y0Var.f175433e.f247333a.get("poiName");
                String str10 = (String) y0Var.f175433e.f247333a.get("poiAddress");
                float fK = com.tencent.mm.sdk.platformtools.x8.K((String) y2Var.f247333a.get("latitude"), 0.0f);
                float fK2 = com.tencent.mm.sdk.platformtools.x8.K((String) y2Var.f247333a.get("longitude"), 0.0f);
                intent.putExtra("kpoi_id", str8);
                intent.putExtra("kpoi_name", str9);
                intent.putExtra("Kpoi_address", str10);
                intent.putExtra("k_lat", fK);
                intent.putExtra("k_lng", fK2);
                oq4.l.j(y0Var.f175432d, "sns", ".ui.SnsUploadUI", intent, null);
                y0Var.f175452u = false;
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "naerCheckIn fail, link is null", null);
            y0Var.j5(y0Var.f175433e, "timeline_check_in:fail", null);
            return true;
        } catch (Exception unused3) {
            return true;
        }
    }

    public static boolean X4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        if ((y2Var.f247333a.containsKey("connType") ? (String) y2Var.f247333a.get("connType") : "").equalsIgnoreCase("lan")) {
            if (!com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d().f174104b) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getWXDeviceInfos not init", null);
                y0Var.j5(y2Var, "getWXDeviceInfos:fail_notInit", null);
                return true;
            }
            try {
                String strZ6 = y0Var.z6(y2Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ6, "getWXDeviceInfos");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetWXDeviceInfos, %s", strZ6);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strZ6)) {
                    y0Var.j5(y2Var, "getWXDeviceInfos:fail_UsernameError", null);
                } else {
                    ExDeviceGetLanDeviceInfosEvent exDeviceGetLanDeviceInfosEvent = new ExDeviceGetLanDeviceInfosEvent();
                    dl.y5 y5Var = exDeviceGetLanDeviceInfosEvent.f51484h;
                    dl.x5 x5Var = exDeviceGetLanDeviceInfosEvent.f51483g;
                    x5Var.f214554b = strZ6;
                    x5Var.f214553a = y0Var.f175432d;
                    exDeviceGetLanDeviceInfosEvent.e();
                    if (!y5Var.f214625a || y5Var.f214626b == null) {
                        y0Var.j5(y2Var, "getWXDeviceInfos:fail", null);
                    } else {
                        HashMap map = new HashMap();
                        map.put("jsapi_callback_json_special_key", "deviceInfos");
                        map.put("deviceInfos", y5Var.f214626b.toString());
                        y0Var.j5(y2Var, "getWXDeviceInfos:ok", map);
                    }
                }
                return true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getWXDeviceInfos failed : %s", e16.getMessage());
                y0Var.j5(y2Var, "getWXDeviceInfos:fail_exception", null);
                return true;
            }
        }
        if (!com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172065b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getWXDeviceInfos not init", null);
            y0Var.j5(y2Var, "getWXDeviceInfos:fail_notInit", null);
            return true;
        }
        try {
            String strZ62 = y0Var.z6(y2Var);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ62, "getWXDeviceInfos");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetWXDeviceInfos, %s", strZ62);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strZ62)) {
                y0Var.j5(y2Var, "getWXDeviceInfos:fail_UsernameError", null);
            } else {
                ExDeviceGetDeviceInfosEvent exDeviceGetDeviceInfosEvent = new ExDeviceGetDeviceInfosEvent();
                dl.w5 w5Var = exDeviceGetDeviceInfosEvent.f51482h;
                dl.v5 v5Var = exDeviceGetDeviceInfosEvent.f51481g;
                v5Var.f214334b = strZ62;
                v5Var.f214333a = y0Var.f175432d;
                exDeviceGetDeviceInfosEvent.e();
                if (!w5Var.f214444a || w5Var.f214445b == null) {
                    y0Var.j5(y2Var, "getWXDeviceInfos:fail", null);
                } else {
                    HashMap map2 = new HashMap();
                    map2.put("jsapi_callback_json_special_key", "deviceInfos");
                    map2.put("deviceInfos", w5Var.f214445b.toString());
                    y0Var.j5(y2Var, "getWXDeviceInfos:ok", map2);
                }
            }
            return true;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getWXDeviceInfos failed : %s", e17.getMessage());
            y0Var.j5(y2Var, "getWXDeviceInfos:fail_exception", null);
            return true;
        }
    }

    public static boolean Y(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("cmd"), 0);
        String str = (String) y2Var.f247333a.get("param");
        GameJsApiCommandEvent gameJsApiCommandEvent = new GameJsApiCommandEvent();
        oe oeVar = gameJsApiCommandEvent.f51707g;
        oeVar.f213762a = iO;
        oeVar.f213763b = str;
        gameJsApiCommandEvent.e();
        HashMap map = new HashMap();
        map.put("result", gameJsApiCommandEvent.f51708h.f213832a);
        y0Var.j5(y2Var, "getGameMessages:ok", map);
        return true;
    }

    public static boolean Y0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("clearCookie");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "clearflag = %s", str);
        boolean z16 = !com.tencent.mm.sdk.platformtools.x8.K0(str) && str.equalsIgnoreCase("true");
        if (y0Var.f175455x != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("clear_webview_cache_clear_cookie", z16);
            try {
                y0Var.f175455x.f1(TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE, bundle);
                y0Var.j5(y2Var, "clearWebviewCache:ok", null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "clear webview cache fail : %s", e16.getMessage());
                y0Var.j5(y2Var, "clearWebviewCache:fail", null);
            }
        } else {
            y0Var.j5(y2Var, "clearWebviewCache:fail", null);
        }
        return true;
    }

    public static boolean Y1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        Bundle bundle = new Bundle();
        if (((HashMap) y2Var.f247333a).containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            bundle.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, (String) ((HashMap) y2Var.f247333a).get(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
        }
        if (((HashMap) y2Var.f247333a).containsKey("desc")) {
            bundle.putString("desc", (String) ((HashMap) y2Var.f247333a).get("desc"));
        }
        if (((HashMap) y2Var.f247333a).containsKey("items")) {
            bundle.putString("items", (String) ((HashMap) y2Var.f247333a).get("items"));
        }
        try {
            y0Var.f175455x.callback(133, bundle);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        HashMap map = new HashMap();
        map.put("actionSheetId", Integer.valueOf(bundle.getInt("actionSheetId")));
        y0Var.j5(y2Var, y2Var.f247564i + ":ok", map);
        return true;
    }

    public static boolean Y2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("user_ticket");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("check_alive_type"), 1);
        float fK = com.tencent.mm.sdk.platformtools.x8.K((String) y2Var.f247333a.get("light_threshold"), 4.0f);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("upload_video"), 0) == 1;
        int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("identify_type"), 0);
        String str2 = (String) y2Var.f247333a.get("appId");
        String str3 = (String) y2Var.f247333a.get("business_tips");
        boolean z17 = z16;
        String str4 = (String) y2Var.f247333a.get("business_tips_color");
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        Bundle bundle = new Bundle();
        bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 6);
        bundle.putInt("k_from_scene", iO);
        bundle.putString("key_function_name", y2Var.f247564i);
        bundle.putInt("key_business_type", 1);
        bundle.putInt("check_alive_type", iO2);
        bundle.putString("k_ticket", str);
        bundle.putFloat("mLight_threshold", fK);
        bundle.putString("appId", str2);
        bundle.putString("request_verify_pre_info", (String) y2Var.f247333a.get("jsonStr"));
        bundle.putInt("key_video_upload_type", 1);
        bundle.putInt("identify_type", iO3);
        bundle.putString("business_tips", str3);
        bundle.putString("business_tips_color", str4);
        if (z17) {
            bundle.putBoolean("needVideo", true);
        }
        RequestInternalFaceVerifyEvent requestInternalFaceVerifyEvent = new RequestInternalFaceVerifyEvent();
        Context context = y0Var.f175432d;
        mr mrVar = requestInternalFaceVerifyEvent.f52043g;
        mrVar.f213607a = context;
        mrVar.f213609c = 64;
        mrVar.f213608b = bundle;
        requestInternalFaceVerifyEvent.e();
        nr nrVar = requestInternalFaceVerifyEvent.f52044h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "start face detect event result: %b", Boolean.valueOf(nrVar.f213699a));
        if (nrVar.f213699a) {
            return true;
        }
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(null);
        y0Var.j5(y2Var, y2Var.f247564i + ":fail", gj4.a.a(nrVar.f213700b));
        return true;
    }

    public static boolean Y3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenWXCredit JSOAUTH", null);
        if (!(y0Var.f175432d instanceof MMActivity)) {
            return true;
        }
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        walletJsapiData.f181683u = 6;
        ((nb0.q) ((ob0.o) bv4.n0.c(ob0.o.class))).da((MMActivity) y0Var.f175432d, walletJsapiData, 9, y0Var);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object[], java.util.Map] */
    public static boolean Y4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        ?? r132;
        String str;
        y0Var.getClass();
        if (!(y2Var.f247333a.containsKey("connType") ? (String) y2Var.f247333a.get("connType") : "").equalsIgnoreCase("lan")) {
            if (!com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172065b) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "sendDataToWXDevice not init", null);
                y0Var.j5(y2Var, "sendDataToWXDevice:fail_notInit", null);
                return true;
            }
            String str2 = (String) y2Var.f247333a.get("deviceId");
            String str3 = (String) y2Var.f247333a.get("base64Data");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doSendDataToWXDevice, deviceId : %s, has data : %s", str2, Boolean.valueOf(!com.tencent.mm.sdk.platformtools.x8.K0(str3)));
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || str3 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "deviceId or data is null", null);
                y0Var.j5(y2Var, "sendDataToWXDevice:fail_wrongParams", null);
                return true;
            }
            try {
                String strZ6 = y0Var.z6(y2Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ6, "sendDataToWXDevice");
                if (com.tencent.mm.sdk.platformtools.x8.K0(strZ6)) {
                    y0Var.j5(y2Var, "sendDataToWXDevice:fail_UsernameError", null);
                } else {
                    ExDeviceSendDataToDeviceEvent exDeviceSendDataToDeviceEvent = new ExDeviceSendDataToDeviceEvent();
                    dl.v6 v6Var = exDeviceSendDataToDeviceEvent.f51507g;
                    v6Var.f214335a = strZ6;
                    v6Var.f214337c = Base64.decode(str3, 0);
                    v6Var.f214336b = str2;
                    exDeviceSendDataToDeviceEvent.e();
                    if (exDeviceSendDataToDeviceEvent.f51508h.f214446a) {
                        y0Var.j5(y2Var, "sendDataToWXDevice:ok", null);
                    } else {
                        y0Var.j5(y2Var, "sendDataToWXDevice:fail", null);
                    }
                }
                return true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "sendDataToWXDevice failed : %s", e16.getMessage());
                y0Var.j5(y2Var, "sendDataToWXDevice:fail_exception", null);
                return true;
            }
        }
        if (!com.tencent.mm.plugin.webview.ui.tools.exdevice.b.d().f174104b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "sendDataToWXDevice not init", null);
            y0Var.j5(y2Var, "sendDataToWXDevice:fail_notInit", null);
            return true;
        }
        String str4 = (String) y2Var.f247333a.get("deviceId");
        String str5 = (String) y2Var.f247333a.get("base64Data");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doSendDataToWXDevice, deviceId : %s, has data : %s", str4, Boolean.valueOf(!com.tencent.mm.sdk.platformtools.x8.K0(str5)));
        if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            r132 = 0;
            str = "deviceId or data is null";
        } else {
            if (str5 != null) {
                try {
                    String strZ62 = y0Var.z6(y2Var);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ62, "sendDataToWXDevice");
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strZ62)) {
                        y0Var.j5(y2Var, "sendDataToWXDevice:fail_UsernameError", null);
                    } else {
                        ExDeviceSendDataToLanDeviceEvent exDeviceSendDataToLanDeviceEvent = new ExDeviceSendDataToLanDeviceEvent();
                        dl.x6 x6Var = exDeviceSendDataToLanDeviceEvent.f51509g;
                        x6Var.f214555a = strZ62;
                        x6Var.f214557c = str5;
                        x6Var.f214556b = str4;
                        exDeviceSendDataToLanDeviceEvent.e();
                        if (exDeviceSendDataToLanDeviceEvent.f51510h.f214627a) {
                            y0Var.j5(y2Var, "sendDataToWXDevice:ok", null);
                        } else {
                            y0Var.j5(y2Var, "sendDataToWXDevice:fail", null);
                        }
                    }
                    return true;
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "sendDataToWXDevice failed : %s", e17.getMessage());
                    y0Var.j5(y2Var, "sendDataToWXDevice:fail_exception", null);
                    return true;
                }
            }
            str = "deviceId or data is null";
            r132 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", str, r132);
        y0Var.j5(y2Var, "sendDataToWXDevice:fail_wrongParams", r132);
        return true;
    }

    public static boolean Z(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetWebPayCheckoutCounterRequst start", null);
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        Intent intent = new Intent();
        intent.putExtra("appId", walletJsapiData.f181669d);
        intent.putExtra("timeStamp", walletJsapiData.f181673h);
        intent.putExtra("nonceStr", walletJsapiData.f181672g);
        intent.putExtra("packageExt", walletJsapiData.f181674i);
        intent.putExtra("signtype", walletJsapiData.f181671f);
        intent.putExtra("paySignature", walletJsapiData.f181678p);
        intent.putExtra("url", walletJsapiData.f181680r);
        intent.putExtra("pay_channel", walletJsapiData.f181684v);
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        oq4.l.o(y0Var.f175432d, "wallet", ".pay.ui.WalletLoanRepaymentUI", intent, 28, false);
        return true;
    }

    public static boolean Z0(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws ClassNotFoundException {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "hy: start soter auth", null);
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        Bundle bundleB = gj4.y2.b(y2Var.f247333a);
        Intent intent = new Intent();
        intent.setClassName(y0Var.f175432d, "com.tencent.mm.plugin.soter.ui.SoterAuthenticationUIWC");
        intent.putExtras(bundleB);
        intent.putExtra("key_soter_fp_mp_scene", 0);
        String strK6 = y0Var.k6(y0Var.o6());
        if (strK6 == null) {
            strK6 = (String) y2Var.f247333a.get("appId");
        }
        intent.putExtra("key_app_id", strK6);
        ((MMActivity) y0Var.f175432d).startActivityForResult(intent, 38);
        return true;
    }

    public static boolean Z1(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        String currentUrl;
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetLatestAddress JSOAUTH", null);
        try {
            currentUrl = y0Var.f175455x.getCurrentUrl();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "exception in get currentUrl %s", e16.getMessage());
            currentUrl = "";
        }
        if (currentUrl == null) {
            y0Var.j5(y0Var.f175433e, "get_recently_used_address:fail", null);
            return true;
        }
        RcptRecentAddrEvent rcptRecentAddrEvent = new RcptRecentAddrEvent();
        String str = (String) y0Var.f175433e.f247333a.get("appId");
        mp mpVar = rcptRecentAddrEvent.f51991g;
        mpVar.f213600a = str;
        mpVar.f213601b = currentUrl;
        rcptRecentAddrEvent.f51992h.f213687a = NetError.ERR_HOST_RESOLVER_QUEUE_TOO_LARGE;
        rcptRecentAddrEvent.f181874d = new v2(y0Var, rcptRecentAddrEvent, "get_recently_used_address:");
        rcptRecentAddrEvent.b(Looper.getMainLooper());
        return true;
    }

    public static boolean Z2(y0 y0Var, gj4.y2 y2Var) throws JSONException {
        y0Var.getClass();
        HashMap map = new HashMap();
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
        if (!com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.e(5)) {
            map.put("err_desc", "abtest closed");
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", map);
            return false;
        }
        if (!y2Var.f247559d.has("url")) {
            map.put("err_desc", "invalid url");
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", map);
            return false;
        }
        if (!y2Var.f247559d.has("item_show_type")) {
            map.put("err_desc", "invalid item_show_type");
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", map);
            return false;
        }
        if (!y2Var.f247559d.has(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            map.put("err_desc", "invalid scene");
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", map);
            return false;
        }
        if (!y2Var.f247559d.has("openType")) {
            map.put("err_desc", "invalid openType");
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", map);
            return false;
        }
        try {
            y2Var.f247559d.getInt("item_show_type");
            Bundle bundle = new Bundle();
            bundle.putString("url", y2Var.f247559d.getString("url"));
            bundle.putInt("item_show_type", y2Var.f247559d.getInt("item_show_type"));
            bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, y2Var.f247559d.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE));
            bundle.putInt("subscene", y2Var.f247559d.optInt("subscene", 10000));
            bundle.putInt("openType", y2Var.f247559d.getInt("openType"));
            bundle.putString("biz_video_channel_session_id", y2Var.f247559d.optString("channelSessionId"));
            Bundle bundleF1 = y0Var.f175455x.f1(200, bundle);
            if (bundleF1.getBoolean(oa.b.SUCCESS)) {
                y0Var.j5(y2Var, y2Var.f247564i + ":ok", map);
            } else {
                String string = bundleF1.getString("desc");
                if (string == null) {
                    string = "";
                }
                map.put("err_desc", string);
                y0Var.j5(y2Var, y2Var.f247564i + ":fail", map);
            }
            return true;
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "doOpenWebViewUseFastload", new Object[0]);
            map.put("err_desc", e16.toString());
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", map);
            return false;
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e17, "doOpenWebViewUseFastload", new Object[0]);
            map.put("err_desc", e17.toString());
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", map);
            return false;
        }
    }

    public static boolean Z3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        Bundle bundle = y0Var.f175440n;
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSendServiceAppMsg fail, jsapiArgs is null", null);
            y0Var.j5(y2Var, "send_service_app_msg:fail", null);
        } else if (bundle.getBoolean("isFromService", false)) {
            String string = y0Var.f175440n.getString("jsapi_args_appid");
            String string2 = y0Var.f175440n.getString("sendAppMsgToUserName");
            gj4.e3.a(y2Var.f247563h, false, null, string);
            WXMediaMessage wXMediaMessageP5 = y0Var.p5(y2Var, false);
            y0Var.f175434f = wXMediaMessageP5;
            if (wXMediaMessageP5 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSendServiceAppMsg fail, appmsg is null", null);
                y0Var.j5(y2Var, "send_service_app_msg:fail", null);
            } else {
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(string);
                if (com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "toUser is null", null);
                    y0Var.j5(y2Var, "send_service_app_msg:fail", null);
                } else {
                    String str = (String) y2Var.f247333a.get("img_url");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10923, 13, mVarG.field_appId, 1, string2);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        y0Var.R5(mVarG, "", string2, str, null, null, null, null);
                        Context context = y0Var.f175432d;
                        tw4.e1.S(context, js4.m.a(context).getString(R.string.y7));
                        y0Var.j5(y2Var, "send_service_app_msg:ok", null);
                        y0Var.o5(y2Var);
                    } else {
                        Context context2 = y0Var.f175432d;
                        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context2, "", js4.m.a(context2).getString(R.string.yb), true, true, new i2(y0Var, str, y2Var));
                        ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).da(str, new j2(y0Var, r3VarP, mVarG, string2, str, y2Var));
                    }
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSendServiceAppMsg fail, not from service", null);
            y0Var.j5(y2Var, "send_service_app_msg:fail", null);
        }
        return true;
    }

    public static boolean Z4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        if (com.tencent.mm.plugin.webview.jsapi.exdevice.b.d().f172065b) {
            try {
                String str = (String) y2Var.f247333a.get("deviceId");
                String str2 = (String) y2Var.f247333a.get(TencentLocation.EXTRA_DIRECTION);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "setSendDataDirection, deviceId = %s, direction = %s", str, str2);
                if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "wrong args", null);
                    y0Var.j5(y2Var, "setSendDataDirection:fail_wrongParams", null);
                } else {
                    int iO = com.tencent.mm.sdk.platformtools.x8.O(str2, 0);
                    String strZ6 = y0Var.z6(y2Var);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11533, "" + strZ6, "setSendDataDirection");
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strZ6)) {
                        y0Var.j5(y2Var, "setSendDataDirection:fail_UsernameError", null);
                    } else {
                        ExDeviceSetSendDataDirectionEvent exDeviceSetSendDataDirectionEvent = new ExDeviceSetSendDataDirectionEvent();
                        dl.c7 c7Var = exDeviceSetSendDataDirectionEvent.f51514g;
                        c7Var.f212468a = str;
                        c7Var.f212469b = iO;
                        c7Var.f212470c = false;
                        exDeviceSetSendDataDirectionEvent.e();
                        if (exDeviceSetSendDataDirectionEvent.f51515h.f212581a) {
                            y0Var.j5(y2Var, "setSendDataDirection:ok", null);
                        } else {
                            y0Var.j5(y2Var, "setSendDataDirection:fail", null);
                        }
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "setSendDataDirection failed : %s", e16.getMessage());
                y0Var.j5(y2Var, "setSendDataDirection:fail_exception", null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "setSendDataDirection not init", null);
            y0Var.j5(y2Var, "setSendDataDirection:fail_notInit", null);
        }
        return true;
    }

    public static boolean a(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGoVideoPlayerUI", null);
        String str = (String) y2Var.f247333a.get("streamingUrl");
        int iF = (int) com.tencent.mm.sdk.platformtools.x8.F((String) y2Var.f247333a.get("streamingVideoTime"), 0.0d);
        String str2 = (String) y2Var.f247333a.get("btnTitle");
        String str3 = (String) y2Var.f247333a.get("jumpUrl");
        String str4 = (String) y2Var.f247333a.get("shareTitle");
        String str5 = (String) y2Var.f247333a.get("shareThumbUrl");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("shareBtnHidden"), 0);
        String str6 = (String) y2Var.f247333a.get("reportArgs");
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("needReportData"), 0);
        Intent intent = new Intent();
        intent.putExtra("KFromTimeLine", true);
        intent.putExtra("KStremVideoUrl", str);
        intent.putExtra("StreamWording", str2);
        intent.putExtra("StremWebUrl", str3);
        intent.putExtra("KThumUrl", str5);
        intent.putExtra("KMediaId", "fakeid_" + str5.hashCode());
        intent.putExtra("KMediaVideoTime", iF);
        intent.putExtra("KMediaTitle", str4);
        intent.putExtra("ShareBtnHidden", iO);
        intent.putExtra("ReportArgs", str6);
        intent.putExtra("NeedReportData", iO2);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_landing_page_new_stream_video, 1) > 0) {
            oq4.l.j(y0Var.f175432d, "sns", ".ui.SnsAdStreamVideoPlayUI", intent, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "use new stream video play UI", null);
        } else {
            oq4.l.j(y0Var.f175432d, "sns", ".ui.VideoAdPlayerUI", intent, null);
        }
        y0Var.j5(y2Var, "playStreamingVideo:ok", null);
        return true;
    }

    public static boolean a0(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) s0VarSa;
        r0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "setSnsObjectDescList", null);
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "data");
        boolean zC = com.tencent.mm.plugin.websearch.o1.c(map, "append", false);
        com.tencent.mm.plugin.websearch.o0 o0Var = new com.tencent.mm.plugin.websearch.o0(r0Var, null);
        o0Var.f171578d = strE;
        o0Var.f171579e = zC;
        ot4.d.b(o0Var, "append_music_list_task");
        return false;
    }

    public static boolean a1(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "hy: do get soter support", null);
        GetIsSupportSoterEvent getIsSupportSoterEvent = new GetIsSupportSoterEvent();
        getIsSupportSoterEvent.e();
        HashMap map = new HashMap();
        dg dgVar = getIsSupportSoterEvent.f51748g;
        map.put("support_mode", Integer.valueOf(dgVar.f212601a));
        y0Var.j5(y2Var, "getSupportSoter", map);
        y0Var.Z6(y2Var, 0, dgVar.f212601a == 1 ? 1 : 0);
        return true;
    }

    public static boolean a2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        if (y2Var.f247333a.containsKey("actionSheetId")) {
            int iD1 = com.tencent.mm.sdk.platformtools.x8.D1((String) y2Var.f247333a.get("actionSheetId"), 0);
            Bundle bundle = new Bundle();
            bundle.putInt("actionSheetId", iD1);
            try {
                y0Var.f175455x.callback(134, bundle);
            } catch (RemoteException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
            }
        }
        y0Var.j5(y2Var, "", null);
        return true;
    }

    public static boolean a3(y0 y0Var, gj4.y2 y2Var) throws NumberFormatException {
        int i16;
        y0Var.getClass();
        String str = (String) ((HashMap) y2Var.f247333a).get("action");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doHandleHaoKanAction action=%s", str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "handleHaokanAction:fail action is empty", null);
            return false;
        }
        String str2 = (String) ((HashMap) y2Var.f247333a).get("server_data");
        String str3 = (String) ((HashMap) y2Var.f247333a).get("client_data");
        if ("submitMsgToTL".equals(str)) {
            HaoKanActionEvent haoKanActionEvent = new HaoKanActionEvent();
            hh hhVar = haoKanActionEvent.f51778g;
            hhVar.f213034a = str2;
            hhVar.f213035b = str3;
            haoKanActionEvent.e();
            y0Var.j5(y2Var, "handleHaokanAction:ok", null);
        } else if ("update_recommend_status".equals(str)) {
            String str4 = (String) ((HashMap) y2Var.f247333a).get("url");
            vk4.d0 d0Var = y0Var.F;
            vk4.c0 c0Var = (vk4.c0) d0Var.f383992a.get(str4);
            if (c0Var == null) {
                c0Var = new vk4.c0();
            }
            c0Var.f383988a = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("permission"), 0);
            c0Var.f383989b = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("recommend"), -1);
            String str5 = (String) ((HashMap) y2Var.f247333a).get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String str6 = c0Var.f383990c;
            if (str5 == null) {
                str5 = str6;
            }
            c0Var.f383990c = str5;
            d0Var.f383992a.put(com.tencent.mm.pluginsdk.ui.tools.c9.a(str4), c0Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doHandleHaoKanAction Permission=%d,Recommend=%d", Integer.valueOf(c0Var.f383988a), Integer.valueOf(c0Var.f383989b));
            y0Var.j5(y2Var, "handleHaokanAction:ok", null);
            try {
                y0Var.f175455x.f1(203, null);
            } catch (RemoteException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doHandleHaoKanAction e=%s", e16.getMessage());
            }
        } else if ("writeComment".equals(str)) {
            String str7 = (String) ((HashMap) y2Var.f247333a).get("style");
            Bundle bundle = new Bundle();
            bundle.putString("style", str7);
            bundle.putString("action", str);
            try {
                y0Var.f175455x.f1(202, bundle);
            } catch (RemoteException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doHandleHaoKanAction e=%s", e17.getMessage());
            }
            y0Var.j5(y2Var, "handleHaokanAction:ok", null);
        } else if ("closeComment".equals(str)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("action", str);
            try {
                y0Var.f175455x.f1(202, bundle2);
            } catch (RemoteException e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doHandleHaoKanAction e=%s", e18.getMessage());
            }
            y0Var.j5(y2Var, "handleHaokanAction:ok", null);
        } else if ("jumpToWow".equals(str)) {
            if (((o94.z) ((h94.a0) bv4.n0.c(h94.a0.class))).aa()) {
                String str8 = (String) ((HashMap) y2Var.f247333a).get("extParams");
                ((o94.z) ((h94.a0) bv4.n0.c(h94.a0.class))).da(y0Var.f175432d, 322, new Bundle(), str8, y2Var);
                y0Var.j5(y2Var, "handleHaokanAction:ok", null);
            } else {
                y0Var.j5(y2Var, "handleHaokanAction:fail_entrance_not_open", null);
            }
        } else if (o9.NAME.equals(str)) {
            if (((o94.z) ((h94.a0) bv4.n0.c(h94.a0.class))).aa()) {
                h94.a0 a0Var = (h94.a0) bv4.n0.c(h94.a0.class);
                Context context = y0Var.f175432d;
                ((o94.z) a0Var).getClass();
                o94.u.t(context, "normal");
                y0Var.j5(y2Var, "handleHaokanAction:ok", null);
            } else {
                y0Var.j5(y2Var, "handleHaokanAction:fail_entrance_not_open", null);
            }
        } else if ("openRecommend".equals(str)) {
            if (((o94.z) ((h94.a0) bv4.n0.c(h94.a0.class))).aa()) {
                String str9 = (String) ((HashMap) y2Var.f247333a).get("extParams");
                try {
                    i16 = Integer.parseInt(((HashMap) y2Var.f247333a).get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).toString());
                } catch (Exception unused) {
                    i16 = 100;
                }
                int i17 = i16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "scene :%s", Integer.valueOf(i17));
                ((o94.z) ((h94.a0) bv4.n0.c(h94.a0.class))).da(y0Var.f175432d, i17, new Bundle(), str9, y2Var);
                y0Var.j5(y2Var, "handleHaokanction:ok", null);
            } else {
                y0Var.j5(y2Var, "handleHaokanAction:fail_entrance_not_open", null);
            }
        } else if ("shareToGoodLook".equals(str)) {
            try {
                y0Var.f175455x.f1(205, null);
            } catch (RemoteException e19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "shareToGoodLook e=%s", e19.getMessage());
            }
            y0Var.j5(y2Var, "handleHaokanction:ok", null);
        } else {
            if (!"turnOnHaoKanSwitch".equals(str)) {
                if ("submitMsgToPhotosTL".equals(str)) {
                    String jsonData = (String) ((HashMap) y2Var.f247333a).get("data");
                    if (com.tencent.mm.sdk.platformtools.x8.K0(jsonData)) {
                        y0Var.j5(y2Var, "handleHaokanAction:fail data is empty.", null);
                    } else {
                        f60.y yVarGa = ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).ga();
                        l3 l3Var = new l3(y0Var, y2Var);
                        wb3.l0 l0Var = (wb3.l0) yVarGa;
                        l0Var.getClass();
                        kotlin.jvm.internal.o.g(jsonData, "jsonData");
                        try {
                            JSONObject jSONObject = new JSONObject(jsonData);
                            String strOptString = jSONObject.optString("action");
                            String strOptString2 = jSONObject.optString("fid");
                            int iOptInt = jSONObject.optInt("bizuin");
                            int iOptInt2 = jSONObject.optInt("mid");
                            int iOptInt3 = jSONObject.optInt("idx");
                            String strOptString3 = jSONObject.optString(gl.d4.COL_ID);
                            if (kotlin.jvm.internal.o.b(strOptString, "setPraiseData")) {
                                jSONObject.optInt("praiseStatus");
                                jSONObject.optInt("praiseNum");
                                bv4.m mVarC = bv4.n0.c(f60.w.class);
                                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                                f60.w.td((f60.w) mVarC, 0L, Long.valueOf(ah0.v.Y(strOptString2)), null, 212, 2, "", false, null, wb3.j0.f390350d, 128, null);
                                l3Var.invoke(null);
                            } else if (kotlin.jvm.internal.o.b(strOptString, "getPraiseData")) {
                                bv4.m mVarC2 = bv4.n0.c(f60.w.class);
                                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                                f60.w.td((f60.w) mVarC2, 0L, Long.valueOf(ah0.v.Y(strOptString2)), null, 212, 2, "", false, null, new wb3.k0(l0Var, iOptInt, iOptInt2, iOptInt3, strOptString3, strOptString2, strOptString, l3Var), 128, null);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
                y0Var.j5(y2Var, "handleHaokanAction:fail, action not support", null);
                return false;
            }
            boolean zAa = ((wa0.w) ((xa0.e0) bv4.n0.c(xa0.e0.class))).aa();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Msg.TopStoryFeatureService", "openLookOneLookEntry isShowLookOneLookEntry:%s", Boolean.valueOf(zAa));
            if (!zAa) {
                boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
                boolean zF = cv0.c.f((String) rg0.j1.u().d().l(274436, null));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Msg.TopStoryFeatureService", "openLookOneLookEntry isTeenMode:%s, isEuropeanUnionUser:%s", Boolean.valueOf(zIsTeenMode), Boolean.valueOf(zF));
                if (!zIsTeenMode && !zF) {
                    long jK = nt0.w1.k() & (-67108865);
                    rg0.j1.u().d().A(147457, jK);
                    pw2 pw2Var = new pw2();
                    pw2Var.f407714d = 56;
                    pw2Var.f407715e = 1;
                    ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Msg.TopStoryFeatureService", "openLookOneLookEntry extStatus:%s functionId:%s functionValue:%s", Long.valueOf(jK), Integer.valueOf(pw2Var.f407714d), Integer.valueOf(pw2Var.f407715e));
                }
            }
            y0Var.j5(y2Var, "handleHaokanAction:ok", null);
        }
        return true;
    }

    public static boolean a4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        String currentUrl;
        y0Var.getClass();
        String strEncodeToString = "";
        try {
            currentUrl = y0Var.f175455x.getCurrentUrl();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "JSOAUTH exception in get currentUrl" + e16.getMessage(), null);
            currentUrl = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "currentUrl %s", currentUrl);
        if (!y0Var.E6(currentUrl) && !currentUrl.equals("liteapp://")) {
            y0Var.j5(y2Var, "system:access_denied", null);
            return true;
        }
        HashMap map = new HashMap();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", c51.a.NAME, null);
            strEncodeToString = Base64.encodeToString(y0Var.j7(), 0);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "device info get error %s", e17.getMessage());
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e17, "", new Object[0]);
        }
        map.put("securityInfo", strEncodeToString);
        y0Var.j5(y2Var, "mmsf0001:ok", map);
        return true;
    }

    public static boolean a5(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("gameId");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = (String) y2Var.f247333a.get("appId");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "openGameDetail, appid = %s", str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "openGameDetail:fail", null);
            return true;
        }
        GameCenterOperationEvent gameCenterOperationEvent = new GameCenterOperationEvent();
        je jeVar = gameCenterOperationEvent.f51702g;
        jeVar.f213272c = str;
        jeVar.f213275f = 5;
        jeVar.f213270a = 2;
        jeVar.f213271b = y0Var.f175432d;
        gameCenterOperationEvent.e();
        y0Var.j5(y2Var, "openGameDetail:ok", null);
        return true;
    }

    public static boolean b(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "hy: doGetIbgPrepayRequest", null);
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        if (!(y0Var.f175432d instanceof MMActivity)) {
            return true;
        }
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        walletJsapiData.A = 2;
        ob0.o oVar = (ob0.o) bv4.n0.c(ob0.o.class);
        MMActivity mMActivity = (MMActivity) y0Var.f175432d;
        ((nb0.q) oVar).getClass();
        if (!mq4.z.c(mMActivity, walletJsapiData, 27, y0Var)) {
            y0Var.j5(y2Var, "get_h5_prepay_request:fail", null);
            return true;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10593, walletJsapiData.f181681s, walletJsapiData.f181669d, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.U((String) y2Var.f247333a.get("message_id"), 0L)), Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("message_index"), 0)), Integer.valueOf(walletJsapiData.f181682t), walletJsapiData.f181680r);
        y0Var.L = y0Var.h5(y2Var);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r7, gj4.y2 r8, com.tencent.mm.protocal.JsapiPermissionWrapper r9) {
        /*
            r9 = 0
            r7.f175452u = r9
            mh4.s0 r7 = com.tencent.mm.plugin.webview.modeltools.z.sa()
            java.util.Map r8 = r8.f247333a
            com.tencent.mm.plugin.websearch.r0 r7 = (com.tencent.mm.plugin.websearch.r0) r7
            r7.getClass()
            java.lang.String r0 = r8.toString()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.WebSearch.FTSWebViewLogic"
            java.lang.String r2 = "clickSnsMusicPlayButton %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            java.lang.String r0 = "isLoop"
            boolean r0 = com.tencent.mm.plugin.websearch.o1.c(r8, r0, r9)
            java.lang.String r1 = "needStartMusicUI"
            boolean r1 = com.tencent.mm.plugin.websearch.o1.c(r8, r1, r9)
            java.lang.String r2 = "snsid"
            java.lang.String r2 = com.tencent.mm.plugin.websearch.o1.e(r8, r2)
            java.lang.String r3 = "webview_instance_id"
            java.lang.Object r3 = r8.get(r3)
            r4 = -1
            int r3 = com.tencent.mm.sdk.platformtools.x8.o1(r3, r4)
            boolean r4 = iv0.m.c()
            r5 = 9
            if (r4 == 0) goto L5a
            iv0.r r4 = iv0.m.b()
            int r6 = r4.f272607d
            if (r6 != r5) goto L5a
            java.lang.String r4 = r4.f272608e
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L5a
            iv0.m.j()
            if (r1 != 0) goto L5a
            goto Lc8
        L5a:
            if (r1 == 0) goto L69
            java.util.List r2 = r7.f171599o
            if (r2 == 0) goto L69
            iv0.b r4 = new iv0.b
            r6 = 1
            r4.<init>(r2, r6)
            com.tencent.mm.sdk.platformtools.x3.h(r4)
        L69:
            java.lang.String r2 = "objectXmlDesc"
            java.lang.String r8 = com.tencent.mm.plugin.websearch.o1.e(r8, r2)
            java.lang.Class<cw3.o0> r2 = cw3.o0.class
            bv4.m r2 = bv4.n0.c(r2)
            cw3.o0 r2 = (cw3.o0) r2
            pq3.u4 r2 = (pq3.u4) r2
            com.tencent.mm.protocal.protobuf.TimeLineObject r8 = r2.da(r8)
            java.lang.Class<h50.e> r2 = h50.e.class
            bv4.m r2 = bv4.n0.c(r2)
            h50.e r2 = (h50.e) r2
            rg0.j1.i()
            rg0.b0 r4 = rg0.j1.u()
            java.lang.String r4 = r4.e()
            g50.e r2 = (g50.e) r2
            r2.getClass()
            r2 = 0
            iv0.r r8 = iv0.u.c(r4, r8, r5, r2)
            r8.A = r0
            iv0.j r0 = new iv0.j
            r0.<init>(r8)
            com.tencent.mm.sdk.platformtools.x3.h(r0)
            if (r1 == 0) goto Lbf
            android.content.Intent r8 = new android.content.Intent
            r8.<init>()
            java.lang.String r0 = "key_scene"
            r1 = 4
            r8.putExtra(r0, r1)
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r8.setFlags(r0)
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r1 = "music"
            java.lang.String r4 = ".ui.MusicMainUI"
            oq4.l.j(r0, r1, r4, r8, r2)
        Lbf:
            java.util.Set r7 = r7.f171591d
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            r7.add(r8)
        Lc8:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.b0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean b1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        Intent intent = new Intent();
        String string = (String) y2Var.f247333a.get("appId");
        if (y0Var.f175440n != null && TextUtils.isEmpty(string)) {
            string = y0Var.f175440n.getString("jsapi_args_appid");
        }
        intent.putExtra("appId", string);
        intent.putExtra("timeStamp", walletJsapiData.f181673h);
        intent.putExtra("nonceStr", walletJsapiData.f181672g);
        intent.putExtra("packageExt", walletJsapiData.f181674i);
        intent.putExtra("signtype", walletJsapiData.f181671f);
        intent.putExtra("paySignature", walletJsapiData.f181678p);
        intent.putExtra("url", y0Var.o6());
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        oq4.l.o(y0Var.f175432d, "wallet", ".bind.ui.WalletUnbindBankCardProxyUI", intent, 39, false);
        return true;
    }

    public static boolean b2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        try {
            Bundle bundle = new Bundle();
            bundle.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, FFmpegMetadataRetriever.METADATA_KEY_TITLE));
            bundle.putString("icon", com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "icon"));
            bundle.putInt("duration", com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "duration", 500));
            bundle.putInt("mask", com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "mask", 0));
            y0Var.f175455x.callback(148, bundle);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        y0Var.j5(y2Var, "showSearchToast:succ", null);
        return true;
    }

    public static boolean b3(y0 y0Var, gj4.y2 msg) throws Throwable {
        boolean z16;
        boolean zY;
        Bundle bundleF1;
        String string;
        boolean z17;
        byte[] bArrO;
        String str;
        com.tencent.mm.plugin.webview.stub.z0 z0Var = y0Var.f175455x;
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get("action");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewNativePageUtil", "doHandleMPPageAction action=%s", str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            y0Var.j5(msg, "handleMPPageAction:fail action is empty", null);
            return false;
        }
        new Bundle().putString("action", str2);
        int iO = -1;
        if (kotlin.jvm.internal.o.b("paySuccess", str2)) {
            Map params = msg.f247333a;
            kotlin.jvm.internal.o.f(params, "params");
            if (params.containsKey("fullUrl")) {
                Object obj2 = msg.f247333a.get("fullUrl");
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                str = (String) obj2;
            } else {
                Object obj3 = msg.f247333a.get("url");
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                str = (String) obj3;
            }
            Map params2 = msg.f247333a;
            kotlin.jvm.internal.o.f(params2, "params");
            if (params2.containsKey("itemShowType")) {
                Object obj4 = msg.f247333a.get("itemShowType");
                kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                iO = com.tencent.mm.sdk.platformtools.x8.O((String) obj4, -1);
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                y0Var.j5(msg, "handleMPPageAction:fail_url_is_null", null);
            } else {
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
                bk1.a.f16586a.a(str, iO);
                y0Var.j5(msg, "handleMPPageAction:ok", null);
            }
        } else {
            if (!kotlin.jvm.internal.o.b("isGPVersion", str2)) {
                if (!kotlin.jvm.internal.o.b("requestTeenModeTemporaryVisit", str2)) {
                    if (!kotlin.jvm.internal.o.b("setScrollIndicatorVisable", str2)) {
                        y0Var.j5(msg, "handleMPPageAction:fail, action not support", null);
                        return false;
                    }
                    Map params3 = msg.f247333a;
                    kotlin.jvm.internal.o.f(params3, "params");
                    if (params3.containsKey("show")) {
                        Object obj5 = msg.f247333a.get("show");
                        kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.String");
                        z16 = true;
                        zY = com.tencent.mm.sdk.platformtools.x8.y((String) obj5, true);
                    } else {
                        z16 = true;
                        zY = true;
                    }
                    if (!zY && z0Var != null) {
                        try {
                            z0Var.f1(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE, new Bundle());
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewNativePageUtil", "hide scroll ex " + e16.getMessage(), null);
                        }
                    }
                    y0Var.j5(msg, "handleMPPageAction:ok", null);
                    return z16;
                }
                vj.w6 w6Var = (vj.w6) rg0.j1.s(vj.w6.class);
                boolean zIsTeenMode = w6Var != null ? w6Var.isTeenMode() : false;
                if (zIsTeenMode) {
                    int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) msg.f247333a.get("type"), 0);
                    String string2 = (String) msg.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                    String string3 = (String) msg.f247333a.get("currentUrl");
                    String string4 = (String) msg.f247333a.get("coverUrl");
                    sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
                    boolean z18 = uVar != null && ((rj1.f0) uVar).n(string3);
                    if (z0Var != null) {
                        try {
                            bundleF1 = z0Var.f1(206, new Bundle());
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewNativePageUtil", "get info ex " + e17.getMessage(), null);
                            string = null;
                        }
                    } else {
                        bundleF1 = null;
                    }
                    kotlin.jvm.internal.o.e(bundleF1, "null cannot be cast to non-null type android.os.Bundle");
                    if (!z18) {
                        string3 = bundleF1.getString("webview_current_url");
                    }
                    if (string2 == null || wk5.n0.K(string2)) {
                        string2 = bundleF1.getString("webpageTitle");
                    }
                    if (string4 == null || wk5.n0.K(string4)) {
                        string4 = bundleF1.getString("thumbUrl");
                    }
                    string = bundleF1.getString("thumbPath");
                    rn0.q qVar = new rn0.q();
                    qVar.f347423f = string2;
                    qVar.f347499y = string4;
                    qVar.f347439j = string3;
                    String str3 = "<fromusr>" + nt0.w1.s() + "</fromusr><type>49</type><content>" + com.tencent.mm.sdk.platformtools.x8.p(rn0.q.t(qVar, null, null)) + "</content>";
                    kotlin.jvm.internal.o.f(str3, "toString(...)");
                    if (com.tencent.mm.sdk.platformtools.x8.K0(string4)) {
                        z17 = false;
                        bArrO = com.tencent.mm.vfs.w6.O(string, 0, -1);
                    } else {
                        z17 = false;
                        bArrO = null;
                    }
                    sj1.u uVar2 = (sj1.u) rg0.j1.s(sj1.u.class);
                    if (uVar2 != null && ((rj1.f0) uVar2).n(string3)) {
                        z17 = true;
                    }
                    int i16 = z17 ? 2 : 3;
                    String strC = vk4.c.f383985a.c(string3);
                    String string5 = z18 ? y0Var.f175432d.getString(R.string.l7c) : y0Var.f175432d.getString(R.string.l7d);
                    kotlin.jvm.internal.o.d(string5);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewNativePageUtil", "requestTeenModeTemporaryVisit type=" + iO2 + ", bizType=" + i16 + ", bizKey=" + strC + " title=" + string2 + ", coverUrl=" + string4 + ", thumbPath=" + string + ", currentUrl=" + string3, null);
                    String string6 = y0Var.f175432d.getString(R.string.za);
                    kotlin.jvm.internal.o.f(string6, "getString(...)");
                    l44.a0 a0Var = (l44.a0) bv4.n0.c(l44.a0.class);
                    Context context = y0Var.f175432d;
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                    Activity activity = (Activity) context;
                    if (string2 == null) {
                        string2 = "";
                    }
                    if (!a0Var.F1(activity, iO2, i16, strC, string5, string6.concat(string2), str3, bArrO, new tj4.h(iO2, y0Var, msg, z0Var), new tj4.i(y0Var, msg))) {
                        y0Var.j5(msg, msg.f247564i + ":fail", null);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewNativePageUtil", "requestTeenModeTemporaryVisit isTeenMode = " + zIsTeenMode, null);
                    y0Var.j5(msg, msg.f247564i + ":fail\uff0cnot int teen mode now", null);
                }
                return true;
            }
            HashMap map = new HashMap();
            map.put("GPVersion", Integer.valueOf((com.tencent.mm.sdk.platformtools.a0.c() || nt0.w1.z()) ? 1 : 0));
            y0Var.j5(msg, "handleMPPageAction:ok", map);
        }
        return true;
    }

    public static boolean b4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String str2 = (String) y2Var.f247333a.get("singer");
        String str3 = (String) y2Var.f247333a.get("epname");
        String str4 = (String) y2Var.f247333a.get("coverImgUrl");
        String str5 = (String) y2Var.f247333a.get("dataUrl");
        String str6 = (String) y2Var.f247333a.get("lowbandUrl");
        String str7 = (String) y2Var.f247333a.get("webUrl");
        String str8 = (String) y2Var.f247333a.get("appId");
        String str9 = (String) y2Var.f247333a.get("mid");
        String str10 = str4 == null ? "" : str4;
        gj4.e3.a(y2Var.f247563h, false, null, str8);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "title : %s, singer : %s, epName : %s, coverImgUrl : %s, dataUrl : %s, lowbandUrl : %s, webUrl : %s, appid : %s, mid:%s", str, str2, str3, str10, str5, str6, str7, str8, str9);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2) || com.tencent.mm.sdk.platformtools.x8.K0(str3) || com.tencent.mm.sdk.platformtools.x8.K0(str10) || com.tencent.mm.sdk.platformtools.x8.K0(str6) || com.tencent.mm.sdk.platformtools.x8.K0(str5) || com.tencent.mm.sdk.platformtools.x8.K0(str7)) {
            y0Var.j5(y2Var, "playMusic:fail", null);
            return true;
        }
        iv0.m.j();
        iv0.m.i(iv0.s.a(7, str10, str, str2, str7, str6, str5, "" + str5.hashCode(), vj0.b.D(), py2.a.a() + str10.hashCode(), str3, str8));
        y0Var.j5(y2Var, "playMusic:ok", null);
        return true;
    }

    public static boolean b5(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.j5(y2Var, "gameCenterJump:not support", null);
        return true;
    }

    public static boolean c(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws ClassNotFoundException {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "hy: doGetIbgTransactionRequest", null);
        if (y0Var.f175432d instanceof MMActivity) {
            WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("closeWebAfterPayDetailBack"), 0);
            y0Var.I = iO;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "close window: %s", Integer.valueOf(iO));
            int i16 = walletJsapiData.f181677o;
            if (i16 == 2) {
                y0Var.Z.alive();
                String str = walletJsapiData.f181675m;
                int i17 = walletJsapiData.f181676n;
                if (i17 == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "businessScene: %d\uff0cdata.reqKey\uff1a%s", Integer.valueOf(i16), str);
                    WalletGetPaidOrderDetailEvent walletGetPaidOrderDetailEvent = new WalletGetPaidOrderDetailEvent();
                    String str2 = walletJsapiData.f181669d;
                    j10 j10Var = walletGetPaidOrderDetailEvent.f52298g;
                    j10Var.f213215a = str2;
                    j10Var.f213216b = walletJsapiData.f181673h;
                    j10Var.f213217c = walletJsapiData.f181672g;
                    j10Var.f213218d = walletJsapiData.f181674i;
                    j10Var.f213219e = str;
                    j10Var.f213220f = i17;
                    j10Var.f213221g = walletJsapiData.f181671f;
                    j10Var.f213222h = walletJsapiData.f181678p;
                    walletGetPaidOrderDetailEvent.e();
                } else if (i17 == 2) {
                    ob0.o oVar = (ob0.o) bv4.n0.c(ob0.o.class);
                    MMActivity mMActivity = (MMActivity) y0Var.f175432d;
                    ((nb0.q) oVar).getClass();
                    Intent intent = new Intent();
                    intent.putExtra("appId", walletJsapiData.f181669d);
                    intent.putExtra("timeStamp", walletJsapiData.f181673h);
                    intent.putExtra("nonceStr", walletJsapiData.f181672g);
                    intent.putExtra("packageExt", walletJsapiData.f181674i);
                    intent.putExtra("reqKey", str);
                    intent.putExtra("signtype", walletJsapiData.f181671f);
                    intent.putExtra("paySignature", walletJsapiData.f181678p);
                    intent.putExtra("payScene", i17);
                    intent.putExtra("is_jsapi_offline_pay", true);
                    oq4.l.k(mMActivity, "wallet_core", ".ui.WalletMixOrderInfoUI", intent, true);
                }
            } else {
                ob0.o oVar2 = (ob0.o) bv4.n0.c(ob0.o.class);
                MMActivity mMActivity2 = (MMActivity) y0Var.f175432d;
                ((nb0.q) oVar2).getClass();
                Intent intent2 = new Intent();
                intent2.putExtra("appId", walletJsapiData.f181669d);
                intent2.putExtra("timeStamp", walletJsapiData.f181673h);
                intent2.putExtra("nonceStr", walletJsapiData.f181672g);
                intent2.putExtra("packageExt", walletJsapiData.f181674i);
                intent2.putExtra("signtype", walletJsapiData.f181671f);
                intent2.putExtra("paySignature", walletJsapiData.f181678p);
                intent2.putExtra("url", walletJsapiData.f181680r);
                mMActivity2.mmSetOnActivityResultCallback(y0Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletManager", "startIbgOrderResult context %s from %s", mMActivity2, new com.tencent.mm.sdk.platformtools.c4());
                oq4.l.o(mMActivity2, "wallet_core", ".ui.ibg.WalletIbgOrderInfoUI", intent2, 25, true);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10593, walletJsapiData.f181681s, walletJsapiData.f181669d, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.U((String) y2Var.f247333a.get("message_id"), 0L)), Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("message_index"), 0)), Integer.valueOf(walletJsapiData.f181682t), walletJsapiData.f181680r);
        }
        return true;
    }

    public static boolean c0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddCustomMenuItems start", null);
        if (y2Var.f247333a.containsKey("hideMenu")) {
            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("hideMenu"), 0);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddCustomMenuItems hideMenu=" + iO, null);
            if (y0Var.B6(iO == 1)) {
                y0Var.j5(y2Var, "doAddCustomMenuItems:ok", null);
            } else {
                y0Var.j5(y2Var, "doAddCustomMenuItems:fail", null);
            }
        } else {
            y0Var.B6(false);
            String str = (String) y2Var.f247333a.get("itemList");
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddCustomMenuItems fail: key or title must not be null", null);
                y0Var.j5(y2Var, "doAddCustomMenuItems:params error", null);
            } else {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    ArrayList<String> arrayList = new ArrayList<>();
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("key");
                            String strOptString2 = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                            if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString) || com.tencent.mm.sdk.platformtools.x8.K0(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "key or title is null,ignore item: " + i16, null);
                            } else {
                                arrayList.add(strOptString);
                                arrayList2.add(strOptString2);
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        Bundle bundle = new Bundle();
                        bundle.putStringArrayList("keys", arrayList);
                        bundle.putStringArrayList("titles", arrayList2);
                        try {
                            y0Var.f175455x.dd(bundle);
                            y0Var.j5(y2Var, "doAddCustomMenuItems:ok", null);
                        } catch (RemoteException e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddCustomMenuItems:fail", null);
                            y0Var.j5(y2Var, "doAddCustomMenuItems:fail", null);
                        }
                    }
                } catch (JSONException unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddCustomMenuItems eroor, parse itemList to jsonarray error", null);
                    y0Var.j5(y2Var, "doAddCustomMenuItems:params parse error", null);
                }
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bd A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r17, gj4.y2 r18) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.c1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean c2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        try {
            Bundle bundle = new Bundle();
            bundle.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, FFmpegMetadataRetriever.METADATA_KEY_TITLE));
            bundle.putInt("mask", com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "mask", 0));
            y0Var.f175455x.callback(com.tencent.mm.plugin.appbrand.jsapi.pay.u1.CTRL_INDEX, bundle);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        y0Var.j5(y2Var, "showSearchLoading:succ", null);
        return true;
    }

    public static boolean c3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) y2Var.f247333a.get("download_id"), -1L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doCancelDownloadTask, downloadId = " + jU, null);
        if (jU <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doCancelDownloadTask fail, invalid downloadId = " + jU, null);
            y0Var.j5(y2Var, "cancel_download_task:fail", null);
            return true;
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoP = com.tencent.mm.plugin.downloader.model.r0.i().p(jU);
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        int iT = com.tencent.mm.plugin.downloader.model.r0.i().t(jU);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doCancelDownloadTask, ret = " + iT, null);
        String strA = com.tencent.mm.plugin.webview.model.o3.f172977a.a(jU);
        if (strA != null) {
            ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
            SnsMethodCalculate.markStartTimeMs("reportAddDownloadTaskStraightCancel", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
            nr3.z.b(4001074, strA);
            SnsMethodCalculate.markEndTimeMs("reportAddDownloadTaskStraightCancel", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
        }
        if (iT <= 0) {
            y0Var.j5(y2Var, "cancel_download_task:fail", null);
            return true;
        }
        if (fileDownloadTaskInfoP != null && fileDownloadTaskInfoP.f91601e != null && fileDownloadTaskInfoP.f91609p == 2) {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.r0.i().f(fileDownloadTaskInfoP.f91601e);
        }
        y0Var.j5(y2Var, "cancel_download_task:ok", null);
        return true;
    }

    public static boolean c4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetTransferMoneyRequest JSOAUTH", null);
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        if (!(y0Var.f175432d instanceof MMActivity)) {
            return true;
        }
        com.tencent.mm.plugin.webview.model.c4.f172774g.a(vk4.a0.f383974i);
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        Intent intent = new Intent();
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        intent.putExtra("appId", walletJsapiData.f181669d);
        intent.putExtra("timeStamp", walletJsapiData.f181673h);
        intent.putExtra("nonceStr", walletJsapiData.f181672g);
        intent.putExtra("packageExt", walletJsapiData.f181674i);
        intent.putExtra("signtype", walletJsapiData.f181671f);
        intent.putExtra("paySignature", walletJsapiData.f181678p);
        intent.putExtra("url", walletJsapiData.f181680r);
        intent.putExtra("pay_channel", walletJsapiData.f181684v);
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        oq4.l.n(y0Var.f175432d, "remittance", ".ui.RemittanceAdapterUI", intent, 11);
        return true;
    }

    public static boolean c5(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("downloaderType"), 0);
        String str = (String) y2Var.f247333a.get("countryCode");
        com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("showAllLog"), 0);
        GameDebugSettingEvent gameDebugSettingEvent = new GameDebugSettingEvent();
        me meVar = gameDebugSettingEvent.f51705g;
        meVar.f213586a = iO;
        meVar.f213587b = str;
        gameDebugSettingEvent.e();
        y0Var.j5(y2Var, "setGameDebugConfig:ok", null);
        return true;
    }

    public static boolean d(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws ClassNotFoundException {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doJumpToWXWallet", null);
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        if (y0Var.f175432d instanceof MMActivity) {
            Intent intent = new Intent();
            intent.putExtra("key_wallet_region", 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", " walletMallV2 switch is \uff1a%s", Boolean.TRUE);
            oq4.l.k(y0Var.f175432d, "mall", ".ui.MallIndexUIv2", intent, false);
            y0Var.j5(y2Var, "jump_to_wx_wallet:ok", null);
        }
        return true;
    }

    public static boolean d0(y0 y0Var) {
        y0Var.getClass();
        try {
            y0Var.f175455x.Wc(3004, null);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "RemoteException : %s", e16.getMessage());
        }
        y0Var.f175452u = false;
        return false;
    }

    public static boolean d1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String string = y2Var.f247333a.get("chat_username").toString();
        Intent intent = new Intent();
        intent.putExtra("Chat_User", string);
        intent.putExtra("finish_direct", true);
        intent.putExtra("expose_edit_mode", true);
        intent.setFlags(536870912);
        Context context = y0Var.f175432d;
        if (context instanceof MMActivity) {
            oq4.l.w((MMActivity) context, ".ui.chatting.ChattingUI", intent, 40, y0Var);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getMsgProofItems invalid context", null);
            y0Var.j5(y2Var, "select chat record:fail", null);
        }
        return true;
    }

    public static boolean d2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        try {
            y0Var.f175455x.callback(150, new Bundle());
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        y0Var.j5(y2Var, "hideSearchLoading:succ", null);
        return true;
    }

    public static boolean d3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = y2Var.f247333a.get("pay_packageName") == null ? "" : (String) y2Var.f247333a.get("pay_packageName");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "do request joint payment: %s", str != null ? str : "");
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        if (y0Var.f175432d instanceof MMActivity) {
            WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
            walletJsapiData.A = 1;
            walletJsapiData.G = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doPay, pay channel: %s, scene: %s", Integer.valueOf(walletJsapiData.f181684v), Integer.valueOf(walletJsapiData.f181682t));
            ob0.o oVar = (ob0.o) bv4.n0.c(ob0.o.class);
            MMActivity mMActivity = (MMActivity) y0Var.f175432d;
            ((nb0.q) oVar).getClass();
            if (mq4.z.c(mMActivity, walletJsapiData, 68, y0Var)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10593, walletJsapiData.f181681s, walletJsapiData.f181669d, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.U((String) y2Var.f247333a.get("message_id"), 0L)), Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("message_index"), 0)), Integer.valueOf(walletJsapiData.f181682t), walletJsapiData.f181680r);
                y0Var.L = y0Var.h5(y2Var);
            } else {
                y0Var.j5(y2Var, "get_brand_wcpay_request:fail", null);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r9, gj4.y2 r10, com.tencent.mm.protocal.JsapiPermissionWrapper r11) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.d4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b3 A[Catch: Exception -> 0x00fd, TRY_ENTER, TryCatch #0 {Exception -> 0x00fd, blocks: (B:67:0x006d, B:70:0x0086, B:73:0x00b3, B:75:0x00ba, B:74:0x00b7), top: B:82:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b7 A[Catch: Exception -> 0x00fd, TryCatch #0 {Exception -> 0x00fd, blocks: (B:67:0x006d, B:70:0x0086, B:73:0x00b3, B:75:0x00ba, B:74:0x00b7), top: B:82:0x006d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d5(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r18, gj4.y2 r19, com.tencent.mm.protocal.JsapiPermissionWrapper r20) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.d5(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean e(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        if (!y0Var.J6("nfcIsConnect", 4001, new Bundle())) {
            return true;
        }
        y0Var.j5(y2Var, "nfcIsConnect:connect", null);
        return true;
    }

    public static boolean e0(y0 y0Var, gj4.y2 y2Var) {
        String currentUrl;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("useridlist");
        String str2 = (String) y2Var.f247333a.get("chatname");
        String str3 = (String) y2Var.f247333a.get("chatscene");
        try {
            currentUrl = y0Var.f175455x.getCurrentUrl();
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "exception in get currentUrl %s", e16.getMessage());
            currentUrl = null;
        }
        String strC = y0Var.f175459z.c(currentUrl);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strC == null) {
            strC = "";
        }
        LinkedList linkedList = new LinkedList();
        String[] strArrSplit = str.split(";");
        if (strArrSplit == null || strArrSplit.length <= 0) {
            y0Var.j5(y2Var, "openEnterpriseChat:fail", null);
            return false;
        }
        for (String str4 : strArrSplit) {
            linkedList.add(str4);
        }
        cu0.y yVarMa = bu0.x2.ma();
        r7 r7Var = new r7(y0Var, y2Var, str3);
        yVarMa.getClass();
        rg0.j1.n().f345592b.g(new cu0.m0(strC, str2, linkedList, r7Var));
        return true;
    }

    public static boolean e1(y0 y0Var, gj4.y2 y2Var) {
        boolean z16;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("appId");
        String str2 = (String) y2Var.f247333a.get(gl.d4.COL_LOCALID);
        Object obj = y2Var.f247333a.get("isShowProgressTips");
        if (obj != null) {
            try {
                z16 = com.tencent.mm.sdk.platformtools.x8.O(obj.toString(), 0) == 1;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "Exception has occured : %s", e16.getMessage());
            }
        } else {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "uploadMediaFile, appid = %s, localid = %s, isShowProgressTips(%s)", str, str2, Boolean.valueOf(z16));
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "appId or localid is null or nil.", null);
            y0Var.j5(y2Var, "uploadMediaFile:fail_missing arguments", null);
        } else {
            gj4.e3.a(y2Var.f247563h, false, null, str);
            WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str2);
            if (webViewJSSDKFileItemB == null) {
                y0Var.j5(y2Var, "uploadMediaFile:fail", null);
            } else {
                int i16 = webViewJSSDKFileItemB.f172710n;
                if (i16 == 1) {
                    y0Var.e7(y2Var, str, str2, 20301, 202, 2, "uploadMediaFile", z16);
                } else if (i16 != 4) {
                    y0Var.f7(y2Var, str, str2, 20303, 202, 2, "uploadMediaFile", z16);
                } else {
                    y0Var.f7(y2Var, str, str2, CdnLogic.kMediaTypeAppVideo, 202, 2, "uploadMediaFile", z16);
                }
            }
        }
        return true;
    }

    public static boolean e2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        mh4.q0 q0VarGa = com.tencent.mm.plugin.webview.modeltools.z.ga();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.d0 d0Var = (com.tencent.mm.plugin.websearch.d0) q0VarGa;
        d0Var.getClass();
        HashMap map2 = new HashMap();
        map2.put("errcode", 0);
        map2.put("msg", oa.b.SUCCESS);
        if (map != null) {
            int iD = com.tencent.mm.plugin.websearch.o1.d(map, "limit", 3);
            int iD2 = com.tencent.mm.plugin.websearch.o1.d(map, "webview_instance_id", -1);
            if (iD2 > 0) {
                String str = String.valueOf(iD2) + '_' + String.valueOf(com.tencent.mm.sdk.platformtools.x8.i1() / 300);
                HashMap map3 = (HashMap) d0Var.f171496g;
                int iIntValue = map3.containsKey(str) ? ((Integer) map3.get(str)).intValue() : 0;
                if (iIntValue < iD) {
                    ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).aa(40);
                    map3.put(str, Integer.valueOf(iIntValue + 1));
                } else {
                    map2.put("errcode", -1);
                    map2.put("msg", "fail:over call");
                }
            }
        } else {
            ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).aa(40);
        }
        y0Var.j5(y2Var, "updateWASearchTemplate:succ", map2);
        return true;
    }

    public static boolean e3(y0 y0Var, gj4.y2 y2Var) {
        Map mapR6 = y0Var.r6(y2Var);
        if (mapR6 == null) {
            return true;
        }
        ob0.o oVar = (ob0.o) bv4.n0.c(ob0.o.class);
        MMActivity mMActivity = (MMActivity) y0Var.f175432d;
        ((nb0.q) oVar).getClass();
        mq4.z.g(mMActivity, "selectPayment", mapR6, 69, y0Var);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r13, gj4.y2 r14, com.tencent.mm.protocal.JsapiPermissionWrapper r15) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.e4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean e5(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetRecevieBizHongBaoRequest", null);
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        if (!(y0Var.f175432d instanceof MMActivity)) {
            return true;
        }
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        Intent intent = new Intent();
        intent.putExtra("key_way", 3);
        intent.putExtra("appId", walletJsapiData.f181669d);
        intent.putExtra("timeStamp", walletJsapiData.f181673h);
        intent.putExtra("nonceStr", walletJsapiData.f181672g);
        intent.putExtra("packageExt", walletJsapiData.f181674i);
        intent.putExtra("signtype", walletJsapiData.f181671f);
        intent.putExtra("paySignature", walletJsapiData.f181678p);
        intent.putExtra("url", walletJsapiData.f181680r);
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        oq4.l.n(y0Var.f175432d, "luckymoney", ".ui.LuckyMoneyBusiReceiveUI", intent, 22);
        return true;
    }

    public static boolean f(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        if (!y0Var.J6("nfcConnect", 4002, new Bundle())) {
            return true;
        }
        y0Var.j5(y2Var, "nfcConnect:connect", null);
        return true;
    }

    public static boolean f0(y0 y0Var, gj4.y2 y2Var) {
        String currentUrl;
        y0Var.getClass();
        try {
            currentUrl = y0Var.f175455x.getCurrentUrl();
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "exception in get currentUrl %s", e16.getMessage());
            currentUrl = null;
        }
        String strC = y0Var.f175459z.c(currentUrl);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strC == null) {
            strC = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
            y0Var.j5(y2Var, "openEnterpriseContact:fail", null);
        }
        com.tencent.mm.plugin.webview.model.z0 z0Var = new com.tencent.mm.plugin.webview.model.z0(strC, currentUrl, y2Var.f247333a);
        rg0.j1.d().a(1393, new u7(y0Var, y2Var, y0Var));
        rg0.j1.d().g(z0Var);
        Context context = y0Var.f175432d;
        y0Var.f175435g = tw4.e1.P(context, js4.m.a(context).getString(R.string.yv), js4.m.a(y0Var.f175432d).getString(R.string.zq), true, true, new v7(y0Var, z0Var));
        return true;
    }

    public static boolean f1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        String strTrim = y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).toString().trim();
        if (!strTrim.equals("expose")) {
            y0Var.j5(y2Var, "openSecurityView fail, scene error : ".concat(strTrim), null);
        } else if (y2Var.f247333a.get("userData") != null) {
            try {
                JSONObject jSONObject = (JSONObject) new JSONTokener(y2Var.f247333a.get("userData").toString()).nextValue();
                Intent intent = new Intent();
                intent.putExtra("sns_permission_userName", jSONObject.get("userName").toString());
                intent.putExtra("sns_permission_anim", true);
                intent.putExtra("sns_permission_block_scene", 1);
                intent.setFlags(536870912);
                oq4.l.j(y0Var.f175432d, "sns", ".ui.SnsPermissionUI", intent, null);
                y0Var.j5(y2Var, "openSecurityView ok", null);
            } catch (JSONException unused) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "openSecurityView error, userData not in json", null);
                y0Var.j5(y2Var, "openSecurityView error,userData not in json", null);
            }
        } else {
            y0Var.j5(y2Var, "openSecurityView fail, no userData", null);
        }
        return true;
    }

    public static boolean f2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        String strE = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "userName");
        String strE2 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "appId");
        boolean zC = com.tencent.mm.plugin.websearch.o1.c(y2Var.f247333a, "fakeNative", false);
        boolean zC2 = com.tencent.mm.plugin.websearch.o1.c(y2Var.f247333a, "preloadEnv", false);
        int iD = com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "preload search weapp, username[%s], appId[%s], preloadEnv[%b], fakeNative[%b], scene[%s]\u3002", strE, strE2, Boolean.valueOf(zC2), Boolean.valueOf(zC), Integer.valueOf(iD));
        if (strE.length() > 0) {
            ((com.tencent.mm.plugin.appbrand.service.m5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m5.class)).t7(strE, iD);
        }
        if (zC2) {
            if (zC) {
                ((com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class)).ze(com.tencent.mm.plugin.appbrand.service.r5.E);
            } else if (strE2.length() > 0) {
                ((com.tencent.mm.plugin.appbrand.service.q4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.q4.class)).Tf(strE2);
            }
        }
        y0Var.j5(y2Var, "preloadSearchWeapp:succ", null);
        return true;
    }

    public static boolean f3(y0 y0Var, gj4.y2 y2Var) {
        Map mapR6 = y0Var.r6(y2Var);
        if (mapR6 == null) {
            return true;
        }
        ob0.o oVar = (ob0.o) bv4.n0.c(ob0.o.class);
        MMActivity mMActivity = (MMActivity) y0Var.f175432d;
        ((nb0.q) oVar).getClass();
        mq4.z.g(mMActivity, "entrustAuthorization", mapR6, 69, y0Var);
        return true;
    }

    public static boolean f4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doChooseCard JSOAUTH", null);
        String str = (String) y2Var.f247333a.get(ConstantsKinda.INTENT_LITEAPP_APPID);
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("location_id"), 0);
        String str2 = (String) y2Var.f247333a.get("sign_type");
        String str3 = (String) y2Var.f247333a.get("card_sign");
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("time_stamp"), 0);
        String str4 = (String) y2Var.f247333a.get("nonce_str");
        String str5 = (String) y2Var.f247333a.get("card_id");
        String str6 = (String) y2Var.f247333a.get("card_type");
        if ("INVOICE".equalsIgnoreCase(str6)) {
            y0Var.j5(y2Var, "choose_card:fail", new HashMap());
            return false;
        }
        int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("can_multi_select"), 0);
        gj4.e3.a(y2Var.f247563h, false, null, str);
        Intent intent = new Intent();
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_APPID, str);
        intent.putExtra("shop_id", iO);
        intent.putExtra("sign_type", str2);
        intent.putExtra("card_sign", str3);
        intent.putExtra("time_stamp", iO2);
        intent.putExtra("nonce_str", str4);
        intent.putExtra("card_tp_id", str5);
        intent.putExtra("card_type", str6);
        intent.putExtra("can_multi_select", iO3);
        intent.putExtra("key_from_scene", 7);
        Context context = y0Var.f175432d;
        if (context instanceof MMActivity) {
            ((MMActivity) context).mmSetOnActivityResultCallback(y0Var);
            oq4.l.o(y0Var.f175432d, "card", ".ui.CardListSelectedUI", intent, 13, false);
        }
        return true;
    }

    public static boolean f5(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        if (y0Var.f175432d == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "context is null", null);
            y0Var.j5(y2Var, "openMyDeviceProfile:fail", null);
            return true;
        }
        String str = (String) y2Var.f247333a.get("deviceType");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "deviceType is null", null);
            y0Var.j5(y2Var, "openMyDeviceProfile:fail_no deviceType", null);
            return true;
        }
        String str2 = (String) y2Var.f247333a.get("deviceId");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "deviceId is null", null);
            y0Var.j5(y2Var, "openMyDeviceProfile:fail_no deviceId", null);
            return true;
        }
        Intent intent = new Intent();
        if (!(y0Var.f175432d instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("device_type", str);
        intent.putExtra(TPDownloadProxyEnum.USER_DEVICE_ID, str2);
        oq4.l.j(y0Var.f175432d, "exdevice", ".ui.ExdeviceDeviceProfileUI", intent, null);
        y0Var.j5(y2Var, "openMyDeviceProfile:ok", null);
        return true;
    }

    public static boolean g(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        if (!y0Var.J6("nfcTransceive", 4002, new Bundle())) {
            return true;
        }
        Bundle bundle = new Bundle();
        bundle.putString("apdu", (String) y2Var.f247333a.get("apdu"));
        Bundle bundleI6 = y0Var.I6("nfcTransceive", WearableStatusCodes.DATA_ITEM_TOO_LARGE, bundle);
        if (bundleI6 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "[NFC] nfcGetId callback fail!", null);
            y0Var.j5(y2Var, "nfcTransceive:fail", null);
            return true;
        }
        HashMap map = new HashMap();
        map.put("result", bundleI6.getString("result"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[NFC] nfcTransceive result : " + bundleI6.getString("result"), null);
        y0Var.j5(y2Var, "nfcTransceive:ok", map);
        return true;
    }

    public static boolean g0(y0 y0Var, gj4.y2 y2Var) throws JSONException {
        String currentUrl;
        y0Var.getClass();
        try {
            currentUrl = y0Var.f175455x.getCurrentUrl();
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "exception in get currentUrl %s", e16.getMessage());
            currentUrl = null;
        }
        String strC = y0Var.f175459z.c(currentUrl);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strC == null) {
            strC = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
            y0Var.j5(y2Var, "selectEnterpriseContact:fail", null);
        }
        y2Var.f247333a.put("groupId", "");
        y2Var.f247333a.put(AppMeasurement.Param.TIMESTAMP, "");
        y2Var.f247333a.put("nonceStr", "");
        y2Var.f247333a.put("signature", "");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray((String) y2Var.f247333a.get("type"));
            jSONObject.put("fromDepartmentId", com.tencent.mm.sdk.platformtools.x8.D1((String) y2Var.f247333a.get("fromDepartmentId"), 0));
            jSONObject.put("mode", (String) y2Var.f247333a.get("mode"));
            jSONObject.put("type", jSONArray);
            String str = (String) y2Var.f247333a.get("selectedDepartmentIds");
            if (str != null) {
                jSONObject.put("selectedDepartmentIds", new JSONArray(str));
            }
            String str2 = (String) y2Var.f247333a.get("selectedUserIds");
            if (str2 != null) {
                jSONObject.put("selectedUserIds", new JSONArray(str2));
            }
            y2Var.f247333a.put("params", jSONObject);
        } catch (NumberFormatException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSelectEnterpriseContact ex: %s", e17.getMessage());
        } catch (JSONException e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSelectEnterpriseContact ex: %s", e18.getMessage());
        }
        com.tencent.mm.plugin.webview.model.z0 z0Var = new com.tencent.mm.plugin.webview.model.z0(strC, currentUrl, y2Var.f247333a);
        w7 w7Var = new w7(y0Var, y2Var, y0Var);
        rg0.j1.d().a(1393, w7Var);
        rg0.j1.d().g(z0Var);
        Context context = y0Var.f175432d;
        y0Var.f175435g = tw4.e1.P(context, js4.m.a(context).getString(R.string.yv), js4.m.a(y0Var.f175432d).getString(R.string.zq), true, true, new x7(y0Var, z0Var, w7Var));
        return true;
    }

    public static boolean g2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        String string = y2Var.f247333a.get("list").toString();
        LinkedList linkedList = new LinkedList();
        try {
            JSONArray jSONArray = new JSONArray(string);
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                if (jSONObjectOptJSONObject != null) {
                    jn4 jn4Var = new jn4();
                    jn4Var.f402575d = jSONObjectOptJSONObject.optInt("cmdId");
                    String strOptString = jSONObjectOptJSONObject.optString("cmdBuffer");
                    if (TextUtils.isEmpty(strOptString)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doUxSearchOpLog cmdId " + jn4Var.f402575d + " , cmdBuffer is empty", null);
                    } else {
                        jn4Var.f402576e = new com.tencent.mm.protobuf.g(strOptString.getBytes());
                        linkedList.add(jn4Var);
                    }
                }
            }
        } catch (JSONException e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", com.tencent.mm.sdk.platformtools.c4.c(e16), null);
        }
        HashMap map = new HashMap();
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put("reqId", Long.valueOf(jCurrentTimeMillis));
        if (!linkedList.isEmpty()) {
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new gu6();
            lVar.f66575b = new hu6();
            lVar.f66576c = "/cgi-bin/mmux-bin/wxaapp/wxaapp_opsearch";
            lVar.f66577d = 1865;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            ((gu6) oVarA.f66620a.f66594a).f400318d = linkedList;
            com.tencent.mm.modelbase.c3.d(oVarA, new a8(y0Var, jCurrentTimeMillis), false);
        }
        y0Var.j5(y2Var, "uxSearchOpLog:succ", map);
        return true;
    }

    public static boolean g3(y0 y0Var, gj4.y2 y2Var) throws JSONException {
        y0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            if (y2Var.f247333a.get("style") != null) {
                jSONObject.put("style", y2Var.f247333a.get("style"));
            }
        } catch (Exception unused) {
        }
        tb0.b1 b1Var = (tb0.b1) bv4.n0.c(tb0.b1.class);
        String string = jSONObject.toString();
        ((sb0.c3) b1Var).getClass();
        y0Var.j5(y2Var, "doVibrateShort:".concat(ti4.k0.f364830a.e(string) ? "ok" : "fail"), null);
        return true;
    }

    public static boolean g4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doChooseInvoice JSOAUTH", null);
        String str = (String) y2Var.f247333a.get("appId");
        String str2 = (String) y2Var.f247333a.get("signType");
        String str3 = (String) y2Var.f247333a.get("cardSign");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get(AppMeasurement.Param.TIMESTAMP), 0);
        String str4 = (String) y2Var.f247333a.get("nonceStr");
        Intent intent = new Intent();
        intent.putExtra(ConstantsKinda.INTENT_LITEAPP_APPID, str);
        intent.putExtra("sign_type", str2);
        intent.putExtra("card_sign", str3);
        intent.putExtra("time_stamp", iO);
        intent.putExtra("nonce_str", str4);
        intent.putExtra("can_multi_select", 1);
        intent.putExtra("card_type", "INVOICE");
        intent.putExtra("key_from_scene", 7);
        Context context = y0Var.f175432d;
        if (context instanceof MMActivity) {
            ((MMActivity) context).mmSetOnActivityResultCallback(y0Var);
            oq4.l.o(y0Var.f175432d, "card", ".ui.CardListSelectedUI", intent, 36, false);
        }
        return true;
    }

    public static boolean h(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        if (y0Var.J6("nfcBatchTransceive", 4002, new Bundle())) {
            Bundle bundle = new Bundle();
            bundle.putString("apdus", (String) y2Var.f247333a.get("apdus"));
            bundle.putBoolean("breakIfFail", com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("breakIfFail"), 1) == 1);
            Bundle bundleI6 = y0Var.I6("nfcBatchTransceive", WearableStatusCodes.INVALID_TARGET_NODE, bundle);
            if (bundleI6 != null) {
                HashMap map = new HashMap();
                map.put("result", bundleI6.getString("result"));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[NFC] nfcBatchTransceive result : " + bundleI6.getString("result"), null);
                y0Var.j5(y2Var, "nfcBatchTransceive:ok", map);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "[NFC] nfcGetId callback fail!", null);
                y0Var.j5(y2Var, "nfcBatchTransceive:fail", null);
            }
        }
        return true;
    }

    public static boolean h0(y0 y0Var, gj4.y2 y2Var) {
        if (y0Var.f175455x == null) {
            y0Var.j5(y2Var, "sendEnterpriseChat:fail", null);
            return true;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("enterprise_action", "enterprise_get_context_bizchat");
            Bundle bundleF1 = y0Var.f175455x.f1(71, bundle);
            String string = bundleF1.getString("enterprise_context_biz");
            long j16 = bundleF1.getLong("enterprise_context_bizchatid", -1L);
            if (com.tencent.mm.sdk.platformtools.x8.K0(string) || j16 < 0) {
                y0Var.j5(y2Var, "sendEnterpriseChat:fail_not in enterprise chat", null);
            } else {
                String str = (String) y2Var.f247333a.get("type");
                if (MimeTypes.BASE_TYPE_TEXT.equals(str)) {
                    y0Var.e6(y2Var, string, j16);
                } else if ("link".equals(str)) {
                    y0Var.d6(y2Var, string, j16);
                } else {
                    y0Var.j5(y2Var, "sendEnterpriseChat:fail_params error", null);
                }
            }
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "clear webview cache fail : %s", e16.getMessage());
            y0Var.j5(y2Var, "sendEnterpriseChat:fail", null);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00da A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #0 {all -> 0x00e1, blocks: (B:123:0x00cd, B:126:0x00da), top: B:166:0x00cd }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00fb A[Catch: all -> 0x0164, TRY_LEAVE, TryCatch #2 {all -> 0x0164, blocks: (B:132:0x00ef, B:134:0x00fb), top: B:170:0x00ef }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0183 A[Catch: all -> 0x018a, TRY_LEAVE, TryCatch #4 {all -> 0x018a, blocks: (B:154:0x0177, B:156:0x0183), top: B:174:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean h1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r13, gj4.y2 r14, com.tencent.mm.protocal.JsapiPermissionWrapper r15) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.h1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean h2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        Bundle bundle = new Bundle();
        bundle.putString("widgetId", (String) y2Var.f247333a.get("widgetId"));
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = y0Var.f175455x;
            if (z0Var != null) {
                z0Var.callback(100001, bundle);
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doOpenSearchWAWidgetLogView exception" + e16.getMessage(), null);
        }
        y0Var.j5(y2Var, "openSearchWAWidgetLogView:ok", null);
        return true;
    }

    public static boolean h3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        String str2 = (String) y2Var.f247333a.get("panelShowType");
        String str3 = (String) y2Var.f247333a.get("mode");
        String str4 = (String) y2Var.f247333a.get("businessId");
        Object obj = y2Var.f247333a.get("diffWecoinCount");
        long jU = obj != null ? com.tencent.mm.sdk.platformtools.x8.U((String) obj, 0L) : 0L;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            d4 d4Var = new d4(y0Var, y2Var);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3) || "1".equals(str3)) {
                af4.n nVar = new af4.n();
                nVar.f2917b = com.tencent.mm.sdk.platformtools.x8.D1(str4, 0);
                nVar.f2916a = Integer.parseInt(str);
                af4.l.a(str2);
                nVar.f2918c = "";
                nVar.f2919d = d4Var;
                nVar.f2922g = af4.m.COMMON_CHARGE;
                nVar.f2926k = jU;
                ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).d((MMActivity) y0Var.f175432d, nVar);
            } else if ("2".equals(str3)) {
                String str5 = (String) y2Var.f247333a.get("customCount");
                String str6 = (String) y2Var.f247333a.get("productId");
                String str7 = (String) y2Var.f247333a.get("agreementVersion");
                if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[WeCoin] doBuyWCCoin customCount is null", null);
                    y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
                } else if (com.tencent.mm.sdk.platformtools.x8.K0(str6)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[WeCoin] doBuyWCCoin productId is null", null);
                    y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
                } else if (com.tencent.mm.sdk.platformtools.x8.K0(str7)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[WeCoin] doBuyWCCoin agreementVersion is null", null);
                    y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
                } else {
                    af4.n nVar2 = new af4.n();
                    nVar2.f2917b = com.tencent.mm.sdk.platformtools.x8.D1(str4, 0);
                    nVar2.f2921f = str6;
                    nVar2.f2923h = Long.parseLong(str5);
                    nVar2.f2920e = Integer.parseInt(str7);
                    nVar2.f2916a = Integer.parseInt(str);
                    nVar2.f2918c = "";
                    nVar2.f2919d = d4Var;
                    nVar2.f2922g = af4.m.DIRECT_CHARGE;
                    af4.l.a(str2);
                    nVar2.f2926k = jU;
                    ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).d((MMActivity) y0Var.f175432d, nVar2);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "mode not right", null);
                y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
            }
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[WeCoin] doBuyWCCoin scene is null", null);
        y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
        return false;
    }

    public static boolean h4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("card_list");
        String str2 = (String) y2Var.f247333a.get("src_username");
        String str3 = (String) y2Var.f247333a.get("url");
        String str4 = (String) y2Var.f247333a.get("consumedCardId");
        String str5 = (String) y2Var.f247333a.get("tempalate_id");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doBatchAddCard consumedCardId %s", str4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doBatchAddCard %s", y2Var.f247333a.toString());
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("webview_scene"), 0);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("stastic_scene"), 0);
        int i16 = iO == 25 ? 16 : 7;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doBatchAddCard src_username is %s, scene is %d, stasticScene is %d", str2, Integer.valueOf(i16), Integer.valueOf(iO2));
        Intent intent = new Intent();
        intent.putExtra("key_in_card_list", str);
        intent.putExtra("key_from_scene", i16);
        intent.putExtra("key_stastic_scene", iO2);
        intent.putExtra("src_username", str2);
        intent.putExtra("js_url", str3);
        intent.putExtra("key_consumed_card_id", str4);
        intent.putExtra("key_template_id", str5);
        Context context = y0Var.f175432d;
        if (!(context instanceof MMActivity)) {
            return true;
        }
        ((MMActivity) context).mmSetOnActivityResultCallback(y0Var);
        oq4.l.o(y0Var.f175432d, "card", ".ui.CardAddEntranceUI", intent, 16, false);
        return true;
    }

    public static boolean i(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        Bundle bundle = new Bundle();
        if (!y0Var.J6("nfcGetId", 4002, bundle)) {
            return true;
        }
        Bundle bundleI6 = y0Var.I6("nfcGetId", WearableStatusCodes.ASSET_UNAVAILABLE, bundle);
        if (bundleI6 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "[NFC] nfcGetId callback fail!", null);
            y0Var.j5(y2Var, "nfcGetId:fail", null);
            return true;
        }
        HashMap map = new HashMap();
        map.put(gl.d4.COL_ID, bundleI6.getString(gl.d4.COL_ID));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[NFC] nfcGetId result : " + bundleI6.getString(gl.d4.COL_ID), null);
        y0Var.j5(y2Var, "nfcGetId:ok", map);
        return true;
    }

    public static boolean i0(y0 y0Var, gj4.y2 y2Var) {
        String currentUrl;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("chatId");
        String str2 = (String) y2Var.f247333a.get("chatType");
        try {
            currentUrl = y0Var.f175455x.getCurrentUrl();
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "exception in get currentUrl %s", e16.getMessage());
            currentUrl = null;
        }
        String strC = y0Var.f175459z.c(currentUrl);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strC == null) {
            strC = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2) || com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
            y0Var.j5(y2Var, "enterEnterpriseChat:fail_params error", null);
            return true;
        }
        cu0.y yVarMa = bu0.x2.ma();
        s7 s7Var = new s7(y0Var, y2Var);
        yVarMa.getClass();
        rg0.j1.n().f345592b.g(new cu0.f0(strC, str, str2, s7Var));
        return true;
    }

    public static boolean i1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("toUsername");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = (String) y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) y2Var.f247333a.get("type");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) y2Var.f247333a.get("allowBackCamera");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) y2Var.f247333a.get("showOther");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = (String) y2Var.f247333a.get("avatarUrl");
        if (str6 == null) {
            str6 = "";
        }
        String str7 = (String) y2Var.f247333a.get("context");
        if (str7 == null) {
            str7 = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doStartVoipCS,toUserName:" + str + ",scene:" + str2 + ",type:" + str3 + ",allowBackCamera:" + str4 + ",showOther:" + str5 + ",avatarUrl:" + str6 + ",voipCSContext:" + str7, null);
        String str8 = (String) y2Var.f247333a.get("appId");
        if (str8 == null || str8.equals("") || str.equals("")) {
            y0Var.j5(y2Var, "startVoipCall:param invalid", null);
            return true;
        }
        y0Var.V = y2Var;
        y0Var.W.alive();
        if (str.equals("testacs")) {
            Intent intent = new Intent();
            intent.putExtra("voipCSBizId", "gh_e8b085bb67e0");
            intent.putExtra("voipCSAppId", "wx1224160e0adcefd6");
            oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "voip_cs", ".ui.VoipCSMainUI", intent, null);
            return true;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("voipCSBizId", str);
        intent2.putExtra("voipCSScene", str2);
        intent2.putExtra("voipCSType", str3);
        intent2.putExtra("voipCSAppId", str8);
        intent2.putExtra("voipCSAllowBackCamera", str4);
        intent2.putExtra("voipCSShowOther", str5);
        intent2.putExtra("voipCSAvatarUrl", str6);
        intent2.putExtra("voipCSContext", str7);
        com.tencent.mm.plugin.webview.ui.tools.z0.e(intent2.getExtras(), "voip_cs", ".ui.VoipCSMainUI", y0Var.f175455x, new v5(y0Var, intent2));
        return true;
    }

    public static boolean i2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get(gl.d4.COL_USERNAME);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "open_biz_chat:param_err", null);
        } else {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            if (d3VarN == null || !d3VarN.o2()) {
                y0Var.j5(y2Var, "open_biz_chat:not biz username", null);
            } else if (d3VarN.u2()) {
                String str2 = y2Var.f247333a.containsKey("modalMode") ? (String) y2Var.f247333a.get("modalMode") : null;
                String str3 = y2Var.f247333a.containsKey("referInfo") ? (String) y2Var.f247333a.get("referInfo") : null;
                Intent intent = new Intent();
                intent.putExtra("Chat_User", str);
                intent.putExtra("finish_direct", true);
                if (str3 != null) {
                    intent.putExtra("key_biz_half_screen_chat_refer_info", str3);
                }
                if ("1".equals(str2)) {
                    intent.putExtra("key_biz_half_screen_chat_style", true);
                    intent.addFlags(67108864);
                    intent.addFlags(268435456);
                    oq4.l.u(y0Var.f175432d, ".ui.chatting.BizHalfScreenChattingUI", intent, null);
                    try {
                        if (y0Var.f175455x != null) {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("forbid_response_kb_state_when_inactive", true);
                            y0Var.f175455x.f1(305, bundle);
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "doOpenBizChat", new Object[0]);
                    }
                } else {
                    oq4.l.u(y0Var.f175432d, ".ui.chatting.ChattingUI", intent, null);
                }
                y0Var.j5(y2Var, "open_biz_chat:ok", null);
            } else {
                y0Var.j5(y2Var, "open_biz_chat:unfollow", null);
            }
        }
        return true;
    }

    public static boolean i3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) ((HashMap) y2Var.f247333a).get("buff");
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[WeCoin] doConsumeWCCoin rawPrepareBuffParams is null", null);
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
            return false;
        }
        byte[] bArrDecode = Base64.decode(str, 2);
        String str2 = (String) ((HashMap) y2Var.f247333a).get("businessId");
        String str3 = (String) ((HashMap) y2Var.f247333a).get("mode");
        String str4 = (String) ((HashMap) y2Var.f247333a).get("productWecoinPrice");
        String str5 = (String) ((HashMap) y2Var.f247333a).get("productTitle");
        String str6 = (String) ((HashMap) y2Var.f247333a).get("productTitleInsufficient");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[WeCoin] doConsumeWCCoin businessId is null", null);
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
            return false;
        }
        ge4.l lVar = new ge4.l(com.tencent.mm.sdk.platformtools.x8.D1(str2, 0), (MMActivity) y0Var.f175432d, new e4(y0Var, y2Var), new f4(y0Var, y2Var), new g4(y0Var, y2Var));
        lVar.f237859g = bArrDecode;
        if ("2".equals(str3)) {
            lVar.f237858f = ge4.k.f237850e;
            kotlin.jvm.internal.o.g(str5, "<set-?>");
            lVar.f237860h = str5;
            kotlin.jvm.internal.o.g(str6, "<set-?>");
            lVar.f237861i = str6;
            lVar.f237862j = com.tencent.mm.sdk.platformtools.x8.D1(str4, 0);
            String str7 = (String) ((HashMap) y2Var.f247333a).get("productWecoinRealPrice");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str7)) {
                kotlin.jvm.internal.o.g(str7, "<set-?>");
                lVar.f237863k = str7;
            }
            String str8 = (String) ((HashMap) y2Var.f247333a).get("consumeTipsWording");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str8)) {
                try {
                    JSONArray jSONArray = new JSONArray(str8);
                    int length = jSONArray.length();
                    String[] strArr = new String[length];
                    for (int i16 = 0; i16 < length; i16++) {
                        strArr[i16] = jSONArray.optString(i16);
                    }
                    List listAsList = Arrays.asList(strArr);
                    kotlin.jvm.internal.o.g(listAsList, "<set-?>");
                    lVar.f237864l = listAsList;
                } catch (JSONException unused) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "json parse fail", null);
                    y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
                    return false;
                }
            }
        }
        ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).getClass();
        new cf4.u(lVar).f();
        return true;
    }

    public static boolean i4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH);
        String str2 = (String) y2Var.f247333a.get("title_cn");
        String str3 = (String) y2Var.f247333a.get("title_eng");
        String str4 = (String) y2Var.f247333a.get("ok_cn");
        String str5 = (String) y2Var.f247333a.get("ok_eng");
        String str6 = (String) y2Var.f247333a.get("cancel_cn");
        String str7 = (String) y2Var.f247333a.get("cancel_eng");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doSetCloseWindowConfirmDialogInfo, switch value : %s, title_cn : %s, title_eng : %s, ok_cn : %s,  ok_eng : %s,  cancel_cn : %s,  cancel_eng : %s", str, str2, str3, str4, str5, str6, str7);
        Bundle bundle = new Bundle();
        bundle.putString("close_window_confirm_dialog_switch", str);
        bundle.putString("close_window_confirm_dialog_title_cn", str2);
        bundle.putString("close_window_confirm_dialog_title_eng", str3);
        bundle.putString("close_window_confirm_dialog_ok_cn", str4);
        bundle.putString("close_window_confirm_dialog_ok_eng", str5);
        bundle.putString("close_window_confirm_dialog_cancel_cn", str6);
        bundle.putString("close_window_confirm_dialog_cancel_eng", str7);
        try {
            y0Var.f175455x.callback(13, bundle);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSetCloseWindowConfirmDialogInfo invoke callback failed : %s", e16.getMessage());
        }
        y0Var.j5(y2Var, "setCloseWindowConfirmDialogInfo:ok", null);
        return true;
    }

    public static boolean j(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        Bundle bundle = new Bundle();
        if (!y0Var.J6("nfcGetInfo", 4002, bundle)) {
            return true;
        }
        Bundle bundleI6 = y0Var.I6("nfcGetInfo", WearableStatusCodes.WIFI_CREDENTIAL_SYNC_NO_CREDENTIAL_FETCHED, bundle);
        if (bundleI6 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "[NFC] nfcGetInfo callback fail!", null);
            y0Var.j5(y2Var, "nfcGetInfo:fail", null);
            return true;
        }
        HashMap map = new HashMap();
        map.put("info", bundleI6.getString("info"));
        y0Var.j5(y2Var, "nfcGetInfo:ok", map);
        return true;
    }

    public static boolean j0(y0 y0Var, gj4.y2 y2Var) throws JSONException {
        y0Var.getClass();
        try {
            String strC = y0Var.f175459z.c(y0Var.f175455x.getCurrentUrl());
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (strC == null) {
                strC = "";
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
                y0Var.j5(y2Var, "getEnterpriseChat:fail", null);
            } else {
                Bundle bundle = new Bundle();
                bundle.putString("enterprise_action", "enterprise_get_context_bizchat");
                Bundle bundleF1 = y0Var.f175455x.f1(71, bundle);
                String string = bundleF1.getString("enterprise_context_biz");
                long j16 = bundleF1.getLong("enterprise_context_bizchatid", -1L);
                String str = cu0.r.f206087a;
                String str2 = bu0.x2.ya().G0(j16).field_bizChatServId;
                if (com.tencent.mm.sdk.platformtools.x8.K0(string) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    y0Var.j5(y2Var, "getEnterpriseChat:fail_not in enterprise chat", null);
                } else {
                    t7 t7Var = new t7(y0Var, y2Var);
                    rg0.j1.n().f345592b.a(z41.w.CTRL_INDEX, t7Var);
                    JSONObject jSONObject = new JSONObject();
                    boolean zH = false;
                    try {
                        jSONObject.put("brand_user_name", string);
                        jSONObject.put("bizchat_id", str2);
                        zH = rg0.j1.n().f345592b.h(new bu0.q2(strC, 1, jSONObject.toString(), null), 0);
                    } catch (Exception unused) {
                    }
                    if (!zH) {
                        rg0.j1.n().f345592b.s(z41.w.CTRL_INDEX, t7Var);
                        y0Var.j5(y2Var, "getEnterpriseChat:fail", null);
                    }
                }
            }
        } catch (Exception unused2) {
            y0Var.j5(y2Var, "getEnterpriseChat:fail", null);
        }
        return true;
    }

    public static boolean j1(y0 y0Var, gj4.y2 y2Var) {
        String strK6 = y0Var.k6(y0Var.o6());
        String strG = vn.w0.g(true);
        String strK = vn.w0.k();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strG) || com.tencent.mm.sdk.platformtools.x8.K0(strK6) || com.tencent.mm.sdk.platformtools.x8.K0(strK)) {
            y0Var.j5(y2Var, "getOpenDeviceId:fail", null);
        } else {
            String strA = com.tencent.mm.sdk.platformtools.z2.a(com.tencent.mm.sdk.platformtools.z2.a(strK6 + strG));
            String strA2 = com.tencent.mm.sdk.platformtools.z2.a(com.tencent.mm.sdk.platformtools.z2.a(strK6 + strK));
            HashMap map = new HashMap();
            map.put("deviceid", strA);
            map.put("newDeviceId", strA2);
            y0Var.j5(y2Var, "getOpenDeviceId:ok", map);
        }
        return true;
    }

    public static boolean j2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1((String) y2Var.f247333a.get("x"), 0);
        int iD12 = com.tencent.mm.sdk.platformtools.x8.D1((String) y2Var.f247333a.get("y"), 0);
        String str = (String) y2Var.f247333a.get("eventId");
        Bundle bundle = new Bundle();
        bundle.putString("widgetId", (String) y2Var.f247333a.get("widgetId"));
        bundle.putInt("x", iD1);
        bundle.putInt("y", iD12);
        bundle.putString("eventId", str);
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = y0Var.f175455x;
            if (z0Var != null) {
                z0Var.callback(100002, bundle);
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doTapSearchWAWidgetView exception" + e16.getMessage(), null);
        }
        y0Var.j5(y2Var, "tapSearchWAWidgetView:ok", null);
        return true;
    }

    public static boolean j3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("alwaysDarkMode");
        af4.h hVarE = ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).e(y0Var.f175432d, str != null && str.equals("1"));
        if (hVarE == null) {
            y0Var.j5(y2Var, y2Var.f247564i + ":ok", null);
        } else {
            ((ef4.p1) hVarE).f221061d = new h4(y0Var, y2Var);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean j4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r29, gj4.y2 r30, com.tencent.mm.protocal.JsapiPermissionWrapper r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.j4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean k(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        boolean z16 = false;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("isShowNfcSwitchGuide"), 1) == 1;
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(y0Var.f175432d);
        if (defaultAdapter == null) {
            y0Var.j5(y2Var, "nfcCheckState:nfc_not_support", null);
        } else {
            int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_NFC_OPEN_SWITCH_INT_SYNC, 0)).intValue();
            int iIntValue2 = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_NFC_OPEN_DEFAULT_SWITCH_INT_SYNC, 0)).intValue();
            if (iIntValue == 2 || (iIntValue == 0 && iIntValue2 != 1)) {
                z16 = true;
            }
            if (z16) {
                if (z17) {
                    com.tencent.mm.sdk.platformtools.x3.h(new n7(y0Var, y2Var));
                } else {
                    y0Var.j5(y2Var, "nfcCheckState:nfc_wechat_setting_off", null);
                }
            } else if (defaultAdapter.isEnabled()) {
                y0Var.j5(y2Var, "nfcCheckState:nfc_ok", null);
            } else if (z17) {
                com.tencent.mm.sdk.platformtools.x3.h(new q7(y0Var, y2Var));
            } else {
                y0Var.j5(y2Var, "nfcCheckState:nfc_off", null);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean k0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r23, gj4.y2 r24, com.tencent.mm.protocal.JsapiPermissionWrapper r25) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.k0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean k1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r11, gj4.y2 r12) {
        /*
            r11.getClass()
            java.lang.String r0 = "MicroMsg.MsgHandler"
            r1 = 1
            r2 = 0
            com.tencent.mm.plugin.webview.stub.z0 r3 = r11.f175455x     // Catch: java.lang.Exception -> L98
            r4 = 90000(0x15f90, float:1.26117E-40)
            android.os.Bundle r3 = r3.f1(r4, r2)     // Catch: java.lang.Exception -> L98
            if (r3 == 0) goto La6
            java.lang.String r4 = "webview_get_route_url_list"
            java.lang.String[] r4 = r3.getStringArray(r4)     // Catch: java.lang.Exception -> L98
            java.lang.String r5 = "webview_get_route_url_geta8key_scene"
            int r5 = r3.getInt(r5)     // Catch: java.lang.Exception -> L98
            r6 = 7
            if (r5 == r6) goto L27
            r6 = 56
            if (r5 != r6) goto L3c
        L27:
            java.lang.String r6 = "geta8key_username"
            java.lang.String r3 = r3.getString(r6)     // Catch: java.lang.Exception -> L98
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r3)     // Catch: java.lang.Exception -> L98
            if (r6 != 0) goto L3c
            vj.o r3 = bu0.z.b(r3)     // Catch: java.lang.Exception -> L98
            if (r3 == 0) goto L3c
            java.lang.String r3 = r3.field_appId     // Catch: java.lang.Exception -> L98
            goto L3d
        L3c:
            r3 = r2
        L3d:
            java.lang.String r6 = "routeUrl length = %d, scene = %d, appid = %s"
            r7 = 3
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Exception -> L98
            if (r4 == 0) goto L46
            int r8 = r4.length     // Catch: java.lang.Exception -> L98
            goto L47
        L46:
            r8 = -1
        L47:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Exception -> L98
            r9 = 0
            r7[r9] = r8     // Catch: java.lang.Exception -> L98
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Exception -> L98
            r7[r1] = r8     // Catch: java.lang.Exception -> L98
            r8 = 2
            r7[r8] = r3     // Catch: java.lang.Exception -> L98
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r7)     // Catch: java.lang.Exception -> L98
            if (r4 == 0) goto La6
            int r6 = r4.length     // Catch: java.lang.Exception -> L98
            if (r6 <= 0) goto La6
            java.util.HashMap r6 = new java.util.HashMap     // Catch: java.lang.Exception -> L98
            r6.<init>()     // Catch: java.lang.Exception -> L98
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch: java.lang.Exception -> L98
            r7.<init>()     // Catch: java.lang.Exception -> L98
            int r8 = r4.length     // Catch: java.lang.Exception -> L98
        L6a:
            if (r9 >= r8) goto L74
            r10 = r4[r9]     // Catch: java.lang.Exception -> L98
            r7.put(r10)     // Catch: java.lang.Exception -> L98
            int r9 = r9 + 1
            goto L6a
        L74:
            java.lang.String r4 = "urls"
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Exception -> L98
            r6.put(r4, r7)     // Catch: java.lang.Exception -> L98
            java.lang.String r4 = "scene"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Exception -> L98
            r6.put(r4, r5)     // Catch: java.lang.Exception -> L98
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r3)     // Catch: java.lang.Exception -> L98
            if (r4 != 0) goto L92
            java.lang.String r4 = "appid"
            r6.put(r4, r3)     // Catch: java.lang.Exception -> L98
        L92:
            java.lang.String r3 = "getRouteUrl:ok"
            r11.j5(r12, r3, r6)     // Catch: java.lang.Exception -> L98
            goto Lab
        L98:
            r3 = move-exception
            java.lang.String r3 = r3.getMessage()
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "get routeurl failed ; %s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r3)
        La6:
            java.lang.String r0 = "getRouteUrl:fail"
            r11.j5(r12, r0, r2)
        Lab:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.k1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean k2(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        HashMap map = new HashMap();
        n70.c0 c0Var = (n70.c0) bv4.n0.c(n70.c0.class);
        Context context = y0Var.f175432d;
        ((m70.c0) c0Var).getClass();
        if (com.tencent.mm.pluginsdk.ui.tools.k3.f181294f == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.HeadingPitchService", "HeadingPitchSensorMgr.instance == null, init here", null);
            com.tencent.mm.pluginsdk.ui.tools.k3 k3Var = new com.tencent.mm.pluginsdk.ui.tools.k3();
            com.tencent.mm.pluginsdk.ui.tools.m8.a(k3Var);
            com.tencent.mm.pluginsdk.ui.tools.k3.f181294f = k3Var;
            k3Var.d(context);
            com.tencent.mm.pluginsdk.ui.tools.k3.f181294f = k3Var;
        }
        com.tencent.mm.pluginsdk.ui.tools.k3 k3Var2 = com.tencent.mm.pluginsdk.ui.tools.k3.f181294f;
        map.put("heading", Integer.valueOf(k3Var2.f181296b));
        map.put("pitch", Integer.valueOf(k3Var2.f181297c));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetHeadingAndPitch, heading=[%s], pitch=[%s]", Integer.valueOf(k3Var2.f181296b), Integer.valueOf(k3Var2.f181297c));
        y0Var.j5(y2Var, "get_heading_and_pitch:ok", map);
        return true;
    }

    public static boolean k3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0((String) y2Var.f247333a.get("businessId"))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[WeCoin] doEnterWCCoinHomePage businessId is null", null);
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
            return false;
        }
        ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).i(y0Var.f175432d);
        y0Var.j5(y2Var, y2Var.f247564i + ":ok", null);
        return true;
    }

    public static /* synthetic */ boolean k4(y0 y0Var, gj4.y2 y2Var) {
        y0Var.Y5(y2Var);
        return true;
    }

    public static boolean l(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        ((l20.e) ((m20.e) bv4.n0.c(m20.e.class))).getClass();
        if (!com.tencent.mm.model.gdpr.g.a()) {
            y0Var.s5(y2Var, jsapiPermissionWrapper);
            return true;
        }
        String str = (String) y2Var.f247333a.get(gl.d4.COL_USERNAME);
        ((l20.e) ((m20.e) bv4.n0.c(m20.e.class))).aa(y0Var.f175432d, com.tencent.mm.model.gdpr.a.BIZ, str, new v3(y0Var, y2Var, jsapiPermissionWrapper));
        return true;
    }

    public static boolean l0(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.f175452u = false;
        String str = (String) y2Var.f247333a.get("brandUsername");
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Intent intentA = mh4.l2.a();
        intentA.putExtra("ftsneedkeyboard", true);
        intentA.putExtra("ftsbizscene", 19);
        intentA.putExtra("ftsType", 2);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Map mapB = mh4.l2.b(19, true, 2);
        ((HashMap) mapB).put("userName", str);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        intentA.putExtra("rawUrl", mh4.l2.e(mapB, 0));
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("ftsbizusername", str);
        oq4.l.z(com.tencent.mm.sdk.platformtools.a3.f181960a, intentA, null);
        return false;
    }

    public static boolean l1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("sendId");
        String str2 = (String) y2Var.f247333a.get("receiveId");
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1((String) y2Var.f247333a.get("hbKind"), 0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "openLuckyMoneyDetailView:fail", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "sendId: %s, hbKind: %s", str, Integer.valueOf(iD1));
        Intent intent = new Intent();
        intent.putExtra("key_sendid", str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            intent.putExtra("key_receiveid", str2);
        }
        intent.putExtra("key_jump_from", 4);
        if (iD1 == 2) {
            intent.putExtra("key_hb_kind", iD1);
            oq4.l.j(y0Var.f175432d, "luckymoney", ".ui.LuckyMoneyBusiDetailUI", intent, null);
        } else if (iD1 == 5) {
            intent.putExtra("key_hb_kind", iD1);
            oq4.l.j(y0Var.f175432d, "luckymoney", ".ui.LuckyMoneyBeforeDetailUI", intent, null);
        } else if (iD1 == 6) {
            intent.putExtra("key_hk_scene", 3);
            intent.putExtra("key_hb_kind", iD1);
            oq4.l.j(y0Var.f175432d, "luckymoney", ".hk.ui.LuckyMoneyHKBeforeDetailUI", intent, null);
        } else if (iD1 == 7) {
            intent.putExtra("key_hb_kind", iD1);
            oq4.l.j(y0Var.f175432d, "luckymoney", ".ui.LuckyMoneyBeforeDetailUI", intent, null);
        } else {
            oq4.l.j(y0Var.f175432d, "luckymoney", ".ui.LuckyMoneyBeforeDetailUI", intent, null);
        }
        y0Var.j5(y2Var, "openLuckyMoneyDetailView:ok", null);
        return true;
    }

    public static boolean l2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) s0VarSa;
        r0Var.getClass();
        String str = (String) map.get("query");
        String str2 = (String) map.get("sortedContacts");
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1((String) map.get("offset"), 0);
        int iD12 = com.tencent.mm.sdk.platformtools.x8.D1((String) map.get("count"), 0);
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(map.get("webview_instance_id"), -1);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str2);
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                arrayList.add(jSONArray.optString(i16));
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.FTSWebViewLogic", e16, "", new Object[0]);
        }
        if (r0Var.f171601q == null) {
            r0Var.f171601q = new yh4.f();
        }
        yh4.l lVar = new yh4.l(str, arrayList);
        yh4.l lVar2 = r0Var.f171602r;
        if (lVar2 == null || !lVar2.equals(lVar)) {
            r0Var.f171602r = lVar;
            yh4.f fVar = (yh4.f) r0Var.f171601q;
            ((HashMap) fVar.f436965b).put(lVar, new com.tencent.mm.plugin.websearch.l0(r0Var, iD1, iD12, iO1));
            fVar.c(lVar, fVar.f436968e);
        } else {
            yh4.l lVar3 = r0Var.f171602r;
            if (lVar3.f436976e) {
                r0Var.d(lVar3, iD1, iD12, iO1);
            }
        }
        return false;
    }

    public static boolean l3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        byte[] bArrL = xc3.r.INSTANCE.l();
        if (bArrL == null) {
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
            return false;
        }
        HashMap map = new HashMap(1);
        map.put("data", Base64.encodeToString(bArrL, 2));
        y0Var.j5(y2Var, y2Var.f247564i + ":ok", map);
        return true;
    }

    public static boolean l4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        if (!y0Var.D6()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "Do not in recording state.", null);
            y0Var.j5(y2Var, "stopRecord:fail", null);
            return true;
        }
        String str = (String) y2Var.f247333a.get("appId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "stop record appId : %s", str);
        gj4.e3.a(y2Var.f247563h, false, null, str);
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(y0Var.Y);
        if (webViewJSSDKFileItemB == null || !str.equals(webViewJSSDKFileItemB.f172703d)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "get jssdk file item by id failed or the appid is not corrected, appid is : %s", str);
            y0Var.j5(y2Var, "stopRecord:fail", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new m6(y0Var, webViewJSSDKFileItemB));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "stop record, file name  : %s, file path : %s, localid : %s", webViewJSSDKFileItemB.f172709m, webViewJSSDKFileItemB.f172706g, webViewJSSDKFileItemB.f172704e);
        HashMap map = new HashMap();
        map.put(gl.d4.COL_LOCALID, webViewJSSDKFileItemB.f172704e);
        try {
            y0Var.f175455x.callback(TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION, null);
        } catch (RemoteException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "callback on stop record failed.", null);
        }
        y0Var.j5(y2Var, "stopRecord:ok", map);
        return true;
    }

    public static ArrayList l6(long[] jArr, String str) {
        ArrayList arrayList = new ArrayList();
        if (jArr != null) {
            for (long j16 : jArr) {
                arrayList.add(sn0.g0.ch(str, j16));
            }
        }
        return arrayList;
    }

    public static boolean m(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.f175452u = false;
        com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).c(y2Var.f247333a);
        return false;
    }

    public static boolean m0(y0 y0Var, gj4.y2 y2Var) throws JSONException {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "start doChangePayActivityView", null);
        ChangePayActivityViewEvent changePayActivityViewEvent = new ChangePayActivityViewEvent();
        dl.x1 x1Var = changePayActivityViewEvent.f51379g;
        String str = (String) y2Var.f247333a.get("showInfo");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "changePayActivityView eroor, parse showinfo to jsonarray error", null);
            y0Var.j5(y2Var, "changePayActivityView:fail", null);
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            x1Var.f214530a = jSONObject.getString("buttonTitle");
            String string = jSONObject.getString("isButtonEnable");
            String string2 = jSONObject.getString("isButtonHidden");
            String string3 = jSONObject.getString("isActivityViewHidden");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "isButtonEnable:" + string + " isButtonHidden:" + string2 + " isActivityViewHidden:" + string3, null);
            x1Var.f214531b = com.tencent.mm.sdk.platformtools.x8.O(string, 0) > 0;
            x1Var.f214532c = com.tencent.mm.sdk.platformtools.x8.O(string2, 0) > 0;
            x1Var.f214533d = com.tencent.mm.sdk.platformtools.x8.O(string3, 0) > 0;
            changePayActivityViewEvent.e();
            if (changePayActivityViewEvent.f51380h.f214617a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "changePayActivityView:ok", null);
                y0Var.j5(y2Var, "changePayActivityView:ok", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "changePayActivityView:fail", null);
                y0Var.j5(y2Var, "changePayActivityView:fail", null);
            }
            return true;
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "changePayActivityView eroor, parse showinfo to jsonarray error", null);
            y0Var.j5(y2Var, "changePayActivityView:fail", null);
            return false;
        }
    }

    public static boolean m1(y0 y0Var, gj4.y2 y2Var) throws NumberFormatException {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("transactionId");
        String str2 = (String) y2Var.f247333a.get("transfer_id");
        String str3 = (String) y2Var.f247333a.get("receiverName");
        String str4 = (String) y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String str5 = (String) y2Var.f247333a.get("pic");
        String str6 = (String) y2Var.f247333a.get("description");
        String str7 = (String) y2Var.f247333a.get("left_button_wording");
        String str8 = (String) y2Var.f247333a.get("right_button_wording");
        String str9 = (String) y2Var.f247333a.get("is_open_im");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str9)) {
            str9 = "0";
        }
        int i16 = Integer.parseInt(str9);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str3) || com.tencent.mm.sdk.platformtools.x8.K0(str4) || com.tencent.mm.sdk.platformtools.x8.K0(str5) || com.tencent.mm.sdk.platformtools.x8.K0(str6) || com.tencent.mm.sdk.platformtools.x8.K0(str7) || com.tencent.mm.sdk.platformtools.x8.K0(str8)) {
            y0Var.j5(y2Var, "doResendRemittanceMsg:fail", null);
            return true;
        }
        vm4.i iVar = (vm4.i) bv4.n0.c(vm4.i.class);
        Context context = y0Var.f175432d;
        s4 s4Var = new s4(y0Var, str, str2, str3, i16, y2Var);
        ((rk3.j) iVar).getClass();
        com.tencent.mm.plugin.remittance.ui.c0 c0Var = new com.tencent.mm.plugin.remittance.ui.c0(context);
        ResendMsgInfo resendMsgInfo = new ResendMsgInfo();
        resendMsgInfo.f178374d = str4;
        resendMsgInfo.f178375e = str5;
        resendMsgInfo.f178376f = str6;
        resendMsgInfo.f178377g = str7;
        resendMsgInfo.f178378h = str8;
        c0Var.a(resendMsgInfo, s4Var);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0160 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m2(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r46, gj4.y2 r47) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.m2(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean m3(y0 y0Var, gj4.y2 y2Var) {
        byte[] bytes;
        y0Var.getClass();
        Object obj = y2Var.f247333a.get("rqt");
        if (obj == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "calrqt, dataIn is null.", null);
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
            return false;
        }
        if (obj instanceof String) {
            bytes = ((String) obj).getBytes(Charset.forName(rv.f32703b));
        } else {
            if (!(obj instanceof byte[])) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "calrqt, cannot determine type of rqt data.", null);
                y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
                return false;
            }
            bytes = (byte[]) obj;
        }
        byte[] bArr = bytes;
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        PByteArray pByteArray = new PByteArray();
        if (!xc3.r.INSTANCE.w1(1, bArr, 0, bArr.length, pInt, pInt2, pByteArray)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "calrqt, cannot calculate hash of rqt data.", null);
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
            return false;
        }
        HashMap map = new HashMap(5);
        map.put("k1", Integer.valueOf(pInt.value));
        map.put("k2", Integer.valueOf(pInt2.value));
        map.put("data", Base64.encodeToString(pByteArray.value, 2));
        y0Var.j5(y2Var, y2Var.f247564i + ":ok", map);
        return true;
    }

    public static boolean m4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("appId");
        String str2 = (String) y2Var.f247333a.get(gl.d4.COL_LOCALID);
        gj4.e3.a(y2Var.f247563h, false, null, str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doPlayVoice, appId : %s, localId : %s", str, str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            y0Var.j5(y2Var, "playVoice:fail_missing arguments", null);
            return true;
        }
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str2);
        if (webViewJSSDKFileItemB == null) {
            y0Var.j5(y2Var, "playVoice:fail_arguments error", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new p6(y0Var, webViewJSSDKFileItemB, str2));
        y0Var.j5(y2Var, "playVoice:ok", null);
        return true;
    }

    public static boolean n(final y0 y0Var, final gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.f175452u = false;
        String strE = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, gl.d4.COL_USERNAME);
        String strE2 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "contactUsername");
        String strE3 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "appId");
        String strE4 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "sceneNote");
        ((com.tencent.mm.plugin.appbrand.app.n2) ((com.tencent.mm.plugin.appbrand.service.e5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.e5.class))).da(y0Var.f175432d, strE2, strE, strE3, 5, strE4, new com.tencent.mm.plugin.appbrand.service.d5() { // from class: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0$$b
            @Override // com.tencent.mm.plugin.appbrand.service.d5
            public final void onResult(int i16, String str) {
                y0 y0Var2 = this.f175470a;
                y0Var2.getClass();
                HashMap map = new HashMap();
                map.put("retCode", Integer.valueOf(i16));
                map.put("errMsg", str);
                y0Var2.j5(y2Var, "enterWeappContact:ok", map);
            }
        });
        return true;
    }

    public static boolean n0(y0 y0Var, gj4.y2 y2Var) {
        Context context;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("cardType");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (context = y0Var.f175432d) == null) {
            y0Var.j5(y2Var, "scanLicence:fail", null);
        } else if (!y0Var.D.b(str, context, new z3(y0Var, str, y2Var))) {
            HashMap map = new HashMap(1);
            map.put("cardType", str);
            y0Var.j5(y2Var, "scanLicence:type not supported", map);
        }
        return true;
    }

    public static boolean n1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doRecordVideo()", null);
        y0Var.z5(y2Var, 1);
        return true;
    }

    public static boolean n2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        int iD = com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        boolean z16 = 84 == iD;
        boolean z17 = 132 == iD;
        if (!z16 && !z17 && !((HashMap) y2Var.f247333a).containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            iD = 33;
        }
        HashMap map = new HashMap();
        map.put("query", com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "query"));
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(iD));
        map.put("thirdExtParam", ((HashMap) y2Var.f247333a).get("thirdExtParam"));
        map.put("type", Integer.valueOf(com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, "type", 0)));
        map.put("extReqParams", com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "extReqParams"));
        if (((HashMap) y2Var.f247333a).containsKey("url")) {
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171495f = new rx6();
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171495f.f409389e = new gm();
            ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171495f.f409389e.f400042p = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "url");
        }
        if (z16) {
            ((com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa()).getClass();
            int iD2 = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
            long jE = kc.e();
            String strE = com.tencent.mm.plugin.websearch.o1.e(map, "query");
            String strK = es2.n.k(iD2);
            mh4.d2 d2Var = new mh4.d2();
            d2Var.f305075a = com.tencent.mm.sdk.platformtools.a3.f181960a;
            d2Var.f305076b = iD2;
            d2Var.f305077c = com.tencent.mm.plugin.websearch.o1.d(map, "type", 0);
            d2Var.f305078d = strE;
            d2Var.f305091q = strE;
            d2Var.f305079e = strK;
            d2Var.f305080f = true;
            d2Var.f305082h = true;
            d2Var.f305083i = true;
            d2Var.f305088n = 1;
            d2Var.f305089o = is4.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a, R.color.aaw);
            d2Var.f305090p = true;
            ((HashMap) d2Var.f305081g).put("msgSvrId", String.valueOf(0L));
            ((HashMap) d2Var.f305081g).put("parentSearchID", "");
            ((HashMap) d2Var.f305081g).put("fromTagSearch", "1");
            HashMap map2 = (HashMap) d2Var.f305096v;
            map2.put("ShareSceneId", "");
            map2.put("SnsContentType", "0");
            d2Var.f305099y = com.tencent.mm.plugin.websearch.o1.e(map, "extReqParams");
            ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
            if (!TextUtils.isEmpty(strE) && strE.startsWith("#")) {
                strE = strE.substring(1);
            }
            WCTopicSearchContentActionStruct wCTopicSearchContentActionStruct = new WCTopicSearchContentActionStruct();
            wCTopicSearchContentActionStruct.f59223d = 1L;
            wCTopicSearchContentActionStruct.f59224e = jE;
            wCTopicSearchContentActionStruct.f59225f = 1L;
            wCTopicSearchContentActionStruct.f59226g = wCTopicSearchContentActionStruct.b("ResultQuery", strE, true);
            wCTopicSearchContentActionStruct.f59227h = 6L;
            wCTopicSearchContentActionStruct.f59228i = wCTopicSearchContentActionStruct.b("ShareSceneId", "", true);
            wCTopicSearchContentActionStruct.f59229j = jE;
            wCTopicSearchContentActionStruct.f59230k = 0L;
            wCTopicSearchContentActionStruct.f59231l = wCTopicSearchContentActionStruct.b("SearchSessionId", strK, true);
            wCTopicSearchContentActionStruct.k();
            mh4.e3.m(wCTopicSearchContentActionStruct);
        } else {
            ((com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa()).getClass();
            String strE2 = com.tencent.mm.plugin.websearch.o1.e(map, "query");
            int iD3 = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
            int iD4 = com.tencent.mm.plugin.websearch.o1.d(map, "type", 0);
            String string = map.get("thirdExtParam") != null ? map.get("thirdExtParam").toString() : "";
            String strF = mh4.l2.f(iD3);
            Map mapB = mh4.l2.b(iD3, true, iD4);
            HashMap map3 = (HashMap) mapB;
            map3.put("query", strE2);
            map3.put("sessionId", strF);
            map3.put("thirdExtParam", eo.r0.a(string));
            ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).ga(com.tencent.mm.sdk.platformtools.a3.f181960a, iD3, strE2, strF, true, mapB, iD4, true, com.tencent.mm.plugin.websearch.o1.e(map, "extReqParams"));
        }
        y0Var.j5(y2Var, "openWXSearchPage:ok", null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:361:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x08da  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x08e9  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x090f  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0912  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean n3(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r30, gj4.y2 r31, com.tencent.mm.protocal.JsapiPermissionWrapper r32, boolean r33) throws org.json.JSONException, android.content.res.Resources.NotFoundException, java.lang.NumberFormatException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 2362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.n3(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper, boolean):boolean");
    }

    public static boolean n4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("appId");
        String str2 = (String) y2Var.f247333a.get(gl.d4.COL_LOCALID);
        gj4.e3.a(y2Var.f247563h, false, null, str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doStopVoice, appId : %s, localId : %s", str, str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            y0Var.j5(y2Var, "pauseVoice:fail_missing arguments", null);
            return true;
        }
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str2);
        if (webViewJSSDKFileItemB == null) {
            y0Var.j5(y2Var, "pauseVoice:fail_not playing", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new r6(y0Var, webViewJSSDKFileItemB));
        y0Var.j5(y2Var, "pauseVoice:ok", null);
        return true;
    }

    public static /* synthetic */ boolean o(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        return true;
    }

    public static boolean o0(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        try {
            Bundle bundleB = gj4.y2.b(y2Var.f247333a);
            y0Var.f175455x.Ta();
            y0Var.f175455x.b(bundleB);
            String string = "";
            Bundle bundle = y0Var.f175440n;
            if (bundle != null) {
                bundle.setClassLoader(y0.class.getClassLoader());
                string = y0Var.f175440n.getString("KoriginUrl");
                y0Var.f175440n.getBoolean("KIsHKAgreeUrl");
            }
            WebViewCloseWindowEvent webViewCloseWindowEvent = new WebViewCloseWindowEvent();
            webViewCloseWindowEvent.f52329g.f213739a = string;
            webViewCloseWindowEvent.e();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doCloseWindow, ex = " + e16.getMessage(), null);
        }
        y0Var.j5(y2Var, "close_window:ok", null);
        return true;
    }

    public static boolean o1(y0 y0Var, gj4.y2 y2Var) {
        String strQb;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get(gl.d4.COL_LOCALID);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doPreviewVideo(), localId:%s", str);
        Intent intent = new Intent();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).trim().startsWith("weixin://bgmixid/")) {
            if (str == null) {
                str = "";
            }
            intent.putExtra("game_bg_mix_fake_local_id", str.trim());
            Context context = y0Var.f175432d;
            if (!(context instanceof MMActivity)) {
                return true;
            }
            ((MMActivity) context).mmSetOnActivityResultCallback(y0Var);
            oq4.l.n(y0Var.f175432d, "game", ".media.background.GameFakeVideoUI", intent, 46);
            return true;
        }
        if (!((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jc(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "input is invalid", null);
            y0Var.j5(y2Var, "previewVideo:fail", null);
            return true;
        }
        if ((str != null ? str : "").startsWith("weixin://resourceid/")) {
            WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str);
            if (webViewJSSDKFileItemB == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "the item is null", null);
                y0Var.j5(y2Var, "previewVideo:fail", null);
                return true;
            }
            if (TextUtils.isEmpty(webViewJSSDKFileItemB.f172706g)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "the File item not exist for localId:%s", webViewJSSDKFileItemB.f172704e);
                y0Var.j5(y2Var, "previewVideo:fail", null);
                return true;
            }
            strQb = webViewJSSDKFileItemB.f172706g;
        } else {
            String str2 = (String) y2Var.f247333a.get("liteAppId");
            if (str2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "localId:%s is liteapp but appId is null", str);
                y0Var.j5(y2Var, "previewVideo:fail", null);
                return true;
            }
            strQb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str2, Long.parseLong((String) y2Var.f247333a.get("liteAppUuid")), str);
        }
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(strQb);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "the File not exist for origFilePath:%s", strQb);
            y0Var.j5(y2Var, "previewVideo:fail", null);
            return true;
        }
        intent.putExtra("key_video_path", strQb);
        Context context2 = y0Var.f175432d;
        if (!(context2 instanceof MMActivity)) {
            return true;
        }
        ((MMActivity) context2).mmSetOnActivityResultCallback(y0Var);
        oq4.l.n(y0Var.f175432d, "card", ".ui.CardGiftVideoUI", intent, 46);
        return true;
    }

    public static boolean o2(y0 y0Var, gj4.y2 y2Var) {
        Map map;
        y0Var.f175452u = false;
        try {
            if (y0Var.f175455x != null && (map = y2Var.f247333a) != null && map.containsKey("view")) {
                Bundle bundle = new Bundle();
                bundle.putString("fts_key_data", (String) y2Var.f247333a.get("view"));
                y0Var.f175455x.callback(138, bundle);
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean o3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) y2Var.f247333a.get("download_id"), -1L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doPauseDownloadTask, downloadId = " + jU, null);
        if (jU <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doPauseDownloadTask fail, invalid downloadId = " + jU, null);
            y0Var.j5(y2Var, "pause_download_task:fail", null);
        } else {
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jU);
            if (aVarC == null) {
                y0Var.j5(y2Var, "pause_download_task:ok", null);
            } else {
                int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 1000);
                int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("uiarea"), 0);
                int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("notice_id"), 0);
                int iO4 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get(TPDownloadProxyEnum.USER_SSID), 0);
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("ignoreNetwork"), 0) == 1;
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("showDialog"), 0) == 1;
                aVarC.field_scene = iO;
                aVarC.field_uiarea = iO2;
                aVarC.field_noticeId = iO3;
                aVarC.field_ssid = iO4;
                aVarC.field_downloadInWifi = false;
                ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
                com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
                ((gx.c2) ((hx.a2) bv4.n0.c(hx.a2.class))).aa(y0Var.f175432d, jU, z16, z17, new x4(y0Var, y2Var));
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:348:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean o4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r38, gj4.y2 r39, com.tencent.mm.protocal.JsapiPermissionWrapper r40, boolean r41) throws java.lang.NumberFormatException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 1467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.o4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper, boolean):boolean");
    }

    public static /* synthetic */ boolean p(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean p0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r13, gj4.y2 r14) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.p0(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean p1(y0 y0Var, gj4.y2 y2Var) {
        boolean z16;
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doUploadEncryptMediaFile()", null);
        String str = (String) y2Var.f247333a.get("appId");
        String str2 = (String) y2Var.f247333a.get(gl.d4.COL_LOCALID);
        Object obj = y2Var.f247333a.get("isShowProgressTips");
        if (obj != null) {
            try {
                z16 = com.tencent.mm.sdk.platformtools.x8.O(obj.toString(), 0) == 1;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "Exception has occured : %s", e16.getMessage());
            }
        } else {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doUploadEncryptMediaFile, appid = %s, localid = %s, isShowProgressTips(%s)", str, str2, Boolean.valueOf(z16));
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "appId or localid is null", null);
            y0Var.j5(y2Var, "uploadEncryptMediaFile:fail_missing arguments", null);
        } else {
            gj4.e3.a(y2Var.f247563h, false, null, str);
            WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str2);
            if (webViewJSSDKFileItemB == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "jssdk file item is null for localId:%s", str2);
                y0Var.j5(y2Var, "uploadEncryptMediaFile:file_not_exist", null);
            } else {
                int i16 = webViewJSSDKFileItemB.f172710n;
                if (i16 == 1) {
                    y0Var.e7(y2Var, str, str2, CdnLogic.kMediaTypeBeatificFile, 0, 0, "uploadEncryptMediaFile", z16);
                } else if (i16 != 4) {
                    y0Var.f7(y2Var, str, str2, CdnLogic.kMediaTypeBeatificFile, 0, 0, "uploadEncryptMediaFile", z16);
                } else {
                    y0Var.f7(y2Var, str, str2, CdnLogic.kMediaTypeBeatificFile, 0, 0, "uploadEncryptMediaFile", z16);
                }
            }
        }
        return true;
    }

    public static boolean p2(y0 y0Var, gj4.y2 y2Var) {
        JSONObject jSONObject;
        y0Var.getClass();
        try {
            jSONObject = (JSONObject) new JSONTokener(y2Var.f247333a.get("liteAppInfo").toString()).nextValue();
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenGameUrlWithExtraWebView param error", null);
            jSONObject = null;
        }
        String str = (String) y2Var.f247333a.get("url");
        if (jSONObject == null) {
            return true;
        }
        String strOptString = jSONObject.optString("appId");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenGameUrlWithExtraWebView openInLiteApp appId is null", null);
        }
        String strOptString2 = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        String strOptString3 = jSONObject.optString("query");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenGameUrlWithExtraWebView openInLiteApp, appId : %s, path : %s, query : %s", strOptString, strOptString2, strOptString3);
        Bundle bundle = new Bundle();
        bundle.putString("appId", strOptString);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, strOptString2);
        bundle.putString("query", strOptString3);
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        liteAppReferrerInfo.scene = LiteAppOpenScene.WEBVIEW;
        bundle.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(y0Var.f175432d, bundle, true, false, new e3(y0Var, str, y2Var));
        return true;
    }

    public static boolean p3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.plugin.downloader_app.model.a aVarC = com.tencent.mm.plugin.downloader_app.model.a.c(y2Var.f247333a);
        hx.a2 a2Var = (hx.a2) bv4.n0.c(hx.a2.class);
        Context context = y0Var.f175432d;
        h3 h3Var = new h3(y0Var, y2Var);
        ((gx.c2) a2Var).getClass();
        com.tencent.mm.plugin.downloader.model.j1.c(context, aVarC, false, h3Var);
        return true;
    }

    public static boolean p4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("appId");
        String str2 = (String) y2Var.f247333a.get(gl.d4.COL_LOCALID);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doStopVoice, appId : %s, localId : %s", str, str2);
        gj4.e3.a(y2Var.f247563h, false, null, str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            y0Var.j5(y2Var, "stopVoice:fail_missing arguments", null);
            return true;
        }
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str2);
        if (webViewJSSDKFileItemB == null) {
            y0Var.j5(y2Var, "stopVoice:fail_not playing", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new q6(y0Var, webViewJSSDKFileItemB));
        y0Var.j5(y2Var, "stopVoice:ok", null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean q(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r10, gj4.y2 r11, com.tencent.mm.protocal.JsapiPermissionWrapper r12) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.q(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean q0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "do ecard jsapi check", null);
        ECardJsApiCheckEvent eCardJsApiCheckEvent = new ECardJsApiCheckEvent();
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        String str = walletJsapiData.f181669d;
        dl.j4 j4Var = eCardJsApiCheckEvent.f51443g;
        j4Var.f213246a = str;
        j4Var.f213247b = walletJsapiData.f181673h;
        j4Var.f213248c = walletJsapiData.f181672g;
        j4Var.f213249d = walletJsapiData.f181674i;
        j4Var.f213250e = walletJsapiData.f181678p;
        j4Var.f213251f = walletJsapiData.f181671f;
        j4Var.f213252g = walletJsapiData.f181680r;
        j4Var.f213253h = (String) y2Var.f247333a.get("ecardType");
        j4Var.f213254i = (String) y2Var.f247333a.get("openScene");
        j4Var.f213255j = new WeakReference(y0Var.f175432d);
        j4Var.f213256k = (String) y2Var.f247333a.get("token");
        j4Var.f213257l = new k4(y0Var, eCardJsApiCheckEvent, y2Var);
        j4Var.f213258m = walletJsapiData.f181684v;
        eCardJsApiCheckEvent.e();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean q1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r18, gj4.y2 r19) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.q1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean q2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String strA = nt0.l8.f314322c.a("login_user_name", "");
        String str = (String) y2Var.f247333a.get("request_ticket");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "requestVoiceLoginVerify, ticket is null", null);
            y0Var.j5(y2Var, "requestVoiceLoginVerify:ticket is null", null);
            return true;
        }
        Intent intent = new Intent();
        intent.putExtra("Kusername", strA);
        intent.putExtra("Kvertify_key", str);
        Context context = y0Var.f175432d;
        if (!(context instanceof MMActivity)) {
            return true;
        }
        ((MMActivity) context).mmSetOnActivityResultCallback(y0Var);
        oq4.l.n(y0Var.f175432d, "voiceprint", ".ui.VoiceLoginUI", intent, 57);
        return true;
    }

    public static boolean q3(y0 y0Var, gj4.y2 y2Var) {
        Bundle bundleF1;
        JSONObject jSONObject;
        y0Var.getClass();
        TreeMap treeMap = new TreeMap(new k3(y0Var));
        try {
            bundleF1 = y0Var.f175455x.f1(150, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
            bundleF1 = null;
        }
        if (bundleF1 == null) {
            y0Var.j5(y2Var, y2Var.f247564i + ":fail", null);
            return true;
        }
        treeMap.put(21, bundleF1.getString("page_key"));
        treeMap.put(22, com.tencent.mm.sdk.platformtools.w4.c(com.tencent.mm.sdk.platformtools.a3.f181960a));
        treeMap.put(23, String.valueOf(q7.c.b(com.tencent.mm.sdk.platformtools.a3.f181960a)));
        String string = bundleF1.getString("raw_url");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            try {
                treeMap.put(24, eo.r0.b(string, rv.f32703b));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        treeMap.put(25, Integer.valueOf(bundleF1.getBoolean("is_used_wepkg", false) ? 1 : 0));
        treeMap.put(26, 0);
        treeMap.put(27, 0);
        treeMap.put(28, bundleF1.getString("wepkg_version"));
        treeMap.put(29, bundleF1.getString("comm_js_version"));
        String str = (String) y2Var.f247333a.get("type");
        boolean zEquals = "1".equals((String) y2Var.f247333a.get("isReportNow"));
        try {
            jSONObject = new JSONObject((String) y2Var.f247333a.get("data"));
        } catch (JSONException unused2) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "data is null or not json", null);
            y0Var.j5(y2Var, y2Var.f247564i + ":fail_data_is_null", null);
            return true;
        }
        if ("1".equals(str)) {
            treeMap.put(49, 0);
            treeMap.put(1000, Boolean.valueOf(zEquals));
            HashMap map = (HashMap) kk4.b0.a(jSONObject);
            for (Integer num : map.keySet()) {
                if (!treeMap.containsKey(num)) {
                    treeMap.put(num, map.get(num));
                }
            }
            kk4.b0.b(string, treeMap);
            y0Var.j5(y2Var, y2Var.f247564i + ":ok", null);
            return true;
        }
        if (!"2".equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "type is error. type:%s", str);
            y0Var.j5(y2Var, y2Var.f247564i + ":fail_type_not_right", null);
            return true;
        }
        HashMap map2 = (HashMap) kk4.b0.a(jSONObject);
        for (Integer num2 : map2.keySet()) {
            if (!treeMap.containsKey(num2)) {
                treeMap.put(num2, map2.get(num2));
            }
        }
        String strA = kk4.y.a(treeMap);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "report web runtime. isReportNow:%b, reportData: [%s]", Boolean.valueOf(zEquals), strA);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.e(16145, strA, zEquals, false);
        y0Var.j5(y2Var, y2Var.f247564i + ":ok", null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean q4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r12, gj4.y2 r13, com.tencent.mm.protocal.JsapiPermissionWrapper r14) {
        /*
            r12.getClass()
            java.util.Map r14 = r13.f247333a
            java.lang.String r0 = "appId"
            java.util.HashMap r14 = (java.util.HashMap) r14
            java.lang.Object r14 = r14.get(r0)
            r1 = r14
            java.lang.String r1 = (java.lang.String) r1
            java.util.Map r14 = r13.f247333a
            java.lang.String r0 = "localId"
            java.util.HashMap r14 = (java.util.HashMap) r14
            java.lang.Object r14 = r14.get(r0)
            java.lang.String r14 = (java.lang.String) r14
            java.util.Map r0 = r13.f247333a
            java.lang.String r2 = "isShowProgressTips"
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r2)
            r7 = 1
            r2 = 0
            java.lang.String r8 = "MicroMsg.MsgHandler"
            if (r0 == 0) goto L47
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L39
            int r0 = com.tencent.mm.sdk.platformtools.x8.O(r0, r2)     // Catch: java.lang.Exception -> L39
            if (r0 != r7) goto L37
            goto L47
        L37:
            r9 = r2
            goto L48
        L39:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r3 = "Exception has occured : %s"
            com.tencent.mm.sdk.platformtools.m2.s(r8, r3, r0)
        L47:
            r9 = r7
        L48:
            java.util.Map r0 = r13.f247563h
            r10 = 0
            gj4.e3.a(r0, r2, r10, r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r9)
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r14, r0}
            java.lang.String r2 = "doUploadVoice, appId : %s, localId : %s, isShowProgressTips(%s)"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r2, r0)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r0 != 0) goto Lba
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r14)
            if (r0 == 0) goto L68
            goto Lba
        L68:
            com.tencent.mm.plugin.webview.ui.tools.jsapi.t6 r11 = new com.tencent.mm.plugin.webview.ui.tools.jsapi.t6
            r11.<init>(r12, r14, r13)
            com.tencent.mm.plugin.webview.model.d4 r0 = com.tencent.mm.plugin.webview.modeltools.z.Ia()
            r3 = 5
            r4 = 0
            r5 = 0
            r2 = r14
            r6 = r11
            boolean r0 = r0.c(r1, r2, r3, r4, r5, r6)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "doUploadVoice, add cdn upload task result : %b"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r2, r1)
            if (r0 != 0) goto L90
            java.lang.String r14 = "uploadVoice:fail"
            r12.j5(r13, r14, r10)
            goto Lc5
        L90:
            if (r9 == 0) goto Lc5
            android.content.Context r0 = r12.f175432d
            android.content.res.Resources r1 = js4.m.a(r0)
            r2 = 2131756318(0x7f10051e, float:1.914354E38)
            java.lang.String r1 = r1.getString(r2)
            android.content.Context r2 = r12.f175432d
            android.content.res.Resources r2 = js4.m.a(r2)
            r3 = 2131780867(0x7f106503, float:1.9193331E38)
            java.lang.String r2 = r2.getString(r3)
            r3 = 1
            r4 = 1
            com.tencent.mm.plugin.webview.ui.tools.jsapi.u6 r5 = new com.tencent.mm.plugin.webview.ui.tools.jsapi.u6
            r5.<init>(r12, r11, r14, r13)
            com.tencent.mm.ui.widget.dialog.r3 r13 = tw4.e1.P(r0, r1, r2, r3, r4, r5)
            r12.f175435g = r13
            goto Lc5
        Lba:
            java.lang.String r14 = "appId or localId is null or nil."
            com.tencent.mm.sdk.platformtools.m2.e(r8, r14, r10)
            java.lang.String r14 = "uploadVoice:fail_missing arguments"
            r12.j5(r13, r14, r10)
        Lc5:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.q4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean r(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.f175452u = false;
        mh4.q0 q0VarGa = com.tencent.mm.plugin.webview.modeltools.z.ga();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.d0 d0Var = (com.tencent.mm.plugin.websearch.d0) q0VarGa;
        d0Var.getClass();
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(map.get("webview_instance_id"), -1);
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "searchId");
        String strE2 = com.tencent.mm.plugin.websearch.o1.e(map, "poiId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        tk5 tk5Var = new tk5();
        tk5Var.f410830e = strE2;
        tk5Var.f410829d = strE;
        lVar.f66574a = tk5Var;
        lVar.f66575b = new uk5();
        lVar.f66576c = "/cgi-bin/mmsearch-bin/searchpoi";
        lVar.f66577d = 2608;
        com.tencent.mm.modelbase.c3.d(lVar.a(), new com.tencent.mm.plugin.websearch.u(d0Var, iO1, strE, strE2), false);
        return false;
    }

    public static boolean r0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("miniprogramAppID");
        String str2 = (String) y2Var.f247333a.get("data");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "sendDataToMiniProgram:fail invalid miniprogramAppID", null);
            return false;
        }
        ((com.tencent.mm.plugin.appbrand.service.q4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.q4.class)).ac(str, str2, y0Var.A);
        y0Var.j5(y2Var, "sendDataToMiniProgram:ok", null);
        return false;
    }

    public static /* synthetic */ boolean r1(y0 y0Var, gj4.y2 y2Var) throws NumberFormatException {
        y0Var.y5(y2Var);
        return true;
    }

    public static boolean r2(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0 y0Var2;
        long j16;
        y0Var.getClass();
        HashMap map = new HashMap();
        try {
            String str = (String) y2Var.f247333a.get("next_step");
            String str2 = (String) y2Var.f247333a.get("result");
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "next_step: %s, result: %s", str, str2);
                Bundle bundle = new Bundle();
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    j16 = 0;
                } else {
                    if ("auth_again".equals(str)) {
                        bundle.putString("go_next", "auth_again");
                    } else if ("get_reg_verify_code".equals(str)) {
                        bundle.putString("go_next", "get_reg_verify_code");
                    } else {
                        if ("roomlive_verify".equals(str)) {
                            bundle.putString("go_next", "roomlive_verify");
                            bundle.putString("result_json", str2);
                            WebViewExWindowCloseEvent webViewExWindowCloseEvent = new WebViewExWindowCloseEvent();
                            webViewExWindowCloseEvent.f52330g.f213809a = "next_continue_open_live";
                            webViewExWindowCloseEvent.e();
                        } else if ("modify_alias".equals(str)) {
                            bundle.putString("go_next", "modify_alias");
                            bundle.putString("result_json", str2);
                        } else if ("continue_login".equals(str)) {
                            bundle.putString("go_next", "continue_login");
                            WebViewExWindowCloseEvent webViewExWindowCloseEvent2 = new WebViewExWindowCloseEvent();
                            webViewExWindowCloseEvent2.f52330g.f213809a = "continue_login";
                            webViewExWindowCloseEvent2.b(Looper.getMainLooper());
                        } else if ("cancel_login".equals(str)) {
                            bundle.putString("go_next", "cancel_login");
                            WebViewExWindowCloseEvent webViewExWindowCloseEvent3 = new WebViewExWindowCloseEvent();
                            webViewExWindowCloseEvent3.f52330g.f213809a = "cancel_login";
                            webViewExWindowCloseEvent3.b(Looper.getMainLooper());
                        } else if ("escape_change_qq_login_type".equals(str)) {
                            WebViewExWindowCloseEvent webViewExWindowCloseEvent4 = new WebViewExWindowCloseEvent();
                            p20 p20Var = webViewExWindowCloseEvent4.f52330g;
                            p20Var.f213809a = "escape_change_qq_login_type";
                            Bundle bundle2 = new Bundle();
                            p20Var.f213810b = bundle2;
                            bundle2.putString("liteAppUuid", (String) y2Var.f247333a.get("liteAppUuid"));
                            webViewExWindowCloseEvent4.b(Looper.getMainLooper());
                        } else if ("escape_common_lite_app_guidance".equals(str)) {
                            WebViewExWindowCloseEvent webViewExWindowCloseEvent5 = new WebViewExWindowCloseEvent();
                            p20 p20Var2 = webViewExWindowCloseEvent5.f52330g;
                            p20Var2.f213809a = "escape_common_lite_app_guidance";
                            Bundle bundle3 = new Bundle();
                            p20Var2.f213810b = bundle3;
                            bundle3.putString("liteAppUuid", (String) y2Var.f247333a.get("liteAppUuid"));
                            webViewExWindowCloseEvent5.b(Looper.getMainLooper());
                        } else if ("continue_check".equals(str)) {
                            WebViewExWindowCloseEvent webViewExWindowCloseEvent6 = new WebViewExWindowCloseEvent();
                            webViewExWindowCloseEvent6.f52330g.f213809a = "continue_check";
                            webViewExWindowCloseEvent6.b(Looper.getMainLooper());
                        } else if ("register_post_verify_ok".equals(str)) {
                            nt0.w1.R(false);
                        }
                        j16 = 500;
                        bundle.putSerializable("next_params", new HashMap(y2Var.f247333a));
                    }
                    j16 = 0;
                    bundle.putSerializable("next_params", new HashMap(y2Var.f247333a));
                }
                y0Var2 = y0Var;
                try {
                    d3 d3Var = new d3(y0Var2, bundle, map, y2Var);
                    if (j16 > 0) {
                        com.tencent.mm.sdk.platformtools.x3.i(d3Var, j16);
                    } else {
                        d3Var.run();
                    }
                    return true;
                } catch (Exception e16) {
                    e = e16;
                    y0Var2.B5(e, map);
                    return true;
                }
            } catch (Exception e17) {
                e = e17;
                y0Var2 = y0Var;
            }
        } catch (Exception e18) {
            e = e18;
            y0Var2 = y0Var;
        }
    }

    public static boolean r3(y0 y0Var, gj4.y2 y2Var) throws JSONException {
        y0Var.getClass();
        LinkedList linkedListDa = ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).da();
        if (com.tencent.mm.sdk.platformtools.x8.L0(linkedListDa)) {
            y0Var.j5(y2Var, y2Var.f247564i + ":ok", null);
        } else {
            HashMap map = new HashMap();
            JSONArray jSONArray = new JSONArray();
            Iterator it = linkedListDa.iterator();
            while (it.hasNext()) {
                DownloadWidgetTaskInfo downloadWidgetTaskInfo = (DownloadWidgetTaskInfo) it.next();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("appid", downloadWidgetTaskInfo.f91864d);
                    jSONObject.put("status", downloadWidgetTaskInfo.f91866f);
                    jSONObject.put("download_id", downloadWidgetTaskInfo.f91865e);
                    jSONObject.put("progress", downloadWidgetTaskInfo.f91867g);
                    jSONObject.put("progress_float", downloadWidgetTaskInfo.f91869i);
                    if (downloadWidgetTaskInfo.f91868h) {
                        jSONObject.put("reserve_for_wifi", 1);
                    }
                } catch (JSONException unused) {
                }
                jSONArray.put(jSONObject);
            }
            map.put("result", jSONArray);
            y0Var.j5(y2Var, y2Var.f247564i + ":ok", map);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean r4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r12, gj4.y2 r13, com.tencent.mm.protocal.JsapiPermissionWrapper r14) {
        /*
            r12.getClass()
            java.util.Map r14 = r13.f247333a
            java.lang.String r0 = "appId"
            java.lang.Object r14 = r14.get(r0)
            java.lang.String r14 = (java.lang.String) r14
            java.util.Map r0 = r13.f247333a
            java.lang.String r1 = "serverId"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            java.util.Map r1 = r13.f247333a
            java.lang.String r2 = "isShowProgressTips"
            java.lang.Object r1 = r1.get(r2)
            r2 = 1
            java.lang.String r3 = "MicroMsg.MsgHandler"
            r4 = 0
            if (r1 == 0) goto L41
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L33
            int r1 = com.tencent.mm.sdk.platformtools.x8.O(r1, r4)     // Catch: java.lang.Exception -> L33
            if (r1 != r2) goto L31
            goto L41
        L31:
            r1 = r4
            goto L42
        L33:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r5 = "Exception has occured : %s"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r5, r1)
        L41:
            r1 = r2
        L42:
            java.util.Map r5 = r13.f247563h
            r6 = 0
            gj4.e3.a(r5, r4, r6, r14)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r4 = new java.lang.Object[]{r14, r0, r4}
            java.lang.String r5 = "doDownloadVoice, appid is : %s, media id is : %s, isShowProgDialog(%s)"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r4 == 0) goto L61
            java.lang.String r14 = "downloadVoice:fail_invaild_serverId"
            r12.j5(r13, r14, r6)
            goto La1
        L61:
            com.tencent.mm.plugin.webview.ui.tools.jsapi.v6 r4 = new com.tencent.mm.plugin.webview.ui.tools.jsapi.v6
            r4.<init>(r12, r0, r13)
            com.tencent.mm.plugin.webview.model.d4 r5 = com.tencent.mm.plugin.webview.modeltools.z.Ia()
            r5.a(r14, r0, r4)
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            java.lang.String r5 = "doDownloadVoice, add cdn download task result : %b"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r14)
            if (r1 == 0) goto La1
            android.content.Context r6 = r12.f175432d
            android.content.res.Resources r14 = js4.m.a(r6)
            r1 = 2131756318(0x7f10051e, float:1.914354E38)
            java.lang.String r7 = r14.getString(r1)
            android.content.Context r14 = r12.f175432d
            android.content.res.Resources r14 = js4.m.a(r14)
            r1 = 2131780832(0x7f1064e0, float:1.919326E38)
            java.lang.String r8 = r14.getString(r1)
            r9 = 1
            r10 = 1
            com.tencent.mm.plugin.webview.ui.tools.jsapi.w6 r11 = new com.tencent.mm.plugin.webview.ui.tools.jsapi.w6
            r11.<init>(r12, r4, r0, r13)
            com.tencent.mm.ui.widget.dialog.r3 r13 = tw4.e1.P(r6, r7, r8, r9, r10, r11)
            r12.f175435g = r13
        La1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.r4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean s(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        if (com.tencent.mm.sdk.platformtools.x8.D1((String) ((HashMap) y2Var.f247333a).get("isSearch"), 0) == 1) {
            tb0.u0 u0Var = (tb0.u0) bv4.n0.c(tb0.u0.class);
            long jE1 = com.tencent.mm.sdk.platformtools.x8.E1((String) ((HashMap) y2Var.f247333a).get("reddotTimeStamps"));
            ((sb0.e3) u0Var).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchInnerLogic", "rec updateRedDotTimestamp %d", Long.valueOf(jE1));
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SEARCH_REDDOT_LONG, Long.valueOf(jE1));
        } else {
            ((wa0.u) ((xa0.z) bv4.n0.c(xa0.z.class))).getClass();
            ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().J(com.tencent.mm.sdk.platformtools.x8.E1((String) ((HashMap) y2Var.f247333a).get("reddotTimeStamps")));
        }
        return false;
    }

    public static boolean s0(y0 y0Var, gj4.y2 y2Var) {
        String str;
        List listG6;
        y0Var.f175452u = false;
        Object obj = y2Var.f247333a.get("userNames");
        String str2 = ":ok";
        if (obj instanceof String) {
            try {
                listG6 = G6(new JSONArray((String) obj));
            } catch (Exception unused) {
                str = ":fail:param type mismatch";
            }
        } else if (obj instanceof JSONArray) {
            listG6 = G6((JSONArray) obj);
        } else if (obj instanceof String[]) {
            listG6 = com.tencent.mm.sdk.platformtools.x8.P1((String[]) obj);
        } else {
            str = ":fail:empty param";
            str2 = str;
            listG6 = null;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.L0(listG6)) {
            ((com.tencent.mm.plugin.appbrand.service.q4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.q4.class)).F6(listG6);
        }
        y0Var.j5(y2Var, "preloadMiniProgramContacts".concat(str2), null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean s1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r10, gj4.y2 r11, com.tencent.mm.protocal.JsapiPermissionWrapper r12) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.s1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean s2(y0 y0Var, gj4.y2 y2Var) throws JSONException {
        y0Var.getClass();
        String strOptString = y2Var.f247559d.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        Object objOpt = y2Var.f247559d.opt("arg");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, strOptString);
            jSONObject.put("arg", objOpt);
            Bundle bundle = new Bundle();
            bundle.putString("info", jSONObject.toString());
            y0Var.f175455x.f1(139, bundle);
            y0Var.j5(y2Var, "invokeMiniProgramAPI:ok", null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doInvokeMiniProgramApi: %s", e16);
            y0Var.j5(y2Var, "invokeMiniProgramAPI:fail", null);
            return true;
        }
    }

    public static boolean s3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("mediaType"), 3);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("limitCount"), 9);
        int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("galleryType"), 0);
        String str = (String) y2Var.f247333a.get("albumInfos");
        boolean z16 = !"false".equals((String) y2Var.f247333a.get("ignoreVideoPreview"));
        int iO4 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("sourceSceneId"), 0);
        Intent intent = new Intent();
        intent.putExtra("key_can_select_video_and_pic", true);
        intent.putExtra("key_send_raw_image", false);
        intent.putExtra("max_select_count", iO2);
        intent.putExtra("query_source_type", 15);
        intent.putExtra("query_media_type", iO);
        intent.putExtra("show_header_view", false);
        intent.addFlags(67108864);
        if (str != null) {
            intent.putExtra("game_haowan_local_albums_info", str);
        }
        intent.putExtra("game_haowan_ignore_video_preview", z16);
        intent.putExtra("game_haowan_source_scene_id", iO4);
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        if (iO3 == 2) {
            oq4.l.n(y0Var.f175432d, "game", ".media.GameTabGalleryUI", intent, 66);
        } else {
            if (iO3 != 1) {
                y0Var.j5(y2Var, y2Var.f247564i + "fail_galleryType is invalid", null);
                return true;
            }
            oq4.l.n(y0Var.f175432d, "game", ".media.GamePublishGalleryUI", intent, 66);
        }
        com.tencent.mm.game.report.l.c(y0Var.f175432d, 87, 8761, 0, 1, iO4, vd0.a.a(4, null));
        return true;
    }

    public static /* synthetic */ boolean s4(y0 y0Var, gj4.y2 y2Var) {
        y0Var.w5(y2Var);
        return true;
    }

    public static boolean t(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        ((HashMap) y2Var.f247333a).put("type", 262144);
        ((HashMap) y2Var.f247333a).put("subType", 8);
        ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171495f = new rx6();
        ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171495f.f409389e = new gm();
        ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).f171495f.f409389e.f400039m = 1;
        y0Var.j5(y2Var, y2Var.f247564i + ":ok", new HashMap());
        y0Var.f175452u = false;
        com.tencent.mm.plugin.websearch.o1.d(y2Var.f247333a, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        ((com.tencent.mm.plugin.websearch.d0) com.tencent.mm.plugin.webview.modeltools.z.ga()).c(y2Var.f247333a);
        return false;
    }

    public static boolean t0(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        Map map;
        Integer numValueOf = 0;
        y0Var.f175452u = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetFinderLivePreviewUrl", null);
        if (y2Var == null || (map = y2Var.f247333a) == null) {
            HashMap map2 = new HashMap();
            map2.put("ret", -2);
            map2.put("url", "");
            map2.put("requestId", "");
            y0Var.j5(y2Var, "onGetFinderLivePreviewUrl:ok", map2);
            return false;
        }
        String str = (map.get("encryptedId") == null || !(map.get("encryptedId") instanceof String)) ? "" : (String) map.get("encryptedId");
        String str2 = (map.get("nonceId") == null || !(map.get("nonceId") instanceof String)) ? "" : (String) map.get("nonceId");
        String str3 = (map.get("requestId") == null || !(map.get("requestId") instanceof String)) ? "" : (String) map.get("requestId");
        try {
            if (map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) != null && (map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) instanceof String)) {
                numValueOf = Integer.valueOf(Integer.parseInt((String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "GetFinderLivePreviewUrl parseParams exception:" + e16.getMessage(), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doGetFinderLivePreviewUrl encryptedId:%s, nonceId:%s, requestId:%s", str, str2, str3);
        try {
            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).jd(str, str2, numValueOf.intValue(), new y2(y0Var, str3, y2Var));
            return false;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "GetFinderLivePreviewUrl exception:" + e17.getMessage(), null);
            HashMap map3 = new HashMap();
            map3.put("ret", -1);
            map3.put("url", "");
            map3.put("requestId", str3);
            y0Var.j5(y2Var, "onGetFinderLivePreviewUrl:ok", map3);
            return false;
        }
    }

    public static boolean t1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        try {
            String string = y2Var.f247333a.get("type").toString();
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                y0Var.j5(y2Var, "openLuckyMoneyHistory:fail", null);
            } else if (string.equals("send")) {
                Intent intent = new Intent();
                intent.putExtra("key_type", 1);
                oq4.l.j(y0Var.f175432d, "luckymoney", ".ui.LuckyMoneyMyRecordUI", intent, null);
                y0Var.j5(y2Var, "openLuckyMoneyHistory:ok", null);
            } else if (string.equals("receive")) {
                Intent intent2 = new Intent();
                intent2.putExtra("key_type", 2);
                oq4.l.j(y0Var.f175432d, "luckymoney", ".ui.LuckyMoneyMyRecordUI", intent2, null);
                y0Var.j5(y2Var, "openLuckyMoneyHistory:ok", null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenLuckyMoneyHistory error %s", e16);
            y0Var.j5(y2Var, "openLuckyMoneyHistory:fail", null);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean t2(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r17, gj4.y2 r18) {
        /*
            r0 = r17
            r1 = r18
            java.lang.String r2 = r17.o6()
            java.lang.String r2 = r0.k6(r2)
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            r4 = 1
            java.lang.String r5 = "MicroMsg.MsgHandler"
            r6 = 0
            if (r3 == 0) goto L4a
            java.lang.String r2 = r17.o6()
            if (r2 != 0) goto L1e
            java.lang.String r2 = ""
        L1e:
            android.net.Uri r2 = android.net.Uri.parse(r2)
            java.lang.String r3 = r2.getHost()
            if (r3 == 0) goto L3d
            java.lang.String r2 = r2.getHost()
            r3 = 2131769685(0x7f103955, float:1.9170652E38)
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.w9.a(r3)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L3d
            java.lang.String r2 = "wx62d9035fd4fd2059"
            goto L4a
        L3d:
            java.lang.String r2 = "appId is null"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r6)
            java.lang.String r2 = "setGameData:fail_appid_null"
            r0.j5(r1, r2, r6)
            goto Lf1
        L4a:
            r8 = r2
            java.util.Map r2 = r1.f247333a
            java.lang.String r3 = "key"
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Object r2 = r2.get(r3)
            r9 = r2
            java.lang.String r9 = (java.lang.String) r9
            java.util.Map r2 = r1.f247333a
            java.lang.String r3 = "value"
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Object r2 = r2.get(r3)
            r10 = r2
            java.lang.String r10 = (java.lang.String) r10
            java.util.Map r2 = r1.f247333a
            java.lang.String r3 = "weight"
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Object r2 = r2.get(r3)
            r11 = r2
            java.lang.String r11 = (java.lang.String) r11
            java.util.Map r2 = r1.f247333a
            java.lang.String r3 = "expireTime"
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Object r2 = r2.get(r3)
            r12 = r2
            java.lang.String r12 = (java.lang.String) r12
            java.util.Map r2 = r1.f247333a
            java.lang.String r3 = "autoClean"
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            boolean r13 = com.tencent.mm.sdk.platformtools.x8.y(r2, r4)
            java.util.Map r2 = r1.f247333a
            java.lang.String r3 = "pageCache"
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            r3 = 0
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.y(r2, r3)
            if (r2 == 0) goto Lb0
            java.lang.String r2 = "common webview, not support pagecache"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r6)
            java.lang.String r2 = "setGameData:fail_not_support"
            r0.j5(r1, r2, r6)
            goto Lf1
        Lb0:
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r2 != 0) goto Le6
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r10)
            if (r2 == 0) goto Lbd
            goto Le6
        Lbd:
            xi4.c r7 = xi4.c.c()
            r7.getClass()
            byte[] r2 = r9.getBytes()
            int r2 = r2.length
            byte[] r3 = r10.getBytes()
            int r3 = r3.length
            int r2 = r2 + r3
            long r14 = (long) r2
            java.lang.String r16 = ""
            boolean r2 = r7.e(r8, r9, r10, r11, r12, r13, r14, r16)
            if (r2 == 0) goto Ldf
            java.lang.String r2 = "setGameData:ok"
            r0.j5(r1, r2, r6)
            goto Lf1
        Ldf:
            java.lang.String r2 = "setGameData:fail_exceed_size"
            r0.j5(r1, r2, r6)
            goto Lf1
        Le6:
            java.lang.String r2 = "key or value is null"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r6)
            java.lang.String r2 = "setGameData:fail_null_key"
            r0.j5(r1, r2, r6)
        Lf1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.t2(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean t3(y0 y0Var, gj4.y2 y2Var) {
        JSONArray jSONArrayCa;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("postIdList");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            jSONArrayCa = ((rv2.d0) ((vt2.n1) bv4.n0.c(vt2.n1.class))).Ca(null, true);
        } else {
            try {
                jSONArrayCa = ((rv2.d0) ((vt2.n1) bv4.n0.c(vt2.n1.class))).Ca(new JSONArray(str), false);
            } catch (JSONException unused) {
                y0Var.j5(y2Var, "queryHaowanPublish:fail", null);
            }
        }
        if (jSONArrayCa == null || jSONArrayCa.length() <= 0) {
            y0Var.j5(y2Var, "queryHaowanPublish:ok", null);
        } else {
            HashMap map = new HashMap();
            map.put("data", jSONArrayCa);
            y0Var.j5(y2Var, "queryHaowanPublish:ok", map);
        }
        return true;
    }

    public static boolean t4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        boolean z16;
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("appId");
        String str2 = (String) y2Var.f247333a.get(gl.d4.COL_LOCALID);
        Object obj = y2Var.f247333a.get("isShowProgressTips");
        if (obj != null) {
            try {
                z16 = com.tencent.mm.sdk.platformtools.x8.O(obj.toString(), 0) == 1;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "Exception has occured : %s", e16.getMessage());
            }
        } else {
            z16 = true;
        }
        gj4.e3.a(y2Var.f247563h, false, null, str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "upload local image, appid = %s, localid = %s, isShowProgressTips(%s)", str, str2, Boolean.valueOf(z16));
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "appId or localid is null or nil.", null);
            y0Var.j5(y2Var, "uploadImage:fail_missing arguments", null);
        } else {
            y0Var.e7(y2Var, str, str2, 5, 0, 0, "uploadImage", z16);
        }
        return true;
    }

    public static boolean u(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "gotoEmoticonPad", null);
        y0Var.f175452u = false;
        Bundle bundle = new Bundle();
        try {
            bundle.putString("requestId", y2Var.f247333a.get("requestId").toString());
            com.tencent.mm.plugin.webview.stub.z0 z0Var = y0Var.f175455x;
            if (z0Var != null) {
                z0Var.callback(151, bundle);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "gotoEmoticonPad exception" + e16.getMessage(), null);
        }
        return false;
    }

    public static boolean u0(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.f175452u = false;
        HashMap map = new HashMap();
        try {
            Map map2 = y2Var.f247333a;
            String str = (map2.get("encryptedId") == null || !(map2.get("encryptedId") instanceof String)) ? "" : (String) map2.get("encryptedId");
            String str2 = (map2.get("nonceId") == null || !(map2.get("nonceId") instanceof String)) ? "" : (String) map2.get("nonceId");
            String str3 = (map2.get("requestId") == null || !(map2.get("requestId") instanceof String)) ? "" : (String) map2.get("requestId");
            if (map2.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) != null && (map2.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) instanceof Integer)) {
            }
            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Fe(str, str2, y0Var.f175432d, new z2(y0Var, map, str3, y2Var), ((dz0.a8) ((i9) bv4.n0.c(i9.class))).aa(y0Var.f175432d));
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getFinderLivePreviewMicCover ex:${ex.message}", null);
            map.put("ret", -1);
            map.put("err_msg", "Invalid input parameters:${ex.message}");
            map.put("requestId", "");
            y0Var.j5(y2Var, "onGetFinderLivePreviewMicCover:ok", map);
        }
        return false;
    }

    public static boolean u1(y0 y0Var, gj4.y2 y2Var, boolean z16) {
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        int i16 = z16 ? 49 : 48;
        Bundle bundle = new Bundle();
        bundle.putBoolean("k_need_signature", true);
        bundle.putString("k_user_name", nt0.w1.c());
        bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
        bundle.putBoolean("needVideo", z16);
        bundle.putBoolean("is_check_dyncfg", false);
        bundle.putString("key_function_name", y2Var.f247564i);
        bundle.putInt("key_business_type", 1);
        String strK6 = y0Var.k6(y0Var.o6());
        if (strK6 == null) {
            strK6 = (String) y2Var.f247333a.get("appId");
        }
        bundle.putString("appId", strK6);
        bundle.putString("request_verify_pre_info", (String) y2Var.f247333a.get("request_verify_pre_info"));
        bundle.putInt("check_alive_type", y2Var.f247333a.containsKey("check_alive_type") ? com.tencent.mm.sdk.platformtools.x8.O(y2Var.f247333a.get("check_alive_type").toString(), 0) : 0);
        RequestStartFaceDetectEvent requestStartFaceDetectEvent = new RequestStartFaceDetectEvent();
        Context context = y0Var.f175432d;
        pr prVar = requestStartFaceDetectEvent.f52046g;
        prVar.f213868a = context;
        prVar.f213870c = i16;
        prVar.f213869b = bundle;
        requestStartFaceDetectEvent.e();
        qr qrVar = requestStartFaceDetectEvent.f52047h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "start face detect event result: %b", Boolean.valueOf(qrVar.f213945a));
        if (!qrVar.f213945a) {
            ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(null);
            y0Var.j5(y2Var, z16 ? "requestWxFacePictureVerifyUnionVideo:fail" : "requestWxFacePictureVerify:fail", gj4.a.a(qrVar.f213946b));
        }
        return true;
    }

    public static boolean u2(y0 y0Var, gj4.y2 y2Var) {
        String strK6 = y0Var.k6(y0Var.o6());
        if (com.tencent.mm.sdk.platformtools.x8.K0(strK6)) {
            String strO6 = y0Var.o6();
            if (strO6 == null) {
                strO6 = "";
            }
            Uri uri = Uri.parse(strO6);
            if (uri.getHost() == null || !uri.getHost().equals(w9.a(R.string.fxy))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "appId is null", null);
                y0Var.j5(y2Var, "getGameData:fail_appid_null", null);
                return true;
            }
            strK6 = "wx62d9035fd4fd2059";
        }
        String str = (String) y2Var.f247333a.get("key");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "key is null", null);
            y0Var.j5(y2Var, "getGameData:fail", null);
            return true;
        }
        xi4.a aVarA = xi4.c.c().a(strK6, str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(aVarA.field_value)) {
            y0Var.j5(y2Var, "getGameData:ok", null);
            return true;
        }
        HashMap map = new HashMap();
        map.put("value", aVarA.field_value);
        map.put("weight", aVarA.field_weight);
        map.put("expireTime", Long.valueOf(aVarA.field_expireTime - (System.currentTimeMillis() / 1000)));
        y0Var.j5(y2Var, "getGameData:ok", map);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean u3(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r13, gj4.y2 r14) {
        /*
            r13.getClass()
            java.util.Map r0 = r14.f247333a
            java.lang.String r1 = "postId"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            java.util.Map r2 = r14.f247333a
            java.lang.String r3 = "compressImg"
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            r3 = 1
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.y(r2, r3)
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            java.lang.Class<vt2.n1> r4 = vt2.n1.class
            if (r2 != 0) goto L32
            bv4.m r2 = bv4.n0.c(r4)
            vt2.n1 r2 = (vt2.n1) r2
            rv2.d0 r2 = (rv2.d0) r2
            java.lang.String r0 = r2.sa(r0)
            goto Lc4
        L32:
            java.util.Map r0 = r14.f247333a
            java.lang.String r2 = "localIds"
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L45
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: org.json.JSONException -> L45
            r2.<init>(r0)     // Catch: org.json.JSONException -> L45
            r7 = r2
            goto L47
        L45:
            r0 = 0
            r7 = r0
        L47:
            java.util.Map r0 = r14.f247333a
            java.lang.String r2 = "from"
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            r2 = 0
            int r5 = com.tencent.mm.sdk.platformtools.x8.O(r0, r2)
            java.util.Map r0 = r14.f247333a
            java.lang.String r6 = "postType"
            java.lang.Object r0 = r0.get(r6)
            java.lang.String r0 = (java.lang.String) r0
            int r6 = com.tencent.mm.sdk.platformtools.x8.O(r0, r2)
            java.util.Map r0 = r14.f247333a
            java.lang.String r8 = "extra"
            java.lang.Object r0 = r0.get(r8)
            r8 = r0
            java.lang.String r8 = (java.lang.String) r8
            java.util.Map r0 = r14.f247333a
            java.lang.String r10 = "sceneId"
            java.lang.Object r0 = r0.get(r10)
            java.lang.String r0 = (java.lang.String) r0
            int r10 = com.tencent.mm.sdk.platformtools.x8.O(r0, r2)
            java.util.Map r0 = r14.f247333a
            java.lang.String r11 = "MiniGamePublish"
            java.lang.Object r0 = r0.get(r11)
            java.lang.String r0 = (java.lang.String) r0
            int r0 = com.tencent.mm.sdk.platformtools.x8.O(r0, r2)
            vt2.m1 r11 = new vt2.m1
            r11.<init>()
            if (r0 != r3) goto L94
            r0 = r3
            goto L95
        L94:
            r0 = r2
        L95:
            r11.f386096a = r0
            java.util.Map r0 = r14.f247333a
            java.lang.String r12 = "needDelAfterPost"
            java.lang.Object r0 = r0.get(r12)
            java.lang.String r0 = (java.lang.String) r0
            int r0 = com.tencent.mm.sdk.platformtools.x8.O(r0, r2)
            if (r0 != r3) goto La8
            r2 = r3
        La8:
            r11.f386098c = r2
            java.util.Map r0 = r14.f247333a
            java.lang.String r2 = "videoId"
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            r11.f386097b = r0
            bv4.m r0 = bv4.n0.c(r4)
            vt2.n1 r0 = (vt2.n1) r0
            r4 = r0
            rv2.d0 r4 = (rv2.d0) r4
            java.lang.String r0 = r4.ga(r5, r6, r7, r8, r9, r10, r11)
        Lc4:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r2.put(r1, r0)
            java.lang.String r0 = "publishHaowanEdition:ok"
            r13.j5(r14, r0, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.u3(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean u4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r12, gj4.y2 r13, com.tencent.mm.protocal.JsapiPermissionWrapper r14) {
        /*
            r12.getClass()
            java.util.Map r14 = r13.f247333a
            java.lang.String r0 = "appId"
            java.lang.Object r14 = r14.get(r0)
            java.lang.String r14 = (java.lang.String) r14
            java.util.Map r0 = r13.f247333a
            java.lang.String r1 = "serverId"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            java.util.Map r1 = r13.f247333a
            java.lang.String r2 = "isShowProgressTips"
            java.lang.Object r1 = r1.get(r2)
            r2 = 1
            java.lang.String r3 = "MicroMsg.MsgHandler"
            r4 = 0
            if (r1 == 0) goto L41
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L33
            int r1 = com.tencent.mm.sdk.platformtools.x8.O(r1, r4)     // Catch: java.lang.Exception -> L33
            if (r1 != r2) goto L31
            goto L41
        L31:
            r1 = r4
            goto L42
        L33:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r5 = "Exception has occured : %s"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r5, r1)
        L41:
            r1 = r2
        L42:
            java.util.Map r5 = r13.f247563h
            r6 = 0
            gj4.e3.a(r5, r4, r6, r14)
            java.lang.String r4 = "doDownLoadImage, appid is : %s, media id is : %s"
            java.lang.Object[] r5 = new java.lang.Object[]{r14, r0}
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r5)
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r14)
            if (r4 != 0) goto L9f
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r4 == 0) goto L5e
            goto L9f
        L5e:
            com.tencent.mm.plugin.webview.ui.tools.jsapi.t5 r4 = new com.tencent.mm.plugin.webview.ui.tools.jsapi.t5
            r4.<init>(r12, r0, r13)
            com.tencent.mm.plugin.webview.model.d4 r5 = com.tencent.mm.plugin.webview.modeltools.z.Ia()
            r5.a(r14, r0, r4)
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            java.lang.String r5 = "doDownLoadImage, add cdn download task result : %b"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r14)
            if (r1 == 0) goto La4
            android.content.Context r6 = r12.f175432d
            android.content.res.Resources r14 = js4.m.a(r6)
            r1 = 2131756318(0x7f10051e, float:1.914354E38)
            java.lang.String r7 = r14.getString(r1)
            android.content.Context r14 = r12.f175432d
            android.content.res.Resources r14 = js4.m.a(r14)
            r1 = 2131780832(0x7f1064e0, float:1.919326E38)
            java.lang.String r8 = r14.getString(r1)
            r9 = 1
            r10 = 1
            com.tencent.mm.plugin.webview.ui.tools.jsapi.u5 r11 = new com.tencent.mm.plugin.webview.ui.tools.jsapi.u5
            r11.<init>(r12, r4, r0, r13)
            com.tencent.mm.ui.widget.dialog.r3 r13 = tw4.e1.P(r6, r7, r8, r9, r10, r11)
            r12.f175435g = r13
            goto La4
        L9f:
            java.lang.String r14 = "downloadImage:fail_missing arguments"
            r12.j5(r13, r14, r6)
        La4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.u4(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper):boolean");
    }

    public static boolean v(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "querySimilarEmotion", null);
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) s0VarSa;
        r0Var.getClass();
        String strE = com.tencent.mm.plugin.websearch.o1.e(map, "md5");
        int iD = com.tencent.mm.plugin.websearch.o1.d(map, "offset", 0);
        String strE2 = com.tencent.mm.plugin.websearch.o1.e(map, "searchId");
        String strE3 = com.tencent.mm.plugin.websearch.o1.e(map, "sessionId");
        int iD2 = com.tencent.mm.plugin.websearch.o1.d(map, "tab", 0);
        String strE4 = com.tencent.mm.plugin.websearch.o1.e(map, "requestId");
        int iD3 = com.tencent.mm.plugin.websearch.o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        int iD4 = com.tencent.mm.plugin.websearch.o1.d(map, "webview_instance_id", -1);
        String strE5 = com.tencent.mm.plugin.websearch.o1.e(map, "emojiUrl");
        String strE6 = com.tencent.mm.plugin.websearch.o1.e(map, "aesKey");
        if (r0Var.f171603s != null) {
            rg0.j1.d().d(r0Var.f171603s);
            rg0.j1.d().s(2999, r0Var);
        }
        rg0.j1.d().a(2999, r0Var);
        mh4.k1 k1Var = new mh4.k1(strE, iD, strE2, strE3, iD2, strE4, iD3, strE5, strE6);
        r0Var.f171603s = k1Var;
        k1Var.f305189n = iD4;
        rg0.j1.d().g(r0Var.f171603s);
        return false;
    }

    public static boolean v0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        if (y2Var.f247333a.containsKey("enable")) {
            try {
                boolean z16 = Boolean.parseBoolean((String) y2Var.f247333a.get("enable"));
                Bundle bundle = new Bundle(1);
                bundle.putBoolean("enable_fullscreen_params_enable", z16);
                y0Var.f175455x.f1(45, bundle);
                y0Var.j5(y2Var, "enableFullScreen:ok", null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doEnableFullScreen, exception = %s", e16);
                y0Var.j5(y2Var, "enableFullScreen:fail", null);
            }
        } else {
            y0Var.j5(y2Var, "enableFullScreen:fail_invalid_arguments", null);
        }
        return true;
    }

    public static boolean v1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = y0Var.f175455x;
            if (z0Var != null) {
                Bundle bundleF1 = z0Var.f1(87, null);
                if (bundleF1 != null) {
                    String string = bundleF1.getString("result");
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (string == null) {
                        string = "";
                    }
                    if (string.equals("not_return")) {
                        y0Var.j5(y2Var, "getWePkgAuthResult:fail_auth_result_not_return", null);
                    } else {
                        String string2 = bundleF1.getString("full_url");
                        int i16 = bundleF1.getInt("set_cookie");
                        if (com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                            y0Var.j5(y2Var, "getWePkgAuthResult:fail_full_url_empty", null);
                        } else {
                            HashMap map = new HashMap();
                            map.put("full_url", string2);
                            map.put("set_cookie", Integer.valueOf(i16));
                            y0Var.j5(y2Var, "getWePkgAuthResult:ok", map);
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getWePkgAuthResult get NULL bundle return fail", null);
                    y0Var.j5(y2Var, "getWePkgAuthResult:fail", null);
                }
            }
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doGetWePkgAuthResult exception, " + e16.getMessage(), null);
            y0Var.j5(y2Var, "getWePkgAuthResult:fail", null);
            return true;
        }
    }

    public static boolean v2(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws ClassNotFoundException {
        String strY6;
        y0Var.getClass();
        gj4.e3.a(y2Var.f247563h, y0Var.q6("sendEmail"), null, null);
        String str = (String) y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        try {
            strY6 = y0Var.y6(y0Var.f175455x.getCurrentUrl());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
            strY6 = "";
        }
        Intent intent = new Intent();
        intent.putExtra("composeType", 1);
        intent.putExtra("subject", str);
        intent.putExtra("mail_content", strY6);
        oq4.l.k(y0Var.f175432d, "qqmail", ".ui.ComposeUI", intent, false);
        y0Var.j5(y2Var, "send_email:ok", null);
        return true;
    }

    public static boolean v3(y0 y0Var, gj4.y2 y2Var) {
        JSONArray jSONArray;
        y0Var.getClass();
        if (!com.tencent.mm.sdk.platformtools.x8.y((String) y2Var.f247333a.get("cancelAll"), false)) {
            String str = (String) y2Var.f247333a.get("postIdList");
            if (str != null) {
                try {
                    jSONArray = new JSONArray(str);
                } catch (JSONException unused) {
                }
                if (jSONArray != null || jSONArray.length() == 0) {
                    y0Var.j5(y2Var, "cancelHaowanPublish:fail_empty_postId", null);
                } else {
                    ((rv2.d0) ((vt2.n1) bv4.n0.c(vt2.n1.class))).da(jSONArray, false);
                }
            } else {
                jSONArray = null;
                if (jSONArray != null) {
                }
                y0Var.j5(y2Var, "cancelHaowanPublish:fail_empty_postId", null);
            }
            return true;
        }
        ((rv2.d0) ((vt2.n1) bv4.n0.c(vt2.n1.class))).da(null, true);
        y0Var.j5(y2Var, "cancelHaowanPublish:ok", null);
        return true;
    }

    public static boolean v4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws JSONException {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("menuList");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "hideMenuItems:param is empty", null);
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList<String> arrayList = new ArrayList<>();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                String string = jSONArray.getString(i16);
                arrayList.add(string);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doHideMenuItems:" + string, null);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("menu_item_list", arrayList);
            y0Var.f175455x.Wc(3001, bundle);
            y0Var.j5(y2Var, "hideMenuItems:ok", null);
            return true;
        } catch (RemoteException unused) {
            y0Var.j5(y2Var, "hideMenuItems:param is empty", null);
            return true;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "JSONException : %s", e16.getMessage());
            y0Var.j5(y2Var, "hideMenuItems:param is empty", null);
            return true;
        }
    }

    public static boolean w(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String string = y2Var.f247333a.get("widgetId").toString();
        String str = (String) ((HashMap) ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).f354275m).get(string);
        HashMap map = new HashMap();
        map.put("widgetId", string);
        map.put("imgUrl", str);
        y0Var.j5(y2Var, String.format("%s:ok", y2Var.f247564i), map);
        return false;
    }

    public static boolean w0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("color");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doSetStatusBarStyle, color is null or nill", null);
            y0Var.j5(y2Var, "setStatusBarStyle:fail", null);
            return true;
        }
        int i16 = str.equalsIgnoreCase("black") ? 48 : str.equalsIgnoreCase("white") ? 49 : -1;
        if (-1 == i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doSetStatusBarStyle, color is neither black or white", null);
            y0Var.j5(y2Var, "setStatusBarStyle:fail", null);
            return true;
        }
        try {
            y0Var.f175455x.f1(i16, Bundle.EMPTY);
            y0Var.j5(y2Var, "setStatusBarStyle:ok", null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSetStatusBarStyle, exception = %s", e16);
            y0Var.j5(y2Var, "setStatusBarStyle:fail", null);
            return true;
        }
    }

    public static boolean w1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "getLocalWePkgInfo call", null);
        com.tencent.mm.sdk.platformtools.x3.h(new s3(y0Var, y2Var));
        return true;
    }

    public static boolean w2(y0 y0Var, gj4.y2 y2Var) {
        String strK6 = y0Var.k6(y0Var.o6());
        if (com.tencent.mm.sdk.platformtools.x8.K0(strK6)) {
            String strO6 = y0Var.o6();
            if (strO6 == null) {
                strO6 = "";
            }
            Uri uri = Uri.parse(strO6);
            if (uri.getHost() == null || !uri.getHost().equals(w9.a(R.string.fxy))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "appId is null", null);
                y0Var.j5(y2Var, "clearData:fail", null);
                return true;
            }
            strK6 = "wx62d9035fd4fd2059";
        }
        String str = (String) ((HashMap) y2Var.f247333a).get("keys");
        boolean zY = com.tencent.mm.sdk.platformtools.x8.y((String) ((HashMap) y2Var.f247333a).get("clearAllData"), false);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            if (zY) {
                xi4.c.c().d().x0(strK6);
                y0Var.j5(y2Var, "clearGameData:ok", null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "key is null", null);
            y0Var.j5(y2Var, "clearGameData:fail", null);
            return true;
        }
        try {
            xi4.c.c().d().G0(strK6, new JSONArray(str));
            y0Var.j5(y2Var, "clearGameData:ok", null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doClearData: " + e16.getMessage(), null);
            y0Var.j5(y2Var, "clearGameData:fail", null);
            return true;
        }
    }

    public static boolean w3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) ((HashMap) y2Var.f247333a).get("videoUrl");
        String str2 = (String) ((HashMap) y2Var.f247333a).get("thumbUrl");
        String str3 = (String) ((HashMap) y2Var.f247333a).get("appId");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("sourceSceneId"), 0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "launchGameVideoEditor:fail_invalid_videoUrl", null);
            return true;
        }
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(y0Var);
        vt2.v1 v1Var = (vt2.v1) bv4.n0.c(vt2.v1.class);
        Context context = y0Var.f175432d;
        ((rv2.x3) v1Var).getClass();
        rv2.x3.aa(context, 5, null, str3, null, str, str2, true, null, 67, null, iO);
        return true;
    }

    public static boolean w4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("menuList");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "showMenuItems:param is empty", null);
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList<String> arrayList = new ArrayList<>();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                arrayList.add(jSONArray.getString(i16));
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("menu_item_list", arrayList);
            y0Var.f175455x.Wc(3002, bundle);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "RemoteException : %s", e16.getMessage());
            y0Var.j5(y2Var, "showMenuItems:param is empty", null);
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "JSONException : %s", e17.getMessage());
            y0Var.j5(y2Var, "showMenuItems:param is empty", null);
            return true;
        }
        y0Var.j5(y2Var, "showMenuItems:ok", null);
        return true;
    }

    public static boolean x(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws JSONException {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "openFinderFeed", null);
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        ((com.tencent.mm.plugin.websearch.r0) s0VarSa).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "openFinderFeed %s", map);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedId", com.tencent.mm.plugin.websearch.o1.e(map, "feedId"));
            jSONObject.put("extInfo", new JSONObject(com.tencent.mm.plugin.websearch.o1.e(map, "extInfo")));
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, com.tencent.mm.plugin.websearch.o1.e(map, TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO));
            Intent intent = new Intent();
            intent.putExtra("tab_type", 8);
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(6, 2, 25, intent);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1.f11528a.x(com.tencent.mm.sdk.platformtools.a3.f181960a, jSONObject.toString(), intent);
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean x0(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get(gl.d4.COL_USERNAME);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).ma(str, null);
        }
        y0Var.j5(y2Var, "forceUpdateWxaAttr:ok", null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean x1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r10, gj4.y2 r11) {
        /*
            r10.getClass()
            java.util.Map r0 = r11.f247333a
            java.lang.String r1 = "url"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L25
            java.lang.String r0 = "MicroMsg.MsgHandler"
            java.lang.String r1 = "url is null or nil"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r3)
            java.lang.String r0 = "openGameWebView:fail_invalid_url"
            r10.j5(r11, r0, r3)
            goto Le2
        L25:
            java.util.Map r1 = r11.f247333a
            java.lang.String r4 = "orientation"
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r4 = ""
            if (r1 != 0) goto L34
            r1 = r4
        L34:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r5 != 0) goto L5a
            java.lang.String r5 = "horizontal"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L44
            r1 = 0
            goto L5b
        L44:
            java.lang.String r5 = "vertical"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L4f
            r1 = r2
            goto L5b
        L4f:
            java.lang.String r5 = "sensor"
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L5a
            r1 = 4
            goto L5b
        L5a:
            r1 = -1
        L5b:
            java.util.Map r5 = r11.f247333a
            java.lang.String r6 = "fullscreen"
            java.lang.Object r5 = r5.get(r6)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L68
            r5 = r4
        L68:
            java.lang.String r6 = "true"
            boolean r5 = r5.equals(r6)
            java.util.Map r6 = r11.f247333a
            java.lang.String r7 = "disable_swipe_back"
            java.lang.Object r6 = r6.get(r7)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L7c
            r6 = r4
        L7c:
            java.lang.String r8 = "1"
            boolean r6 = r6.equals(r8)
            java.util.Map r8 = r11.f247333a
            java.lang.String r9 = "gameAppid"
            java.lang.Object r8 = r8.get(r9)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L8f
            goto L90
        L8f:
            r4 = r8
        L90:
            android.content.Intent r8 = new android.content.Intent
            r8.<init>()
            java.lang.String r9 = "rawUrl"
            r8.putExtra(r9, r0)
            java.lang.String r0 = "geta8key_scene"
            r9 = 32
            r8.putExtra(r0, r9)
            java.lang.String r0 = "KPublisherId"
            java.lang.String r9 = "game_webview"
            r8.putExtra(r0, r9)
            java.lang.String r0 = "screen_orientation"
            r8.putExtra(r0, r1)
            java.lang.String r0 = "show_full_screen"
            r8.putExtra(r0, r5)
            r8.putExtra(r7, r6)
            java.lang.String r0 = "game_hv_menu_appid"
            r8.putExtra(r0, r4)
            android.os.Bundle r0 = r8.getExtras()
            com.tencent.mm.plugin.webview.stub.z0 r1 = r10.f175455x
            com.tencent.mm.plugin.webview.ui.tools.jsapi.t3 r5 = new com.tencent.mm.plugin.webview.ui.tools.jsapi.t3
            r5.<init>(r10, r8)
            java.lang.String r6 = "webview"
            java.lang.String r7 = ".ui.tools.WebViewUI"
            com.tencent.mm.plugin.webview.ui.tools.z0.e(r0, r6, r7, r1, r5)
            com.tencent.mm.autogen.events.GameCommOperationEvent r0 = new com.tencent.mm.autogen.events.GameCommOperationEvent
            r0.<init>()
            dl.ke r1 = r0.f51703g
            r5 = 2
            r1.f213413a = r5
            r1.f213414b = r4
            r0.e()
            java.lang.String r0 = "openGameWebView:ok"
            r10.j5(r11, r0, r3)
        Le2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.x1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean x2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "do handle wcpay buffer", null);
        gj4.e3.a(y2Var.f247563h, false, null, (String) y2Var.f247333a.get("appId"));
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        WCPayWalletBufferEvent wCPayWalletBufferEvent = new WCPayWalletBufferEvent();
        String str = (String) y2Var.f247333a.get("action");
        d10 d10Var = wCPayWalletBufferEvent.f52292g;
        d10Var.f212543h = str;
        d10Var.f212545j = (String) y2Var.f247333a.get("buffer");
        d10Var.f212544i = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("walletRegion"), 0);
        d10Var.f212536a = walletJsapiData.f181669d;
        d10Var.f212537b = walletJsapiData.f181673h;
        d10Var.f212541f = walletJsapiData.f181672g;
        d10Var.f212539d = walletJsapiData.f181678p;
        d10Var.f212540e = walletJsapiData.f181671f;
        d10Var.f212538c = walletJsapiData.f181674i;
        d10Var.f212542g = walletJsapiData.f181680r;
        wCPayWalletBufferEvent.f52293h.f212677c = new j4(y0Var, wCPayWalletBufferEvent, y2Var);
        wCPayWalletBufferEvent.e();
        return true;
    }

    public static boolean x3(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String strN = vn.w0.n();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "MsgHandler, getOAID, oaid=".concat(strN), null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1896, 23);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strN)) {
            y0Var.j5(y2Var, "getOAID:fail", null);
            return true;
        }
        HashMap map = new HashMap();
        map.put("result", strN);
        y0Var.j5(y2Var, "getOAID:ok", map);
        return true;
    }

    public static boolean x4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        try {
            y0Var.f175455x.Wc(3003, null);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "RemoteException : %s", e16.getMessage());
            y0Var.j5(y2Var, "hideAllNonBaseMenuItem:param is empty", null);
        }
        y0Var.j5(y2Var, "hideAllNonBaseMenuItem:ok", null);
        return true;
    }

    public static boolean y(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        boolean zEquals;
        Object obj;
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "getCurrentLocation", null);
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) s0VarSa;
        r0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "getCurrentLocation %s", map);
        try {
            obj = map.get("needUpdate");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.FTSWebViewLogic", e16, "", new Object[0]);
        }
        if (obj == null) {
            zEquals = false;
        } else if (obj instanceof String) {
            zEquals = ((String) obj).equals("1");
        } else if (obj instanceof Integer) {
            zEquals = ((Integer) obj).equals(1);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.FTSWebViewLogic", "wrong param: " + obj, null);
            zEquals = false;
        }
        try {
            int iD = com.tencent.mm.plugin.websearch.o1.d(map, "webview_instance_id", -1);
            if (zEquals) {
                com.tencent.mm.plugin.websearch.n0 n0Var = new com.tencent.mm.plugin.websearch.n0(r0Var, iD);
                ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
                ru0.p.d().i(n0Var, false);
            } else {
                sv3 sv3VarI = mh4.l2.i();
                if (sv3VarI != null) {
                    ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).fa(iD, r0Var.h(sv3VarI).toString());
                } else {
                    ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).fa(iD, "");
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean y0(y0 y0Var, gj4.y2 y2Var) {
        int i16;
        int i17;
        y0Var.getClass();
        String strE = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "targetAppId");
        String strO6 = y0Var.o6();
        String strK6 = y0Var.k6(strO6);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strK6)) {
            strK6 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "referrerAppId");
        }
        String str = strK6;
        if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
            y0Var.j5(y2Var, "launchMiniProgram:fail_invalid_targetAppId", null);
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            y0Var.j5(y2Var, "launchMiniProgram:fail_invalid_referrerAppId", null);
        } else {
            String strE2 = com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, "envVersion");
            if (strE2 == null) {
                strE2 = "";
            }
            if (strE2.equals("trial")) {
                i16 = 2;
            } else if (strE2.equals("develop")) {
                i17 = 1;
                ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ca(y0Var.f175432d, strO6, str, strE, i17, com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, ConstantsKinda.INTENT_LITEAPP_PATH), y0Var.h6());
                y0Var.j5(y2Var, "launchMiniProgram:ok", null);
            } else {
                i16 = 0;
            }
            i17 = i16;
            ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ca(y0Var.f175432d, strO6, str, strE, i17, com.tencent.mm.plugin.websearch.o1.e(y2Var.f247333a, ConstantsKinda.INTENT_LITEAPP_PATH), y0Var.h6());
            y0Var.j5(y2Var, "launchMiniProgram:ok", null);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0354  */
    /* JADX WARN: Type inference failed for: r39v0 */
    /* JADX WARN: Type inference failed for: r39v1, types: [long] */
    /* JADX WARN: Type inference failed for: r39v10 */
    /* JADX WARN: Type inference failed for: r39v15 */
    /* JADX WARN: Type inference failed for: r39v2 */
    /* JADX WARN: Type inference failed for: r39v3 */
    /* JADX WARN: Type inference failed for: r39v4 */
    /* JADX WARN: Type inference failed for: r39v5 */
    /* JADX WARN: Type inference failed for: r39v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [pw3.e] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9, types: [org.json.JSONObject] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:275:0x045d -> B:276:0x0460). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean y1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 r44, gj4.y2 r45) {
        /*
            Method dump skipped, instructions count: 1242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.y1(com.tencent.mm.plugin.webview.ui.tools.jsapi.y0, gj4.y2):boolean");
    }

    public static boolean y2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get("reportId");
        String str2 = (String) y2Var.f247333a.get("reportInstantly");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        boolean zEquals = str2.equals("1");
        String str3 = (String) y2Var.f247333a.get("reportTimeBegin");
        boolean zEquals2 = (str3 != null ? str3 : "").equals("1");
        String str4 = (String) y2Var.f247333a.get("reportFormatData");
        String str5 = (String) y2Var.f247333a.get("reportTabsFormatData");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "reportId is null or nil", null);
            y0Var.j5(y2Var, "reportGamePageTime:fail_invalid_reportId", null);
            return true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str4) && com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "reportFormatData && reportTabsFormatData is null or nil", null);
            y0Var.j5(y2Var, "reportGamePageTime:fail_invalid_reportFormatData_reportTabsFormatData", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "reportGamePageTime, reportId:%s, reportInstantly:%b, reportTimeBegin:%b, reportFormatData:(%s), reportTabsFormatData(%s)", str, Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2), str4, str5);
        Bundle bundle = new Bundle();
        bundle.putString("game_page_report_id", str);
        bundle.putBoolean("game_page_report_instantly", zEquals);
        bundle.putBoolean("game_page_report_time_begin", zEquals2);
        bundle.putString("game_page_report_format_data", str4);
        bundle.putString("game_page_report_tabs_format_data", str5);
        try {
            y0Var.f175455x.f1(95, bundle);
            y0Var.j5(y2Var, "reportGamePageTime:ok", null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "reportGamePageTime, exception = %s", e16);
            y0Var.j5(y2Var, "reportGamePageTime:fail", null);
            return true;
        }
    }

    public static boolean y3(y0 y0Var, gj4.y2 y2Var) {
        String str;
        String str2;
        boolean zEquals;
        y0Var.getClass();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "handle qq mail login result", null);
            Bundle bundle = new Bundle();
            String str3 = "";
            if (y2Var.f247333a.containsKey("mailAddr")) {
                str = (String) y2Var.f247333a.get("mailAddr");
                bundle.putString("key_qq_mail", str);
            } else {
                str = "";
            }
            if (y2Var.f247333a.containsKey("ticket")) {
                str2 = (String) y2Var.f247333a.get("ticket");
                bundle.putString("key_bind_ticket", str2);
            } else {
                str2 = "";
            }
            if (y2Var.f247333a.containsKey("needSecPWD")) {
                zEquals = "true".equals((String) y2Var.f247333a.get("needSecPWD"));
                bundle.putBoolean("key_need_second_pwd", zEquals);
            } else {
                zEquals = false;
            }
            if (y2Var.f247333a.containsKey("secpwdkey")) {
                str3 = (String) y2Var.f247333a.get("secpwdkey");
                bundle.putString("key_second_pwd_key", str3);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "mail %s, ticket %s, needSecondPwd %s, secPwdKey %s", str, str2, Boolean.valueOf(zEquals), str3);
            y0Var.f175455x.Ta();
            y0Var.f175455x.b(bundle);
            new WebViewCloseWindowEvent().e();
            y0Var.j5(y2Var, "qqMailLoginResult ok", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "qqMailLoginResult exception", new Object[0]);
        }
        return true;
    }

    public static boolean y4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        try {
            y0Var.f175455x.Wc(3004, null);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "RemoteException : %s", e16.getMessage());
            y0Var.j5(y2Var, "showAllNonBaseMenuItem:param is empty", null);
        }
        y0Var.j5(y2Var, "showAllNonBaseMenuItem:ok", null);
        return true;
    }

    public static boolean z(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "navControl", null);
        y0Var.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        ((com.tencent.mm.plugin.websearch.r0) s0VarSa).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "navControl %s", map);
        try {
            ((cj4.e) ((yb0.g3) bv4.n0.c(yb0.g3.class))).sa(com.tencent.mm.plugin.websearch.o1.d(map, "webview_instance_id", -1), map);
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean z0(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) y2Var.f247333a.get(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "packageName is null or nil", null);
            y0Var.j5(y2Var, "get_install_state:no", null);
            return true;
        }
        gj4.e3.a(y2Var.f247563h, false, str, null);
        iv4.a.a(new y3(y0Var, str, y2Var));
        return true;
    }

    public static boolean z1(y0 y0Var, gj4.y2 y2Var) {
        y0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doLoginOrAuthorize!", null);
        z1 z1Var = new z1(y0Var, y2Var);
        if (K1) {
            J1.add(z1Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "add to authJsApiQueue!", null);
        } else {
            K1 = true;
            z1Var.run();
        }
        return true;
    }

    public static boolean z2(y0 y0Var, gj4.y2 y2Var) {
        y0Var.f175452u = false;
        int iD1 = y0Var.f175456x0;
        y0Var.f175456x0 = iD1 + 1;
        Bundle bundleB = gj4.y2.b(y2Var.f247333a);
        if (bundleB.containsKey("playerId")) {
            iD1 = com.tencent.mm.sdk.platformtools.x8.D1(bundleB.getString("playerId"), 0);
        } else {
            bundleB.putString("playerId", String.valueOf(iD1));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "inserting video player id %d, params %s", Integer.valueOf(iD1), y2Var.f247333a);
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = y0Var.f175455x;
            if (z0Var != null) {
                z0Var.callback(200000, bundleB);
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doInsertVideoPlayer exception" + e16.getMessage(), null);
        }
        HashMap map = new HashMap();
        map.put("playerId", Integer.valueOf(iD1));
        y0Var.j5(y2Var, "insertVideoPlayer:ok", map);
        return true;
    }

    public static boolean z3(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        String str = (String) ((HashMap) y2Var.f247333a).get("extInfo");
        String str2 = (String) ((HashMap) y2Var.f247333a).get("url");
        String str3 = (String) ((HashMap) y2Var.f247333a).get("task_url");
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) ((HashMap) y2Var.f247333a).get("download_id"), -1L);
        boolean zY = com.tencent.mm.sdk.platformtools.x8.y((String) ((HashMap) y2Var.f247333a).get("use_downloader_widget"), false);
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jU);
        if (aVarC == null) {
            y0Var.j5(y2Var, "doResumeDownloadTask:fail", null);
            return true;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 1000);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("uiarea"), 0);
        int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("notice_id"), 0);
        int iO4 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("download_type"), 1);
        int iO5 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get(TPDownloadProxyEnum.USER_SSID), 0);
        m70.a.f302915a.b(aVarC.field_downloadUrl, (String) ((HashMap) y2Var.f247333a).get("bizInfo"));
        aVarC.field_scene = iO;
        aVarC.field_uiarea = iO2;
        aVarC.field_noticeId = iO3;
        aVarC.field_ssid = iO5;
        aVarC.field_downloadType = iO4;
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
        ns1.c cVar = new ns1.c();
        cVar.a(aVarC);
        cVar.f314013j = 0L;
        ((gx.r1) ((hx.t1) bv4.n0.c(hx.t1.class))).getClass();
        ns1.b.c(10, cVar);
        if (zY) {
            long jU2 = com.tencent.mm.sdk.platformtools.x8.U((String) ((HashMap) y2Var.f247333a).get("download_id"), -1L);
            boolean zY2 = com.tencent.mm.sdk.platformtools.x8.y("download_in_wifi", false);
            hx.a2 a2Var = (hx.a2) bv4.n0.c(hx.a2.class);
            Context context = y0Var.f175432d;
            a5 a5Var = new a5(y0Var, y2Var);
            ((gx.c2) a2Var).getClass();
            com.tencent.mm.plugin.downloader.model.j1.f(context, jU2, zY2, false, false, a5Var);
        } else if (!com.tencent.mm.sdk.platformtools.w4.s(y0Var.f175432d)) {
            Context context2 = y0Var.f175432d;
            co.a.makeText(context2, js4.m.a(context2).getString(R.string.fm1), 0).show();
            y0Var.j5(y2Var, "doResumeDownloadTask:fail_network_not_connected", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doResumeDownloadTask fail, network not ready", null);
            y0Var.S6(aVarC.field_appId, 803, str);
        } else if (com.tencent.mm.sdk.platformtools.w4.y(y0Var.f175432d)) {
            y0Var.P5(y2Var, jsapiPermissionWrapper);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, aVarC.field_appId, 4, str2, str3, 3);
            Context context3 = y0Var.f175432d;
            tw4.e1.C(context3, js4.m.a(context3).getString(R.string.l5x), js4.m.a(y0Var.f175432d).getString(R.string.l5y), js4.m.a(y0Var.f175432d).getString(R.string.l5q), js4.m.a(y0Var.f175432d).getString(R.string.sg), false, new y4(y0Var, aVarC, str2, str3, y2Var, jsapiPermissionWrapper), new z4(y0Var, aVarC, str2, str3, y2Var), R.color.aaq);
        }
        return true;
    }

    public static boolean z4(y0 y0Var, gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        y0Var.getClass();
        com.tencent.mm.plugin.webview.modeltools.g1 g1Var = new com.tencent.mm.plugin.webview.modeltools.g1();
        g1Var.f173201b = (String) ((HashMap) y2Var.f247333a).get("link");
        g1Var.f173200a = (String) ((HashMap) y2Var.f247333a).get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        g1Var.f173203d = (String) ((HashMap) y2Var.f247333a).get("imgUrl");
        if (com.tencent.mm.sdk.platformtools.x8.K0(g1Var.f173201b)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doUpdateTimelineData link not allow to share %s", g1Var.f173201b);
            y0Var.j5(y2Var, "updateTimelineShareData:fail, link is needed.", null);
            return true;
        }
        if (y0Var.X6(jsapiPermissionWrapper, y2Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doUpdateTimelineData link not allow to share %s", g1Var.f173201b);
            y0Var.j5(y2Var, "updateTimelineShareData:fail, link must be in JS secure domain list", null);
            return true;
        }
        String str = (String) ((HashMap) y2Var.f247333a).get("url");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doUpdateTimelineData url %s, imgUrl:%s", str, g1Var.f173203d);
        com.tencent.mm.plugin.webview.modeltools.i1 i1Var = y0Var.E;
        i1Var.f173235b.put(str, g1Var);
        String strN6 = y0Var.n6();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strN6)) {
            i1Var.f173235b.put(strN6, g1Var);
        }
        y0Var.j5(y2Var, "updateTimelineShareData:ok", null);
        return true;
    }

    public boolean A5(gj4.y2 y2Var) {
        try {
            this.f175455x.f1(39, new Bundle(0));
            j5(y2Var, "clearBounceBackground:ok", null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doClearBounceBackground, exception = %s", e16);
            j5(y2Var, "clearBounceBackground:fail", null);
            return true;
        }
    }

    public boolean A6(gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        String str;
        gj4.y2 y2Var2;
        String strY5;
        Bundle bundleB6 = null;
        if (this.f175452u) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "handleMsg, MsgHandler is busy, old msg will be overrided", null);
        }
        Bundle bundle = this.f175440n;
        if (bundle != null) {
            bundle.setClassLoader(y0.class.getClassLoader());
        }
        this.f175433e = y2Var;
        this.f175452u = true;
        if (y2Var.f247557b.equals("call")) {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
            Set set = gj4.e3.f247372a;
            boolean z16 = z0Var == null;
            if (z16) {
                strY5 = "";
            } else {
                try {
                    strY5 = z0Var.Y5();
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewSecurityUtil", "report, ex = " + e16.getMessage(), null);
                }
            }
            gj4.e3.f247373b = strY5;
            gj4.e3.f247374c = z16 ? "" : z0Var.getCurrentUrl();
            gj4.e3.f247375d = z16 ? "" : z0Var.v9();
            String str2 = y2Var.f247564i;
            this.f175453v = str2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "handleMsg function = %s", str2);
            Integer num = (Integer) vj4.a.f383485c.get(y2Var.f247564i);
            if (num == null) {
                num = -1;
            }
            int iIntValue = num.intValue();
            if (-1 != iIntValue) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(157L, iIntValue, 1L, false);
            }
            String str3 = this.f175453v;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str3 == null) {
                str3 = "";
            }
            tq4.m mVarB = kf.b(str3);
            if (mVarB == null) {
                try {
                    JSONObject jSONObject = y2Var.f247559d;
                    if (jSONObject != null) {
                        bundleB6 = this.f175455x.b6(this.f175453v, jSONObject.toString());
                    }
                } catch (RemoteException e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e17, "proxy handleMsg:%s", this.f175453v);
                }
                if (bundleB6 == null || !bundleB6.getBoolean("handle")) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "unknown function = %s", this.f175453v);
                    k5(y2Var, "system:function_not_exist", null, true, false);
                    return true;
                }
                k5(y2Var, bundleB6.getString("handle_result", ""), null, true, false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "proxy function = %s", this.f175453v);
                return true;
            }
            gj4.l lVar = this.G;
            int i16 = mVarB.f366635c;
            boolean zA = lVar.a(i16);
            String str4 = mVarB.f366633a;
            if (zA) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "isTooFrequent func: %s", str4);
                k5(y2Var, "system:too_frequent", null, true, false);
                lVar.b(i16, str4, o6());
                return true;
            }
            if (str4 == "recordHistory") {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "handleMsg access denied func: %s", str4);
                k5(y2Var, "system:access_denied", null, true, false);
                return true;
            }
            if (!this.f175439m.contains(str4) && jsapiPermissionWrapper.d(i16) == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "handleMsg access denied func: %s", str4);
                k5(y2Var, "system:access_denied", null, true, false);
                if (y2Var.f247564i.equalsIgnoreCase(com.tencent.mm.plugin.appbrand.jsapi.appdownload.q.NAME) && this.f175432d != null) {
                    ((rd5.t0) rd5.t0.f344539d).B(new i4(this));
                }
                return true;
            }
            try {
                x3 x3Var = new x3(this, y2Var, jsapiPermissionWrapper, mVarB);
                str = "MicroMsg.MsgHandler";
                y2Var2 = y2Var;
                try {
                    this.f175459z.e(jsapiPermissionWrapper, o6(), n6(), mVarB.f366635c, y2Var, i6(), x3Var);
                    return x3Var.f175206a;
                } catch (Exception e18) {
                    e = e18;
                    com.tencent.mm.sdk.platformtools.m2.e(str, "handleMsg excpetion %s", e.getMessage());
                    com.tencent.mm.sdk.platformtools.m2.n(str, e, "", new Object[0]);
                    com.tencent.mm.sdk.platformtools.m2.e(str, "unknown type = " + y2Var2.f247557b, null);
                    this.f175452u = false;
                    return false;
                }
            } catch (Exception e19) {
                e = e19;
                str = "MicroMsg.MsgHandler";
                y2Var2 = y2Var;
            }
        } else {
            str = "MicroMsg.MsgHandler";
            y2Var2 = y2Var;
        }
        com.tencent.mm.sdk.platformtools.m2.e(str, "unknown type = " + y2Var2.f247557b, null);
        this.f175452u = false;
        return false;
    }

    public final void B5(Exception exc, Map map) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "doCloseWindow, ex = " + exc.getMessage(), null);
        map.put("err_code", 1);
        map.put("err_msg", "fail");
        j5(this.f175433e, "close window and next:fail", map);
    }

    public final boolean B6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "hideMenuEntry:" + z16, null);
        try {
            try {
                this.f175455x.z4(z16);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "hideMenuEntry succ", null);
                return true;
            } catch (RemoteException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "hideMenuEntry error", null);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "hideMenuEntry succ", null);
                return false;
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "hideMenuEntry succ", null);
            return true;
        }
    }

    public boolean C5(gj4.y2 y2Var) {
        String str = (String) y2Var.f247333a.get("place");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            j5(y2Var, "disableBounceScroll:fail", null);
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            boolean z16 = false;
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                if ("top".equalsIgnoreCase(jSONArray.getString(i16))) {
                    z16 = true;
                }
            }
            if (!z16) {
                j5(y2Var, "disableBounceScroll:ok", null);
                return true;
            }
            try {
                Bundle bundle = new Bundle(1);
                bundle.putInt("webview_disable_bounce_scroll_top", 1);
                this.f175455x.f1(38, bundle);
                j5(y2Var, "disableBounceScroll:ok", null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doDisableBounceScroll, exception = %s", e16);
                j5(y2Var, "disableBounceScroll:fail", null);
            }
            return true;
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doDisableBounceScroll, invalid json array, string = %s", str);
            j5(y2Var, "disableBounceScroll:fail", null);
            return true;
        }
    }

    public final boolean C6(StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent) {
        com.tencent.mm.plugin.appbrand.service.z4 z4Var = (com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class);
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        String str = jxVar.f213343h;
        String str2 = jxVar.f213336a;
        h21.m3 m3Var = (h21.m3) z4Var;
        m3Var.getClass();
        h21.b5 b5VarAa = !com.tencent.mm.sdk.platformtools.x8.K0(str) ? m3Var.aa(str) : !com.tencent.mm.sdk.platformtools.x8.K0(str2) ? m3Var.da(str2) : null;
        if (b5VarAa == null || b5VarAa.D0() == null) {
            return false;
        }
        return b5VarAa.D0().c();
    }

    public boolean D5() {
        try {
            this.f175455x.f1(47, Bundle.EMPTY);
            j5(this.f175433e, "disablePullDownRefresh:ok", null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
            j5(this.f175433e, "disablePullDownRefresh:fail", null);
            return true;
        }
    }

    public final boolean D6() {
        boolean z16 = !com.tencent.mm.sdk.platformtools.x8.K0(this.Y);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "in recording state.", null);
        }
        return z16;
    }

    public boolean E5(gj4.y2 y2Var) {
        try {
            this.f175455x.f1(34, Bundle.EMPTY);
            j5(y2Var, "enablePullDownRefresh:ok", null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doEnablePullDownRefresh, exception = %s", e16);
            j5(y2Var, "enablePullDownRefresh:fail", null);
            return true;
        }
    }

    public boolean E6(String str) {
        return str.startsWith(f175427w1) || str.startsWith(f175428x1) || str.startsWith(f175430z1) || str.startsWith(A1) || str.startsWith(B1) || str.startsWith(f175429y1) || str.startsWith("https://security.wechat.com/security/") || str.startsWith("https://s0.security.wechat.com/") || str.startsWith("https://wx110.qq.com/security/") || str.startsWith("https://sec.wechat.com/security/") || str.startsWith("https://s0.sec.wechat.com/security/");
    }

    public final void F5() {
        Map map;
        String str = (String) ((HashMap) this.f175433e.f247333a).get("type");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && !f175426v1.contains(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doGeoLocation fail, unsupported type = %s", str);
            j5(this.f175433e, "geo_location:fail_unsupported_type", null);
            return;
        }
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p pVarD = ru0.p.d();
        this.N = pVarD;
        if (pVarD == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doGeoLocation fail, iGetLocation is null", null);
            j5(this.f175433e, "geo_location:fail", null);
            return;
        }
        String str2 = (String) ((HashMap) this.f175433e.f247333a).get("type");
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.plugin.webview.core.u3 u3Var = com.tencent.mm.plugin.webview.core.u3.f171966a;
        if (((Boolean) ((oh5.n) com.tencent.mm.plugin.webview.core.u3.f171970e).getValue()).booleanValue() && (map = this.T) != null && com.tencent.mm.sdk.platformtools.x8.C0(map.get("type"), str2) && Math.abs(jCurrentTimeMillis - this.U) < ((Number) ((oh5.n) com.tencent.mm.plugin.webview.core.u3.f171971f).getValue()).intValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "startGeoLocation return cache location", null);
            this.T.put("cached", Boolean.TRUE);
            j5(this.f175433e, "geo_location:ok", this.T);
            return;
        }
        this.U = jCurrentTimeMillis;
        if (this.P == null) {
            this.P = new j5(this, str2);
        }
        if (this.Q == null) {
            this.Q = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        }
        this.Q.postDelayed(new k5(this), 20000L);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || str2.equalsIgnoreCase("gcj02")) {
            ((ru0.p) this.N).h(this.P, false);
        } else {
            if (str2.equalsIgnoreCase("wgs84")) {
                ((ru0.p) this.N).i(this.P, false);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "startGeoLocation, should not reach here !!!!!", null);
            this.P = null;
            j5(this.f175433e, "geo_location:fail_unsupported_type_startgeo", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean F6() {
        /*
            r7 = this;
            java.lang.String r0 = "MicroMsg.MsgHandler"
            com.tencent.mm.plugin.webview.core.p1 r1 = com.tencent.mm.plugin.webview.core.r1.f171936a
            boolean r1 = vj.ma.a()
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L33
            com.tencent.mm.sdk.platformtools.r4 r1 = com.tencent.mm.plugin.webview.core.s1.a()
            java.lang.String r5 = "forcesharecard"
            int r1 = r1.n(r5, r4)
            if (r1 != r2) goto L1b
            r1 = r2
            goto L1c
        L1b:
            r1 = r4
        L1c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "forceShareCard = "
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "WebViewCommand"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r3)
            if (r1 == 0) goto L33
            r1 = r2
            goto L34
        L33:
            r1 = r4
        L34:
            if (r1 == 0) goto L37
            return r4
        L37:
            com.tencent.mm.plugin.webview.stub.z0 r1 = r7.f175455x     // Catch: java.lang.Exception -> L57
            if (r1 == 0) goto L41
            r5 = 259(0x103, float:3.63E-43)
            android.os.Bundle r3 = r1.f1(r5, r3)     // Catch: java.lang.Exception -> L57
        L41:
            if (r3 == 0) goto L65
            java.lang.String r1 = "k_text_url_share"
            boolean r1 = r3.getBoolean(r1, r4)     // Catch: java.lang.Exception -> L57
            java.lang.String r3 = "isShareTypeText = %b"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L57
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Exception -> L57
            r2[r4] = r5     // Catch: java.lang.Exception -> L57
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r2)     // Catch: java.lang.Exception -> L57
            return r1
        L57:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "isShareTypeText error : %s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r1)
        L65:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.F6():boolean");
    }

    public boolean G5(gj4.y2 y2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "getGameCommInfo call", null);
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("cmd"), 0);
        String str = (String) y2Var.f247333a.get("param");
        if (iO != 10002) {
            iv4.a.a(new o1(this, iO, str, y2Var));
            return true;
        }
        com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
        if (z0Var == null) {
            return true;
        }
        try {
            Bundle bundleF1 = z0Var.f1(97, null);
            if (bundleF1 == null) {
                return true;
            }
            int i16 = bundleF1.getInt("web_page_count");
            HashMap map = new HashMap();
            map.put("webpageCount", Integer.valueOf(i16));
            j5(y2Var, "getGameCommInfo:ok", map);
            return true;
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doGetGameCommInfo exception, " + e16.getMessage(), null);
            j5(y2Var, "getGameCommInfo:fail", null);
            return true;
        }
    }

    public boolean H5(gj4.y2 y2Var) {
        String currentUrl = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doIdCardRealnameVerify call", null);
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        Intent intent = new Intent();
        try {
            currentUrl = this.f175455x.getCurrentUrl();
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(currentUrl)) {
            intent.putExtra("appId", this.f175459z.c(currentUrl));
            intent.putExtra("timeStamp", walletJsapiData.f181673h);
            intent.putExtra("nonceStr", walletJsapiData.f181672g);
            intent.putExtra("packageExt", walletJsapiData.f181674i);
            intent.putExtra("signtype", walletJsapiData.f181671f);
            intent.putExtra("paySignature", walletJsapiData.f181678p);
            try {
                intent.putExtra("url", this.f175455x.getCurrentUrl());
            } catch (RemoteException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e17, "", new Object[0]);
            }
            intent.putExtra("pay_channel", walletJsapiData.f181684v);
            intent.putExtra("real_name_verify_mode", 2);
            intent.setFlags(536870912);
            intent.putExtra("realname_scene", 1);
            ((MMActivity) this.f175432d).mmSetOnActivityResultCallback(this);
            oq4.l.n(this.f175432d, "wallet_core", ".id_verify.WalletRealNameProcessProxyUI", intent, 41);
        }
        return true;
    }

    public final void H6(boolean z16) {
        this.f175446q1 = z16;
        if (this.f175448r1) {
            return;
        }
        this.f175448r1 = true;
        this.f175438l1.alive();
        this.f175444p1.alive();
    }

    public boolean I5(gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        int iO = com.tencent.mm.sdk.platformtools.x8.O(com.tencent.mm.sdk.platformtools.x8.f1(y2Var.f247333a.get(gl.d4.COL_ID)), 0);
        if (iO <= 0) {
            j5(y2Var, "kvReport:fail", null);
            return true;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.e(iO, com.tencent.mm.sdk.platformtools.x8.f1(y2Var.f247333a.get("value")), com.tencent.mm.sdk.platformtools.x8.O(com.tencent.mm.sdk.platformtools.x8.f1(y2Var.f247333a.get("is_report_now")), 0) > 0, com.tencent.mm.sdk.platformtools.x8.O(com.tencent.mm.sdk.platformtools.x8.f1(y2Var.f247333a.get("is_important")), 0) > 0);
        j5(y2Var, "kvReport:ok", null);
        return true;
    }

    public final Bundle I6(String str, int i16, Bundle bundle) {
        try {
            return this.f175455x.f1(i16, bundle);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "[NFC] " + str + " callback RemoteException!" + e16.toString(), null);
            return null;
        }
    }

    public final void J5(String str, String str2, String str3, String str4) {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doLaunch3RdAppImpl pkg:" + str, null);
            Intent launchIntentForPackage = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                Bundle bundle = new Bundle();
                com.tencent.mm.pluginsdk.model.app.k1.i(bundle, str2);
                launchIntentForPackage.putExtras(bundle);
                launchIntentForPackage.addFlags(268435456).addFlags(134217728);
                Bundle bundle2 = new Bundle();
                bundle2.putString("current_page_url", str3);
                bundle2.putString("current_page_appid", str4);
                ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                Context context = this.f175432d;
                f5 f5Var = new f5(this, str);
                ((cs.c) i0Var).getClass();
                com.tencent.mm.pluginsdk.model.app.w.u(context, launchIntentForPackage, null, f5Var, bundle2);
                return;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doLaunch3RdAppImpl getLaunchIntentForPackage, %s", e16.getMessage());
        }
        j5(this.f175433e, "launch_3rdApp:fail", null);
    }

    public final boolean J6(String str, int i16, Bundle bundle) {
        Bundle bundleI6 = I6(str, i16, bundle);
        int i17 = -1;
        if (bundleI6 != null) {
            i17 = bundleI6.getInt("status", -1);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "[NFC] " + str + " callback fail!", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "[NFC] " + str + " result status : " + i17, null);
        if (i17 == 0) {
            j5(this.f175433e, str + ":nfc_not_support", null);
            return false;
        }
        if (i17 == 1) {
            j5(this.f175433e, str + ":nfc_off", null);
            return false;
        }
        if (i17 == 2) {
            j5(this.f175433e, str + ":disconnect", null);
        } else if (i17 != 3) {
            if (i17 != 4) {
                j5(this.f175433e, str + ":fail", null);
                return false;
            }
            j5(this.f175433e, str + ":card_not_support", null);
            return false;
        }
        return true;
    }

    public boolean K5(gj4.y2 y2Var) {
        if (gp.b.v(this.f175432d) || gp.b.e(this.f175432d)) {
            return false;
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Activity activity = (Activity) this.f175432d;
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(activity, "android.permission.CAMERA", 18, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenCamera checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), this.f175432d);
        if (!zA) {
            return false;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0);
        String str = (String) y2Var.f247333a.get("use");
        VideoTransPara videoTransPara = new SightParams(3, 0).f140016f;
        RecordConfigProvider recordConfigProviderE = RecordConfigProvider.e(videoTransPara, videoTransPara.f66757h * 1000, 16);
        Boolean bool = Boolean.TRUE;
        recordConfigProviderE.f146467s = bool;
        recordConfigProviderE.f146468t = Boolean.FALSE;
        recordConfigProviderE.f146470v = bool;
        ((d80.d2) ((e80.w0) bv4.n0.c(e80.w0.class))).aa((ComponentActivity) this.f175432d, recordConfigProviderE, new d5(this, y2Var, str, iO));
        return true;
    }

    public void K6(int i16, String str, Map map, boolean z16) {
        Bundle bundle = new Bundle();
        bundle.putInt("FTS_KEY_onStartWebSearch_type", i16);
        bundle.putString("FTS_KEY_onStartWebSearch_query", str);
        bundle.putSerializable("FTS_KEY_onStartWebSearch_params", new HashMap(map));
        bundle.putBoolean("FTS_KEY_onStartWebSearch_isBack", z16);
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
            if (z0Var != null) {
                z0Var.callback(135, bundle);
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "onSearchDataReady exception" + e16.getMessage(), null);
        }
    }

    public boolean L5(gj4.y2 y2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "openGameRegion call", null);
        Context context = this.f175432d;
        if (!(context instanceof MMActivity)) {
            return true;
        }
        ((MMActivity) context).mmSetOnActivityResultCallback(this);
        oq4.l.o(this.f175432d, "game", ".ui.GameRegionSelectUI", null, 42, false);
        return true;
    }

    public boolean L6(gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "openMusicPage", null);
        this.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) s0VarSa;
        r0Var.getClass();
        HashMap map2 = (HashMap) map;
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(map2.get("webview_instance_id"), -1);
        r0Var.f171591d.add(Integer.valueOf(iO1));
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map2.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception unused) {
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "openMusicPage webviewID:%s", Integer.valueOf(iO1));
        ((sb0.c3) ((tb0.b1) bv4.n0.c(tb0.b1.class))).getClass();
        ti4.k0.f364830a.a(jSONObject, true);
        return false;
    }

    public boolean M5(gj4.y2 y2Var) throws NumberFormatException {
        String str = (String) y2Var.f247333a.get("latitude");
        String str2 = (String) y2Var.f247333a.get("longitude");
        String str3 = (String) y2Var.f247333a.get("destinationName");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            j5(y2Var, "openMapNavigateMenu:fail", null);
            return true;
        }
        try {
            double d16 = Double.parseDouble(str);
            double d17 = Double.parseDouble(str2);
            int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("preferMap"), 0);
            Context context = this.f175432d;
            if (context == null || !(context instanceof Activity) || ((Activity) context).isFinishing()) {
                j5(y2Var, "openMapNavigateMenu:fail", null);
            } else {
                com.tencent.mm.sdk.platformtools.x3.h(new c3(this, iO, d16, d17, str3, h5(y2Var)));
            }
            return true;
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenMapNavigateMenu, parse double, exception = %s", null);
            j5(y2Var, "openMapNavigateMenu:fail", null);
            return true;
        }
    }

    public final boolean M6(Integer num, int i16, int i17, String str, Intent intent) {
        intent.putExtra("key_product_scene", i16);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenProductView, productType = %d", num);
        Context context = this.f175432d;
        if (context instanceof MMActivity) {
            ((MMActivity) context).mmSetOnActivityResultCallback(this);
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 10000 || iIntValue == 20000) {
                    oq4.l.j(this.f175432d, "card", ".ui.CardProductUI", intent, null);
                    j5(this.f175433e, "open_product_view:ok", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenProductView fail, productType = %d", num);
                    if (i16 == 8) {
                        j5(this.f175433e, "open_product_view_with_id:fail", null);
                    } else {
                        j5(this.f175433e, "open_product_view:fail", null);
                    }
                }
            } else if (i17 == 0) {
                oq4.l.j(this.f175432d, "product", ".ui.MallProductUI", intent, null);
                j5(this.f175433e, "open_product_view:ok", null);
            } else if (i17 != 1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenProductView fail, productType = %d, viewType = %d", num, Integer.valueOf(i17));
                j5(this.f175433e, "open_product_view:fail", null);
            } else {
                intent.putExtra("key_Qrcode_Url", str);
                intent.putExtra("key_ProductUI_getProductInfoScene", 4);
                oq4.l.n(this.f175432d, "scanner", ".ui.ProductUI", intent, 10);
            }
        } else {
            j5(this.f175433e, "open_product_view:fail", null);
        }
        return true;
    }

    public boolean N5(String str, JsapiPermissionWrapper jsapiPermissionWrapper) {
        Map map;
        Map map2;
        Map map3;
        Map map4;
        Map map5;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doProfile fail, username is null", null);
            this.f175452u = false;
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, js4.m.a(this.f175432d).getString(R.string.fds, 3, -1), 0).show();
            this.f175452u = false;
            return false;
        }
        gj4.y2 y2Var = this.f175433e;
        if (y2Var != null) {
            gj4.e3.a(y2Var.f247563h, q6(Scopes.PROFILE), str, null);
        }
        if (!rg0.j1.b().n()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doProfile, hasLogin is false", null);
            this.f175452u = false;
            return false;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().g0(str);
        }
        Intent intent = new Intent();
        gj4.y2 y2Var2 = this.f175433e;
        String str2 = (y2Var2 == null || (map5 = y2Var2.f247333a) == null || map5.get("profileReportInfo") == null) ? "" : (String) this.f175433e.f247333a.get("profileReportInfo");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            intent.putExtra("key_add_contact_report_info", str2);
        }
        Bundle bundle = this.f175440n;
        if (bundle != null && bundle.getBoolean("KFromBizSearch")) {
            intent.putExtra("Contact_Ext_Args", this.f175440n.getBundle("KBizSearchExtArgs"));
        }
        gj4.y2 y2Var3 = this.f175433e;
        if (y2Var3 != null && (map4 = y2Var3.f247333a) != null && map4.get("channelSessionId") != null) {
            intent.putExtra("key_channel_session_id", (String) this.f175433e.f247333a.get("channelSessionId"));
        }
        gj4.y2 y2Var4 = this.f175433e;
        if (y2Var4 != null && (map3 = y2Var4.f247333a) != null && map3.get("isFromFinder") != null) {
            intent.putExtra("biz_profile_enter_from_finder", this.f175433e.f247333a.get("isFromFinder").equals("true"));
        }
        gj4.y2 y2Var5 = this.f175433e;
        if (y2Var5 != null && (map2 = y2Var5.f247333a) != null && map2.get("luckMoneySpringEventUrl") != null) {
            intent.putExtra("biz_profile_enter_from_luck_money_spring_event_url", (String) this.f175433e.f247333a.get("luckMoneySpringEventUrl"));
        }
        gj4.y2 y2Var6 = this.f175433e;
        if (y2Var6 != null && (map = y2Var6.f247333a) != null && map.get("tabType") != null) {
            if (com.tencent.mm.sdk.platformtools.x8.D1((String) this.f175433e.f247333a.get("tabType"), 0) == 2) {
                intent.putExtra("biz_profile_tab_type", 1);
            } else {
                intent.putExtra("biz_profile_tab_type", 0);
            }
        }
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            if (this.f175449s != null) {
                ((nt0.w6) nt0.x7.a()).e(this.f175449s);
            }
            this.f175449s = str;
            ((nt0.w6) nt0.x7.a()).a(str, "", new j1(this, intent));
            try {
                Bundle bundle2 = new Bundle();
                bundle2.putString("function", Scopes.PROFILE);
                bundle2.putString(gl.d4.COL_USERNAME, str);
                this.f175455x.f1(j61.b1.CTRL_INDEX, bundle2);
                this.f175452u = false;
            } catch (RemoteException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "show dialog fail %s", e16.getMessage());
            }
            return true;
        }
        intent.addFlags(268435456);
        intent.putExtra("Contact_User", d3VarN.h1());
        if (d3VarN.o2()) {
            Bundle bundle3 = this.f175440n;
            int i16 = bundle3 != null ? bundle3.getInt("Contact_Scene", 42) : 42;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, d3VarN.h1() + "," + i16);
            intent.putExtra("Contact_Scene", i16);
        }
        if (d3VarN.u2()) {
            SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
            au auVar = setLocalQQMobileEvent.f52108g;
            auVar.f212339a = intent;
            auVar.f212340b = d3VarN.h1();
            setLocalQQMobileEvent.e();
        }
        h7(intent);
        j5(this.f175433e, "profile:ok", null);
        return false;
    }

    public boolean N6(gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "playMusic", null);
        this.f175452u = false;
        mh4.s0 s0VarSa = com.tencent.mm.plugin.webview.modeltools.z.sa();
        Map map = y2Var.f247333a;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) s0VarSa;
        r0Var.getClass();
        HashMap map2 = (HashMap) map;
        int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(map2.get("webview_instance_id"), -1);
        r0Var.f171591d.add(Integer.valueOf(iO1));
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map2.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception unused) {
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "playMusic webviewID:%s", Integer.valueOf(iO1));
        ((sb0.c3) ((tb0.b1) bv4.n0.c(tb0.b1.class))).getClass();
        ti4.k0.f364830a.a(jSONObject, false);
        return false;
    }

    public boolean O5(gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        long jLongValue;
        boolean z16 = false;
        int iO = com.tencent.mm.sdk.platformtools.x8.O(com.tencent.mm.sdk.platformtools.x8.f1(y2Var.f247333a.get(gl.d4.COL_ID)), 0);
        if (iO <= 0) {
            j5(y2Var, "realtimeReport:fail", null);
            return true;
        }
        String strF1 = com.tencent.mm.sdk.platformtools.x8.f1(y2Var.f247333a.get("value"));
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O(com.tencent.mm.sdk.platformtools.x8.f1(y2Var.f247333a.get("type")), 0);
        com.tencent.mm.plugin.webview.model.s0 s0Var = com.tencent.mm.plugin.webview.model.r0.f173008a;
        s0Var.getClass();
        if (rg0.j1.a()) {
            com.tencent.mm.plugin.webview.model.p0 p0VarYa = com.tencent.mm.plugin.webview.modeltools.z.ya();
            Integer numValueOf = Integer.valueOf(iO);
            com.tencent.mm.sdk.platformtools.t6 t6Var = p0VarYa.f172984e;
            Long l16 = (Long) t6Var.b(numValueOf);
            if (l16 != null) {
                jLongValue = l16.longValue();
            } else {
                Cursor cursorA = p0VarYa.f172983d.a(String.format("select %s from %s where %s=?", "liftTime", "JsLogBlockList", "logId"), new String[]{String.valueOf(iO)}, 2);
                if (cursorA == null) {
                    jLongValue = 0;
                } else if (cursorA.moveToFirst()) {
                    jLongValue = cursorA.getLong(0);
                    cursorA.close();
                } else {
                    cursorA.close();
                    jLongValue = 0;
                }
            }
            if (jLongValue != 0 && jLongValue < com.tencent.mm.sdk.platformtools.x8.i1()) {
                Integer numValueOf2 = Integer.valueOf(iO);
                if (numValueOf2 == null) {
                    throw new NullPointerException("key == null");
                }
                if (t6Var.b(numValueOf2) != null) {
                    t6Var.c(numValueOf2, null);
                }
                jLongValue = 0;
            }
            if (jLongValue == 0 || jLongValue < com.tencent.mm.sdk.platformtools.x8.i1()) {
                zt3 zt3Var = new zt3();
                zt3Var.f416365d = iO;
                zt3Var.f416366e = com.tencent.mm.protobuf.g.c(strF1);
                zt3Var.f416369h = iO2;
                ((LinkedList) s0Var.f173037d).add(zt3Var);
                z16 = true;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebView.JsLogHelper", "kvStat(), acc not ready, skip", null);
        }
        if (z16) {
            j5(y2Var, "realtimeReport:ok", null);
            return true;
        }
        j5(y2Var, "realtimeReport:fail", null);
        return true;
    }

    public boolean O6(String str) {
        boolean zRemove = this.f175439m.remove(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "removeInvokedJsApiFromMenu, functionName = %s, succ = %s.", str, Boolean.valueOf(zRemove));
        return zRemove;
    }

    public final boolean P5(gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) y2Var.f247333a.get("download_id"), -1L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doResumeDownloadTask, downloadId = " + jU, null);
        if (jU <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doResumeDownloadTask fail, invalid downloadId = " + jU, null);
            j5(y2Var, "resume_download_task:fail", null);
            return true;
        }
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jU);
        if (aVarC != null && aVarC.field_fromDownloadApp) {
            aVarC.field_fromDownloadApp = false;
            aVarC.field_showNotification = true;
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
            ts1.s sVar = (ts1.s) bv4.n0.c(ts1.s.class);
            String str = aVarC.field_appId;
            ((ss1.q) sVar).getClass();
            com.tencent.mm.plugin.downloader_app.model.r0.e(str);
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        boolean zW = com.tencent.mm.plugin.downloader.model.r0.i().w(jU);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doResumeDownloadTask, ret = " + zW, null);
        if (zW) {
            j5(y2Var, "resume_download_task:ok", null);
        } else {
            j5(y2Var, "resume_download_task:fail", null);
        }
        return true;
    }

    public boolean Q5(gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        Context context = this.f175432d;
        if (context == null || !(context instanceof MMActivity)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "context is null", null);
            j5(y2Var, "selectPedometerSource:fail", null);
            return true;
        }
        ((MMActivity) context).mmSetOnActivityResultCallback(this);
        oq4.l.n(this.f175432d, "exdevice", ".ui.ExdeviceAddDataSourceUI", new Intent(), 26);
        return true;
    }

    public final void Q6(gj4.y2 y2Var, boolean z16) {
        com.tencent.mm.plugin.webview.stub.z0 z0Var;
        String[] stringArray;
        Object[] objArr;
        if (y2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "msg is null when report.", null);
            return;
        }
        String str = y2Var.f247564i;
        HashMap map = (HashMap) y2Var.f247563h;
        map.put("isSuccess", Boolean.valueOf(z16));
        String str2 = (String) y2Var.f247333a.get("key_webview_init_url");
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        map.put("report_initUrl", str2);
        String str3 = (String) y2Var.f247333a.get("key_wxapp_id");
        if (str3 == null) {
            str3 = "";
        }
        map.put("containerEnv", str3);
        String str4 = (String) y2Var.f247333a.get("key_wxapp_path");
        if (str4 == null) {
            str4 = "";
        }
        map.put("miniProgramPath", str4);
        gj4.e3.b(str, map);
        Bundle bundle = this.f175440n;
        if (!"miniProgram".equals(bundle != null ? bundle.getString("key_webview_container_env") : "") || (z0Var = this.f175455x) == null) {
            return;
        }
        try {
            Bundle bundleF1 = z0Var.f1(145, null);
            if (bundleF1 == null || (stringArray = bundleF1.getStringArray("key_webview_apbrand_jsapi_report_args")) == null || stringArray.length != 19) {
                return;
            }
            stringArray[10] = str;
            str.getClass();
            stringArray[11] = !str.equals("getBrandWCPayRequest") ? "" : y2Var.f247333a.get("package").toString();
            stringArray[12] = "true".equals(g9.a(y2Var, "isSuccess")) ? "1" : "2";
            stringArray[13] = g9.a(y2Var, "permissionValue");
            stringArray[14] = g9.a(y2Var, "jsapiErrorCode");
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            int i16 = 0;
            if (stringArray.length <= 0) {
                objArr = new Object[0];
            } else {
                Object[] objArr2 = new Object[stringArray.length];
                int length = stringArray.length;
                int i17 = 0;
                while (i16 < length) {
                    String strB = stringArray[i16];
                    if (strB == null) {
                        strB = "";
                    } else if (strB.contains(",") || strB.contains("/")) {
                        strB = g9.b(strB);
                    }
                    objArr2[i17] = strB;
                    i16++;
                    i17++;
                }
                objArr = objArr2;
            }
            g0Var.c(14993, objArr);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("kv_14993", "" + e16, null);
        }
    }

    public final void R5(com.tencent.mm.pluginsdk.model.app.m mVar, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        S5(mVar, str, str2, str3, str4, str5, str6, str7, null);
    }

    public final void R6(SnsAdClick snsAdClick) {
        ReportAdClickEvent reportAdClickEvent = new ReportAdClickEvent();
        reportAdClickEvent.f52027g.f214493a = snsAdClick;
        reportAdClickEvent.e();
    }

    public final void S5(final com.tencent.mm.pluginsdk.model.app.m mVar, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final g8 g8Var) {
        ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0$$a
            /* JADX WARN: Removed duplicated region for block: B:110:0x02bf  */
            /* JADX WARN: Removed duplicated region for block: B:118:0x0335  */
            /* JADX WARN: Removed duplicated region for block: B:120:0x033a A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:124:0x0349  */
            /* JADX WARN: Removed duplicated region for block: B:125:0x034b  */
            /* JADX WARN: Removed duplicated region for block: B:128:0x0353  */
            /* JADX WARN: Removed duplicated region for block: B:129:0x0354  */
            /* JADX WARN: Removed duplicated region for block: B:136:0x0370  */
            /* JADX WARN: Removed duplicated region for block: B:140:0x038c  */
            /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 919
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0$$a.run():void");
            }
        });
    }

    public final void S6(String str, int i16, String str2) {
        GameWatchReportEvent gameWatchReportEvent = new GameWatchReportEvent();
        ye yeVar = gameWatchReportEvent.f51717g;
        yeVar.f214640a = str;
        yeVar.f214641b = 2;
        yeVar.f214642c = i16;
        yeVar.f214643d = str2;
        gameWatchReportEvent.e();
    }

    public boolean T5(gj4.y2 y2Var) {
        Bundle bundle = new Bundle();
        String strE = com.tencent.mm.pluginsdk.ui.tools.z8.e((String) y2Var.f247333a.get("wxbackgroundColor"));
        if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
            strE = (String) y2Var.f247333a.get("backgroundColor");
        }
        bundle.putString("key_set_bounce_background_color", strE);
        try {
            this.f175455x.f1(72, bundle);
            j5(y2Var, "setBounceBackground:ok", null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "setBounceBackground, exception = %s", e16);
            j5(y2Var, "setBounceBackground:fail", null);
            return true;
        }
    }

    public final void T6(String str, String str2, String str3, int i16, int i17, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("share_report_pre_msg_url");
        String string2 = bundle.getString("share_report_pre_msg_title");
        String string3 = bundle.getString("share_report_pre_msg_desc");
        String string4 = bundle.getString("share_report_pre_msg_icon_url");
        String string5 = bundle.getString("share_report_pre_msg_appid");
        int i18 = bundle.getInt("share_report_from_scene", 0);
        String string6 = bundle.getString("share_report_biz_username");
        String string7 = bundle.getString("share_report_current_url");
        String string8 = bundle.getString("share_report_current_title");
        WXMediaMessage wXMediaMessage = this.f175434f;
        WXMediaMessage.IMediaObject iMediaObject = wXMediaMessage.mediaObject;
        String str4 = iMediaObject instanceof WXWebpageObject ? ((WXWebpageObject) iMediaObject).webpageUrl : "";
        String str5 = wXMediaMessage.title;
        String str6 = wXMediaMessage.description;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(14062, string, string2, string3, string4, string5, Integer.valueOf(i18), string6, string7, string8, str, str4, str5, str6, str2, Integer.valueOf(i16));
        Bundle bundle2 = bundle.getBundle("ad_report_bundle");
        String strO6 = o6();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strO6) && bundle2 != null) {
            String string9 = bundle2.getString("ad_report_ux_info");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string9)) {
                g0Var.c(19214, Integer.valueOf((int) (System.currentTimeMillis() / 1000)), Integer.valueOf(i17), str3, string9, str, bundle2.getString("ad_report_mid", ""), bundle2.getString("ad_report_idx", ""), strO6);
            }
        }
        if (!F6() || i17 <= 0 || i17 >= 4) {
            return;
        }
        int i19 = bundle.getInt("geta8key_scene", 0);
        int i26 = bundle.getInt("key_get_a8key_req_params_req_id", 0);
        String string10 = bundle.getString("rawUrl");
        com.tencent.mm.sdk.platformtools.m6 m6Var = com.tencent.mm.pluginsdk.ui.tools.z8.f181549a;
        g0Var.c(24710, str3, Integer.valueOf(i17), Integer.valueOf(i19), ba.a(string10), ba.a(y6(string7)), ba.a(string7), Integer.valueOf(i26), bundle.getString("key_get_a8key_req_params_msg_id"), Integer.valueOf(bundle.getInt("key_get_a8key_req_params_ctrl_mode")));
    }

    public final boolean U5(gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) throws Resources.NotFoundException, UnsupportedEncodingException {
        if (!com.tencent.mm.plugin.webview.stub.a.a(this.f175432d)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "Tencent QQ hasn't installed at all.", null);
            j5(y2Var, "shareQQ:fail", null);
            return true;
        }
        if (this.f175434f == null) {
            this.f175434f = p5(y2Var, false);
        }
        String str = (String) y2Var.f247333a.get("img_url");
        String string = (String) y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String str2 = (String) y2Var.f247333a.get("desc");
        String string2 = js4.m.a(this.f175432d).getString(R.string.wp);
        String currentUrl = (String) y2Var.f247333a.get("link");
        try {
            if (com.tencent.mm.sdk.platformtools.x8.K0(currentUrl)) {
                currentUrl = this.f175455x.getCurrentUrl();
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "Get current url fail. exception : %s", e16.getMessage());
        }
        String strY6 = y6(currentUrl);
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            string = js4.m.a(this.f175432d).getString(R.string.l6g);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strY6) || com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "url(%s) or title(%s) or description(%s) is null or nil.", strY6, string, str2);
            j5(y2Var, "shareQQ:fail", null);
            return true;
        }
        HashMap map = new HashMap();
        map.put("image_url", com.tencent.mm.pluginsdk.ui.tools.z8.d(str, 2));
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, com.tencent.mm.pluginsdk.ui.tools.z8.d(string, 2));
        map.put("description", com.tencent.mm.pluginsdk.ui.tools.z8.d(str2, 2));
        map.put("url", com.tencent.mm.pluginsdk.ui.tools.z8.d(strY6, 2));
        map.put("app_name", com.tencent.mm.pluginsdk.ui.tools.z8.d(string2, 2));
        map.put("req_type", com.tencent.mm.pluginsdk.ui.tools.z8.d(String.valueOf(1), 2));
        if (y2Var.f247564i.equalsIgnoreCase("shareQZone")) {
            map.put("cflag", com.tencent.mm.pluginsdk.ui.tools.z8.d(String.valueOf(1), 2));
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("mqqapi://share/to_fri?file_type=news&share_id=1103188687&" + com.tencent.mm.pluginsdk.ui.tools.z8.c(map)));
        intent.putExtra("pkg_name", "com.tencent.mm");
        intent.getStringExtra("pkg_name");
        intent.setFlags(268435456);
        int i16 = "shareQQ".equals(y2Var.f247564i) ? 5 : 6;
        this.E.a(i16, (String) y2Var.f247333a.get("use_update_jsapi_data"));
        if (com.tencent.mm.sdk.platformtools.x8.I0(this.f175432d, intent, true, false) && (this.f175432d instanceof Activity)) {
            try {
                i7(i16, 1);
                Context context = this.f175432d;
                Activity activity = (Activity) context;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(44);
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/MsgHandler", "doShareQQ", "(Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;Lcom/tencent/mm/protocal/JsapiPermissionWrapper;)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                j5(y2Var, y2Var.f247564i + ":ok", null);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e17, "", new Object[0]);
                i7(i16, 2);
                j5(y2Var, y2Var.f247564i + ":fail", null);
            }
        } else {
            i7(i16, 2);
            j5(y2Var, y2Var.f247564i + ":fail", null);
        }
        return true;
    }

    public void U6(Context context, com.tencent.mm.plugin.webview.stub.z0 z0Var) {
        Object[] objArr = new Object[1];
        objArr[0] = z0Var == null ? "null" : z0Var.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "set context and callbacker, callbacker %s", objArr);
        this.f175432d = context;
        r rVar = this.f175459z;
        if (rVar != null) {
            rVar.f175238h = context;
            rVar.f175239i = z0Var;
        }
        this.f175455x = z0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x00e9 A[Catch: NumberFormatException -> 0x00e4, TryCatch #0 {NumberFormatException -> 0x00e4, blocks: (B:148:0x00db, B:156:0x00e9, B:158:0x00f2, B:157:0x00ee), top: B:217:0x00db }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00ee A[Catch: NumberFormatException -> 0x00e4, TryCatch #0 {NumberFormatException -> 0x00e4, blocks: (B:148:0x00db, B:156:0x00e9, B:158:0x00f2, B:157:0x00ee), top: B:217:0x00db }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean V5(gj4.y2 r23, com.tencent.mm.protocal.JsapiPermissionWrapper r24, boolean r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.V5(gj4.y2, com.tencent.mm.protocal.JsapiPermissionWrapper, boolean, boolean):boolean");
    }

    public void V6(Context context, com.tencent.mm.plugin.webview.stub.z0 z0Var, com.tencent.mm.plugin.webview.stub.z0 z0Var2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "set context, callbacker and service callbacker", null);
        this.f175432d = context;
        r rVar = this.f175459z;
        if (rVar != null) {
            rVar.f175238h = context;
            rVar.f175239i = z0Var;
        }
        if (z0Var2 == null) {
            g6();
        }
        this.f175455x = z0Var;
        this.f175457y = z0Var2;
    }

    public boolean W5(gj4.y2 y2Var) {
        this.f175452u = false;
        try {
            Bundle bundleF1 = this.f175455x.f1(79, new Bundle());
            HashMap map = new HashMap();
            int i16 = bundleF1.getInt("height", 0);
            if (i16 > 0) {
                map.put("height", Integer.valueOf(is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, i16)));
                i5(this.f175455x, y2Var, "showSmileyPanel:ok", map, true, false, true);
            } else {
                i5(this.f175455x, y2Var, "showSmileyPanel:fail", null, true, false, true);
            }
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doShowSmileyPanel, exception = %s", e16);
            i5(this.f175455x, y2Var, "showSmileyPanel:fail", null, true, false, true);
            return true;
        }
    }

    public void W6(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "setIsBusy: %b, function:%s", Boolean.valueOf(z16), str);
        this.f175452u = z16;
    }

    public boolean X5(gj4.y2 y2Var) {
        try {
            this.f175455x.f1(35, Bundle.EMPTY);
            j5(y2Var, "startPullDownRefresh:ok", null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doStartPullDownRefresh, exception = %s", e16);
            j5(y2Var, "startPullDownRefresh:fail", null);
            return true;
        }
    }

    public final boolean X6(JsapiPermissionWrapper jsapiPermissionWrapper, gj4.y2 y2Var) {
        Object obj = y2Var.f247333a.get("__jsapi_fw_ext_info");
        return Y6((String) y2Var.f247333a.get("link"), obj instanceof Bundle ? ((Bundle) obj).getString("__jsapi_fw_ext_info_key_current_url") : null);
    }

    public final boolean Y5(gj4.y2 y2Var) {
        if (D6()) {
            try {
                this.f175455x.callback(TXLiveConstants.PLAY_EVT_PLAY_LOADING, null);
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "callback start record failed", null);
            }
            j5(y2Var, "startRecord:fail_recording", null);
            return true;
        }
        String str = (String) ((HashMap) y2Var.f247333a).get("appId");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "appId is null or nil.", null);
            j5(y2Var, "startRecord:fail_missing arguments", null);
            return true;
        }
        gj4.e3.a(y2Var.f247563h, false, null, str);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = this.f175432d;
        ((g70.f) jVar).getClass();
        if (!pp4.u.d(context, "android.permission.RECORD_AUDIO", true)) {
            WebViewStubTempUI.K6(this.f175432d, this.f175455x, new String[]{"android.permission.RECORD_AUDIO"}, 116, this.A);
            return true;
        }
        HashMap map = com.tencent.mm.plugin.webview.model.j5.f172926a;
        String str2 = "_USER_FOR_WEBVIEW_JSAPI" + nt0.v1.a(str, System.currentTimeMillis());
        WebViewJSSDKFileItem webViewJSSDKFileItemC = com.tencent.mm.plugin.webview.model.h4.c(str2);
        webViewJSSDKFileItemC.f172703d = str;
        com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemC);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "start record appId : %s, voice file name : %s, voice file path : %s", str, str2, webViewJSSDKFileItemC.f172706g);
        this.Y = webViewJSSDKFileItemC.f172704e;
        com.tencent.mm.sdk.platformtools.x3.h(new k6(this, webViewJSSDKFileItemC, y2Var));
        try {
            this.f175455x.callback(TXLiveConstants.PLAY_EVT_PLAY_LOADING, null);
        } catch (Exception unused2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "callback start record failed", null);
        }
        j5(y2Var, "startRecord:ok", null);
        return true;
    }

    public final boolean Y6(String str, String str2) {
        List<String> list;
        r rVar = this.f175459z;
        q qVarD = rVar.d(str2);
        if (qVarD == null) {
            qVarD = rVar.d(n6());
        }
        if (TextUtils.isEmpty(str) || qVarD == null || (list = qVarD.f175217b) == null || ((LinkedList) list).size() <= 0) {
            return false;
        }
        LinkedList<String> linkedList = new LinkedList();
        int iIndexOf = str.indexOf("://");
        boolean z16 = true;
        String strSubstring = str.substring(iIndexOf + (iIndexOf == -1 ? 1 : 3));
        for (String str3 : list) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "now domain : %s", str3);
            if (!TextUtils.isEmpty(str3)) {
                int iIndexOf2 = str3.indexOf("://");
                String strSubstring2 = str3.substring(iIndexOf2 + (iIndexOf2 == -1 ? 1 : 3));
                if (strSubstring2.contains("/")) {
                    if (!strSubstring.equals(strSubstring2)) {
                        if (!strSubstring2.endsWith("/")) {
                            strSubstring2 = strSubstring2.concat("/");
                        }
                        if (strSubstring.startsWith(strSubstring2)) {
                        }
                    }
                    z16 = false;
                    break;
                }
                linkedList.add(strSubstring2);
            }
        }
        if (z16 && !linkedList.isEmpty()) {
            URI uriCreate = URI.create(str);
            String host = uriCreate.getHost();
            int port = uriCreate.getPort();
            String str4 = host + ":" + port;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "share domain : %s", host);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(host)) {
                for (String str5 : linkedList) {
                    if (host.equals(str5)) {
                        return false;
                    }
                    if (host.endsWith("." + str5)) {
                        return false;
                    }
                    if (port != -1) {
                        if (str4.equals(str5)) {
                            return false;
                        }
                        if (str4.endsWith("." + str5)) {
                            return false;
                        }
                    }
                }
            }
        }
        return z16;
    }

    public boolean Z5(gj4.y2 y2Var) {
        try {
            this.f175455x.f1(36, Bundle.EMPTY);
            j5(y2Var, "stopPullDownRefresh:ok", null);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doStopPullDownRefresh, exception = %s", e16);
            j5(y2Var, "stopPullDownRefresh:fail", null);
            return true;
        }
    }

    public final void Z6(gj4.y2 y2Var, int i16, int i17) {
        String str = y2Var.f247564i;
        if (str.equals("requireSoterBiometricAuthentication") || str.equals("getSupportSoter")) {
            i14.f0.INSTANCE.a(str, k6(o6()), i16, i17);
        }
    }

    public boolean a6(gj4.y2 y2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doSwitchWalletCurrency call", null);
        ((MMActivity) this.f175432d).mmSetOnActivityResultCallback(this);
        oq4.l.n(this.f175432d, "wallet_core", ".ui.WalletSwitchWalletCurrencyUI", null, 211);
        return true;
    }

    public final String a7(String str) {
        return str.startsWith("http://") ? str.substring(7) : str.startsWith("https://") ? str.substring(8) : str;
    }

    public boolean b6(gj4.y2 y2Var) {
        j5(y2Var, "uploadIdCardSuccess:ok", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "uploadIdCardSuccess", null);
        WalletRealNameResultNotifyMoreEvent walletRealNameResultNotifyMoreEvent = new WalletRealNameResultNotifyMoreEvent();
        walletRealNameResultNotifyMoreEvent.f52315g.f212275a = -1;
        walletRealNameResultNotifyMoreEvent.e();
        ((mq4.p) bv4.n0.c(mq4.p.class)).notifyUploadCardSuccess();
        return true;
    }

    public final d8 b7(int i16) {
        return (d8) ((HashMap) this.f175443p0).get(Integer.valueOf(i16));
    }

    public boolean c6(gj4.y2 y2Var) {
        String currentUrl = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doWCPayRealnameVerify call", null);
        WalletJsapiData walletJsapiData = new WalletJsapiData(y2Var.f247333a);
        Intent intent = new Intent();
        try {
            currentUrl = this.f175455x.getCurrentUrl();
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(currentUrl)) {
            intent.putExtra("appId", this.f175459z.c(currentUrl));
            intent.putExtra("timeStamp", walletJsapiData.f181673h);
            intent.putExtra("nonceStr", walletJsapiData.f181672g);
            intent.putExtra("packageExt", walletJsapiData.f181674i);
            intent.putExtra("signtype", walletJsapiData.f181671f);
            intent.putExtra("paySignature", walletJsapiData.f181678p);
            try {
                intent.putExtra("url", this.f175455x.getCurrentUrl());
            } catch (RemoteException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e17, "", new Object[0]);
            }
            intent.setFlags(536870912);
            intent.putExtra("pay_channel", walletJsapiData.f181684v);
            intent.putExtra("realname_scene", 1);
            intent.putExtra("realname_verify_process_from_scene", com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("entryScene"), 10));
            ((MMActivity) this.f175432d).mmSetOnActivityResultCallback(this);
            oq4.l.n(this.f175432d, "wallet_core", ".id_verify.WalletRealNameProcessProxyUI", intent, 34);
        }
        return true;
    }

    public final void c7(String str) {
        Bundle bundle;
        if (this.f175440n == null) {
            this.f175440n = new Bundle();
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O(str, 33);
        if (this.f175440n.getBoolean("KFromBizSearch") && (bundle = this.f175440n.getBundle("KBizSearchExtArgs")) != null) {
            iO = bundle.getInt("Contact_Scene");
        }
        if (this.f175440n.getInt("Contact_Scene", -1) < 0) {
            this.f175440n.putInt("Contact_Scene", iO);
        }
    }

    public final boolean d6(gj4.y2 y2Var, String str, long j16) throws Resources.NotFoundException {
        JSONObject jSONObject = new JSONObject((String) y2Var.f247333a.get("data"));
        String strOptString = jSONObject.optString("link");
        String strOptString2 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString3 = jSONObject.optString("desc");
        String strOptString4 = jSONObject.optString("imgUrl");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString2) && com.tencent.mm.sdk.platformtools.x8.K0(strOptString3)) {
            j5(y2Var, "sendEnterpriseChat:fail_params error", null);
            return true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            j5(y2Var, "sendEnterpriseChat:fail_params error", null);
            return true;
        }
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = strOptString;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        this.f175434f = wXMediaMessage;
        wXMediaMessage.mediaObject = wXWebpageObject;
        wXMediaMessage.title = strOptString2;
        wXMediaMessage.description = strOptString3;
        String string = (String) y2Var.f247333a.get("appid");
        if (this.f175440n != null && TextUtils.isEmpty(string)) {
            string = this.f175440n.getString("jsapi_args_appid");
        }
        String str2 = string;
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str2);
        Context context = this.f175432d;
        if (context == null || context.getResources() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "showSendAppMsgDialog fail, context or context.getResources() is null", null);
            j5(y2Var, "sendEnterpriseChat:fail", null);
            return true;
        }
        Context context2 = this.f175432d;
        if (!(context2 instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "showsSendAppMsgDialog fail, context is not activity", null);
            j5(y2Var, "sendEnterpriseChat:fail", null);
            return true;
        }
        xp4.t3 t3Var = xp4.s3.f426108a;
        y9 controller = ((MMActivity) context2).getController();
        String string2 = js4.m.a(this.f175432d).getString(R.string.ya);
        z7 z7Var = new z7(this, strOptString4, j16, mVarG, str2, str, y2Var);
        ((ww.z0) t3Var).getClass();
        xp4.i1.j(controller, strOptString2, strOptString4, strOptString3, null, true, string2, z7Var);
        return true;
    }

    public final void d7(Map map) {
        if (map == null || map.get("url") == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "updateMpDataWithCoverUrl null", null);
            return;
        }
        String str = (String) map.get("url");
        com.tencent.mm.plugin.webview.modeltools.h1 h1VarT6 = t6(com.tencent.mm.pluginsdk.ui.tools.c9.a(str));
        if (h1VarT6 == null) {
            h1VarT6 = new com.tencent.mm.plugin.webview.modeltools.h1();
        }
        Object obj = map.get("coverPicImageUrl");
        com.tencent.mm.plugin.webview.modeltools.i1 i1Var = this.E;
        if (obj != null && !((String) map.get("coverPicImageUrl")).isEmpty() && map.get("picCount") != null && !((String) map.get("picCount")).isEmpty()) {
            h1VarT6.f173222q = (String) map.get("coverPicImageUrl");
            h1VarT6.f173223r = com.tencent.mm.sdk.platformtools.x8.P((String) map.get("coverPicWidth"), 0);
            h1VarT6.f173224s = com.tencent.mm.sdk.platformtools.x8.P((String) map.get("coverPicHeight"), 0);
            h1VarT6.f173225t = com.tencent.mm.sdk.platformtools.x8.O((String) map.get("picCount"), 0);
            h1VarT6.f173226u = (String) map.get("isFinderContact");
            i1Var.f173237d.put(com.tencent.mm.pluginsdk.ui.tools.c9.a(com.tencent.mm.pluginsdk.ui.tools.c9.a(str)), h1VarT6);
            return;
        }
        if (((HashMap) this.f175433e.f247333a).get("coverPicImageUrl") == null || ((String) ((HashMap) this.f175433e.f247333a).get("coverPicImageUrl")).isEmpty() || ((HashMap) this.f175433e.f247333a).get("duration") == null || ((String) ((HashMap) this.f175433e.f247333a).get("duration")).isEmpty()) {
            return;
        }
        h1VarT6.f173222q = (String) map.get("coverPicImageUrl");
        h1VarT6.f173223r = com.tencent.mm.sdk.platformtools.x8.P((String) map.get("coverPicWidth"), 0);
        h1VarT6.f173224s = com.tencent.mm.sdk.platformtools.x8.P((String) map.get("coverPicHeight"), 0);
        h1VarT6.f173212g = com.tencent.mm.sdk.platformtools.x8.O((String) map.get("duration"), -1);
        h1VarT6.f173226u = (String) map.get("isFinderContact");
        i1Var.f173237d.put(com.tencent.mm.pluginsdk.ui.tools.c9.a(com.tencent.mm.pluginsdk.ui.tools.c9.a(str)), h1VarT6);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e6(gj4.y2 r6, java.lang.String r7, long r8) {
        /*
            r5 = this;
            java.util.Map r0 = r6.f247333a
            java.lang.String r1 = "data"
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
            java.lang.String r0 = "content"
            java.lang.String r0 = r1.optString(r0)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L26
            java.lang.String r7 = "sendEnterpriseChat:fail_params error"
            r5.j5(r6, r7, r3)
            return r2
        L26:
            cu0.m r1 = bu0.x2.ya()
            cu0.h r8 = r1.G0(r8)
            java.lang.Object r9 = cu0.r.f206090d
            monitor-enter(r9)
            java.lang.String r1 = cu0.r.i()     // Catch: java.lang.Throwable -> L7c
            cu0.r.j(r8)     // Catch: java.lang.Throwable -> L7c
            com.tencent.mm.autogen.events.SendMsgEvent r8 = new com.tencent.mm.autogen.events.SendMsgEvent     // Catch: java.lang.Throwable -> L7c
            r8.<init>()     // Catch: java.lang.Throwable -> L7c
            dl.mt r4 = r8.f52094g     // Catch: java.lang.Throwable -> L7c
            r4.f213611a = r7     // Catch: java.lang.Throwable -> L7c
            r4.f213612b = r0     // Catch: java.lang.Throwable -> L7c
            int r7 = nt0.b2.A(r7)     // Catch: java.lang.Throwable -> L7c
            r4.f213613c = r7     // Catch: java.lang.Throwable -> L7c
            dl.mt r7 = r8.f52094g     // Catch: java.lang.Throwable -> L7c
            r0 = 0
            r7.f213614d = r0     // Catch: java.lang.Throwable -> L7c
            boolean r7 = r8.e()     // Catch: java.lang.Throwable -> L7c
            monitor-enter(r9)     // Catch: java.lang.Throwable -> L7c
            cu0.r.f206087a = r1     // Catch: java.lang.Throwable -> L79
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L79
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L7c
            if (r7 != 0) goto L60
            java.lang.String r7 = "sendEnterpriseChat:fail"
            r5.j5(r6, r7, r3)
            return r2
        L60:
            java.lang.String r7 = "sendEnterpriseChat:ok"
            r5.j5(r6, r7, r3)
            android.content.Context r6 = r5.f175432d
            if (r6 == 0) goto L78
            android.content.res.Resources r7 = js4.m.a(r6)
            r8 = 2131756297(0x7f100509, float:1.9143498E38)
            java.lang.String r7 = r7.getString(r8)
            tw4.e1.S(r6, r7)
        L78:
            return r2
        L79:
            r6 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L79
            throw r6     // Catch: java.lang.Throwable -> L7c
        L7c:
            r6 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L7c
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.e6(gj4.y2, java.lang.String, long):boolean");
    }

    public final void e7(gj4.y2 y2Var, String str, String str2, int i16, int i17, int i18, String str3, boolean z16) {
        String str4;
        z5 z5Var = new z5(this, str3, str2, y2Var);
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str2);
        if (webViewJSSDKFileItemB == null) {
            j5(y2Var, str3 + ":fail", null);
            return;
        }
        int i19 = !webViewJSSDKFileItemB.f172716t ? 1 : 0;
        com.tencent.mm.plugin.webview.modeltools.z.Ca();
        String str5 = webViewJSSDKFileItemB.f172706g;
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        String str6 = com.tencent.mm.plugin.webview.model.g4.c() + com.tencent.mm.sdk.platformtools.z2.b(str5.getBytes());
        String strC = com.tencent.mm.plugin.webview.model.g4.c();
        if (!com.tencent.mm.vfs.w6.k(strC) && !com.tencent.mm.vfs.w6.v(strC)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewJSSDKFileItemManager", "checkJSSDKFileTempDirectory mkdirs failed", null);
        }
        long jD = com.tencent.mm.vfs.w6.d(str5, str6, false);
        if (jD < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewJSSDKFileItemManager", "copyFile src: %s, target: %s, ret: %s", str5, str6, Long.valueOf(jD));
        }
        long jL = com.tencent.mm.vfs.w6.l(str6);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "uploadImageImpl, origPath = " + str6 + ", len = " + jL + ", compressType = " + i19, null);
        if (i19 != 0 || jL <= 102400) {
            str4 = "MicroMsg.MsgHandler";
            webViewJSSDKFileItemB.f172706g = str6;
        } else {
            com.tencent.mm.modelimage.e eVarB = com.tencent.mm.modelimage.f.b(str6);
            int i26 = eVarB.f66874d;
            int i27 = eVarB.f66873c;
            PBool pBool = new PBool();
            pBool.value = true;
            String str7 = str6 + "_cp";
            str4 = "MicroMsg.MsgHandler";
            boolean zF = com.tencent.mm.modelimage.f.f(str6, str7, i27, i26, pBool, 70, 0, false);
            com.tencent.mm.sdk.platformtools.m2.j(str4, "origPath = " + str6 + ", comLev = 70, succ = " + zF, null);
            if (!zF) {
                com.tencent.mm.sdk.platformtools.m2.e(str4, "origToJpg failed", null);
                j5(y2Var, str3 + ":fail", null);
                return;
            }
            webViewJSSDKFileItemB.f172706g = str7;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str4, "uploadImageImpl, item.origFilePath = " + webViewJSSDKFileItemB.f172706g + ", len = " + com.tencent.mm.vfs.w6.l(webViewJSSDKFileItemB.f172706g) + ", isWxam = " + com.tencent.mm.sdk.platformtools.y1.g(webViewJSSDKFileItemB.f172706g), null);
        boolean zC = com.tencent.mm.plugin.webview.modeltools.z.Ia().c(str, str2, i16, i17, i18, z5Var);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str3);
        sb6.append(", add cdn upload task result : %b");
        com.tencent.mm.sdk.platformtools.m2.j(str4, sb6.toString(), Boolean.valueOf(zC));
        if (!zC) {
            j5(y2Var, str3 + ":fail", null);
        } else if (z16) {
            Context context = this.f175432d;
            this.f175435g = tw4.e1.P(context, js4.m.a(context).getString(R.string.yv), js4.m.a(this.f175432d).getString(R.string.lbc), true, true, new a6(this, z5Var, str2, y2Var, str3));
        } else {
            Context context2 = this.f175432d;
            if (context2 instanceof Activity) {
                ((Activity) context2).finish();
                this.f175455x = this.f175457y;
            }
        }
        webViewJSSDKFileItemB.f172706g = str6;
    }

    public final boolean f6() {
        return "1".equals(qy1.d.g().j("clicfg_enable_weixin_js_parse_url_android", "0", false, true)) || nt0.b2.X();
    }

    public final void f7(gj4.y2 y2Var, String str, String str2, int i16, int i17, int i18, String str3, boolean z16) {
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str2);
        if (webViewJSSDKFileItemB == null || com.tencent.mm.sdk.platformtools.x8.K0(webViewJSSDKFileItemB.f172706g) || !com.tencent.mm.vfs.w6.k(webViewJSSDKFileItemB.f172706g)) {
            j5(y2Var, str3 + ":fail_file not exist", null);
            return;
        }
        if (com.tencent.mm.network.v2.a(this.f175432d)) {
            g7(y2Var, str, str2, i16, i17, i18, str3, z16);
            return;
        }
        String strG0 = com.tencent.mm.sdk.platformtools.x8.g0(com.tencent.mm.vfs.w6.l(webViewJSSDKFileItemB.f172706g));
        Context context = this.f175432d;
        tw4.e1.G(context, js4.m.a(context).getString(R.string.l6k, strG0), js4.m.a(this.f175432d).getString(R.string.yv), false, new b6(this, y2Var, str, str2, i16, i17, i18, str3, z16), new d6(this, y2Var, str3));
    }

    public final void g5(gj4.y2 y2Var, Intent intent) {
        String str = (String) y2Var.f247333a.get("liteAppBusinessScene");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doChooseVideo liteapp business scene:%s", str);
        if (str.isEmpty()) {
            return;
        }
        intent.putExtra("key_liteapp_business_scene", str);
    }

    public void g6() {
        gj4.y2 y2Var;
        d8 d8VarB7;
        if (this.f175457y == null || (y2Var = this.f175433e) == null || (d8VarB7 = b7(y2Var.hashCode())) == null) {
            return;
        }
        d8VarB7.f174953b = this.f175457y;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "blockMsg use persistentCallbacker fun = %s", this.f175433e.f247564i);
    }

    public final void g7(gj4.y2 y2Var, String str, String str2, int i16, int i17, int i18, String str3, boolean z16) {
        e6 e6Var = new e6(this, str3, str2, y2Var);
        boolean zC = com.tencent.mm.plugin.webview.modeltools.z.Ia().c(str, str2, i16, i17, i18, e6Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", str3 + ", add cdn upload task result : %b", Boolean.valueOf(zC));
        if (!zC) {
            j5(y2Var, str3 + ":fail", null);
            return;
        }
        c8 c8Var = new c8(null);
        c8Var.f174920a = y2Var;
        c8Var.f174921b = e6Var;
        ((HashMap) this.X).put(str2, c8Var);
        Bundle bundle = new Bundle();
        bundle.putString("close_window_confirm_dialog_switch", "true");
        bundle.putString("close_window_confirm_dialog_title_cn", js4.m.a(this.f175432d).getString(R.string.l6l));
        bundle.putString("close_window_confirm_dialog_title_eng", js4.m.a(this.f175432d).getString(R.string.l6l));
        bundle.putString("close_window_confirm_dialog_ok_cn", js4.m.a(this.f175432d).getString(R.string.l6i));
        bundle.putString("close_window_confirm_dialog_ok_eng", js4.m.a(this.f175432d).getString(R.string.l6i));
        bundle.putString("close_window_confirm_dialog_cancel_cn", js4.m.a(this.f175432d).getString(R.string.l6j));
        bundle.putString("close_window_confirm_dialog_cancel_eng", js4.m.a(this.f175432d).getString(R.string.l6j));
        try {
            this.f175455x.callback(13, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doSetCloseWindowConfirmDialogInfo invoke callback failed : %s", e16.getMessage());
        }
        if (z16) {
            Context context = this.f175432d;
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, js4.m.a(context).getString(R.string.yv), js4.m.a(this.f175432d).getString(R.string.lbc), true, true, new f6(this, e6Var, str2, y2Var, str3));
            this.f175435g = r3VarP;
            r3VarP.setOnKeyListener(new i6(this));
            return;
        }
        Context context2 = this.f175432d;
        if (context2 instanceof Activity) {
            ((Activity) context2).finish();
            this.f175455x = this.f175457y;
        }
    }

    public final int h5(gj4.y2 y2Var) {
        int iHashCode = y2Var.hashCode();
        ((HashMap) this.f175443p0).put(Integer.valueOf(iHashCode), new d8(this, y2Var, this.f175455x));
        this.f175452u = false;
        try {
            this.f175455x.J1();
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "blockMsg, dealNext ex = %s", e16.getMessage());
        }
        return iHashCode;
    }

    public final int h6() {
        Bundle bundleF1;
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
            if (z0Var == null || (bundleF1 = z0Var.f1(99, null)) == null) {
                return 0;
            }
            return bundleF1.getInt("geta8key_scene");
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "invokeAsResult error.%s", e16);
            return 0;
        }
    }

    public final void h7(Intent intent) {
        try {
            Bundle bundleF1 = this.f175455x.f1(18, null);
            if (bundleF1 != null) {
                String string = bundleF1.getString("preChatName");
                String string2 = bundleF1.getString("preUsername");
                int i16 = bundleF1.getInt("preChatTYPE", 0);
                intent.putExtra("preChatName", string);
                intent.putExtra("preUsername", string2);
                intent.putExtra("preChatTYPE", i16);
                intent.putExtra("preChatTYPE", i16);
                intent.putExtra("url", bundleF1.getString("url"));
                intent.putExtra("rawUrl", bundleF1.getString("rawUrl"));
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e17, "", new Object[0]);
        }
        com.tencent.mm.plugin.webview.ui.tools.z0.e(intent.getExtras(), Scopes.PROFILE, ".ui.ContactInfoUI", this.f175455x, new w1(this, intent));
    }

    public final void i5(com.tencent.mm.plugin.webview.stub.z0 z0Var, gj4.y2 y2Var, String str, Map map, boolean z16, boolean z17, boolean z18) {
        String str2;
        if (!z18) {
            this.f175452u = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "callback ret:%s, make isBusy=false", str);
        }
        if (y2Var == null) {
            str2 = null;
        } else {
            try {
                str2 = y2Var.f247558c;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "onHandleEnd, ex = " + e16.getMessage(), null);
                return;
            }
        }
        z0Var.rh(str2, str, gj4.y2.b(map), z16);
    }

    public final int i6() {
        Bundle bundleF1;
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
            if (z0Var == null || (bundleF1 = z0Var.f1(TXLiveConstants.PUSH_EVT_ROOM_USERLIST, null)) == null) {
                return 0;
            }
            return bundleF1.getInt("key_get_a8key_req_params_req_id");
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "invokeAsResult error.%s", e16);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i7(int r16, int r17) throws java.io.UnsupportedEncodingException {
        /*
            r15 = this;
            r1 = r15
            java.lang.String r2 = "MicroMsg.MsgHandler"
            java.lang.String r3 = ""
            java.lang.String r4 = " "
            com.tencent.mm.plugin.webview.stub.z0 r0 = r1.f175455x     // Catch: java.lang.Exception -> L4d
            r5 = 0
            if (r0 == 0) goto L13
            r6 = 77
            android.os.Bundle r0 = r0.f1(r6, r5)     // Catch: java.lang.Exception -> L4d
            goto L14
        L13:
            r0 = r5
        L14:
            if (r0 == 0) goto L49
            java.lang.String r6 = "KUrl"
            java.lang.String r6 = r0.getString(r6)     // Catch: java.lang.Exception -> L4d
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L47
            if (r7 == 0) goto L29
            java.lang.String r0 = "url is empty"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r5)     // Catch: java.lang.Exception -> L47
            return
        L29:
            java.lang.String r5 = "KSessionId"
            java.lang.String r5 = r0.getString(r5)     // Catch: java.lang.Exception -> L47
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Exception -> L47
            if (r5 != 0) goto L35
            r4 = r3
            goto L36
        L35:
            r4 = r5
        L36:
            java.lang.String r5 = "sessionId %s"
            java.lang.Object[] r7 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> L47
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r7)     // Catch: java.lang.Exception -> L47
            java.lang.String r5 = "geta8key_username"
            java.lang.String r0 = r0.getString(r5)     // Catch: java.lang.Exception -> L47
            goto L4b
        L47:
            r0 = move-exception
            goto L4f
        L49:
            r0 = r3
            r6 = r0
        L4b:
            r14 = r0
            goto L59
        L4d:
            r0 = move-exception
            r6 = r3
        L4f:
            java.lang.String r5 = "get sessionId error, %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.e(r2, r5, r0)
            r14 = r3
        L59:
            r10 = r4
            java.lang.String r0 = r15.k6(r6)
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r0 != 0) goto L64
            r8 = r3
            goto L65
        L64:
            r8 = r0
        L65:
            com.tencent.mm.opensdk.modelmsg.WXMediaMessage r0 = r1.f175434f
            if (r0 != 0) goto L6a
            return
        L6a:
            com.tencent.mm.opensdk.modelmsg.WXMediaMessage$IMediaObject r0 = r0.mediaObject
            int r0 = r0.type()
            com.tencent.mm.plugin.webview.modeltools.i1 r4 = r1.E
            java.util.HashSet r4 = r4.f173236c
            java.lang.Integer r5 = java.lang.Integer.valueOf(r16)
            boolean r4 = r4.remove(r5)
            if (r4 == 0) goto L80
            r4 = 2
            goto L81
        L80:
            r4 = 1
        L81:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r5 = new java.lang.Object[]{r8, r5, r14, r7}
            java.lang.String r7 = "appId %s, type %d,publisher %s, opType %d"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r5)
            r5 = 5
            if (r0 != r5) goto Lc6
            long r11 = com.tencent.mm.sdk.platformtools.x8.i1()
            if (r6 != 0) goto L9c
            r6 = r3
        L9c:
            java.lang.String r0 = "UTF-8"
            java.lang.String r3 = java.net.URLEncoder.encode(r6, r0)     // Catch: java.io.UnsupportedEncodingException -> La3
            goto Laa
        La3:
            r0 = move-exception
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r3, r5)
        Laa:
            r9 = r3
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            java.lang.Long r7 = java.lang.Long.valueOf(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r16)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r17)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r7, r8, r9, r10, r11, r12, r13, r14}
            r3 = 13377(0x3441, float:1.8745E-41)
            r0.c(r3, r2)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.i7(int, int):void");
    }

    public void j5(gj4.y2 y2Var, String str, Map map) {
        k5(y2Var, str, map, true, true);
    }

    public String j6() {
        String strK6 = k6(o6());
        return !com.tencent.mm.sdk.platformtools.x8.K0(strK6) ? strK6 : (String) this.f175433e.f247333a.get("appId");
    }

    public byte[] j7() {
        try {
            String strA = eo.b.a(this.f175432d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "xml %s", strA);
            wd6 wd6Var = new wd6();
            com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(vn.w0.k().getBytes());
            gVarB.f(16);
            wd6Var.f413297d = gVarB;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", com.tencent.mm.sdk.platformtools.x8.l(gVarB.f181696a), null);
            wd6Var.f413298e = strA;
            SharedPreferences sharedPreferencesA = nt0.r8.a();
            byte[] bArrH = com.tencent.mm.sdk.platformtools.x8.h(sharedPreferencesA.getString("_auth_key", ""));
            int i16 = sharedPreferencesA.getInt("_auth_uin", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "cpan aak string:%s md5:%s uin:%d", com.tencent.mm.sdk.platformtools.x8.l(bArrH), rj.k.g(bArrH), Integer.valueOf(i16));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "aat len:%d", Integer.valueOf(bArrH.length));
            wd6Var.f413299f = com.tencent.mm.protobuf.g.b(bArrH);
            wd6Var.f413300g = i16;
            bi biVarD = bi.d();
            byte[] byteArray = wd6Var.toByteArray();
            PByteArray pByteArray = new PByteArray();
            if (MMProtocalJni.rsaPublicEncrypt(byteArray, pByteArray, biVarD.f366584a.getBytes(), biVarD.f366585b.getBytes())) {
                byteArray = pByteArray.value;
            }
            com.tencent.mm.sdk.platformtools.x8.l(byteArray);
            xd6 xd6Var = new xd6();
            xd6Var.f414230e = biVarD.f366586c;
            xd6Var.f414229d = lf.f366626g;
            xd6Var.f414231f = vn.q.f384892a;
            xd6Var.f414232g = com.tencent.mm.protobuf.g.b(byteArray);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "getdevice done", null);
            return xd6Var.toByteArray();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "report error", null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
            return null;
        }
    }

    public final void k5(gj4.y2 y2Var, String str, Map map, boolean z16, boolean z17) {
        this.f175452u = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "callback ret:%s, make isBusy=false", str);
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
            if (z0Var != null) {
                z0Var.rh(y2Var == null ? null : y2Var.f247558c, str, gj4.y2.b(map), z16);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "onHandleEnd, ex = " + e16.getMessage(), null);
        }
    }

    public String k6(String str) {
        r rVar = this.f175459z;
        if (rVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "getCachedAppId, jsVerifyHelper is null, return null", null);
            return null;
        }
        String strC = rVar.c(str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
            strC = rVar.c(n6());
        }
        return (this.f175440n == null || !com.tencent.mm.sdk.platformtools.x8.K0(strC)) ? strC : this.f175440n.getString("jsapi_args_appid");
    }

    public final void l5(int i16, int i17) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.e(22269, "" + i16 + "," + i17 + "," + ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_id_card_scan_v2, 0) == 1 ? 1 : 0) ^ 1), false, false);
    }

    public final void m5(Intent intent, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "isFromLiteApp: %b | isOriginSize: %b", Boolean.valueOf(this.K), Boolean.valueOf(this.f175431J));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "chooseMediaFromAlbum", null);
        intent.putExtra("key_pick_local_pic_capture", 4096);
        g5(this.f175433e, intent);
        Context context = this.f175432d;
        if (!(context instanceof MMActivity)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "chooseMediaFromCamera context invalid", null);
        } else {
            ((MMActivity) context).mmSetOnActivityResultCallback(this);
            oq4.l.o(this.f175432d, "webview", ".ui.tools.OpenFileChooserUI", intent, i16, false);
        }
    }

    public final String m6() {
        Bundle bundleF1;
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
            if (z0Var == null || (bundleF1 = z0Var.f1(18, null)) == null) {
                return null;
            }
            return bundleF1.getString("preChatName");
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "invokeAsResult error.%s", e16);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:2486:0x1841  */
    @Override // com.tencent.mm.ui.qc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mmOnActivityResult(int r31, int r32, android.content.Intent r33) throws org.json.JSONException, java.lang.NumberFormatException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 10347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.mmOnActivityResult(int, int, android.content.Intent):void");
    }

    public final void n5(String str, Intent intent, int i16, String str2) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Activity activity = (Activity) this.f175432d;
        ((g70.f) jVar).getClass();
        if (pp4.u.a(activity, "android.permission.CAMERA", 150, "", "")) {
            if (i16 == 47) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                if (str2.contains("video")) {
                    h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
                    Activity activity2 = (Activity) this.f175432d;
                    ((g70.f) jVar2).getClass();
                    boolean zA = pp4.u.a(activity2, "android.permission.RECORD_AUDIO", 120, "", "");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", " checkPermission checkMicroPhone[%b]", Boolean.valueOf(zA));
                    if (!zA) {
                        return;
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "chooseMediaFromCamera", null);
            int i17 = str.equals("front") ? 16 : 256;
            if (!(this.f175432d instanceof MMActivity)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "chooseMediaFromCamera context invalid", null);
                return;
            }
            intent.putExtra("key_pick_local_pic_capture", i17);
            g5(this.f175433e, intent);
            ((MMActivity) this.f175432d).mmSetOnActivityResultCallback(this);
            oq4.l.o(this.f175432d, "webview", ".ui.tools.OpenFileChooserUI", intent, i16, false);
        }
    }

    public String n6() {
        com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
        if (z0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "getCommitUrl, callbacker is null", null);
            return null;
        }
        try {
            return z0Var.eh();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getCommitUrl, exception = %s", e16);
            return null;
        }
    }

    public final void o5(gj4.y2 y2Var) {
        Bundle bundleB = gj4.y2.b(y2Var.f247333a);
        try {
            this.f175455x.Ta();
            this.f175455x.b(bundleB);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "SendServiceAppMsg doCloseWindow, ex = " + e16.getMessage(), null);
        }
    }

    public String o6() {
        com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
        if (z0Var == null) {
            z0Var = this.f175457y;
        }
        if (z0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "getCurrentUrl, callbacker is null", null);
            return null;
        }
        try {
            return z0Var.getCurrentUrl();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getCurrentUrl, exception = %s", e16);
            return null;
        }
    }

    public final WXMediaMessage p5(gj4.y2 y2Var, boolean z16) {
        String str = (String) y2Var.f247333a.get("link");
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "convert fail, link is null", null);
            return null;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0((String) y2Var.f247333a.get("appid"))) {
            try {
                Bundle bundleF1 = this.f175455x.f1(207, null);
                if (bundleF1 != null && !bundleF1.getBoolean("webview_allow_msg_tail", false)) {
                    y2Var.f247333a.put("appid", "");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "invokeAsResult ex %s", e16.getMessage());
            }
        }
        String strY6 = y6(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "rawurl:[%s], shareurl:[%s]", str, strY6);
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        if (z16) {
            WXTextObject wXTextObject = new WXTextObject();
            wXTextObject.text = strY6;
            wXMediaMessage.mediaObject = wXTextObject;
        } else {
            WXWebpageObject wXWebpageObject = new WXWebpageObject();
            wXWebpageObject.webpageUrl = strY6;
            wXWebpageObject.extInfo = (String) y2Var.f247333a.get("review_data");
            wXMediaMessage.mediaObject = wXWebpageObject;
        }
        wXMediaMessage.title = (String) y2Var.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        wXMediaMessage.description = (String) y2Var.f247333a.get("desc");
        return wXMediaMessage;
    }

    public final String p6() {
        String string = s6().getString("connector_local_report");
        s6().remove("connector_local_report");
        return string;
    }

    public final void q5(Context context, ArrayList arrayList, Intent intent) {
        String str = com.tencent.mm.plugin.game.commlib.util.m.b(com.tencent.mm.plugin.game.commlib.util.l.ONE_MONTH) + "haowan/";
        ArrayList arrayList2 = new ArrayList();
        this.f175435g = tw4.e1.P(context, js4.m.a(context).getString(R.string.yv), js4.m.a(context).getString(R.string.g6v), true, false, new p3(this));
        ((rd5.t0) rd5.t0.f344539d).g(new o3(this, arrayList, str, arrayList2, intent));
    }

    public boolean q6(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "getFromMenu, functionName = " + str, null);
        HashSet hashSet = this.f175437i;
        if (!hashSet.contains(str)) {
            return false;
        }
        hashSet.remove(str);
        return true;
    }

    public final boolean r5(JsapiPermissionWrapper jsapiPermissionWrapper, gj4.y2 y2Var, boolean z16) {
        Object obj = y2Var.f247333a.get("__jsapi_fw_ext_info");
        String str = (String) y2Var.f247333a.get("link");
        String string = obj instanceof Bundle ? ((Bundle) obj).getString("__jsapi_fw_ext_info_key_current_url") : null;
        if (!Y6(str, string) && z16) {
            return false;
        }
        try {
            Bundle bundleF1 = this.f175455x.f1(84, null);
            if (bundleF1 == null) {
                return false;
            }
            if (TextUtils.isEmpty(string)) {
                string = y6(bundleF1.getString("webview_current_url"));
            }
            y2Var.f247333a.put("link", string);
            y2Var.f247333a.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, bundleF1.getString("webview_current_title"));
            if (f6()) {
                return true;
            }
            y2Var.f247333a.put("img_url", "");
            y2Var.f247333a.put("desc", bundleF1.getString("webview_current_desc"));
            return true;
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "invokeAsResult error : %s", e16);
            return false;
        }
    }

    public final Map r6(gj4.y2 y2Var) {
        if (this.f175432d instanceof MMActivity) {
            String str = (String) y2Var.f247333a.get("appId");
            String str2 = (String) y2Var.f247333a.get("sessionid");
            String str3 = (String) y2Var.f247333a.get("url");
            if (str2 != null && str != null && !str2.isEmpty() && !str.isEmpty()) {
                HashMap map = new HashMap();
                map.put("appId", str);
                map.put("sessionId", str2);
                map.put("JSAPIFunc", y2Var.f247564i);
                if (str3 != null) {
                    map.put("webViewUrl", str3);
                }
                return map;
            }
            j5(y2Var, y2Var.f247564i + ":fail", new c4(this));
        }
        return null;
    }

    public final boolean s5(gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        String str = (String) y2Var.f247333a.get("webtype");
        String str2 = (String) y2Var.f247333a.get(gl.d4.COL_USERNAME);
        String str3 = (String) y2Var.f247333a.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        String str4 = (String) y2Var.f247333a.get("scenenote");
        String str5 = (String) y2Var.f247333a.get("profileReportInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddContact scene = %s, sceneNote = %s", str3, str4);
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddContact fail, invalid arguments, webType = " + str + ", username = " + str2, null);
            j5(y2Var, "add_contact:fail", null);
            return true;
        }
        c7(str3);
        int iO = com.tencent.mm.sdk.platformtools.x8.O(str, -1);
        if (iO == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddContact fail, parseInt fail, str = ".concat(str), null);
            j5(y2Var, "add_contact:fail", null);
            return true;
        }
        if (!(this.f175432d instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddContact invalid context", null);
            j5(y2Var, "add_contact:fail", null);
            return false;
        }
        gj4.e3.a(y2Var.f247563h, false, str2, null);
        if (iO != 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "unknown addScene = " + iO, null);
            j5(y2Var, "add_contact:fail", null);
            return true;
        }
        Bundle bundle = this.f175440n;
        int i16 = bundle == null ? 33 : bundle.getInt("Contact_Scene", 33);
        qo4.a aVar = new qo4.a();
        aVar.f338453a = str5;
        aVar.f338454b = 4;
        aVar.f338455c = str4;
        aVar.f338456d = (String) y2Var.f247333a.get("finderBuffer");
        ((xp4.o) ((xp4.p) ((qo4.m1) bv4.n0.c(qo4.m1.class))).aa(this.f175432d, str2, i16, new w3(this, y2Var), aVar)).f();
        return true;
    }

    public Bundle s6() {
        if (this.f175440n == null) {
            this.f175440n = new Bundle();
        }
        return this.f175440n;
    }

    public final boolean t5(gj4.y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        String str;
        long j16;
        String str2;
        boolean z16;
        long jB;
        com.tencent.mm.plugin.downloader.model.r0 r0VarI;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(157L, 27L, 1L, false);
        String str3 = (String) ((HashMap) y2Var.f247333a).get("task_name");
        String str4 = (String) ((HashMap) y2Var.f247333a).get("task_url");
        String str5 = (String) ((HashMap) y2Var.f247333a).get("alternative_url");
        long jU = com.tencent.mm.sdk.platformtools.x8.U((String) ((HashMap) y2Var.f247333a).get("task_size"), 0L);
        String str6 = (String) ((HashMap) y2Var.f247333a).get("file_md5");
        String str7 = (String) ((HashMap) y2Var.f247333a).get("extInfo");
        String str8 = (String) ((HashMap) y2Var.f247333a).get("fileType");
        String str9 = (String) ((HashMap) y2Var.f247333a).get("appid");
        String str10 = (String) ((HashMap) y2Var.f247333a).get("package_name");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 1000);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("download_type"), 1);
        int iO3 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get(TPDownloadProxyEnum.USER_SSID), 0);
        int iO4 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("uiarea"), 0);
        int iO5 = com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("notice_id"), 0);
        String str11 = (String) ((HashMap) y2Var.f247333a).get("sourceInfo");
        String str12 = (String) ((HashMap) y2Var.f247333a).get("bizInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddDownloadTaskStraight, md5 = " + str6 + ", url = " + str4 + ", extinfo = " + str7 + ", fileType = " + str8 + ", reportScene = " + iO, null);
        Bundle bundle = this.f175440n;
        if (bundle != null) {
            str = str3;
            j16 = jU;
            int i16 = bundle.getInt("key_download_restrict", 0);
            String string = this.f175440n.getString("key_function_id", "");
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                str2 = "";
            } else {
                str2 = "";
                g0Var.c(14596, string, Integer.valueOf(i16), 0);
            }
            z16 = true;
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "not allow to download file", null);
                j5(y2Var, "add_download_task_straight:fail", null);
                return true;
            }
        } else {
            str = str3;
            j16 = jU;
            str2 = "";
            z16 = true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddDownloadTaskStraight fail, url is null", null);
            j5(y2Var, "add_download_task_straight:fail_invalid_url", null);
            S6(str9, 700, str7);
            return z16;
        }
        int iO6 = (str9 == null ? str2 : str9).startsWith("wx") ? com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("downloader_type"), 1) : com.tencent.mm.sdk.platformtools.x8.O((String) ((HashMap) y2Var.f247333a).get("downloader_type"), 0);
        GameDownloadReport4WebViewEvent gameDownloadReport4WebViewEvent = new GameDownloadReport4WebViewEvent();
        ne neVar = gameDownloadReport4WebViewEvent.f51706g;
        neVar.f213664a = str4;
        neVar.f213665b = str6;
        neVar.f213667d = str7;
        neVar.f213666c = str9;
        neVar.f213668e = iO;
        gameDownloadReport4WebViewEvent.e();
        com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
        t0Var.f91787a = str4;
        t0Var.f91788b = str5;
        t0Var.f91789c = j16;
        t0Var.f91790d = str;
        t0Var.f91791e = str6;
        t0Var.f91793g = str9;
        t0Var.f91794h = str10;
        t0Var.f91795i = true;
        t0Var.f91792f = com.tencent.mm.sdk.platformtools.x8.O(str8, 1);
        t0Var.f91798l = iO;
        t0Var.f91803q = str7;
        t0Var.f91808v = iO2;
        t0Var.f91805s = iO3;
        t0Var.f91807u = iO4;
        t0Var.f91806t = iO5;
        m70.a.f302915a.b(str4, str12);
        if (iO6 == 1) {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            jB = com.tencent.mm.plugin.downloader.model.r0.i().c(t0Var);
        } else {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddDownloadTaskStraight, downloadId = " + jB, null);
        if (jB <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddDownloadTaskStraight fail, downloadId = " + jB, null);
            j5(y2Var, "add_download_task_straight:fail", null);
            return true;
        }
        com.tencent.mm.plugin.webview.model.o3 o3Var = com.tencent.mm.plugin.webview.model.o3.f172977a;
        String strB = o3Var.b(str12, str11);
        if (strB != null) {
            ((com.tencent.mm.sdk.platformtools.u2) com.tencent.mm.plugin.webview.model.o3.f172978b).put(Long.valueOf(jB), new com.tencent.mm.plugin.webview.model.p3(str12, str11));
            FileDownloadTaskInfo fileDownloadTaskInfoP = (((hx.v1) bv4.n0.c(hx.v1.class)) == null || (r0VarI = com.tencent.mm.plugin.downloader.model.r0.i()) == null) ? null : r0VarI.p(jB);
            if (fileDownloadTaskInfoP == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewAdReportHelper", "reportAddDownloadTaskStraightStart, downloadTaskInfo is null", null);
                ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
                SnsMethodCalculate.markStartTimeMs("reportAddDownloadTaskStraightStart", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
                nr3.z.b(4001001, strB);
                SnsMethodCalculate.markEndTimeMs("reportAddDownloadTaskStraightStart", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
            } else if (fileDownloadTaskInfoP.f91602f == 3 && com.tencent.mm.vfs.w6.k(fileDownloadTaskInfoP.f91603g)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewAdReportHelper", "not reportAddDownloadTaskStraightStart, because download finished and do install report", null);
                String strB2 = o3Var.b(str12, str11);
                if (strB2 != null) {
                    ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
                    SnsMethodCalculate.markStartTimeMs("reportAddDownloadTaskStraightInstallStart", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
                    nr3.z.b(4001010, strB2);
                    SnsMethodCalculate.markEndTimeMs("reportAddDownloadTaskStraightInstallStart", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewAdReportHelper", "reportAddDownloadTaskStraightStart, downloadTaskInfo status is " + fileDownloadTaskInfoP.f91602f + ", path is " + fileDownloadTaskInfoP.f91603g, null);
                ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
                SnsMethodCalculate.markStartTimeMs("reportAddDownloadTaskStraightStart", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
                nr3.z.b(4001001, strB);
                SnsMethodCalculate.markEndTimeMs("reportAddDownloadTaskStraightStart", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
            }
        }
        HashMap map = new HashMap();
        map.put("download_id", Long.valueOf(jB));
        j5(y2Var, "add_download_task_straight:ok", map);
        return true;
    }

    public com.tencent.mm.plugin.webview.modeltools.h1 t6(String str) {
        String strA = com.tencent.mm.pluginsdk.ui.tools.c9.a(str);
        com.tencent.mm.plugin.webview.modeltools.i1 i1Var = this.E;
        HashMap map = i1Var.f173237d;
        if (map.containsKey(strA) && map.get(strA) != null) {
            return (com.tencent.mm.plugin.webview.modeltools.h1) i1Var.f173237d.get(strA);
        }
        return null;
    }

    public final boolean u5(String str, int i16, String str2) {
        String strC;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) && i16 == 0) {
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            if (com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l == null) {
                synchronized (com.tencent.mm.plugin.webview.ui.tools.media.b1.class) {
                    if (com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l == null) {
                        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        com.tencent.mm.plugin.webview.ui.tools.media.b1 b1Var = new com.tencent.mm.plugin.webview.ui.tools.media.b1(context, null);
                        com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l = b1Var;
                        IListener iListener = b1Var.f175694f;
                        if (iListener != null) {
                            iListener.alive();
                        }
                    }
                }
            }
            com.tencent.mm.plugin.webview.ui.tools.media.b1 b1Var2 = com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l;
            synchronized (b1Var2) {
                strC = b1Var2.c(com.tencent.mm.sdk.platformtools.y3.t(b1Var2.f175693e, "currentAlbumIdKey_" + str2 + '}', null, 2, null), str2);
            }
            if (strC == null) {
                return false;
            }
            str = strC;
        }
        HashMap map = new HashMap();
        map.put("audioListState", str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAudioListStateCallback ok", null);
        j5(this.f175433e, "getBackgroundAudioState:ok", map);
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final boolean u6(gj4.y2 y2Var) {
        ?? r16;
        iv0.r rVarB = iv0.m.b();
        String strJ6 = j6();
        String str = (String) y2Var.f247333a.get("url");
        String strC = !com.tencent.mm.sdk.platformtools.x8.K0(str) ? qj4.b.c(str) : null;
        if (rVarB != null) {
            String str2 = rVarB.f272620t;
            String strC2 = qj4.b.c(rVarB.f272616p);
            String str3 = rVarB.C;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "app_id:%s, musicAppId:%s", strJ6, str2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "domain: %s, songWebDomain: %s, jsWebDomain: %s\uff0c with no port", strC, strC2, str3);
            boolean z16 = !TextUtils.isEmpty(strJ6) && strJ6.equalsIgnoreCase(str2);
            boolean z17 = z16;
            if (!TextUtils.isEmpty(strC)) {
                z17 = z16;
                if (strC.equalsIgnoreCase(strC2)) {
                    z17 = true;
                }
            }
            r16 = z17;
            if (!TextUtils.isEmpty(strC)) {
                r16 = z17;
                if (strC.equalsIgnoreCase(str3)) {
                    r16 = 1;
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "currentWrapper is null", null);
            r16 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "getMusicPermission hasPermmision:%d", Integer.valueOf((int) r16));
        return r16;
    }

    public boolean v5(gj4.y2 y2Var) {
        l5(C1, 0);
        new com.tencent.mm.ui.tools.m5(this.f175432d).a(null, new p1(this), new q1(this, y2Var), new r1(this, y2Var));
        return true;
    }

    public final int v6() {
        Bundle bundleF1;
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
            if (z0Var == null || (bundleF1 = z0Var.f1(22, null)) == null) {
                return -1;
            }
            return bundleF1.getInt("pay_channel");
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "invokeAsResult error.%s", e16);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0166 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean w5(gj4.y2 r26) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.y0.w5(gj4.y2):boolean");
    }

    public final int w6() {
        Bundle bundleF1;
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
            if (z0Var == null || (bundleF1 = z0Var.f1(25, null)) == null) {
                return 0;
            }
            return bundleF1.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "invokeAsResult error.%s", e16);
            return 0;
        }
    }

    public final void x5(gj4.y2 y2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "real scene = %d", 1);
        boolean zGa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga((Activity) this.f175432d, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 151, "", "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "checkPermission checkStorage[%b]", Boolean.valueOf(zGa));
        if (zGa) {
            Intent intent = new Intent();
            intent.putExtra("key_pick_local_pic_capture", 1);
            intent.putExtra("key_pick_local_pic_query_source_type", 8);
            intent.putExtra("query_media_type", 1);
            intent.putExtra("key_pick_local_pic_count", 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doChooseImageIdCard: realScene: %d, querySourceType: %d", 1, 8);
            Context context = this.f175432d;
            if (context instanceof MMActivity) {
                ((MMActivity) context).mmSetOnActivityResultCallback(this);
                oq4.l.o(this.f175432d, "webview", ".ui.tools.OpenFileChooserUI", intent, 43, false);
            }
        }
    }

    public void x6(String str, boolean z16, String str2, long j16) {
        Bundle bundle = new Bundle();
        bundle.putString("emoji_store_json_data", str);
        bundle.putBoolean("emoji_store_new_query", z16);
        bundle.putString("emoji_store_page_buf", str2);
        bundle.putLong("emoji_store_search_id", j16);
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
            if (z0Var != null) {
                z0Var.callback(CodecError.RESET_CODECEXCEPTION, bundle);
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "getSearchEmotionDataCallBack exception" + e16.getMessage(), null);
        }
    }

    public final boolean y5(gj4.y2 y2Var) throws NumberFormatException {
        String str;
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doChooseMedia()", null);
        String str2 = (String) y2Var.f247333a.get("sourceType");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        str = "";
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) y2Var.f247333a.get("mediaType");
        String str4 = str3 == null ? "" : str3;
        int iMin = Math.min(com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("maxDuration"), 10), 10);
        String str5 = (String) y2Var.f247333a.get("camera");
        String str6 = str5 == null ? "" : str5;
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("count"), 1);
        String str7 = (String) y2Var.f247333a.get("sizeType");
        String str8 = str7 == null ? "" : str7;
        String str9 = (String) y2Var.f247333a.get("livePhoto");
        boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0(str9) && str9.equals("true");
        String str10 = str8;
        String str11 = str6;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doChooseMedia sourceType:%s, mediaType:%s, maxDuration:%d, camera:%s, count:%d, sizeType:%s livePhoto:%b", str2, str4, Integer.valueOf(iMin), str6, Integer.valueOf(iO), str10, Boolean.valueOf(z17));
        Intent intent = new Intent();
        intent.putExtra("key_pick_local_pic_count", iO);
        if (iMin <= 0) {
            iMin = 10;
        }
        intent.putExtra("key_pick_local_media_duration", iMin);
        intent.putExtra("query_media_type", 3);
        int i17 = 2;
        intent.putExtra("key_pick_local_media_video_type", 2);
        intent.putExtra("key_pick_local_media_sight_type", str4);
        ((br.q) ((vj.u7) bv4.n0.c(vj.u7.class))).getClass();
        if (oo.b.f321165e && z17) {
            intent.putExtra("key_pick_local_media_localphoto", true);
        }
        Boolean boolValueOf = Boolean.valueOf(!str10.contains("compressed"));
        if (!str10.contains("original") && !str10.contains("compressed")) {
            boolValueOf = Boolean.FALSE;
        }
        this.f175431J = str10.equals("original");
        this.K = false;
        intent.putExtra("key_pick_local_pic_send_raw", boolValueOf);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            str2 = "album|camera";
        }
        if (!str2.contains("timeline")) {
            intent.putExtra("key_pick_local_pic_query_source_type", str10.contains("original") ^ str10.contains("compressed") ? 7 : 8);
            if (str2.contains(FFmpegMetadataRetriever.METADATA_KEY_ALBUM) && str2.contains("camera")) {
                new com.tencent.mm.ui.tools.m5(this.f175432d).a(null, new w5(this), new x5(this, str11, intent, str4, y2Var), new y5(this, y2Var));
                return true;
            }
            if (str2.contains(FFmpegMetadataRetriever.METADATA_KEY_ALBUM)) {
                this.K = y2Var.f247333a.containsKey("liteAppUuid");
                String str12 = (String) y2Var.f247333a.get("liteAppUuid");
                intent.putExtra("liteAppUuid", str12 != null ? str12 : "");
                m5(intent, 47);
                return true;
            }
            if (str2.contains("camera")) {
                n5(str11, intent, 47, str4);
                return true;
            }
            j5(y2Var, "chooseMedia:fail_sourceType_error", null);
            return true;
        }
        intent.putExtra("key_pick_local_pic_query_source_type", 43);
        String str13 = (String) y2Var.f247333a.get("liteAppUuid");
        if (str13 == null) {
            str13 = "";
        }
        intent.putExtra("liteAppUuid", str13);
        try {
            String str14 = (String) y2Var.f247333a.get("liteAppNavigationBarHeight");
            if (str14 != null) {
                str = str14;
            }
            i16 = Integer.parseInt(str);
        } catch (NumberFormatException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgHandler", "navigationBarHeight invalid, e: " + e16.toString(), null);
            i16 = -1;
        }
        intent.putExtra("intent_bottom_navigationbar_height", i16);
        intent.putExtra("KEY_PARAMS_EXIT_ANIM", 0);
        if (this.f175432d instanceof MMActivity) {
            if (str2.contains(FFmpegMetadataRetriever.METADATA_KEY_ALBUM)) {
                i17 = 0;
            } else if (!str2.contains("camera")) {
                i17 = 1;
            }
            intent.putExtra("key_pick_local_media_init_select_tab_index", i17);
            intent.putExtra("key_pick_local_pic_capture", 4);
            Context context = this.f175432d;
            if (context instanceof MMActivity) {
                ((MMActivity) context).mmSetOnActivityResultCallback(this);
                oq4.l.o(this.f175432d, "webview", ".ui.tools.OpenFileChooserUI", intent, 47, false);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "chooseMediaFromCamera context invalid", null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "chooseMediaFromTimeLine context invalid", null);
        }
        return true;
    }

    public String y6(String str) {
        vk4.d dVar = vk4.d.f383991a;
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "getShareUrl error : %s", e16.getMessage());
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "currentUrl is null", null);
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("webview_current_url", str);
        com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175455x;
        Bundle bundleF1 = z0Var != null ? z0Var.f1(CdnLogic.kAppTypeFestivalVideo, bundle) : null;
        if (bundleF1 != null) {
            String string = bundleF1.getString("k_share_url");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                return dVar.a(string, o6());
            }
        }
        return dVar.a(com.tencent.mm.plugin.webview.model.x5.b(str), o6());
    }

    public final boolean z5(gj4.y2 y2Var, int i16) {
        String str = (String) y2Var.f247333a.get("sourceType");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = (String) y2Var.f247333a.get("camera");
        if (str2 == null) {
            str2 = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doChooseVideo sourceType = %s, camera = %s, isVideoType:%d", str, str2, Integer.valueOf(i16));
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("maxDuration"), 60);
        int i17 = str.contains(FFmpegMetadataRetriever.METADATA_KEY_ALBUM) ? 4096 : 0;
        if (str.contains("camera")) {
            if (iO <= 0) {
                j5(y2Var, "chooseVideo:fail", null);
                return true;
            }
            i17 = str2.equals("front") ? i17 | 16 : i17 | 256;
        }
        if (i17 == 0) {
            i17 = 4352;
        }
        if (i17 == 16 || i17 == 256 || i17 == 4352) {
            if (i16 == 1) {
                h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                Activity activity = (Activity) this.f175432d;
                ((g70.f) jVar).getClass();
                if (!pp4.u.a(activity, "android.permission.CAMERA", 117, "", "")) {
                    return true;
                }
                h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
                Activity activity2 = (Activity) this.f175432d;
                ((g70.f) jVar2).getClass();
                if (!pp4.u.a(activity2, "android.permission.RECORD_AUDIO", 118, "", "")) {
                    return true;
                }
            } else {
                h70.j jVar3 = (h70.j) bv4.n0.c(h70.j.class);
                Activity activity3 = (Activity) this.f175432d;
                ((g70.f) jVar3).getClass();
                if (!pp4.u.a(activity3, "android.permission.CAMERA", 115, "", "")) {
                    return true;
                }
            }
        }
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) y2Var.f247333a.get("quality"), 1);
        if (iO2 != 0 && iO2 != 1) {
            iO2 = 1;
        }
        int i18 = iO <= 60 ? iO : 60;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doChooseVideo real scene = %d, select count = %d, video quality = %d, duration = %d", Integer.valueOf(i17), 1, Integer.valueOf(iO2), Integer.valueOf(i18));
        Intent intent = new Intent();
        intent.putExtra("key_pick_local_pic_capture", i17);
        intent.putExtra("key_pick_local_pic_count", 1);
        intent.putExtra("key_pick_local_pic_query_source_type", 7);
        intent.putExtra("key_pick_local_media_quality", iO2);
        intent.putExtra("key_pick_local_media_duration", i18);
        intent.putExtra("query_media_type", 2);
        intent.putExtra("key_pick_local_media_video_type", i16);
        g5(y2Var, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doChooseVideo: realScene: %d, count: %d, querySourceType: %d", Integer.valueOf(i17), 1, 7);
        Context context = this.f175432d;
        if (context instanceof MMActivity) {
            ((MMActivity) context).mmSetOnActivityResultCallback(this);
            if (i16 == 1) {
                oq4.l.o(this.f175432d, "webview", ".ui.tools.OpenFileChooserUI", intent, 45, false);
            } else {
                oq4.l.o(this.f175432d, "webview", ".ui.tools.OpenFileChooserUI", intent, 32, false);
            }
        }
        return true;
    }

    public final String z6(gj4.y2 y2Var) {
        String str;
        vj.n nVarK0;
        String strM6 = m6();
        if (w6() == 27) {
            return this.f175442p;
        }
        if (v6() == 8 || v6() == -1) {
            if (y2Var != null) {
                str = (String) y2Var.f247333a.get("src_username");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "key_src_username(%s)", (String) y2Var.f247333a.get("src_username"));
                return str;
            }
            return null;
        }
        String str2 = this.f175441o;
        if (str2 != null) {
            return str2;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strM6)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "BrandUsername in H5 is null, check if it is in hardBiz chat", null);
            vj.o oVarB = bu0.z.b(strM6);
            if (oVarB != null && (nVarK0 = oVarB.K0(false)) != null && nVarK0.e() != null && nVarK0.e().a()) {
                str = (String) y2Var.f247333a.get("src_username");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "HardBiz chat, key_src_username(%s)", (String) y2Var.f247333a.get("src_username"));
                return str;
            }
        }
        return null;
    }
}
