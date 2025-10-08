package com.tencent.liteapp.framework.dynamic_module;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.view.Window;
import androidx.core.app.ComponentActivity;
import bv4.n0;
import com.tencent.kinda.framework.app.KPaySettingsServiceImpl;
import com.tencent.kinda.framework.app.KWCPayServiceImpl;
import com.tencent.kinda.framework.app.KindaDeviceServiceImpl;
import com.tencent.kinda.framework.app.KindaFingerprintImpl;
import com.tencent.kinda.framework.app.KindaOpenBiometricVerifyManagerImpl;
import com.tencent.kinda.framework.app.KindaPlatformUtil;
import com.tencent.kinda.framework.boot.KindaApp;
import com.tencent.kinda.framework.module.impl.KindaCrtServiceImpl;
import com.tencent.kinda.framework.module.impl.KindaJSEvent;
import com.tencent.kinda.framework.module.impl.KindaScanWidgetImpl;
import com.tencent.kinda.framework.module.impl.KindaThirdPayService;
import com.tencent.kinda.framework.module.impl.PlatformUIRouterImpl;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.BioType;
import com.tencent.kinda.gen.FingerType;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KBioPayType;
import com.tencent.kinda.gen.KGenDigitalCrtReq;
import com.tencent.kinda.gen.KPoint;
import com.tencent.kinda.gen.KSize;
import com.tencent.kinda.gen.KindaGlobalReporter;
import com.tencent.kinda.gen.SelectBioType;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.kinda.gen.VoidStringCallback;
import com.tencent.liteapp.framework.dynamic_module.model.WXPLiteAppNetworkResponse;
import com.tencent.liteapp.framework.dynamic_module.model.WXPLiteAppPayNetworkInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.WxaLiteAppTransparentUI;
import com.tencent.liteapp.ui.WxaLiteAppUI;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.KindaNotifyEvent;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.k;
import com.tencent.mm.plugin.appbrand.jsapi.pay.r0;
import com.tencent.mm.plugin.appbrand.jsapi.r6;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdDialog;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.luckymoney.model.p3;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet.api.JsApiRequestWCPayRealnameVerifyParameter;
import com.tencent.mm.plugin.wallet.api.LuckyMoneyNewYearStateInfo;
import com.tencent.mm.plugin.wallet_core.id_verify.RealnameVerifySelectGuardianUI;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.contact.h5;
import com.tencent.soter.core.biometric.FingerprintManagerProxy;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tenpay.android.wechat.TenpaySecureEditText;
import com.tenpay.android.wechat.TenpaySecureEncrypt;
import cq2.d2;
import cq2.e1;
import cq2.j2;
import di5.p;
import dl.si;
import dl.z10;
import f03.e0;
import f03.h0;
import gc0.n;
import i40.g0;
import ic.c;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.AEADBadTagException;
import javax.crypto.KeyGenerator;
import jc.i;
import jc.j;
import kc.h;
import kc.r;
import kc.s;
import kc.t;
import kc.u;
import kc.v;
import kc.x;
import kc.y;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import mq4.a0;
import mq4.m;
import nc.d;
import nc.e;
import nt0.kc;
import oh5.f0;
import oh5.g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.l3;
import pb0.s3;
import ph5.b1;
import ph5.c1;
import r53.i3;
import rd5.t0;
import rg0.j1;
import vh5.f;
import vh5.l;
import vn.w0;
import wq4.r1;

@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bM\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00af\u00012\u00020\u0001:\u0004\u00af\u0001\u00b0\u0001B\t\u00a2\u0006\u0006\b\u00ad\u0001\u0010\u00ae\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\b\u0010\u0013\u001a\u00020\tH\u0007J\b\u0010\u0014\u001a\u00020\tH\u0007J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0007J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007J\u0018\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0007J\b\u0010\u001e\u001a\u00020\tH\u0007J\u0010\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\b\u0010\"\u001a\u00020\tH\u0007J\u0010\u0010#\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\b\u0010$\u001a\u00020\tH\u0007J\u0010\u0010%\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0019H\u0007J\u0010\u0010(\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\u0010\u0010)\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\b\u0010*\u001a\u00020\tH\u0007J\u0010\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0002H\u0007J\u0010\u0010-\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\u0010\u0010.\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010/\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\b\u00100\u001a\u00020\tH\u0007J\u0010\u00101\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\u0012\u00102\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007J\u0012\u00103\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u00104\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u00105\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u00106\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u00107\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u00108\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\b\u00109\u001a\u00020\tH\u0007J\b\u0010:\u001a\u00020\tH\u0007J\b\u0010;\u001a\u00020\tH\u0007J\b\u0010<\u001a\u00020\tH\u0007J\b\u0010=\u001a\u00020\tH\u0007J\u0010\u0010>\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\u0010\u0010?\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\u0010\u0010@\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007J\b\u0010A\u001a\u00020\tH\u0007J\u0018\u0010C\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\u0010\u0010D\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\b\u0010E\u001a\u00020\tH\u0007J\b\u0010F\u001a\u00020\tH\u0007J\b\u0010G\u001a\u00020\tH\u0007J\u0010\u0010H\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\b\u0010I\u001a\u00020\tH\u0007J\u0010\u0010J\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\b\u0010K\u001a\u00020\tH\u0007J\b\u0010L\u001a\u00020\tH\u0007J\b\u0010M\u001a\u00020\tH\u0007J\b\u0010N\u001a\u00020\tH\u0007J\b\u0010O\u001a\u00020\tH\u0007J\b\u0010P\u001a\u00020\tH\u0007J\b\u0010Q\u001a\u00020\tH\u0007J\b\u0010R\u001a\u00020\tH\u0007J\b\u0010S\u001a\u00020\tH\u0007J\b\u0010T\u001a\u00020\tH\u0007J\u0010\u0010V\u001a\u00020\t2\u0006\u0010U\u001a\u00020\u0007H\u0007J\u0010\u0010W\u001a\u00020\t2\u0006\u0010U\u001a\u00020\u0007H\u0007J\b\u0010X\u001a\u00020\tH\u0007J\u0010\u0010Y\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\u0010\u0010Z\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\b\u0010[\u001a\u00020\tH\u0007J\u0010\u0010\\\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0002H\u0007J\u001a\u0010^\u001a\u00020\t2\u0006\u0010U\u001a\u00020\u00072\b\u0010]\u001a\u0004\u0018\u00010\u0016H\u0007J\u001a\u0010_\u001a\u00020\t2\u0006\u0010U\u001a\u00020\u00072\b\u0010]\u001a\u0004\u0018\u00010\u0016H\u0007J\u0012\u0010a\u001a\u00020\t2\b\u0010`\u001a\u0004\u0018\u00010\u0002H\u0007J\b\u0010b\u001a\u00020\tH\u0007J\b\u0010c\u001a\u00020\tH\u0007J\b\u0010d\u001a\u00020\tH\u0007J\b\u0010e\u001a\u00020\tH\u0007J\u0010\u0010f\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\u0010\u0010i\u001a\u00020\t2\u0006\u0010h\u001a\u00020gH\u0007J\u0010\u0010j\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0002H\u0007J\u0010\u0010k\u001a\u00020\t2\u0006\u0010U\u001a\u00020\u0007H\u0007J\b\u0010l\u001a\u00020\tH\u0007J\u0010\u0010m\u001a\u00020\t2\u0006\u0010U\u001a\u00020\u0007H\u0007J\u0010\u0010o\u001a\u00020\t2\u0006\u0010n\u001a\u00020\u0004H\u0007J\b\u0010p\u001a\u00020\tH\u0007J\u0010\u0010q\u001a\u00020\t2\u0006\u0010U\u001a\u00020\u0007H\u0007J\b\u0010r\u001a\u00020\tH\u0007J\u0012\u0010t\u001a\u00020\t2\b\u0010s\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010u\u001a\u00020\t2\b\u0010s\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010v\u001a\u00020\t2\b\u0010s\u001a\u0004\u0018\u00010\u0002H\u0007J\b\u0010w\u001a\u00020\tH\u0007J\b\u0010x\u001a\u00020\tH\u0007J\b\u0010y\u001a\u00020\tH\u0007J\b\u0010z\u001a\u00020\tH\u0007R\u0014\u0010|\u001a\u00020{8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u007f\u001a\u00020~8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004\u00a2\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R!\u0010\u0089\u0001\u001a\u00030\u0084\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R!\u0010\u008e\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u0086\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R!\u0010\u0093\u0001\u001a\u00030\u008f\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0086\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R!\u0010\u0098\u0001\u001a\u00030\u0094\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0086\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R!\u0010\u009d\u0001\u001a\u00030\u0099\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u0086\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R!\u0010\u00a2\u0001\u001a\u00030\u009e\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0086\u0001\u001a\u0006\b\u00a0\u0001\u0010\u00a1\u0001R!\u0010\u00a7\u0001\u001a\u00030\u00a3\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u00a4\u0001\u0010\u0086\u0001\u001a\u0006\b\u00a5\u0001\u0010\u00a6\u0001R!\u0010\u00ac\u0001\u001a\u00030\u00a8\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u00a9\u0001\u0010\u0086\u0001\u001a\u0006\b\u00aa\u0001\u0010\u00ab\u0001\u00a8\u0006\u00b1\u0001"}, d2 = {"Lcom/tencent/liteapp/framework/dynamic_module/WeixinPayService;", "Lic/c;", "", "getMmkvId", "", "checkExist", "getOrGenerateEncryptKey", "Lorg/json/JSONObject;", "option", "Loh5/f0;", "startContactSelect", "startMultiSelectContacts", "startPaymentSelect", "startRealNameVerify", "previewStateNewYearHb", "getNewYearPagPath", "startKindaUseCase", "startNativeUseCase", "setViewToSecure", "hasCrt", "getCrtNo", "crtNo", "Ljava/nio/ByteBuffer;", "data", "crtSign", "", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "getBaseRequest", "config", "request", "getNativeNetworkInfo", "dict", "startUnderAgeParentVerify", "notifyRealNameResult", "notifyRealNameCancel", "startBankCardScan", "supportBioType", "supportBioAuthenType", "type", "isBioPayTypeEnabled", "bioAuthenticate", "cancelBioAuthenticate", "cancelAuthenticate", "userName", "getContactDisplayName", "luckyMoneyPickEnvelope", "nativeRoute", r6.NAME, "getSecurityFlag", "reportSecurityEvent", "getKeyguardStatus", "getFingerprintHardware", "getBiometricSupport", "isHKWallet", "setItem", "getItem", "removeItem", "clear", "getSize", "getKvAllKeys", "getDeviceId", "requestDismissKeyguard", "notifyKinda", "changeWalletAreaFromMainLandToHK", "openWCPayBioSetting", "cancelPayFromCashierChangeWalletArea", "businessEventName", "callbackToNative", "openBiometricVerify", "startCheck", "stopCheck", "setOnShakeCallBackImpl", "setDelayNotifyCallBackImpl", "playShakeSound", "playShakeMatch", "isRoot", "isDeviceOpenBiometricVerification", "isDeviceSupportFaceId", "isDeviceSupportTouchId", "isDeviceSupportFaceIdAndReg", "isDeviceSupportTouchIdAndReg", "getSoterCpuId", "getSoterUid", "playVibration", "isBiometricNeedChangeAuthKey", "params", "changeBiometricAuthKey", "updateBiometricVerificationState", r0.NAME, "liteappAddPayCardDelegate", "liteAppAddCertificateCallback", "getDeviceInfoForYuanBaoAd", "encryptWith3Des", "openApiParam", "gotoExternApp", "jointpayGotoExternApp", "url", "openUrlScheme", "isYunShanFuAppInstalled", "isDcepAppInstalled", "isSupportApplePay", k.NAME, "startYunShanFuPay", "Lorg/json/JSONArray;", "userNames", "getContactInfoList", "getStrangerContactInfo", "installDigitalCert", "deleteDigitalCert", "jumpRemind", "show", "showPayLoading", "closeTopThirdPartyView", "getEncryptInfo", "isLocationAuthorized", "aid", "handleAdOpenWithAid", "handleAdFeedbackCloseWithAid", "reportAdWithAidAndType", "getYuanBaoInstalledState", "getYuanBaoIsForOldUser", "getFontLevel", "clearPayPassword", "Lcom/tencent/kinda/framework/app/KindaFingerprintImpl;", "fingerprintImp", "Lcom/tencent/kinda/framework/app/KindaFingerprintImpl;", "Loc/b;", "yunShanFuPayService", "Loc/b;", "Lkc/h;", "jumpRemindImpl", "Lkc/h;", "Lcom/tencent/kinda/framework/module/impl/KindaCrtServiceImpl;", "crtService$delegate", "Loh5/g;", "getCrtService", "()Lcom/tencent/kinda/framework/module/impl/KindaCrtServiceImpl;", "crtService", "Lmc/d;", "networkService$delegate", "getNetworkService", "()Lmc/d;", "networkService", "Lnc/e;", "realnameService$delegate", "getRealnameService", "()Lnc/e;", "realnameService", "Lnc/d;", "bankCardOcrService$delegate", "getBankCardOcrService", "()Lnc/d;", "bankCardOcrService", "Ljc/h;", "biometricService$delegate", "getBiometricService", "()Ljc/h;", "biometricService", "Llc/d;", "luckyMoneyPickEnvelopeService$delegate", "getLuckyMoneyPickEnvelopeService", "()Llc/d;", "luckyMoneyPickEnvelopeService", "Lcom/tencent/kinda/framework/app/KindaDeviceServiceImpl;", "deviceService$delegate", "getDeviceService", "()Lcom/tencent/kinda/framework/app/KindaDeviceServiceImpl;", "deviceService", "Lcom/tencent/kinda/framework/app/KindaPlatformUtil;", "platformUtil$delegate", "getPlatformUtil", "()Lcom/tencent/kinda/framework/app/KindaPlatformUtil;", "platformUtil", "<init>", "()V", "Companion", "LiteAppOnCloseListener", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WeixinPayService extends c {
    private static final String TAG = "MicroMsg.WeixinPayService";
    private final KindaFingerprintImpl fingerprintImp = new KindaFingerprintImpl();
    private oc.b yunShanFuPayService = new oc.b();
    private final h jumpRemindImpl = new h();

    /* renamed from: crtService$delegate, reason: from kotlin metadata */
    private final g crtService = oh5.h.a(WeixinPayService$crtService$2.INSTANCE);

    /* renamed from: networkService$delegate, reason: from kotlin metadata */
    private final g networkService = oh5.h.a(WeixinPayService$networkService$2.INSTANCE);

    /* renamed from: realnameService$delegate, reason: from kotlin metadata */
    private final g realnameService = oh5.h.a(WeixinPayService$realnameService$2.INSTANCE);

    /* renamed from: bankCardOcrService$delegate, reason: from kotlin metadata */
    private final g bankCardOcrService = oh5.h.a(WeixinPayService$bankCardOcrService$2.INSTANCE);

    /* renamed from: biometricService$delegate, reason: from kotlin metadata */
    private final g biometricService = oh5.h.a(WeixinPayService$biometricService$2.INSTANCE);

    /* renamed from: luckyMoneyPickEnvelopeService$delegate, reason: from kotlin metadata */
    private final g luckyMoneyPickEnvelopeService = oh5.h.a(WeixinPayService$luckyMoneyPickEnvelopeService$2.INSTANCE);

    /* renamed from: deviceService$delegate, reason: from kotlin metadata */
    private final g deviceService = oh5.h.a(WeixinPayService$deviceService$2.INSTANCE);

    /* renamed from: platformUtil$delegate, reason: from kotlin metadata */
    private final g platformUtil = oh5.h.a(WeixinPayService$platformUtil$2.INSTANCE);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/liteapp/framework/dynamic_module/WeixinPayService$LiteAppOnCloseListener;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/LiteAppLifeCycleEvent;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class LiteAppOnCloseListener extends IListener<LiteAppLifeCycleEvent> {
        public LiteAppOnCloseListener() {
            super(b0.f50648d);
            this.__eventId = 1907495603;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$changeWalletAreaFromMainLandToHK$1, reason: invalid class name */
    public static final class AnonymousClass1 extends q implements p {
        public AnonymousClass1() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.liteapp.framework.dynamic_module.WeixinPayService$getContactInfoList$1", f = "WeixinPayService.kt", l = {1542, 1544}, m = "invokeSuspend")
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$getContactInfoList$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00821 extends l implements p {
        final /* synthetic */ JSONArray $userNames;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ WeixinPayService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00821(JSONArray jSONArray, WeixinPayService weixinPayService, Continuation<? super C00821> continuation) {
            super(2, continuation);
            this.$userNames = jSONArray;
            this.this$0 = weixinPayService;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return new C00821(this.$userNames, this.this$0, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00c4 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00c5  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00dc A[Catch: Exception -> 0x010c, TryCatch #2 {Exception -> 0x010c, blocks: (B:26:0x00cd, B:28:0x00dc, B:29:0x0102), top: B:49:0x00cd }] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0111 A[Catch: Exception -> 0x010f, TRY_ENTER, TryCatch #0 {Exception -> 0x010f, blocks: (B:18:0x0064, B:22:0x00a3, B:35:0x0111, B:37:0x0123), top: B:46:0x0064 }] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00c5 -> B:49:0x00cd). Please report as a decompilation issue!!! */
        @Override // vh5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 352
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.framework.dynamic_module.WeixinPayService.C00821.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
            return ((C00821) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$getNewYearPagPath$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00841 extends q implements p {
        public C00841() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.liteapp.framework.dynamic_module.WeixinPayService$getStrangerContactInfo$1", f = "WeixinPayService.kt", l = {1581, 1583}, m = "invokeSuspend")
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$getStrangerContactInfo$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00851 extends l implements p {
        final /* synthetic */ String $userName;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ WeixinPayService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00851(String str, WeixinPayService weixinPayService, Continuation<? super C00851> continuation) {
            super(2, continuation);
            this.$userName = str;
            this.this$0 = weixinPayService;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return new C00851(this.$userName, this.this$0, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0080 A[Catch: Exception -> 0x00d8, TryCatch #0 {Exception -> 0x00d8, blocks: (B:7:0x001c, B:23:0x007c, B:25:0x0080, B:27:0x0099, B:28:0x00a5, B:30:0x00cc, B:12:0x002c, B:19:0x0061, B:15:0x0033), top: B:38:0x000e }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00a5 A[Catch: Exception -> 0x00d8, TryCatch #0 {Exception -> 0x00d8, blocks: (B:7:0x001c, B:23:0x007c, B:25:0x0080, B:27:0x0099, B:28:0x00a5, B:30:0x00cc, B:12:0x002c, B:19:0x0061, B:15:0x0033), top: B:38:0x000e }] */
        @Override // vh5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 262
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.framework.dynamic_module.WeixinPayService.C00851.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
            return ((C00851) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$nativeRoute$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00861 extends q implements p {
        public C00861() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$openWCPayBioSetting$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00891 extends q implements p {
        public C00891() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$previewStateNewYearHb$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00901 extends q implements p {
        public C00901() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$startContactSelect$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00931 extends q implements p {
        public C00931() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$startKindaUseCase$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00941 extends q implements p {
        public C00941() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$startMultiSelectContacts$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00951 extends q implements p {
        public C00951() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$startNativeUseCase$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00961 extends q implements p {
        public C00961() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$startPaymentSelect$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00971 extends q implements p {
        public C00971() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$startRealNameVerify$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00981 extends q implements p {
        public C00981() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/json/JSONObject;", "data", "", "keepAliveCallback", "Loh5/f0;", "invoke", "(Lorg/json/JSONObject;Z)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$startYunShanFuPay$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00991 extends q implements p {
        public C00991() {
            super(2);
        }

        @Override // di5.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((JSONObject) obj, ((Boolean) obj2).booleanValue());
            return f0.f319900a;
        }

        public final void invoke(JSONObject jSONObject, boolean z16) {
            WeixinPayService.this.getCallback().a(jSONObject, z16, false);
        }
    }

    private final d getBankCardOcrService() {
        return (d) this.bankCardOcrService.getValue();
    }

    private final jc.h getBiometricService() {
        return (jc.h) this.biometricService.getValue();
    }

    private final KindaCrtServiceImpl getCrtService() {
        return (KindaCrtServiceImpl) this.crtService.getValue();
    }

    private final KindaDeviceServiceImpl getDeviceService() {
        return (KindaDeviceServiceImpl) this.deviceService.getValue();
    }

    public static /* synthetic */ void getFingerprintHardware$default(WeixinPayService weixinPayService, JSONObject jSONObject, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            jSONObject = new JSONObject();
        }
        weixinPayService.getFingerprintHardware(jSONObject);
    }

    public static /* synthetic */ void getKeyguardStatus$default(WeixinPayService weixinPayService, JSONObject jSONObject, int i16, Object obj) throws JSONException {
        if ((i16 & 1) != 0) {
            jSONObject = new JSONObject();
        }
        weixinPayService.getKeyguardStatus(jSONObject);
    }

    private final lc.d getLuckyMoneyPickEnvelopeService() {
        return (lc.d) this.luckyMoneyPickEnvelopeService.getValue();
    }

    private final String getMmkvId() {
        return "wx_pay_kv_mmkv_" + getCallback().f269225b + '_' + j1.b().h();
    }

    private final mc.d getNetworkService() {
        return (mc.d) this.networkService.getValue();
    }

    private final String getOrGenerateEncryptKey(boolean checkExist) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String keyId = "wx_pay_kv_mmkv_" + getCallback().f269225b;
        o.g(keyId, "keyId");
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (!keyStore.containsAlias(keyId)) {
            if (checkExist) {
                return null;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(keyId, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build();
            o.f(keyGenParameterSpecBuild, "build(...)");
            keyGenerator.init(keyGenParameterSpecBuild);
            keyGenerator.generateKey();
        }
        return keyId;
    }

    public static /* synthetic */ String getOrGenerateEncryptKey$default(WeixinPayService weixinPayService, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        return weixinPayService.getOrGenerateEncryptKey(z16);
    }

    private final KindaPlatformUtil getPlatformUtil() {
        return (KindaPlatformUtil) this.platformUtil.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e getRealnameService() {
        return (e) this.realnameService.getValue();
    }

    @ic.b(uiThread = true)
    public final void bioAuthenticate(JSONObject dict) throws JSONException {
        o.g(dict, "dict");
        jc.a aVar = new jc.a() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$bioAuthenticate$bioServiceCallback$1
            @Override // jc.a
            public void onCall(JSONObject result) {
                o.g(result, "result");
                this.this$0.getCallback().a(result, true, false);
            }
        };
        jc.h biometricService = getBiometricService();
        biometricService.getClass();
        j jVar = j.f279069f;
        String strOptString = dict.optString("wallet", "cn");
        i iVar = j.f279068e;
        o.d(strOptString);
        if (j.f279070g == iVar.a(strOptString)) {
            jc.h.f279065c.showBioAuthModalImpl(dict.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, ""), dict.optString("touchChallenge", ""), new jc.d(aVar));
            return;
        }
        String string = dict.getString("reqKey");
        String string2 = dict.getString("touchChallenge");
        JSONObject jSONObject = new JSONObject();
        BioType bioTypeB = biometricService.b(jVar);
        int i16 = bioTypeB == null ? -1 : jc.c.f279055a[bioTypeB.ordinal()];
        if (i16 == 1) {
            m2.j("MicroMsg.WXPLiteAppBiometricService", "authenticate - reqKey: %s", string);
            dq2.o oVar = (dq2.o) j1.s(dq2.o.class);
            dq2.f fVar = new dq2.f(string2, 1);
            fVar.f215477c = string;
            oVar.S4(a3.f181960a, fVar, new jc.f(jSONObject, aVar));
            return;
        }
        if (i16 != 2) {
            jSONObject.put("operationStatus", jc.b.f279051e);
            aVar.onCall(jSONObject);
            return;
        }
        Context context = KindaContext.get();
        Bundle bundle = new Bundle();
        bundle.putInt("face_auth_scene", 1);
        d2.IML.f205292d = string2;
        e1 e1Var = (e1) n0.c(e1.class);
        o.e(context, "null cannot be cast to non-null type androidx.core.app.ComponentActivity");
        ComponentActivity componentActivity = (ComponentActivity) context;
        jc.e eVar = new jc.e(jSONObject, aVar);
        ((j2) e1Var).getClass();
        WalletFaceIdDialog walletFaceIdDialog = new WalletFaceIdDialog(componentActivity, eVar, bundle);
        walletFaceIdDialog.setCancelable(false);
        componentActivity.getLifecycle().a(walletFaceIdDialog);
        walletFaceIdDialog.show();
    }

    @ic.b(uiThread = true)
    public final void callbackToNative(String businessEventName, JSONObject dict) throws JSONException {
        o.g(businessEventName, "businessEventName");
        o.g(dict, "dict");
        pc.d dVarA = pc.d.f326507c.a();
        String str = getCallback().f269225b;
        o.f(str, "getAppId(...)");
        m2.j("LiteApp.ModuleEventManager", "handleLiteAppModuleResponse, appId: %s, event: %s, data: %s", str, businessEventName, dict.toString());
        if (dict.optBoolean("notifyKinda")) {
            m2.j("LiteApp.ModuleEventManager", "notify kinda, data: %s", dict.toString());
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            Iterator<String> itKeys = dict.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = dict.get(next);
                if (obj instanceof Integer) {
                    iTransmitKvDataCreate.putInt(next, ((Number) obj).intValue());
                } else if (obj instanceof String) {
                    iTransmitKvDataCreate.putString(next, (String) obj);
                } else if (obj instanceof Boolean) {
                    iTransmitKvDataCreate.putBool(next, ((Boolean) obj).booleanValue());
                }
            }
            o.d(iTransmitKvDataCreate);
            ((mq4.p) n0.c(mq4.p.class)).notifyAllUseCase(iTransmitKvDataCreate);
        }
        List<pc.b> list = (List) ((LinkedHashMap) dVarA.f326509a).get(businessEventName);
        if (list == null || list.isEmpty()) {
            m2.e("LiteApp.ModuleEventManager", "callback not found, appId=%s, event=%s, data=%s", str, businessEventName, dict.toString());
        } else {
            Bundle bundleA = dVarA.a(dict);
            for (pc.b bVar : list) {
                try {
                    bVar.f326506b.onEventResponse(str, businessEventName, bundleA, bVar.f326505a);
                    m2.j("LiteApp.ModuleEventManager", "callback onEventResponse, appId: %s, event: %s, callbackMap: %s", str, businessEventName, bundleA.toString());
                } catch (Throwable th6) {
                    m2.e("LiteApp.ModuleEventManager", "callback catch error, error=%o", th6);
                }
            }
        }
        getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
    }

    @ic.b(uiThread = false)
    public final void cancelAuthenticate() {
        getBiometricService().a(j.f279069f);
    }

    @ic.b(uiThread = true)
    public final void cancelBioAuthenticate(JSONObject option) {
        o.g(option, "option");
        i iVar = j.f279068e;
        String strOptString = option.optString("wallet", "cn");
        i iVar2 = j.f279068e;
        o.d(strOptString);
        getBiometricService().a(iVar2.a(strOptString));
        getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void cancelPayFromCashierChangeWalletArea() {
        m2.j(TAG, "[cancelPayFromCashierChangeWalletArea]", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("notifyType", "cancelPayFromLiteApp");
        ((mq4.p) n0.c(mq4.p.class)).notifyAllUseCase(iTransmitKvDataCreate);
    }

    @ic.b(uiThread = true)
    public final void changeBiometricAuthKey(JSONObject params) {
        o.g(params, "params");
        try {
            boolean zOptBoolean = params.optBoolean("useTouch");
            boolean zOptBoolean2 = params.optBoolean("isPayOk");
            String strOptString = params.optString("password");
            m2.j(TAG, "changeBiometricAuthKey, useTouch: " + zOptBoolean + ", isPayOk: " + zOptBoolean2 + ", password size: " + strOptString.length(), null);
            this.fingerprintImp.changeAuthKey(zOptBoolean, zOptBoolean2, strOptString);
            getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
        } catch (Exception unused) {
            getCallback().a(kc.c.f(kc.d.f288290a, null, null, 3, null), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void changeWalletAreaFromMainLandToHK(JSONObject dict) throws JSONException {
        o.g(dict, "dict");
        m2.j(TAG, "[changeWalletAreaFromMainLandToHK] dict: JSONObject is :%s", dict.toString());
        y yVar = new y();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        v[] vVarArr = v.f288314d;
        boolean z16 = true;
        try {
        } catch (Exception e16) {
            m2.m("safeGetInt", "", e16);
        }
        int i16 = dict.has("invoke_scene") ? dict.getInt("invoke_scene") : 0;
        yVar.f288319a = i16;
        try {
            if (!dict.has("succ_liteapp_open_info")) {
                z16 = false;
            }
        } catch (Exception e17) {
            m2.m("safeGetString", "", e17);
        }
        String string = z16 ? dict.getString("succ_liteapp_open_info") : null;
        yVar.f288320b = string != null ? string : "";
        int i17 = yVar.f288319a;
        v[] vVarArr2 = v.f288314d;
        if (i17 == 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("errmsg", "fail");
            anonymousClass1.invoke(jSONObject, Boolean.FALSE);
        } else {
            jf4.v vVar = new jf4.v("HK");
            j1.d().a(vVar.getType(), new x(anonymousClass1, yVar, vVar));
            j1.d().g(vVar);
        }
    }

    @ic.b(uiThread = true)
    public final void clear() throws JSONException, NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            String mmkvId = getMmkvId();
            String orGenerateEncryptKey$default = getOrGenerateEncryptKey$default(this, false, 1, null);
            o.d(orGenerateEncryptKey$default);
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry(orGenerateEncryptKey$default);
            r4.H(mmkvId).d();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errCode", 0);
            jSONObject.put("errMsg", "ok");
            getCallback().a(jSONObject, false, false);
        } catch (Exception e16) {
            m2.e(TAG, "clear error: ", e16);
            ic.d callback = getCallback();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errCode", -1);
            jSONObject2.put("errMsg", "clear error: " + e16.getMessage());
            callback.a(jSONObject2, false, true);
        }
    }

    @ic.b(uiThread = true)
    public final void clearPayPassword() {
        f03.c cVar;
        f03.x0 x0Var;
        m2.j(TAG, "clearPayPassword", null);
        ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).getClass();
        h0 h0Var = h0.f224825a;
        f03.q qVar = h0.f224826b;
        if (qVar == null || (cVar = qVar.f224879b) == null || !(cVar instanceof e0) || (x0Var = ((e0) cVar).f224817g) == null) {
            return;
        }
        m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "clearPassword", null);
        x0Var.f224920q = 0;
        TenpaySecureEditText tenpaySecureEditText = x0Var.f224918o;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.ClearInput();
        } else {
            o.o("tenpaySecureEditText");
            throw null;
        }
    }

    @ic.b(uiThread = true)
    public final void closeTopThirdPartyView() {
        Activity activity;
        m2.j(TAG, "closeTopThirdPartyView", null);
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
            WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
            activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
        }
        boolean z16 = (activity instanceof WxaLiteAppUI) && ((WxaLiteAppUI) activity).f27624q == getCallback().f269224a;
        if (activity instanceof WxaLiteAppTransparentUI) {
            z16 = ((WxaLiteAppTransparentUI) activity).f27607o == getCallback().f269224a;
        }
        m2.j(TAG, "closeTopThirdPartyView isSelf = " + z16, null);
        if (!z16 && activity != null) {
            activity.finish();
        }
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(null, "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void crtSign(String crtNo, ByteBuffer data) {
        o.g(crtNo, "crtNo");
        o.g(data, "data");
        String strSign = getCrtService().sign(crtNo, data.array());
        m2.j(TAG, "sign - crtNoLength: %d requestDataSize: %d signLength: %d", Integer.valueOf(crtNo.length()), Integer.valueOf(data.capacity()), Integer.valueOf(strSign.length()));
        getCallback().a(strSign, false, false);
    }

    @ic.b(uiThread = true)
    public final void deleteDigitalCert() {
        m2.j(TAG, "deleteDigitalCert", null);
        getCrtService().delCert();
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(null, "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void encryptWith3Des(String dict) throws JSONException {
        o.g(dict, "dict");
        m2.j(TAG, "[encryptWith3Des] dict: JSONObject is :%s", dict);
        String strDesedeVerifyCode = new TenpaySecureEncrypt().desedeVerifyCode(dict, String.valueOf(kc.a() / 1000));
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("result", strDesedeVerifyCode);
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(jSONObject, "ok"), false, false);
        }
    }

    @ic.b(isReturnBuffer = true, uiThread = true)
    public final void getBaseRequest(int i16) {
        mc.d networkService = getNetworkService();
        networkService.getClass();
        m2.j("MicroMsg.WXPLiteAppNetworkService", "start getBaseRequest - scene: %d", Integer.valueOf(i16));
        byte[] baseRequest = networkService.f303822a.getBaseRequest(i16);
        Object[] objArr = new Object[1];
        objArr[0] = baseRequest != null ? Integer.valueOf(baseRequest.length) : null;
        m2.j("MicroMsg.WXPLiteAppNetworkService", "getBaseRequest result size: %d", objArr);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(baseRequest);
        o.f(byteBufferWrap, "wrap(...)");
        getCallback().a(byteBufferWrap, false, false);
    }

    @ic.b(uiThread = true)
    public final void getBiometricSupport(JSONObject option) throws JSONException {
        o.g(option, "option");
        Context context = a3.f181960a;
        boolean zM = dd5.a.m(context, 2);
        boolean zM2 = dd5.a.m(context, 1);
        m2.j(TAG, "isSupportFaceId=" + zM + ", isSupportFingerprint=" + zM2, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isSupportFaceId", zM);
        jSONObject.put("isSupportFingerprint", zM2);
        getCallback().a(jSONObject, false, false);
    }

    @ic.b(uiThread = true)
    public final void getContactDisplayName(String userName) {
        o.g(userName, "userName");
        if (x8.K0(userName)) {
            getCallback().a("", false, false);
            return;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(userName, true);
        if (d3VarN == null) {
            getCallback().a("", false, false);
        } else {
            getCallback().a(d3VarN.l2(), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void getContactInfoList(JSONArray userNames) {
        o.g(userNames, "userNames");
        if (userNames.length() == 0) {
            m2.e(TAG, "invalid params, userNames empty", null);
            ic.d callback = getCallback();
            if (callback != null) {
                callback.a(kc.d.f288290a.e(null, "invalid params"), false, false);
                return;
            }
            return;
        }
        m2.j(TAG, "getContactInfoList userNames: " + userNames, null);
        h2 h2Var = h2.f293122d;
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new C00821(userNames, this, null), 2, null);
    }

    @ic.b(uiThread = true)
    public final void getCrtNo() {
        String crtNo = getCrtService().getCrtNo();
        if (crtNo == null) {
            crtNo = "";
        }
        m2.j(TAG, "getCrtNo length: %d", Integer.valueOf(crtNo.length()));
        getCallback().a(crtNo, false, false);
    }

    @ic.b(uiThread = true)
    public final void getDeviceId() throws JSONException {
        try {
            byte[] bytes = w0.k().getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(bytes);
            if (gVarB.f181696a.length >= 17) {
                gVarB.f(17);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errCode", 0);
            jSONObject.put("errMsg", "ok");
            jSONObject.put("deviceId", gVarB.i());
            getCallback().a(jSONObject, false, false);
        } catch (Exception e16) {
            m2.e(TAG, "getDeviceId error: ", e16);
            ic.d callback = getCallback();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errCode", -1);
            jSONObject2.put("errMsg", "getDeviceId error: " + e16.getMessage());
            callback.a(jSONObject2, false, true);
        }
    }

    @ic.b(uiThread = true)
    public final void getDeviceInfoForYuanBaoAd() throws JSONException {
        String deviceInfoForYuanBaoAd = getPlatformUtil().getDeviceInfoForYuanBaoAd();
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("result", deviceInfoForYuanBaoAd);
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(jSONObject, "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void getEncryptInfo(JSONObject params) throws JSONException {
        o.g(params, "params");
        boolean zOptBoolean = params.optBoolean("bReportLocation", false);
        boolean zOptBoolean2 = params.optBoolean("bReportSSid", false);
        boolean zOptBoolean3 = params.optBoolean("bReportCellInfo", false);
        boolean zOptBoolean4 = params.optBoolean("needEncryptKey", false);
        r1 r1VarB = rf4.g0.b();
        JSONObject jSONObject = new JSONObject();
        if (r1VarB != null) {
            if (zOptBoolean || zOptBoolean2) {
                String str = r1VarB.f408634n;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("encryptUserinfo", str);
                m2.j(TAG, "getEncryptInfo encryptUserinfo: ".concat(str), null);
            }
            if (zOptBoolean3) {
                String str2 = r1VarB.f408636p;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put("encryptCellinfo", str2);
                m2.j(TAG, "getEncryptInfo encryptCellinfo: ".concat(str2), null);
            }
            if (zOptBoolean4) {
                String str3 = r1VarB.f408635o;
                String str4 = str3 != null ? str3 : "";
                jSONObject.put("encryptKey", str4);
                m2.j(TAG, "getEncryptInfo encryptKey: ".concat(str4), null);
            }
        } else {
            m2.s(TAG, "getEncryptInfo: actionLocation is null", null);
        }
        getCallback().a(jSONObject, false, false);
    }

    @ic.b(uiThread = true)
    public final void getFingerprintHardware(JSONObject option) {
        o.g(option, "option");
        m2.j(TAG, "getFingerprintHardware fingerType=" + this.fingerprintImp.getFingerType() + ", fingerPosition=" + this.fingerprintImp.getFingerPosition(), null);
        ((t0) t0.f344539d).g(new Runnable() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService.getFingerprintHardware.1
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                m2.j(WeixinPayService.TAG, "sync execute get fingerprintType, fingerType=[" + WeixinPayService.this.fingerprintImp.getFingerType() + ']', null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fingerprintType", WeixinPayService.this.fingerprintImp.getFingerType() == FingerType.INSIDEFINGER ? "underScreen" : "normal");
                KPoint origin = WeixinPayService.this.fingerprintImp.getFingerPosition().getOrigin();
                KSize size = WeixinPayService.this.fingerprintImp.getFingerPosition().getSize();
                jSONObject.put("fingerprintHardwarePosition", new JSONArray(new float[]{origin.getX(), origin.getY(), size.getWidth(), size.getHeight()}));
                WeixinPayService.this.getCallback().a(jSONObject, false, false);
            }
        });
    }

    @ic.b(uiThread = true)
    public final void getFontLevel() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", getPlatformUtil().getFontLevel());
        m2.j(TAG, "[getFontLevel] ret is :%s", jSONObject.toString());
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(jSONObject, "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void getItem(JSONObject option) throws JSONException {
        o.g(option, "option");
        if (Build.VERSION.SDK_INT < 28) {
            getCallback().a(kc.d.f288290a.d(-1010, null), false, true);
            return;
        }
        try {
            String string = option.getString("key");
            r4 r4VarH = r4.H(getMmkvId());
            if (!r4VarH.f(string)) {
                getCallback().a(kc.d.f288290a.d(0, b1.d(new oh5.l("value", null))), false, false);
                return;
            }
            String orGenerateEncryptKey = getOrGenerateEncryptKey(true);
            if (orGenerateEncryptKey == null) {
                m2.e(TAG, "getItem error: The KeyId is not exist", null);
                getCallback().a(kc.d.f288290a.d(-1007, null), false, false);
                return;
            }
            String strT = r4VarH.t(string, null);
            byte[] bArrDecode = strT != null ? Base64.decode(strT, 2) : null;
            String str = bArrDecode != null ? new String(pc.e.f326511a.b(orGenerateEncryptKey, bArrDecode), wk5.c.f393260a) : null;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errCode", 0);
            jSONObject.put("errMsg", "ok");
            jSONObject.put("value", str);
            getCallback().a(jSONObject, false, false);
        } catch (AEADBadTagException e16) {
            String message = e16.getMessage();
            if (message == null) {
                Throwable cause = e16.getCause();
                message = cause != null ? cause.getMessage() : null;
            }
            m2.n(TAG, e16, "getItem error: %s", message);
            getCallback().a(kc.d.f288290a.d(-1008, null), false, true);
        } catch (pc.a e17) {
            m2.n(TAG, e17, "getItem error: %s", e17.getMessage());
            getCallback().a(kc.d.f288290a.d(-1009, null), false, true);
        } catch (Exception e18) {
            m2.n(TAG, e18, "getItem error: %s", e18.getMessage());
            ic.d callback = getCallback();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errCode", -1);
            jSONObject2.put("errMsg", "getItem error: " + e18.getMessage());
            callback.a(jSONObject2, false, true);
        }
    }

    @ic.b(uiThread = true)
    public final void getKeyguardStatus(JSONObject option) throws JSONException {
        o.g(option, "option");
        m2.j(TAG, "getKeyguardStatus, data=", option.toString());
        try {
            Object systemService = a3.f181960a.getSystemService("keyguard");
            o.e(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
            KeyguardManager keyguardManager = (KeyguardManager) systemService;
            boolean zIsKeyguardLocked = keyguardManager.isKeyguardLocked();
            boolean zIsDeviceSecure = keyguardManager.isDeviceSecure();
            boolean zIsDeviceLocked = keyguardManager.isDeviceLocked();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isKeyguardLocked", zIsKeyguardLocked);
            jSONObject.put("isDeviceSecure", zIsDeviceSecure);
            jSONObject.put("isDeviceLocked", zIsDeviceLocked);
            getCallback().a(jSONObject, false, false);
        } catch (Exception e16) {
            m2.e(TAG, "getKeyguardStatus error, error=", e16);
            ic.d callback = getCallback();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("msg", "getKeyguardStatus error");
            callback.a(jSONObject2, false, true);
        }
    }

    @ic.b(uiThread = true)
    public final void getKvAllKeys() throws JSONException {
        try {
            String[] strArrB = r4.H(getMmkvId()).b();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errCode", 0);
            jSONObject.put("errMsg", "ok");
            jSONObject.put("allKeys", new JSONArray(strArrB));
            getCallback().a(jSONObject, false, false);
        } catch (Exception e16) {
            m2.e(TAG, "getKvAllKeys error: ", e16);
            ic.d callback = getCallback();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errCode", -1);
            jSONObject2.put("errMsg", "getKvAllKeys error: " + e16.getMessage());
            callback.a(jSONObject2, false, true);
        }
    }

    @ic.b(returnType = WXPLiteAppPayNetworkInfo.class, uiThread = true)
    public final void getNativeNetworkInfo() {
        getCallback().a(WXPLiteAppPayNetworkInfo.INSTANCE.make(), false, false);
    }

    @ic.b(uiThread = true)
    public final void getNewYearPagPath(JSONObject option) throws JSONException {
        boolean z16;
        o.g(option, "option");
        m2.j(TAG, "getNewYearPagPath", null);
        C00841 c00841 = new C00841();
        m2.j("MicroMsg.WeixinPayService.WalletManagerBridgeImpl", "getNewYearPagPath option: %s", option);
        try {
            z16 = true;
            if (!option.has("pagName")) {
                z16 = false;
            }
        } catch (Exception e16) {
            m2.m("safeGetString", "", e16);
        }
        String string = z16 ? option.getString("pagName") : null;
        if (x8.K0(string)) {
            m2.e("MicroMsg.WeixinPayService.WalletManagerBridgeImpl", "param is null", null);
            c00841.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
            return;
        }
        String strD = com.tencent.mm.plugin.luckymoney.model.r4.d(string, "");
        JSONObject jSONObject = new JSONObject();
        if (x8.K0(strD)) {
            jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, strD);
            c00841.invoke(kc.d.f288290a.h(jSONObject, ""), Boolean.FALSE);
            return;
        }
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, "");
        c00841.invoke(kc.d.f288290a.e(jSONObject, string + " not exits"), Boolean.FALSE);
    }

    @ic.b(uiThread = true)
    public final void getSecurityFlag() throws JSONException {
        qb0.e0 e0Var = (qb0.e0) n0.c(qb0.e0.class);
        JSONObject jSONObject = new JSONObject();
        l3 l3Var = (l3) e0Var;
        jSONObject.putOpt("vpn", Boolean.valueOf(l3Var.da()));
        jSONObject.putOpt("voip", Boolean.valueOf(l3Var.fa()));
        getCallback().a(jSONObject, false, false);
    }

    @ic.b(uiThread = true)
    public final void getSize() throws JSONException {
        try {
            r4 r4VarH = r4.H(getMmkvId());
            long jT = r4VarH.T();
            long jA = r4VarH.a();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errCode", 0);
            jSONObject.put("errMsg", "ok");
            jSONObject.put("totalSize", jT);
            jSONObject.put("actualSize", jA);
            getCallback().a(jSONObject, false, false);
        } catch (Exception e16) {
            m2.e(TAG, "getSize error: ", e16);
            ic.d callback = getCallback();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errCode", -1);
            jSONObject2.put("errMsg", "getSize error: " + e16.getMessage());
            callback.a(jSONObject2, false, true);
        }
    }

    @ic.b(uiThread = true)
    public final void getSoterCpuId() throws JSONException {
        try {
            String strSoterCpuId = getDeviceService().soterCpuId();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("soterCpuId", strSoterCpuId);
            getCallback().a(kc.c.i(kc.d.f288290a, jSONObject, null, 2, null), false, false);
        } catch (Exception unused) {
            getCallback().a(kc.c.f(kc.d.f288290a, null, null, 3, null), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void getSoterUid() throws JSONException {
        try {
            String strSoterUid = getDeviceService().soterUid();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("soterUid", strSoterUid);
            getCallback().a(kc.c.i(kc.d.f288290a, jSONObject, null, 2, null), false, false);
        } catch (Exception unused) {
            getCallback().a(kc.c.f(kc.d.f288290a, null, null, 3, null), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void getStrangerContactInfo(String userName) {
        o.g(userName, "userName");
        if (!x8.K0(userName)) {
            m2.j(TAG, "getStrangerContactInfo userName: ".concat(userName), null);
            h2 h2Var = h2.f293122d;
            o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new C00851(userName, this, null), 2, null);
            return;
        }
        m2.e(TAG, "invalid params, userName empty", null);
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.e(null, "invalid params"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void getYuanBaoInstalledState() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", getPlatformUtil().getYuanBaoInstalledState());
        m2.j(TAG, "[getYuanBaoInstalledState] ret is :%s", jSONObject.toString());
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(jSONObject, "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void getYuanBaoIsForOldUser() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", getPlatformUtil().getYuanBaoIsForOldUser());
        m2.j(TAG, "[getYuanBaoIsForOldUser] ret is :%s", jSONObject.toString());
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(jSONObject, "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void gotoExternApp(JSONObject params, ByteBuffer byteBuffer) {
        o.g(params, "params");
        String strOptString = params.optString("appId");
        int iOptInt = params.optInt("errcode");
        String strOptString2 = params.optString("returnKey");
        String strOptString3 = params.optString("universalLink");
        String strOptString4 = params.optString("contextID");
        int iOptInt2 = params.optInt("needToken");
        int iOptInt3 = params.optInt("needShowPage");
        PlatformUIRouterImpl platformUIRouterImpl = new PlatformUIRouterImpl();
        if (byteBuffer != null) {
            platformUIRouterImpl.gotoExternApp(strOptString, iOptInt, strOptString2, strOptString3, strOptString4, iOptInt2, iOptInt3, byteBuffer.array());
        } else {
            platformUIRouterImpl.gotoExternApp(strOptString, iOptInt, strOptString2, strOptString3, strOptString4, iOptInt2, iOptInt3, new byte[0]);
        }
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(new JSONObject(), "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void handleAdFeedbackCloseWithAid(String str) {
        m2.j(TAG, "[handleAdFeedbackCloseWithAid] aid is :%s", str);
        getPlatformUtil().handleAdFeedbackCloseWithAid(str);
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(new JSONObject(), "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void handleAdOpenWithAid(String str) {
        m2.j(TAG, "[handleAdOpenWithAid] aid is :%s", str);
        getPlatformUtil().handleAdOpenWithAid(str);
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(new JSONObject(), "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void hasCrt() {
        boolean zHasCrt = getCrtService().hasCrt();
        m2.j(TAG, "hasCrt: %b", Boolean.valueOf(zHasCrt));
        getCallback().a(Boolean.valueOf(zHasCrt), false, false);
    }

    @ic.b(uiThread = true)
    public final void installDigitalCert(JSONObject params) {
        o.g(params, "params");
        m2.j(TAG, "installDigitalCert params: " + params, null);
        int iOptInt = params.optInt("type");
        int iOptInt2 = params.optInt("idType");
        String strOptString = params.optString("idNo");
        String strOptString2 = params.optString("reqKey");
        String strOptString3 = params.optString("verifyCode");
        String strOptString4 = params.optString("token");
        String strOptString5 = params.optString("creTail");
        int iOptInt3 = params.optInt("certEncryptType");
        if (iOptInt == 0) {
            ic.d callback = getCallback();
            if (callback != null) {
                callback.a(kc.d.f288290a.e(null, "invalid param: type"), false, false);
                return;
            }
            return;
        }
        getCrtService().startGenDigitalCrtImpl(new KGenDigitalCrtReq(iOptInt, iOptInt2, strOptString, strOptString2, strOptString3, strOptString4, strOptString5, iOptInt3), new VoidCallback() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$installDigitalCert$successCallback$1
            @Override // com.tencent.kinda.gen.VoidCallback
            public void call() {
                m2.j("MicroMsg.WeixinPayService", "installDigitalCert success", null);
                ic.d callback2 = this.this$0.getCallback();
                if (callback2 != null) {
                    callback2.a(kc.d.f288290a.h(null, "ok"), false, false);
                }
            }
        }, new VoidStringCallback() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$installDigitalCert$failCallback$1
            @Override // com.tencent.kinda.gen.VoidStringCallback
            public void call(String str) {
                m2.e("MicroMsg.WeixinPayService", "installDigitalCert fail: " + str, null);
                ic.d callback2 = this.this$0.getCallback();
                if (callback2 != null) {
                    callback2.a(kc.d.f288290a.e(null, str), false, false);
                }
            }
        });
    }

    @ic.b(uiThread = true)
    public final void isBioPayTypeEnabled(int i16) {
        m2.j(TAG, "isBioPayTypeEnabled type=" + i16, null);
        try {
            getCallback().a(Boolean.valueOf(new KPaySettingsServiceImpl().isBioPayTypeEnabled(i16 != 1 ? i16 != 2 ? KBioPayType.NONE : KBioPayType.FACEID : KBioPayType.TOUCHID)), false, false);
        } catch (Exception e16) {
            m2.e(TAG, "isBioPayTypeEnabled error: " + e16.getMessage(), null);
            getCallback().a(Boolean.FALSE, false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void isBiometricNeedChangeAuthKey() throws JSONException {
        try {
            boolean zIsNeedChangeAuthKey = this.fingerprintImp.isNeedChangeAuthKey();
            m2.j(TAG, "isNeedChangeAuthKey " + zIsNeedChangeAuthKey, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isNeedChangeAuthKey", zIsNeedChangeAuthKey);
            getCallback().a(kc.c.i(kc.d.f288290a, jSONObject, null, 2, null), false, false);
        } catch (Exception unused) {
            getCallback().a(kc.c.f(kc.d.f288290a, null, null, 3, null), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void isDcepAppInstalled() throws JSONException {
        boolean zIsDcepAppInstalled = new KindaThirdPayService().isDcepAppInstalled();
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("result", Boolean.valueOf(zIsDcepAppInstalled));
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(jSONObject, "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void isDeviceOpenBiometricVerification() throws JSONException {
        boolean zIsDeviceOpenBiometricVerification = getDeviceService().isDeviceOpenBiometricVerification();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", zIsDeviceOpenBiometricVerification);
        getCallback().a(kc.c.i(kc.d.f288290a, jSONObject, null, 2, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void isDeviceSupportFaceId() throws JSONException {
        boolean zIsDeviceSupportFaceId = getDeviceService().isDeviceSupportFaceId();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", zIsDeviceSupportFaceId);
        getCallback().a(kc.c.i(kc.d.f288290a, jSONObject, null, 2, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void isDeviceSupportFaceIdAndReg() throws JSONException {
        fq2.a aVar = (fq2.a) j1.s(fq2.a.class);
        boolean z16 = aVar.i6() && !aVar.u() && aVar.l0();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", z16);
        getCallback().a(kc.c.i(kc.d.f288290a, jSONObject, null, 2, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void isDeviceSupportTouchId() throws JSONException {
        boolean zIsDeviceSupportTouchId = getDeviceService().isDeviceSupportTouchId();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", zIsDeviceSupportTouchId);
        getCallback().a(kc.c.i(kc.d.f288290a, jSONObject, null, 2, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void isDeviceSupportTouchIdAndReg() throws JSONException {
        fq2.a aVar = (fq2.a) j1.s(fq2.a.class);
        boolean z16 = aVar.H6() && !aVar.w2() && aVar.r9();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", z16);
        getCallback().a(kc.c.i(kc.d.f288290a, jSONObject, null, 2, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void isHKWallet(JSONObject option) throws JSONException {
        o.g(option, "option");
        try {
            ((s3) ((qb0.g0) n0.c(qb0.g0.class))).getClass();
            boolean zS = z4.s();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHKWallet", zS);
            getCallback().a(jSONObject, false, false);
        } catch (Exception e16) {
            m2.e(TAG, "isHKWallet error, error=%s", e16);
            ic.d callback = getCallback();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errCode", -1);
            jSONObject2.put("errMsg", "invoke isHKWallet failed");
            callback.a(jSONObject2, false, true);
        }
    }

    @ic.b(uiThread = true)
    public final void isLocationAuthorized() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", getPlatformUtil().isLocationAuthorized());
        m2.j(TAG, "[isLocationAuthorized] ret is :%s", jSONObject.toString());
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(jSONObject, "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void isRoot() throws JSONException {
        boolean zIsRoot = getDeviceService().isRoot();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", zIsRoot);
        getCallback().a(kc.c.i(kc.d.f288290a, jSONObject, null, 2, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void isSupportApplePay() throws JSONException {
        boolean zIsSupportApplePay = new KindaThirdPayService().isSupportApplePay();
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("result", Boolean.valueOf(zIsSupportApplePay));
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(jSONObject, "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void isSupportNFC() throws JSONException {
        boolean zIsSupportNFC = new KindaThirdPayService().isSupportNFC();
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("result", Boolean.valueOf(zIsSupportNFC));
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(jSONObject, "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void isYunShanFuAppInstalled() throws JSONException {
        boolean z16;
        if (new KindaThirdPayService().isYunShanFuAppInstalled()) {
            z16 = true;
        } else {
            this.yunShanFuPayService.getClass();
            String str = z.f182616a;
            z16 = false;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("result", Boolean.valueOf(z16));
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(jSONObject, "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void jointpayGotoExternApp(JSONObject params, ByteBuffer byteBuffer) {
        o.g(params, "params");
        String strOptString = params.optString("appId");
        int iOptInt = params.optInt("errcode");
        String strOptString2 = params.optString("returnKey");
        String strOptString3 = params.optString("universalLink");
        String strOptString4 = params.optString("contextID");
        int iOptInt2 = params.optInt("needToken");
        int iOptInt3 = params.optInt("needShowPage");
        PlatformUIRouterImpl platformUIRouterImpl = new PlatformUIRouterImpl();
        if (byteBuffer != null) {
            platformUIRouterImpl.jointpayGotoExternApp(strOptString, iOptInt, strOptString2, strOptString3, strOptString4, iOptInt2, iOptInt3, byteBuffer.array());
        } else {
            platformUIRouterImpl.jointpayGotoExternApp(strOptString, iOptInt, strOptString2, strOptString3, strOptString4, iOptInt2, iOptInt3, new byte[0]);
        }
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(new JSONObject(), "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void jumpRedPacketEnvelopePreview(JSONObject dict) throws JSONException {
        o.g(dict, "dict");
        String string = dict.getString("url");
        if (string == null) {
            string = "";
        }
        m2.j(TAG, "[jumpRedPacketEnvelopePreview] url: ".concat(string), null);
        if (string.length() == 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("msg", "fail: no url");
            getCallback().a(jSONObject, false, false);
            return;
        }
        ((com.tencent.mm.feature.wxpay.j) ((n) n0.c(n.class))).getClass();
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) n0.c(qm4.f.class))).getClass();
        p3.b();
        p3.d();
        ((HashMap) i13.g.f266207c).clear();
        Intent intent = new Intent();
        intent.putExtra("Chat_User", "1@fackuser");
        intent.putExtra("finish_direct", true);
        HashMap map = new HashMap();
        map.put("key_red_packet_preview_url", string);
        map.put("key_red_packet_preview_scene", "0");
        intent.putExtra("key_red_packet_preview_extraInfo", map);
        Activity topActivity = KindaContext.getTopActivity();
        if (topActivity == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("msg", "fail: context error");
            getCallback().a(jSONObject2, false, false);
        } else {
            oq4.l.u(topActivity, ".ui.chatting.ChattingUI", intent, null);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("msg", "ok");
            getCallback().a(jSONObject3, false, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    @ic.b(uiThread = true)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void jumpRemind(org.json.JSONObject r10) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.framework.dynamic_module.WeixinPayService.jumpRemind(org.json.JSONObject):void");
    }

    @ic.b(uiThread = true)
    public final void liteAppAddCertificateCallback(JSONObject dict) {
        o.g(dict, "dict");
        boolean z16 = true;
        try {
        } catch (Exception e16) {
            m2.m("safeGetInt", "", e16);
        }
        int i16 = dict.has("result") ? dict.getInt("result") : 0;
        m2.j(TAG, "[liteappAddCertificateCallback] callback from liteapp, result: " + i16, null);
        if (i16 == 1) {
            m2.j(TAG, "[liteappAddCertificateCallback] notify addPayCardUseCase", null);
            try {
                if (!dict.has("cre_type")) {
                    z16 = false;
                }
            } catch (Exception e17) {
                m2.m("safeGetInt", "", e17);
            }
            int i17 = z16 ? dict.getInt("cre_type") : 0;
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putString("notifyType", "liteAppAddCertificateCallback");
            iTransmitKvDataCreate.putInt("cre_type", i17);
            ((mq4.p) n0.c(mq4.p.class)).notifyAllUseCase(iTransmitKvDataCreate);
        } else {
            m2.e(TAG, "[liteappAddCertificateCallback] callback fail", null);
        }
        getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void liteappAddPayCardDelegate(JSONObject dict) {
        o.g(dict, "dict");
        m2.j(TAG, "[liteappAddPayCardDelegate] dict: JSONObject is :%s", dict.toString());
        kc.i[] iVarArr = kc.i.f288299d;
        boolean z16 = true;
        try {
        } catch (Exception e16) {
            m2.m("safeGetInt", "", e16);
        }
        int i16 = dict.has("addPayCardEvent") ? dict.getInt("addPayCardEvent") : 0;
        m2.j("MicroMsg.WeixinPayService.LiteAppAddPayCardDelegateImpl", "[liteappAddPayCardDelegate] liteapp callback addPayCardEvent: " + i16, null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("notifyType", "LiteAppAddPayCardDelegate");
        kc.i[] iVarArr2 = kc.i.f288299d;
        if (i16 == 1) {
            try {
            } catch (Exception e17) {
                m2.m("safeGetString", "", e17);
            }
            String string = dict.has("bindSerial") ? dict.getString("bindSerial") : null;
            if (string == null) {
                string = "";
            }
            try {
            } catch (Exception e18) {
                m2.m("safeGetString", "", e18);
            }
            String string2 = dict.has("bankType") ? dict.getString("bankType") : null;
            if (string2 == null) {
                string2 = "";
            }
            try {
                if (!dict.has("pwd")) {
                    z16 = false;
                }
            } catch (Exception e19) {
                m2.m("safeGetString", "", e19);
            }
            String string3 = z16 ? dict.getString("pwd") : null;
            String str = string3 != null ? string3 : "";
            m2.j("MicroMsg.WeixinPayService.LiteAppAddPayCardDelegateImpl", "[liteappAddPayCardDelegate] bindSerial: " + string + ", bankType: " + string2 + ", pwd: " + str, null);
            iTransmitKvDataCreate.putString("addPayCardEvent", "AddPayCardUseCaseDidSuccess");
            iTransmitKvDataCreate.putString("bind_serial", string);
            iTransmitKvDataCreate.putString("bank_type", string2);
            iTransmitKvDataCreate.putString("pwd", str);
        } else if (i16 == 2) {
            iTransmitKvDataCreate.putString("addPayCardEvent", "AddPayCardUseCaseDidCancel");
        } else if (i16 == 3) {
            iTransmitKvDataCreate.putString("addPayCardEvent", "AddPayCardUseCaseAfterRename");
        } else if (i16 == 4) {
            iTransmitKvDataCreate.putString("addPayCardEvent", "AddPayCardUseCaseResetPwd");
        } else {
            m2.e("MicroMsg.WeixinPayService.LiteAppAddPayCardDelegateImpl", "[liteappAddPayCardDelegate] liteapp callback unknown event", null);
        }
        ((mq4.p) n0.c(mq4.p.class)).notifyAllUseCase(iTransmitKvDataCreate);
    }

    @ic.b(uiThread = true)
    public final void luckyMoneyPickEnvelope(JSONObject dict) throws JSONException {
        o.g(dict, "dict");
        lc.a aVar = new lc.a() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$luckyMoneyPickEnvelope$luckyMoneyPickEnvelopeServiceCallback$1
            @Override // lc.a
            public void onCall(JSONObject result) {
                o.g(result, "result");
                this.this$0.getCallback().a(result, false, false);
            }
        };
        lc.d luckyMoneyPickEnvelopeService = getLuckyMoneyPickEnvelopeService();
        luckyMoneyPickEnvelopeService.getClass();
        String string = dict.getString("sessionId");
        if (string == null) {
            string = "";
        }
        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
        boolean zF = ke0.a.g().f(y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_STRING_SYNC, y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_HOME_STRING_SYNC);
        Object objM = j1.u().d().m(y2.USERINFO_LUCKY_MONEY_ENVELOPE_HAS_SOURCE_INT_SYNC, 0);
        o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objM).intValue();
        boolean z16 = iIntValue > 0;
        Intent intent = new Intent(KindaContext.get(), (Class<?>) LuckyMoneyPickEnvelopeUI.class);
        intent.putExtra("key_session_id", string);
        intent.putExtra("key_has_source", iIntValue);
        intent.putExtra("key_has_reddot", zF);
        intent.putExtra("key_has_resp", z16);
        JSONObject jSONObject = new JSONObject();
        ComponentCallbacks2 topActivity = KindaContext.getTopActivity();
        if (!(topActivity instanceof i40.z)) {
            m2.e("MicroMsg.WXPLiteAppLuckyMoneyPickEnvelopeService", "topActivity is not ILiteAppFeatureService.ISetOnActivityResult", null);
            jSONObject.put("status", lc.b.f297394f);
            jSONObject.put("msg", "topActivity is not ILiteAppFeatureService.ISetOnActivityResult");
            aVar.onCall(jSONObject);
            return;
        }
        ((i40.z) topActivity).U2(new lc.c(luckyMoneyPickEnvelopeService, aVar));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(5);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(topActivity, arrayList.toArray(), "com/tencent/liteapp/framework/dynamic_module/lucky_money/WXPLiteAppLuckyMoneyPickEnvelopeService", "pickEnvelope", "(Lorg/json/JSONObject;Lcom/tencent/liteapp/framework/dynamic_module/lucky_money/IWXPLiteAppLuckyMoneyPickEnvelopeServiceCallback;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    @ic.b(uiThread = true)
    public final void nativeRoute(JSONObject option) throws JSONException {
        o.g(option, "option");
        m2.j(TAG, "nativeRoute", null);
        long j16 = getCallback().f269224a;
        C00861 c00861 = new C00861();
        m2.j("MicroMsg.WeixinPayService.NativeRouteImpl", "nativeRoute option: %s", option);
        boolean z16 = true;
        try {
        } catch (Exception e16) {
            m2.m("safeGetString", "", e16);
        }
        String string = option.has("route_info") ? option.getString("route_info") : null;
        if (string == null || string.length() == 0) {
            m2.e("MicroMsg.WeixinPayService.NativeRouteImpl", "routeInfo is null", null);
            c00861.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
            return;
        }
        try {
        } catch (Exception e17) {
            m2.m("safeGetBoolean", "", e17);
        }
        boolean z17 = option.has("redirect") ? option.getBoolean("redirect") : false;
        if (option.has("animated")) {
            try {
                if (!option.has("animated")) {
                    z16 = false;
                }
                if (z16) {
                    option.getBoolean("animated");
                }
            } catch (Exception e18) {
                m2.m("safeGetBoolean", "", e18);
            }
        }
        if (z17) {
            Intent intent = new Intent();
            JSONObject jSONObjectOptJSONObject = option.has(WxaLiteAppInfo.KEY_EXTRA_DATA) ? option.optJSONObject(WxaLiteAppInfo.KEY_EXTRA_DATA) : null;
            if (jSONObjectOptJSONObject != null) {
                intent.putExtra(WxaLiteAppInfo.KEY_EXTRA_DATA, jSONObjectOptJSONObject.toString());
            }
            LiteAppCenter.closeWindow(j16, intent);
        }
        byte[] bArrDecode = Base64.decode(string, 0);
        o.f(bArrDecode, "decode(...)");
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putBinary("route_info", bArrDecode);
        KindaApp.appKinda().startUseCase("commonRoute", iTransmitKvDataCreate, kc.k.f288301a);
        c00861.invoke(kc.c.i(kc.d.f288290a, new JSONObject(), null, 2, null), Boolean.FALSE);
    }

    @ic.b(uiThread = true)
    public final void notifyKinda(JSONObject dict) throws JSONException {
        o.g(dict, "dict");
        m2.j(TAG, "notifyKinda dict: JSONObject is :%s", dict.toString());
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        kc.c cVar = kc.d.f288290a;
        o.d(iTransmitKvDataCreate);
        cVar.b(dict, iTransmitKvDataCreate);
        iTransmitKvDataCreate.putBool("isFromLiteApp", true);
        m2.j(TAG, "kvData:%s", iTransmitKvDataCreate.toString());
        ((mq4.p) n0.c(mq4.p.class)).notifyAllUseCase(iTransmitKvDataCreate);
        getCallback().a(kc.c.i(cVar, null, null, 3, null), false, false);
    }

    @ic.b(uiThread = false)
    public final void notifyRealNameCancel() throws JSONException {
        ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService.notifyRealNameCancel.1
            @Override // java.lang.Runnable
            public final void run() {
                WeixinPayService.this.getRealnameService().getClass();
                m2.j("MicroMsg.WXPLiteAppRealnameService", "notify realname cancel", null);
                WalletRealNameResultNotifyEvent walletRealNameResultNotifyEvent = new WalletRealNameResultNotifyEvent();
                walletRealNameResultNotifyEvent.f52314g.f214693a = 0;
                walletRealNameResultNotifyEvent.e();
                ((mq4.p) n0.c(mq4.p.class)).notifyRealnameCancel();
            }
        });
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("result", "1");
        getCallback().a(jSONObject, false, false);
    }

    @ic.b(uiThread = false)
    public final void notifyRealNameResult(final JSONObject dict) throws JSONException {
        o.g(dict, "dict");
        ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService.notifyRealNameResult.1
            @Override // java.lang.Runnable
            public final void run() {
                e realnameService = WeixinPayService.this.getRealnameService();
                JSONObject resultInfo = dict;
                realnameService.getClass();
                o.g(resultInfo, "resultInfo");
                m2.j("MicroMsg.WXPLiteAppRealnameService", "notify realname result", null);
                WalletRealNameResultNotifyEvent walletRealNameResultNotifyEvent = new WalletRealNameResultNotifyEvent();
                int iOptInt = resultInfo.optInt("result");
                z10 z10Var = walletRealNameResultNotifyEvent.f52314g;
                if (iOptInt == 1) {
                    z10Var.f214693a = -1;
                } else {
                    z10Var.f214693a = 1;
                }
                walletRealNameResultNotifyEvent.e();
                ((mq4.p) n0.c(mq4.p.class)).notifyRealnameEnd();
            }
        });
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("result", "1");
        getCallback().a(jSONObject, false, false);
    }

    @ic.b(uiThread = true)
    public final void openBiometricVerify(JSONObject dict) throws JSONException {
        o.g(dict, "dict");
        String strOptString = dict.optString("pwd");
        boolean zOptBoolean = dict.optBoolean("supportFaceAndTouch", false);
        int iOptInt = dict.optInt("selectType");
        SelectBioType selectBioType = iOptInt == 2 ? SelectBioType.FACEID : SelectBioType.TOUCHID;
        o.d(strOptString);
        if (strOptString.length() > 0) {
            new KindaOpenBiometricVerifyManagerImpl().openBiometricVerify(strOptString, zOptBoolean, selectBioType);
            getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bioType", iOptInt);
        jSONObject.put("appId", getCallback().f269225b);
        jc.a aVar = new jc.a() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$openBiometricVerify$callback$1
            @Override // jc.a
            public void onCall(JSONObject result) {
                o.g(result, "result");
                this.this$0.getCallback().a(result, false, false);
            }
        };
        jc.h biometricService = getBiometricService();
        biometricService.getClass();
        int i16 = jSONObject.getInt("bioType");
        String string = jSONObject.getString("appId");
        Bundle bundle = new Bundle();
        bundle.putInt("key_open_biometric_type", i16);
        bundle.putBoolean("key_show_succ_toast", false);
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        biometricService.f279067b = new jc.g(aVar, biometricService, i16, string);
        m2.j("MicroMsg.WXPLiteAppBiometricService", "startProcess, bioPayProcessCallback: " + biometricService.f279067b, null);
        com.tencent.mm.wallet_core.a.k(topOrUIPageFragmentActivity, FingerprintManagerProxy.FINGERPRINT_SERVICE, "FingerprintAuth", bundle, biometricService.f279067b);
    }

    @ic.b(uiThread = true)
    public final void openUrlScheme(String str) {
        new PlatformUIRouterImpl().openUrlScheme(str);
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(new JSONObject(), "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void openWCPayBioSetting(JSONObject option) throws JSONException {
        o.g(option, "option");
        m2.j(TAG, "start openWCPayBioSetting", null);
        option.put("url", "paySettingsUseCase");
        option.put("from_liteapp", 1);
        option.put("open_bio_pay_setting", 1);
        C00891 c00891 = new C00891();
        m2.j("MicroMsg.WeixinPayService.openBioSettingImpl", "start open bio setting usecase", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        kc.c cVar = kc.d.f288290a;
        o.d(iTransmitKvDataCreate);
        cVar.b(option, iTransmitKvDataCreate);
        ((mq4.p) n0.c(mq4.p.class)).startUseCase("paySettingsUseCase", iTransmitKvDataCreate, new kc.l(c00891));
    }

    @ic.b(uiThread = true)
    public final void playShakeMatch(JSONObject dict) {
        o.g(dict, "dict");
        boolean zOptBoolean = dict.optBoolean("isMatch", false);
        kc.q qVarA = kc.q.f288306c.a();
        ic.d callback = getCallback();
        o.f(callback, "getCallback(...)");
        qVarA.a(callback).playShakeMatch(zOptBoolean);
        getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void playShakeSound() {
        kc.q qVarA = kc.q.f288306c.a();
        ic.d callback = getCallback();
        o.f(callback, "getCallback(...)");
        qVarA.a(callback).playShakeSound();
        getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void playVibration() {
        getPlatformUtil().playVibration();
        getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ic.b(uiThread = true)
    public final void previewStateNewYearHb(JSONObject option) {
        String string;
        o.g(option, "option");
        m2.j(TAG, "previewStateNewYearHb", null);
        C00901 c00901 = new C00901();
        m2.j("MicroMsg.WeixinPayService.WalletManagerBridgeImpl", "previewStateNewYearHb option: %s", option);
        try {
        } catch (Exception e16) {
            m2.m("safeGetInt", "", e16);
        }
        long j16 = option.has("amount") ? option.getLong("amount") : 0L;
        try {
            string = option.has("wishing") ? option.getString("wishing") : null;
        } catch (Exception e17) {
            m2.m("safeGetString", "", e17);
            string = null;
        }
        try {
        } catch (Exception e18) {
            m2.m("safeGetString", "", e18);
        }
        String string2 = option.has("pagName") ? option.getString("pagName") : null;
        if (j16 <= 0 || x8.K0(string)) {
            m2.e("MicroMsg.WeixinPayService.WalletManagerBridgeImpl", "param is null", null);
            c00901.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
            return;
        }
        Activity topActivity = KindaContext.getTopActivity();
        if (!(topActivity instanceof i40.z)) {
            m2.e("MicroMsg.WeixinPayService.WalletManagerBridgeImpl", "topActivity !is ILiteAppFeatureService.ISetOnActivityResult", null);
            c00901.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
            return;
        }
        LuckyMoneyNewYearStateInfo luckyMoneyNewYearStateInfo = new LuckyMoneyNewYearStateInfo();
        luckyMoneyNewYearStateInfo.f167534h = j16;
        o.d(string);
        luckyMoneyNewYearStateInfo.f167535i = string;
        if (string2 != null) {
            luckyMoneyNewYearStateInfo.f167536m = string2;
        }
        kc.z zVar = new kc.z(c00901);
        m2.j("MicroMsg.WalletManager", "showStateNewYearHb context:%s", topActivity.toString());
        Intent intent = new Intent();
        intent.putExtra("key_lucky_money_detail", luckyMoneyNewYearStateInfo);
        if (topActivity instanceof MMActivity) {
            ((MMActivity) topActivity).mmSetOnActivityResultCallback(zVar);
        } else if (topActivity instanceof MMFragmentActivity) {
            ((MMFragmentActivity) topActivity).setMMOnFragmentActivityResult(new a0(zVar));
        } else if (topActivity instanceof i40.z) {
            ((i40.z) topActivity).U2(new mq4.b0(zVar));
        } else {
            m2.e("MicroMsg.WalletManager", "context is invalid", null);
        }
        oq4.l.o(topActivity, "luckymoney", ".ui.LuckyMoneyNewYearStateReceiveUI", intent, 101, false);
    }

    @ic.b(uiThread = true)
    public final void removeItem(JSONObject option) throws JSONException {
        o.g(option, "option");
        try {
            r4.H(getMmkvId()).R(option.getString("key"));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errCode", 0);
            jSONObject.put("errMsg", "ok");
            getCallback().a(jSONObject, false, false);
        } catch (Exception e16) {
            m2.e(TAG, "removeItem error: ", e16);
            ic.d callback = getCallback();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errCode", -1);
            jSONObject2.put("errMsg", "removeItem error: " + e16.getMessage());
            callback.a(jSONObject2, false, true);
        }
    }

    @ic.b(uiThread = true)
    public final void reportAdWithAidAndType(String str) {
        m2.j(TAG, "[reportAdWithAidAndType] aid is :%s", str);
        getPlatformUtil().reportAdWithAidAndType(str);
        ic.d callback = getCallback();
        if (callback != null) {
            callback.a(kc.d.f288290a.h(new JSONObject(), "ok"), false, false);
        }
    }

    @ic.b(uiThread = true)
    public final void reportCrossPlatformPay() throws JSONException {
        m2.j(TAG, "ReportCrossPlatformPayTask", null);
        KindaGlobalReporter kindaGlobalReporterCreateReporter = KindaGlobalReporter.createReporter();
        if (kindaGlobalReporterCreateReporter == null) {
            m2.e(TAG, "reporter is null", null);
            ic.d callback = getCallback();
            if (callback != null) {
                callback.a(kc.d.f288290a.e(null, "reporter is null"), false, false);
                return;
            }
            return;
        }
        String cppSessionId = kindaGlobalReporterCreateReporter.getCppSessionId();
        if (cppSessionId == null) {
            m2.e(TAG, "reporter.cppSessionId is null", null);
            ic.d callback2 = getCallback();
            if (callback2 != null) {
                callback2.a(kc.d.f288290a.e(null, "reporter.cppSessionId is null"), false, false);
                return;
            }
            return;
        }
        ((mq4.p) n0.c(mq4.p.class)).startListen(String.valueOf(getCallback().f269224a), new m() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService.reportCrossPlatformPay.1
            @Override // mq4.m
            public final void onSessionId(String str) throws JSONException {
                if (str == null) {
                    m2.e(WeixinPayService.TAG, "onSessionId is null", null);
                    return;
                }
                m2.j(WeixinPayService.TAG, "onSessionId: ".concat(str), null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("err_msg", "reportCrossPlatformPay:ok");
                jSONObject.putOpt("sessionId", str);
                ic.d callback3 = WeixinPayService.this.getCallback();
                if (callback3 != null) {
                    callback3.a(kc.d.f288290a.h(jSONObject, "ok"), true, false);
                }
            }
        });
        new LiteAppOnCloseListener() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService.reportCrossPlatformPay.2
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(LiteAppLifeCycleEvent event) {
                o.g(event, "event");
                si siVar = event.f51815g;
                if (siVar.f214096a != 3) {
                    return false;
                }
                Long l16 = siVar.f214099d;
                long j16 = WeixinPayService.this.getCallback().f269224a;
                if (l16 == null || l16.longValue() != j16) {
                    return false;
                }
                m2.j(WeixinPayService.TAG, "stopListen", null);
                ((mq4.p) n0.c(mq4.p.class)).stopListen(String.valueOf(WeixinPayService.this.getCallback().f269224a));
                dead();
                return false;
            }
        }.alive();
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("err_msg", "reportCrossPlatformPay:ok");
        jSONObject.putOpt("sessionId", cppSessionId);
        m2.j(TAG, "onSessionId: ".concat(cppSessionId), null);
        ic.d callback3 = getCallback();
        if (callback3 != null) {
            callback3.a(kc.d.f288290a.h(jSONObject, "ok"), true, false);
        }
    }

    @ic.b(uiThread = true)
    public final void reportSecurityEvent(JSONObject dict) {
        o.g(dict, "dict");
        HashMap map = new HashMap();
        Iterator<String> itKeys = dict.keys();
        o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            o.d(next);
            String strOptString = dict.optString(next);
            o.f(strOptString, "optString(...)");
            map.put(next, strOptString);
        }
        m2.j(TAG, "reportSecurityEvent value:%s", map.toString());
        KindaNotifyEvent kindaNotifyEvent = new KindaNotifyEvent();
        kindaNotifyEvent.f51806g.f213281a = map;
        kindaNotifyEvent.e();
        getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
    }

    @ic.b(returnType = WXPLiteAppNetworkResponse.class, uiThread = true)
    public final void request(JSONObject config, ByteBuffer data) {
        o.g(config, "config");
        o.g(data, "data");
        getNetworkService().a(config, data, new mc.a() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$request$callback$1
            @Override // mc.a
            public void onResp(WXPLiteAppNetworkResponse response) {
                o.g(response, "response");
                this.this$0.getCallback().a(response, false, false);
            }
        });
    }

    @ic.b(uiThread = true)
    public final void requestDismissKeyguard() {
        try {
            Object systemService = a3.f181960a.getSystemService("keyguard");
            o.e(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
            KeyguardManager keyguardManager = (KeyguardManager) systemService;
            if (Build.VERSION.SDK_INT < 26) {
                getCallback().a(kc.d.f288290a.e(null, "unsupport requestDismissKeyguard"), false, false);
                return;
            }
            Activity topActivity = KindaContext.getTopActivity();
            if (topActivity == null) {
                getCallback().a(kc.d.f288290a.e(null, "get context error"), false, false);
            } else {
                keyguardManager.requestDismissKeyguard(topActivity, new KeyguardManager.KeyguardDismissCallback() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService.requestDismissKeyguard.1
                    @Override // android.app.KeyguardManager.KeyguardDismissCallback
                    public void onDismissError() {
                        WeixinPayService.this.getCallback().a(kc.d.f288290a.e(null, "onDismissError"), true, false);
                    }

                    @Override // android.app.KeyguardManager.KeyguardDismissCallback
                    public void onDismissSucceeded() {
                        WeixinPayService.this.getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), true, false);
                    }
                });
            }
        } catch (Exception e16) {
            m2.e(TAG, "requestDismissKeyguard error: ", e16);
            getCallback().a(kc.d.f288290a.e(null, "requestDismissKeyguard failed"), false, true);
        }
    }

    @ic.b(uiThread = true)
    public final void setDelayNotifyCallBackImpl(JSONObject dict) {
        o.g(dict, "dict");
        int iOptInt = dict.optInt("delayMs", 3000);
        kc.q qVarA = kc.q.f288306c.a();
        ic.d callback = getCallback();
        o.f(callback, "getCallback(...)");
        qVarA.a(callback).setDelayNotifyCallBackImpl(new kc.b(callback), iOptInt);
    }

    @ic.b(uiThread = true)
    public final void setItem(JSONObject option) throws JSONException {
        o.g(option, "option");
        if (Build.VERSION.SDK_INT < 28) {
            getCallback().a(kc.d.f288290a.d(-1010, null), false, true);
            return;
        }
        try {
            String string = option.getString("key");
            String string2 = option.getString("value");
            String mmkvId = getMmkvId();
            String orGenerateEncryptKey$default = getOrGenerateEncryptKey$default(this, false, 1, null);
            pc.e eVar = pc.e.f326511a;
            o.d(orGenerateEncryptKey$default);
            o.d(string2);
            byte[] bytes = string2.getBytes(wk5.c.f393260a);
            o.f(bytes, "getBytes(...)");
            r4.H(mmkvId).A(string, Base64.encodeToString(eVar.c(orGenerateEncryptKey$default, bytes), 2));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errCode", 0);
            jSONObject.put("errMsg", "ok");
            getCallback().a(jSONObject, false, false);
        } catch (pc.a e16) {
            m2.n(TAG, e16, "setItem error: %s", e16.getMessage());
            getCallback().a(kc.d.f288290a.d(-1009, null), false, true);
        } catch (Exception e17) {
            m2.e(TAG, "setItem error: ", e17);
            ic.d callback = getCallback();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errCode", -1);
            jSONObject2.put("errMsg", "setItem error: " + e17.getMessage());
            callback.a(jSONObject2, false, true);
        }
    }

    @ic.b(uiThread = true)
    public final void setOnShakeCallBackImpl() {
        kc.q qVarA = kc.q.f288306c.a();
        ic.d callback = getCallback();
        o.f(callback, "getCallback(...)");
        qVarA.a(callback).setOnShakeCallBackImpl(new kc.o(callback));
    }

    @ic.b(uiThread = true)
    public final void setViewToSecure(JSONObject option) {
        Window window;
        Window window2;
        boolean z16;
        o.g(option, "option");
        m2.j(TAG, "setViewToSecure", null);
        try {
            z16 = true;
            if (!option.has("isSecure")) {
                z16 = false;
            }
        } catch (Exception e16) {
            m2.m("safeGetBoolean", "", e16);
        }
        boolean z17 = z16 ? option.getBoolean("isSecure") : false;
        m2.j("MicroMsg.WeixinPayService.PaySecureImpl", "setViewToSecure %s", Boolean.valueOf(z17));
        Activity topActivity = KindaContext.getTopActivity();
        if (z17) {
            if (topActivity != null && (window2 = topActivity.getWindow()) != null) {
                window2.addFlags(8192);
            }
        } else if (topActivity != null && (window = topActivity.getWindow()) != null) {
            window.clearFlags(8192);
        }
        getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void showPayLoading(boolean z16) {
        b.f27513a.a(z16);
    }

    @ic.b(uiThread = true)
    public final void startBankCardScan(JSONObject dict) {
        o.g(dict, "dict");
        nc.a aVar = new nc.a() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$startBankCardScan$scanCallback$1
            @Override // nc.a
            public void onScan(JSONObject result) {
                o.g(result, "result");
                this.this$0.getCallback().a(result, false, false);
            }
        };
        d bankCardOcrService = getBankCardOcrService();
        bankCardOcrService.getClass();
        String strOptString = dict.optString("trueName");
        if (x8.K0(strOptString)) {
            strOptString = "";
        }
        m2.j("MicroMsg.WXPLiteAppBankCardOcrService", "start scan", null);
        KindaScanWidgetImpl kindaScanWidgetImpl = bankCardOcrService.f309770a;
        kindaScanWidgetImpl.scan(strOptString);
        kindaScanWidgetImpl.setScanWidgetLiteAppCallback(new nc.c(aVar));
    }

    @ic.b(uiThread = true)
    public final void startCheck() {
        kc.q qVarA = kc.q.f288306c.a();
        ic.d callback = getCallback();
        o.f(callback, "getCallback(...)");
        qVarA.a(callback).startCheck();
        getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ic.b(uiThread = true)
    public final void startContactSelect(JSONObject option) throws JSONException {
        String string;
        o.g(option, "option");
        m2.j(TAG, "startContactSelect", null);
        C00931 c00931 = new C00931();
        m2.j("MicroMsg.WeixinPayService.ContactSelectImpl", "startContactSelect option: %s", option);
        int iG = 0;
        for (Map.Entry entry : c1.j(new oh5.l("blockBiz", 1), new oh5.l("blockSPUser", 2), new oh5.l("blockChatRoom", 4), new oh5.l("showFavorite", 16), new oh5.l("showRecent", 32), new oh5.l("multiSelect", 64), new oh5.l("showWechatSport", 128), new oh5.l("showCustom", 256), new oh5.l("showRecommend", 512), new oh5.l("showNonLimit", 1048576), new oh5.l("noSelectEnable", 4194304), new oh5.l("showGroupItem", 256), new oh5.l("showFaceChat", 512), new oh5.l("showGroupImport", 1024), new oh5.l("showBizItem", 2048), new oh5.l("showMultiGroupImport", Integer.valueOf(TPMediaCodecProfileLevel.HEVCHighTierLevel62)), new oh5.l("showMultiLabelImport", 67108864), new oh5.l("showSnsImport", 524288), new oh5.l("createChatRoomWhenMultiSelect", 4096), new oh5.l("nested", 8192), new oh5.l("selectReturn", 16384), new oh5.l("showProfile", 32768), new oh5.l("selectNeedConfirm", 65536), new oh5.l("selectLimitNum", 131072), new oh5.l("selectMinNum", 262144), new oh5.l("openImShowHeader", Integer.valueOf(TPMediaCodecProfileLevel.HEVCMainTierLevel62)), new oh5.l("selectMySelf", 268435456), new oh5.l("selectOnlyChat", 536870912)).entrySet()) {
            if (option.has((String) entry.getKey()) && option.getBoolean((String) entry.getKey())) {
                iG = h5.g(iG, ((Number) entry.getValue()).intValue());
            }
        }
        if (option.has(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            string = option.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            o.f(string, "getString(...)");
        } else {
            string = "";
        }
        Intent intent = new Intent();
        intent.putExtra("list_attr", iG);
        if (string.length() > 0) {
            intent.putExtra("titile", string);
        }
        Activity topActivity = KindaContext.getTopActivity();
        if (topActivity instanceof i40.z) {
            ((i40.z) topActivity).U2(new kc.a(c00931));
            oq4.l.v(topActivity, ".ui.contact.SelectContactUI", intent, 101);
        } else {
            m2.e("MicroMsg.WeixinPayService.ContactSelectImpl", "topActivity !is ILiteAppFeatureService.ISetOnActivityResult", null);
            c00931.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
        }
    }

    @ic.b(uiThread = true)
    public final void startKindaUseCase(JSONObject option) throws JSONException {
        o.g(option, "option");
        m2.j(TAG, "startKindaUseCase", null);
        C00941 c00941 = new C00941();
        m2.j("MicroMsg.WeixinPayService.StartKindaUseCaseImpl", "startUseCase option: %s", option);
        boolean z16 = false;
        boolean z17 = true;
        try {
        } catch (Exception e16) {
            m2.m("safeGetString", "", e16);
        }
        String string = option.has("url") ? option.getString("url") : null;
        if (string != null) {
            if (!(string.length() == 0)) {
                KindaJSEvent kindaJSEvent = new KindaJSEvent();
                kindaJSEvent.setDelegate(new r(c00941));
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                kc.c cVar = kc.d.f288290a;
                o.d(iTransmitKvDataCreate);
                cVar.b(option, iTransmitKvDataCreate);
                try {
                } catch (Exception e17) {
                    m2.m("safeGetBoolean", "", e17);
                }
                boolean z18 = option.has("disableJsEvent") ? option.getBoolean("disableJsEvent") : false;
                boolean z19 = !z18;
                try {
                    if (!option.has("useKindaCallback")) {
                        z17 = false;
                    }
                    if (z17) {
                        z16 = option.getBoolean("useKindaCallback");
                    }
                } catch (Exception e18) {
                    m2.m("safeGetBoolean", "", e18);
                }
                if (z19) {
                    iTransmitKvDataCreate.putJSEvent("JSEvent", kindaJSEvent);
                }
                if (z16) {
                    KindaApp.appKinda().startUseCase(string, iTransmitKvDataCreate, new s(c00941));
                    return;
                } else {
                    KindaApp.appKinda().startUseCase(string, iTransmitKvDataCreate, t.f288312a);
                    return;
                }
            }
        }
        m2.e("MicroMsg.WeixinPayService.StartKindaUseCaseImpl", "url is null", null);
        c00941.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    @ic.b(uiThread = true)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void startMultiSelectContacts(org.json.JSONObject r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.framework.dynamic_module.WeixinPayService.startMultiSelectContacts(org.json.JSONObject):void");
    }

    @ic.b(uiThread = true)
    public final void startNativeUseCase(JSONObject option) throws JSONException {
        o.g(option, "option");
        m2.j(TAG, "startNativeUseCase", null);
        C00961 c00961 = new C00961();
        m2.j("MicroMsg.WeixinPayService.StartNativeUseCaseImpl", "startUseCase option: %s", option);
        try {
        } catch (Exception e16) {
            m2.m("safeGetString", "", e16);
        }
        String string = option.has("url") ? option.getString("url") : null;
        if (string == null || string.length() == 0) {
            m2.e("MicroMsg.WeixinPayService.StartNativeUseCaseImpl", "url is null", null);
            c00961.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
            return;
        }
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        kc.c cVar = kc.d.f288290a;
        o.d(iTransmitKvDataCreate);
        cVar.b(option, iTransmitKvDataCreate);
        new KWCPayServiceImpl().startUseCaseImpl(string, iTransmitKvDataCreate, new u(c00961));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ic.b(uiThread = true)
    public final void startPaymentSelect(JSONObject option) throws JSONException {
        o.g(option, "option");
        m2.j(TAG, "startPaymentSelect", null);
        C00971 c00971 = new C00971();
        m2.j("MicroMsg.WeixinPayService.PaymentSelectImpl", "startPaymentSelect option: %s", option);
        String string = option.getString("sessionId");
        String string2 = option.getString("appId");
        WalletJsapiData walletJsapiData = new WalletJsapiData();
        walletJsapiData.A = 4;
        walletJsapiData.U = "selectPayment";
        HashMap map = new HashMap();
        o.d(string2);
        map.put("appId", string2);
        o.d(string);
        map.put("sessionId", string);
        walletJsapiData.T = map;
        Intent intent = new Intent();
        intent.putExtra("WalletJsapiData", walletJsapiData);
        Activity topActivity = KindaContext.getTopActivity();
        if (topActivity instanceof i40.z) {
            ((i40.z) topActivity).U2(new kc.m(c00971));
            oq4.l.o(topActivity, "wallet_index", ".ui.WalletBrandUI", intent, 0, false);
        } else {
            m2.e("MicroMsg.WeixinPayService.PaymentSelectImpl", "topActivity !is ILiteAppFeatureService.ISetOnActivityResult", null);
            c00971.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @ic.b(uiThread = true)
    public final void startRealNameVerify(JSONObject option) {
        o.g(option, "option");
        m2.j(TAG, "startRealNameVerify", null);
        C00981 c00981 = new C00981();
        m2.j("MicroMsg.WeixinPayService.RealNameVerifyImpl", "startRealNameVerify option: %s", option);
        try {
        } catch (Exception e16) {
            m2.m("safeGetString", "", e16);
        }
        String string = option.has(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) ? option.getString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) : null;
        if (string == null || string.length() == 0) {
            m2.e("MicroMsg.WeixinPayService.RealNameVerifyImpl", "scene is null", null);
            c00981.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
            return;
        }
        try {
        } catch (Exception e17) {
            m2.m("safeGetString", "", e17);
        }
        String string2 = option.has("token") ? option.getString("token") : null;
        String str = string2 != null ? string2 : "";
        if (string != null) {
            switch (string.hashCode()) {
                case -1695892960:
                    if (string.equals("verifySMS")) {
                        if (str.length() == 0) {
                            m2.e("MicroMsg.WeixinPayService.RealNameVerifyImpl", "token is null", null);
                            c00981.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
                            return;
                        }
                    }
                    break;
                case 3208415:
                    if (string.equals("home")) {
                        m2.j("MicroMsg.WeixinPayService.RealNameVerifyImpl", "scene == home", null);
                        break;
                    }
                    break;
                case 1289205504:
                    if (string.equals("bindCardHomeUI")) {
                        m2.j("MicroMsg.WeixinPayService.RealNameVerifyImpl", "scene == bindCardHomeUI", null);
                        break;
                    }
                    break;
                case 1840570581:
                    if (string.equals("fillCardInfoUI")) {
                        m2.j("MicroMsg.WeixinPayService.RealNameVerifyImpl", "scene == fillCardInfoUI", null);
                        break;
                    }
                    break;
            }
            JsApiRequestWCPayRealnameVerifyParameter jsApiRequestWCPayRealnameVerifyParameter = new JsApiRequestWCPayRealnameVerifyParameter(string, str);
            Intent intent = new Intent();
            Activity topActivity = KindaContext.getTopActivity();
            if (!(topActivity instanceof i40.z)) {
                m2.e("MicroMsg.WeixinPayService.RealNameVerifyImpl", "topActivity !is ILiteAppFeatureService.ISetOnActivityResult", null);
                c00981.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
                return;
            } else {
                ((i40.z) topActivity).U2(new kc.n(c00981));
                intent.putExtra("JSAPI_TYPE_TINYAPP_PARAMETER", jsApiRequestWCPayRealnameVerifyParameter);
                intent.setFlags(536870912);
                oq4.l.n(topActivity, "wallet_core", ".id_verify.WalletRealNameProcessProxyUI", intent, 34);
                return;
            }
        }
        m2.j("MicroMsg.WeixinPayService.RealNameVerifyImpl", "scene not support", null);
        c00981.invoke(kc.c.f(kc.d.f288290a, null, null, 3, null), Boolean.FALSE);
    }

    @ic.b(uiThread = true)
    public final void startUnderAgeParentVerify(JSONObject dict) {
        o.g(dict, "dict");
        nc.b bVar = new nc.b() { // from class: com.tencent.liteapp.framework.dynamic_module.WeixinPayService$startUnderAgeParentVerify$verifyCallback$1
            @Override // nc.b
            public void onCall(JSONObject result) {
                o.g(result, "result");
                this.this$0.getCallback().a(result, false, false);
            }
        };
        e realnameService = getRealnameService();
        realnameService.getClass();
        String strOptString = dict.optString("underAgeSessionId");
        String strOptString2 = dict.optString("underAgeMsgPreview");
        realnameService.f309771a = bVar;
        Activity topActivity = KindaContext.getTopActivity();
        Intent intent = new Intent(topActivity, (Class<?>) RealnameVerifySelectGuardianUI.class);
        intent.putExtra("under_age_session_id", strOptString);
        intent.putExtra("under_age_msg_preview_text", strOptString2);
        intent.putExtra("under_age_verify_from_liteapp", true);
        if (topActivity != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(topActivity, arrayList.toArray(), "com/tencent/liteapp/framework/dynamic_module/realname/WXPLiteAppRealnameService", "startUnderAgeParentVerify", "(Lorg/json/JSONObject;Lcom/tencent/liteapp/framework/dynamic_module/realname/IWXPLiteAppRealnameServiceCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            topActivity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(topActivity, "com/tencent/liteapp/framework/dynamic_module/realname/WXPLiteAppRealnameService", "startUnderAgeParentVerify", "(Lorg/json/JSONObject;Lcom/tencent/liteapp/framework/dynamic_module/realname/IWXPLiteAppRealnameServiceCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        realnameService.f309772b.alive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.lifecycle.x, com.tencent.liteapp.framework.dynamic_module.thirdpay.YunShanFuPayService$startYunShanFuPay$observer$1] */
    @ic.b(uiThread = true)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void startYunShanFuPay(org.json.JSONObject r10) throws org.json.JSONException, android.content.pm.PackageManager.NameNotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.framework.dynamic_module.WeixinPayService.startYunShanFuPay(org.json.JSONObject):void");
    }

    @ic.b(uiThread = true)
    public final void stopCheck() {
        kc.p pVar = kc.q.f288306c;
        kc.q qVarA = pVar.a();
        ic.d callback = getCallback();
        o.f(callback, "getCallback(...)");
        qVarA.a(callback).stopCheck();
        kc.q qVarA2 = pVar.a();
        ic.d callback2 = getCallback();
        o.f(callback2, "getCallback(...)");
        String str = qVarA2.f288309b + callback2.f269224a;
        HashMap map = qVarA2.f288308a;
        if (map.containsKey(str)) {
            map.remove(str);
        }
        getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
    }

    @ic.b(uiThread = true)
    public final void supportBioAuthenType(JSONObject option) {
        o.g(option, "option");
        i iVar = j.f279068e;
        String strOptString = option.optString("wallet", "cn");
        i iVar2 = j.f279068e;
        o.d(strOptString);
        BioType bioTypeB = getBiometricService().b(iVar2.a(strOptString));
        getCallback().a(bioTypeB != null ? bioTypeB.name() : null, false, false);
    }

    @ic.b(uiThread = true)
    public final void supportBioType() {
        BioType bioTypeB = getBiometricService().b(j.f279069f);
        getCallback().a(bioTypeB != null ? bioTypeB.name() : null, false, false);
    }

    @ic.b(uiThread = true)
    public final void updateBiometricVerificationState(JSONObject params) {
        o.g(params, "params");
        getDeviceService().updateBiometricVerificationState(params.optInt("soterOpenType"), params.optBoolean("biometricVerificationState"));
        getCallback().a(kc.c.i(kc.d.f288290a, null, null, 3, null), false, false);
    }
}
