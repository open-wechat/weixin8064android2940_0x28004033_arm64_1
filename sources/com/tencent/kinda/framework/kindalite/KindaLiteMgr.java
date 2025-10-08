package com.tencent.kinda.framework.kindalite;

import android.os.Handler;
import android.os.Looper;
import com.tencent.kinda.framework.module.impl.ReportServiceImpl;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCase;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.liteapp.framework.dynamic_module.model.WXPLiteAppNetworkResponse;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import di5.a;
import di5.l;
import i40.g0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import mc.d;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import oy1.e;
import ph5.d0;
import ph5.h0;
import ph5.n0;
import ph5.q;
import ph5.z;
import tq4.lf;
import wk5.c;
import wk5.i0;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0002/0B\u0007\u00a2\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0002J,\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010\f\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0002J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u001a\u001a\u00020\u0014J\u0006\u0010\u001b\u001a\u00020\u0014J\u000e\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001f0\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\"8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b+\u0010,\u00a8\u00061"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/KindaLiteMgr;", "", "", "getDuplicateStopTimeoutMs", "Lcom/tencent/kinda/framework/kindalite/KindaLiteUseCase;", "duplicate", "Lcom/tencent/kinda/framework/kindalite/KindaLiteMgr$StartTask;", "task", "Lkotlin/Function1;", "Loh5/f0;", "onContinue", "stopDuplicateAndContinue", "compressCache", "processNext", "reportNativeStartUseCase", "", "url", "Lcom/tencent/kinda/gen/ITransmitKvData;", "data", "findDuplicatePayUseCase", "", "allowsDuplicatePayAfterPaySuccess", "Lcom/tencent/kinda/gen/UseCaseCallback;", "callback", "Lcom/tencent/kinda/gen/UseCase;", "startKindaLiteUseCase", "isPaying", "isInProcess", "updateLiteAppUseCaseGrayConfig", "enableLiteAppUseCase", "", "Ljava/lang/ref/WeakReference;", "kindaLiteUseCaseCache", "Ljava/util/List;", "Lph5/q;", "startQueue", "Lph5/q;", "starting", "Z", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Lmc/d;", "networkService", "Lmc/d;", "<init>", "()V", "Companion", "StartTask", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KindaLiteMgr {
    private static final Set<String> SUPPORT_LITEAPP_USECASE_URLS = z.y0(new String[]{"jsapiPay", "appPay", "scanQRCodePay", "h5Pay", "offlinePay"});
    public static final String TAG = "KindaLiteMgr";
    private boolean starting;
    private final List<WeakReference<KindaLiteUseCase>> kindaLiteUseCaseCache = new ArrayList();
    private final q startQueue = new q();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final d networkService = new d();

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\tH\u00c6\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/KindaLiteMgr$StartTask;", "", "useCase", "Lcom/tencent/kinda/framework/kindalite/KindaLiteUseCase;", "url", "", "data", "Lcom/tencent/kinda/gen/ITransmitKvData;", "callback", "Lcom/tencent/kinda/gen/UseCaseCallback;", "(Lcom/tencent/kinda/framework/kindalite/KindaLiteUseCase;Ljava/lang/String;Lcom/tencent/kinda/gen/ITransmitKvData;Lcom/tencent/kinda/gen/UseCaseCallback;)V", "getCallback", "()Lcom/tencent/kinda/gen/UseCaseCallback;", "getData", "()Lcom/tencent/kinda/gen/ITransmitKvData;", "getUrl", "()Ljava/lang/String;", "getUseCase", "()Lcom/tencent/kinda/framework/kindalite/KindaLiteUseCase;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class StartTask {
        private final UseCaseCallback callback;
        private final ITransmitKvData data;
        private final String url;
        private final KindaLiteUseCase useCase;

        public StartTask(KindaLiteUseCase useCase, String url, ITransmitKvData data, UseCaseCallback callback) {
            o.g(useCase, "useCase");
            o.g(url, "url");
            o.g(data, "data");
            o.g(callback, "callback");
            this.useCase = useCase;
            this.url = url;
            this.data = data;
            this.callback = callback;
        }

        public static /* synthetic */ StartTask copy$default(StartTask startTask, KindaLiteUseCase kindaLiteUseCase, String str, ITransmitKvData iTransmitKvData, UseCaseCallback useCaseCallback, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                kindaLiteUseCase = startTask.useCase;
            }
            if ((i16 & 2) != 0) {
                str = startTask.url;
            }
            if ((i16 & 4) != 0) {
                iTransmitKvData = startTask.data;
            }
            if ((i16 & 8) != 0) {
                useCaseCallback = startTask.callback;
            }
            return startTask.copy(kindaLiteUseCase, str, iTransmitKvData, useCaseCallback);
        }

        /* renamed from: component1, reason: from getter */
        public final KindaLiteUseCase getUseCase() {
            return this.useCase;
        }

        /* renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component3, reason: from getter */
        public final ITransmitKvData getData() {
            return this.data;
        }

        /* renamed from: component4, reason: from getter */
        public final UseCaseCallback getCallback() {
            return this.callback;
        }

        public final StartTask copy(KindaLiteUseCase useCase, String url, ITransmitKvData data, UseCaseCallback callback) {
            o.g(useCase, "useCase");
            o.g(url, "url");
            o.g(data, "data");
            o.g(callback, "callback");
            return new StartTask(useCase, url, data, callback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartTask)) {
                return false;
            }
            StartTask startTask = (StartTask) other;
            return o.b(this.useCase, startTask.useCase) && o.b(this.url, startTask.url) && o.b(this.data, startTask.data) && o.b(this.callback, startTask.callback);
        }

        public final UseCaseCallback getCallback() {
            return this.callback;
        }

        public final ITransmitKvData getData() {
            return this.data;
        }

        public final String getUrl() {
            return this.url;
        }

        public final KindaLiteUseCase getUseCase() {
            return this.useCase;
        }

        public int hashCode() {
            return (((((this.useCase.hashCode() * 31) + this.url.hashCode()) * 31) + this.data.hashCode()) * 31) + this.callback.hashCode();
        }

        public String toString() {
            return "StartTask(useCase=" + this.useCase + ", url=" + this.url + ", data=" + this.data + ", callback=" + this.callback + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/ref/WeakReference;", "Lcom/tencent/kinda/framework/kindalite/KindaLiteUseCase;", "invoke", "(Ljava/lang/ref/WeakReference;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.kinda.framework.kindalite.KindaLiteMgr$compressCache$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.q implements l {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // di5.l
        public final Boolean invoke(WeakReference<KindaLiteUseCase> it) {
            o.g(it, "it");
            return Boolean.valueOf(it.get() == null);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/ref/WeakReference;", "Lcom/tencent/kinda/framework/kindalite/KindaLiteUseCase;", "invoke", "(Ljava/lang/ref/WeakReference;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.tencent.kinda.framework.kindalite.KindaLiteMgr$isInProcess$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public static final class C00731 extends kotlin.jvm.internal.q implements l {
        public static final C00731 INSTANCE = new C00731();

        public C00731() {
            super(1);
        }

        @Override // di5.l
        public final Boolean invoke(WeakReference<KindaLiteUseCase> it) {
            o.g(it, "it");
            return Boolean.valueOf(it.get() == null);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/KindaLiteMgr$StartTask;", "it", "Loh5/f0;", "invoke", "(Lcom/tencent/kinda/framework/kindalite/KindaLiteMgr$StartTask;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.kinda.framework.kindalite.KindaLiteMgr$processNext$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00741 extends kotlin.jvm.internal.q implements l {
        public C00741() {
            super(1);
        }

        @Override // di5.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((StartTask) obj);
            return f0.f319900a;
        }

        public final void invoke(StartTask it) {
            o.g(it, "it");
            KindaLiteMgr.processNext$actuallyStartOrSkip(KindaLiteMgr.this, it);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.kinda.framework.kindalite.KindaLiteMgr$stopDuplicateAndContinue$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00751 extends kotlin.jvm.internal.q implements a {
        final /* synthetic */ c0 $continued;
        final /* synthetic */ l $onContinue;
        final /* synthetic */ StartTask $task;
        final /* synthetic */ Runnable $timeoutRunnable;
        final /* synthetic */ KindaLiteMgr this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00751(c0 c0Var, KindaLiteMgr kindaLiteMgr, Runnable runnable, StartTask startTask, l lVar) {
            super(0);
            this.$continued = c0Var;
            this.this$0 = kindaLiteMgr;
            this.$timeoutRunnable = runnable;
            this.$task = startTask;
            this.$onContinue = lVar;
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m39invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m39invoke() {
            c0 c0Var = this.$continued;
            if (c0Var.f292771d) {
                m2.j(KindaLiteMgr.TAG, "duplicate.stop completion ignored (already continued)", null);
                return;
            }
            c0Var.f292771d = true;
            this.this$0.mainHandler.removeCallbacks(this.$timeoutRunnable);
            m2.j(KindaLiteMgr.TAG, "duplicatePayUseCase stopped, now start next url=" + this.$task.getUrl(), null);
            this.$onContinue.invoke(this.$task);
        }
    }

    private final boolean allowsDuplicatePayAfterPaySuccess(String url, ITransmitKvData data) {
        if (z.E(new String[]{"jsapiPay", "inWxAppPay", "jointPay"}, url)) {
            m2.j(TAG, "allowsDuplicate: url in whitelist -> true (" + url + ')', null);
            return true;
        }
        if (x8.D0(url, "snsPay")) {
            String string = data.getString("req_key");
            o.d(string);
            if (i0.w(string, "sns_ff_", false)) {
                m2.j(TAG, "allowsDuplicate: snsPay sns_ff_ -> true (reqKey hidden)", null);
                return true;
            }
        }
        return false;
    }

    private final void compressCache() {
        if (!this.kindaLiteUseCaseCache.isEmpty()) {
            int size = this.kindaLiteUseCaseCache.size();
            h0.A(this.kindaLiteUseCaseCache, AnonymousClass1.INSTANCE);
            int size2 = this.kindaLiteUseCaseCache.size();
            if (size != size2) {
                m2.j(TAG, "compressCache removed=" + (size - size2) + ", remain=" + size2, null);
            }
        }
    }

    private final KindaLiteUseCase findDuplicatePayUseCase(String url, ITransmitKvData data) {
        WeakReference weakReference;
        KindaLiteUseCase kindaLiteUseCase;
        if (this.kindaLiteUseCaseCache.isEmpty() || (weakReference = (WeakReference) n0.i0(this.kindaLiteUseCaseCache)) == null || (kindaLiteUseCase = (KindaLiteUseCase) weakReference.get()) == null) {
            return null;
        }
        boolean zAllowsDuplicatePayAfterPaySuccess = allowsDuplicatePayAfterPaySuccess(url, data);
        if (kindaLiteUseCase.getLiteAppState() == KindaLiteAppState.PaySucceeded && zAllowsDuplicatePayAfterPaySuccess) {
            m2.j(TAG, "duplicateCheck: lastUseCase pay success, allow duplicate pay, url=" + url + ", last=" + kindaLiteUseCase, null);
            return null;
        }
        if (kindaLiteUseCase.getLiteAppState() != KindaLiteAppState.Stopped) {
            m2.j(TAG, "duplicateCheck: treat as duplicate, url=" + url + ", last=" + kindaLiteUseCase, null);
            return kindaLiteUseCase;
        }
        m2.j(TAG, "duplicateCheck: lastUseCase stopped, not duplicate, url=" + url + ", last=" + kindaLiteUseCase, null);
        this.kindaLiteUseCaseCache.remove(weakReference);
        return null;
    }

    private final long getDuplicateStopTimeoutMs() {
        return 15000L;
    }

    private final void processNext() {
        if (this.starting) {
            m2.j(TAG, "already starting, return; queueSize=" + this.startQueue.d(), null);
            return;
        }
        StartTask startTask = (StartTask) this.startQueue.p();
        if (startTask == null) {
            m2.j(TAG, "no task to start, return", null);
            return;
        }
        this.starting = true;
        compressCache();
        KindaLiteUseCase kindaLiteUseCaseFindDuplicatePayUseCase = findDuplicatePayUseCase(startTask.getUrl(), startTask.getData());
        m2.j(TAG, "processNext: dequeued url=" + startTask.getUrl() + ", queueRemaining=" + this.startQueue.d() + ", duplicate=" + kindaLiteUseCaseFindDuplicatePayUseCase, null);
        if (kindaLiteUseCaseFindDuplicatePayUseCase == null) {
            processNext$actuallyStartOrSkip(this, startTask);
            return;
        }
        m2.j(TAG, "duplicatePayUseCase exists, " + kindaLiteUseCaseFindDuplicatePayUseCase + "; will stop then start next", null);
        stopDuplicateAndContinue(kindaLiteUseCaseFindDuplicatePayUseCase, startTask, new C00741());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processNext$actuallyStartOrSkip(KindaLiteMgr kindaLiteMgr, StartTask startTask) {
        if (!(!kindaLiteMgr.startQueue.isEmpty())) {
            kindaLiteMgr.kindaLiteUseCaseCache.add(new WeakReference<>(startTask.getUseCase()));
            m2.j(TAG, "actually starting url=" + startTask.getUrl() + ", cacheSize=" + kindaLiteMgr.kindaLiteUseCaseCache.size(), null);
            KindaLiteUseCase.start$default(startTask.getUseCase(), startTask.getUrl(), startTask.getData(), startTask.getCallback(), false, 8, null);
            kindaLiteMgr.starting = false;
            kindaLiteMgr.processNext();
            return;
        }
        m2.j(TAG, "skip start for " + startTask.getUrl() + " due to newer task queued; remaining=" + kindaLiteMgr.startQueue.d(), null);
        kindaLiteMgr.starting = false;
        startTask.getUseCase().markDiscardedBeforeStart();
        startTask.getCallback().call(ITransmitKvData.create());
        m2.j(TAG, "skipped start callback invoked for " + startTask.getUrl(), null);
        kindaLiteMgr.processNext();
    }

    private final void reportNativeStartUseCase() {
        try {
            ReportServiceImpl reportServiceImpl = new ReportServiceImpl();
            m2.j(TAG, "reportNativeStartUseCaseEntry: %s", "0,1,0,0,0,0,0,0,0,0,58");
            reportServiceImpl.kvStat(35075, "0,1,0,0,0,0,0,0,0,0,58");
        } catch (Exception e16) {
            m2.e(TAG, "reportNativeStartUseCase error: %s", e16.getMessage());
        }
    }

    private final void stopDuplicateAndContinue(KindaLiteUseCase kindaLiteUseCase, final StartTask startTask, final l lVar) {
        final long duplicateStopTimeoutMs = getDuplicateStopTimeoutMs();
        final c0 c0Var = new c0();
        Runnable runnable = new Runnable() { // from class: com.tencent.kinda.framework.kindalite.KindaLiteMgr$stopDuplicateAndContinue$timeoutRunnable$1
            @Override // java.lang.Runnable
            public final void run() {
                c0 c0Var2 = c0Var;
                if (c0Var2.f292771d) {
                    m2.j(KindaLiteMgr.TAG, "duplicate.stop timeout runnable ignored (already continued)", null);
                    return;
                }
                c0Var2.f292771d = true;
                m2.e(KindaLiteMgr.TAG, "duplicate.stop timeout after " + duplicateStopTimeoutMs + "ms, proceed to start url=" + startTask.getUrl(), null);
                lVar.invoke(startTask);
            }
        };
        this.mainHandler.postDelayed(runnable, duplicateStopTimeoutMs);
        kindaLiteUseCase.stop(new C00751(c0Var, this, runnable, startTask, lVar));
    }

    public final boolean enableLiteAppUseCase(String url) throws JSONException {
        o.g(url, "url");
        try {
            if (!((e) ((e0) bv4.n0.c(e0.class))).Na(iw1.c0.clicfg_kinda_lite_app_open_cgi_gray_config, false) || !SUPPORT_LITEAPP_USECASE_URLS.contains(url)) {
                return false;
            }
            String string = r4.H("mmkv_id_pay_liteapp_cashier").getString("liteapp_cashier_gray_config", null);
            if (string == null || string.length() == 0) {
                m2.j(TAG, "enableLiteAppUseCase, gray config is empty, url: ".concat(url), null);
                return false;
            }
            m2.j(TAG, "enableLiteAppUseCase config: " + string + ", url: " + url, null);
            JSONArray jSONArrayOptJSONArray = new JSONObject(string).optJSONArray("result");
            if (jSONArrayOptJSONArray == null) {
                m2.s(TAG, "enableLiteAppUseCase, result array is null", null);
                return false;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i16);
                String strOptString = jSONObject.optString("url");
                o.d(strOptString);
                Locale locale = Locale.ROOT;
                String lowerCase = strOptString.toLowerCase(locale);
                o.f(lowerCase, "toLowerCase(...)");
                String lowerCase2 = url.toLowerCase(locale);
                o.f(lowerCase2, "toLowerCase(...)");
                if (o.b(lowerCase, lowerCase2)) {
                    if (!jSONObject.has("allowed")) {
                        m2.s(TAG, "enableLiteAppUseCase, 'allowed' field missing for url: " + url, null);
                        return false;
                    }
                    boolean z16 = jSONObject.getBoolean("allowed");
                    m2.j(TAG, "enableLiteAppUseCase, found config for url: " + url + ", allowed: " + z16, null);
                    return z16;
                }
            }
            m2.j(TAG, "enableLiteAppUseCase, no config found for url: " + url, null);
            return false;
        } catch (JSONException e16) {
            m2.e(TAG, "enableLiteAppUseCase JSON parse error=: " + e16, null);
            return false;
        } catch (Exception e17) {
            m2.e(TAG, "enableLiteAppUseCase catch exception: " + e17, null);
            return false;
        }
    }

    public final boolean isInProcess() {
        h0.A(this.kindaLiteUseCaseCache, C00731.INSTANCE);
        return !this.kindaLiteUseCaseCache.isEmpty();
    }

    public final boolean isPaying() {
        KindaLiteUseCase kindaLiteUseCase;
        if (this.kindaLiteUseCaseCache.isEmpty()) {
            return false;
        }
        compressCache();
        StringBuilder sb6 = new StringBuilder("kindaLiteUseCaseCache:");
        List<WeakReference<KindaLiteUseCase>> list = this.kindaLiteUseCaseCache;
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((KindaLiteUseCase) ((WeakReference) it.next()).get());
        }
        sb6.append(arrayList);
        m2.j(TAG, sb6.toString(), null);
        WeakReference weakReference = (WeakReference) n0.i0(this.kindaLiteUseCaseCache);
        if (weakReference == null || (kindaLiteUseCase = (KindaLiteUseCase) weakReference.get()) == null) {
            return false;
        }
        KindaLiteAppState liteAppState = kindaLiteUseCase.getLiteAppState();
        m2.j(TAG, "lastUseCase liteAppState " + liteAppState, null);
        return liteAppState == KindaLiteAppState.Paying;
    }

    public final UseCase startKindaLiteUseCase(String url, ITransmitKvData data, UseCaseCallback callback) {
        o.g(url, "url");
        o.g(data, "data");
        o.g(callback, "callback");
        compressCache();
        m2.j(TAG, "startKindaLiteUseCase enqueue url=" + url + ", queueSize(before)=" + this.startQueue.d(), null);
        reportNativeStartUseCase();
        KindaLiteUseCase kindaLiteUseCase = new KindaLiteUseCase();
        this.startQueue.addLast(new StartTask(kindaLiteUseCase, url, data, callback));
        m2.j(TAG, "enqueued url=" + url + ", queueSize(after)=" + this.startQueue.d(), null);
        processNext();
        return kindaLiteUseCase;
    }

    public final void updateLiteAppUseCaseGrayConfig(String url) {
        o.g(url, "url");
        try {
            if (((e) ((e0) bv4.n0.c(e0.class))).Na(iw1.c0.clicfg_kinda_lite_app_open_cgi_gray_config, false) && SUPPORT_LITEAPP_USECASE_URLS.contains(url)) {
                m2.j(TAG, "begin updateLiteAppUseCaseGrayConfig, url: ".concat(url), null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cgiId", 29973);
                jSONObject.put("cgiUrl", "/cgi-bin/mmpay-bin/future/liteapp-cashier/switch");
                WxaLiteAppInfo wxaLiteAppInfoZb = ((i) ((g0) bv4.n0.c(g0.class))).Zb("wxalite2264f3d3bd4efb9d089e6893879d404f@pay");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", url);
                String str = wxaLiteAppInfoZb != null ? wxaLiteAppInfoZb.version : null;
                if (str == null) {
                    str = "";
                }
                jSONObject2.put("liteapp_version", str);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("device_brand", lf.f366621b);
                jSONObject3.put(TPDownloadProxyEnum.USER_DEVICE_MODEL, lf.f366622c);
                jSONObject3.put("device_name", lf.f366623d);
                jSONObject3.put("os_type", vn.q.f384896e);
                jSONObject3.put(TPDownloadProxyEnum.USER_OS_VERSION, vn.q.f384897f);
                jSONObject3.put("os_name", lf.f366624e);
                jSONObject3.put("device_version", lf.f366626g);
                jSONObject2.put("deviceInfo", jSONObject3);
                m2.j(TAG, "updateLiteAppUseCaseGrayConfig request: " + jSONObject2, null);
                String string = jSONObject2.toString();
                o.f(string, "toString(...)");
                byte[] bytes = string.getBytes(c.f393260a);
                o.f(bytes, "getBytes(...)");
                d dVar = this.networkService;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
                o.f(byteBufferWrap, "wrap(...)");
                dVar.a(jSONObject, byteBufferWrap, new mc.a() { // from class: com.tencent.kinda.framework.kindalite.KindaLiteMgr.updateLiteAppUseCaseGrayConfig.1
                    @Override // mc.a
                    public void onResp(WXPLiteAppNetworkResponse response) {
                        o.g(response, "response");
                        try {
                            m2.j(KindaLiteMgr.TAG, "response: " + response, null);
                            if (response.getErrCode() != 0 || response.getData() == null) {
                                return;
                            }
                            response.getData().rewind();
                            String string2 = c.f393260a.decode(response.getData()).toString();
                            o.f(string2, "toString(...)");
                            String string3 = wk5.n0.q0(string2).toString();
                            r4.H("mmkv_id_pay_liteapp_cashier").putString("liteapp_cashier_gray_config", string3);
                            m2.j(KindaLiteMgr.TAG, "updateLiteAppUseCaseGrayConfig result: " + string3, null);
                        } catch (Exception e16) {
                            m2.e(KindaLiteMgr.TAG, "onResp catch exception: " + e16, null);
                        }
                    }
                });
            }
        } catch (Exception e16) {
            m2.e(TAG, "updateLiteAppUseCaseGrayConfig catch exception: " + e16, null);
        }
    }
}
