package com.tencent.mars.cdn;

import com.google.android.gms.gcm.Task;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.appbrand.jsapi.audio.c0;
import com.tencent.mm.plugin.appbrand.jsapi.audio.h2;
import com.tencent.mm.plugin.appbrand.jsapi.pay.e2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.wxmm.v2helper;
import di5.a;
import di5.p;
import hi5.e;
import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;
import oh5.l;
import ph5.c1;
import ph5.z;
import sh5.b;
import vh5.d;
import vh5.f;
import zk5.w;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 &2\u00020\u0001:\u0004&'()B\u0007\u00a2\u0006\u0004\b$\u0010%J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0003J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J \u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0003J0\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000fH\u0003J(\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0016H\u0003J\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0083@\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0083@\u00a2\u0006\u0004\b \u0010\u001fJ\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002J\b\u0010#\u001a\u00020\u0004H\u0007\u00a8\u0006*"}, d2 = {"Lcom/tencent/mars/cdn/RealtimeTransportTest;", "", "", "embedType", "Loh5/f0;", "checkEmbedTypeValid", "", "type", "", "genFileContent", "", "bool", "bool2int", "Ljava/time/LocalDateTime;", "time", "", "localDataTime2Str", "Lcom/tencent/mars/cdn/RealtimeTransportTest$FileTransportParam;", "param", "param2tag", "tag", "aesKey", "Lcom/tencent/mars/cdn/CdnLogic$C2CUploadRequest;", "param2UploadRequest", "fileType", "fileID", "Lcom/tencent/mars/cdn/CdnLogic$C2CDownloadRequest;", "param2DownloadRequest", "uploadRequest", "prepareUploadFilesAndSetRequestPaths", "testSmallFileTypes", "(Lcom/tencent/mars/cdn/RealtimeTransportTest$FileTransportParam;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testAllLargeFileTypes", "size", "upAlign16", "test", "<init>", "()V", "Companion", "DownloadCallback", "FileTransportParam", "UploadCallback", "cdn-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class RealtimeTransportTest {
    public static final int GB = 1073741824;
    public static final int KB = 1024;
    public static final int MB = 1048576;
    public static final String TAG = "MicroMsg.RealtimeTransportTest";
    private static final String baseFolder = "/data/user/0/com.tencent.mm/cache/temp/";
    private static final HashMap<Integer, Integer> fileType2SizeMap = c1.h(new l(1, 5242880), new l(2, 512000), new l(3, 30720), new l(4, 36700160), new l(11, Integer.valueOf(Task.EXTRAS_LIMIT_BYTES)), new l(5, 15728640), new l(7, 36700160));
    private static final int[][] embedTypes = {new int[]{4, 3}, new int[]{4}, new int[]{5}, new int[]{7}, new int[]{5, 3}, new int[]{7, 3}};

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011\u00a2\u0006\u0004\b\u0016\u0010\u0017J*\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u001c\u0010\r\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\u0010\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0004H\u0016R\u001c\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0013\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mars/cdn/RealtimeTransportTest$DownloadCallback;", "Lcom/tencent/mars/cdn/CdnLogic$DownloadCallback;", "", "filekey", "", "finished", "total", "", "tryshow", "Loh5/f0;", "onDownloadProgressChanged", "Lcom/tencent/mars/cdn/CdnLogic$C2CDownloadResult;", "result", "onC2CDownloadCompleted", "uploadFinish", "totalLength", "onDownloadNotifyPeerUploadFinish", "Lzk5/w;", "progressChannel", "Lzk5/w;", "peerUploadFinishSizeChannel", "resultChannel", "<init>", "(Lzk5/w;Lzk5/w;Lzk5/w;)V", "cdn-lib_release"}, k = 1, mv = {1, 9, 0})
    public static final class DownloadCallback implements CdnLogic.DownloadCallback {
        private final w peerUploadFinishSizeChannel;
        private final w progressChannel;
        private final w resultChannel;

        public DownloadCallback(w wVar, w wVar2, w wVar3) {
            this.progressChannel = wVar;
            this.peerUploadFinishSizeChannel = wVar2;
            this.resultChannel = wVar3;
        }

        @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
        public void onC2CDownloadCompleted(String str, CdnLogic.C2CDownloadResult c2CDownloadResult) {
            kotlinx.coroutines.l.f(null, new RealtimeTransportTest$DownloadCallback$onC2CDownloadCompleted$1(this, c2CDownloadResult, null), 1, null);
        }

        @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
        public void onDownloadNotifyPeerUploadFinish(String str, boolean z16, long j16) {
            kotlinx.coroutines.l.f(null, new RealtimeTransportTest$DownloadCallback$onDownloadNotifyPeerUploadFinish$1(this, j16, null), 1, null);
        }

        @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
        public void onDownloadProgressChanged(String str, long j16, long j17, boolean z16) {
            m2.j(str, "finished:" + j16 + ", total:" + j17, null);
            kotlinx.coroutines.l.f(null, new RealtimeTransportTest$DownloadCallback$onDownloadProgressChanged$1(this, j16, null), 1, null);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%\u00a8\u0006&"}, d2 = {"Lcom/tencent/mars/cdn/RealtimeTransportTest$FileTransportParam;", "", "()V", "appType", "", "getAppType", "()I", "setAppType", "(I)V", "bizType", "getBizType", "setBizType", "concurrentCount", "getConcurrentCount", "debugIP", "", "getDebugIP", "()Ljava/lang/String;", "setDebugIP", "(Ljava/lang/String;)V", "embedType", "", "getEmbedType", "()[I", "setEmbedType", "([I)V", "time", "Ljava/time/LocalDateTime;", "getTime", "()Ljava/time/LocalDateTime;", "setTime", "(Ljava/time/LocalDateTime;)V", "tryRealTimeTransport", "", "getTryRealTimeTransport", "()Z", "setTryRealTimeTransport", "(Z)V", "cdn-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class FileTransportParam {
        private LocalDateTime time;
        private int[] embedType = new int[0];
        private int appType = -1;
        private int bizType = -1;
        private boolean tryRealTimeTransport = true;
        private String debugIP = "";
        private final int concurrentCount = 10;

        public final int getAppType() {
            return this.appType;
        }

        public final int getBizType() {
            return this.bizType;
        }

        public final int getConcurrentCount() {
            return this.concurrentCount;
        }

        public final String getDebugIP() {
            return this.debugIP;
        }

        public final int[] getEmbedType() {
            return this.embedType;
        }

        public final LocalDateTime getTime() {
            return this.time;
        }

        public final boolean getTryRealTimeTransport() {
            return this.tryRealTimeTransport;
        }

        public final void setAppType(int i16) {
            this.appType = i16;
        }

        public final void setBizType(int i16) {
            this.bizType = i16;
        }

        public final void setDebugIP(String str) {
            o.g(str, "<set-?>");
            this.debugIP = str;
        }

        public final void setEmbedType(int[] iArr) {
            o.g(iArr, "<set-?>");
            this.embedType = iArr;
        }

        public final void setTime(LocalDateTime localDateTime) {
            this.time = localDateTime;
        }

        public final void setTryRealTimeTransport(boolean z16) {
            this.tryRealTimeTransport = z16;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u001c\u0010\u000b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\r\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\fH\u0016R\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0010\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mars/cdn/RealtimeTransportTest$UploadCallback;", "Lcom/tencent/mars/cdn/CdnLogic$UploadCallback;", "", "filekey", "", "finished", "total", "Loh5/f0;", "onUploadProgressChanged", "Lcom/tencent/mars/cdn/CdnLogic$C2CUploadResult;", "result", "onC2CUploadCompleted", "Lcom/tencent/mars/cdn/CdnLogic$ApplyFileidResult;", "onApplyFileIDReceived", "Lzk5/w;", "fileIDChannel", "Lzk5/w;", "uploadProgressChannel", "resultChannel", "<init>", "(Lzk5/w;Lzk5/w;Lzk5/w;)V", "cdn-lib_release"}, k = 1, mv = {1, 9, 0})
    public static final class UploadCallback implements CdnLogic.UploadCallback {
        private final w fileIDChannel;
        private final w resultChannel;
        private final w uploadProgressChannel;

        public UploadCallback(w wVar, w wVar2, w wVar3) {
            this.fileIDChannel = wVar;
            this.uploadProgressChannel = wVar2;
            this.resultChannel = wVar3;
        }

        @Override // com.tencent.mars.cdn.CdnLogic.UploadCallback
        public void onApplyFileIDReceived(String str, CdnLogic.ApplyFileidResult applyFileidResult) {
            kotlinx.coroutines.l.f(null, new RealtimeTransportTest$UploadCallback$onApplyFileIDReceived$1(this, applyFileidResult, null), 1, null);
        }

        @Override // com.tencent.mars.cdn.CdnLogic.UploadCallback
        public void onC2CUploadCompleted(String str, CdnLogic.C2CUploadResult c2CUploadResult) {
            kotlinx.coroutines.l.f(null, new RealtimeTransportTest$UploadCallback$onC2CUploadCompleted$1(this, c2CUploadResult, null), 1, null);
        }

        @Override // com.tencent.mars.cdn.CdnLogic.UploadCallback
        public void onUploadProgressChanged(String str, long j16, long j17) {
            m2.j(str, "finished:" + j16 + ", total:" + j17, null);
            kotlinx.coroutines.l.f(null, new RealtimeTransportTest$UploadCallback$onUploadProgressChanged$1(this, j16, null), 1, null);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$test$1, reason: invalid class name */
    public static final class AnonymousClass1 extends q implements a {
        final /* synthetic */ LocalDateTime $time;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LocalDateTime localDateTime) {
            super(0);
            this.$time = localDateTime;
        }

        @Override // di5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m43invoke();
            return f0.f319900a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m43invoke() {
            int[][] iArr = RealtimeTransportTest.embedTypes;
            RealtimeTransportTest realtimeTransportTest = RealtimeTransportTest.this;
            LocalDateTime localDateTime = this.$time;
            for (int[] iArr2 : iArr) {
                realtimeTransportTest.checkEmbedTypeValid(iArr2);
                FileTransportParam fileTransportParam = new FileTransportParam();
                fileTransportParam.setEmbedType(iArr2);
                fileTransportParam.setAppType(1);
                fileTransportParam.setBizType(1);
                fileTransportParam.setTime(localDateTime);
                Object obj = RealtimeTransportTest.fileType2SizeMap.get(Integer.valueOf(iArr2[0]));
                o.d(obj);
                if (((Number) obj).intValue() < 1048576) {
                    kotlinx.coroutines.l.f(null, new RealtimeTransportTest$test$1$1$1(realtimeTransportTest, fileTransportParam, null), 1, null);
                } else {
                    kotlinx.coroutines.l.f(null, new RealtimeTransportTest$test$1$1$2(realtimeTransportTest, fileTransportParam, null), 1, null);
                }
            }
            m2.j("mars.CdnLogic", "realtime transport protocol unit test succeed!!", null);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest", f = "RealtimeTransportTest.kt", l = {336, 375, 382, 409, v2helper.EMethodEhanceHeadsetEC, 446, 471, h2.CTRL_INDEX}, m = "testAllLargeFileTypes")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01001 extends d {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        public C01001(Continuation<? super C01001> continuation) {
            super(continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RealtimeTransportTest.this.testAllLargeFileTypes(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Lkotlinx/coroutines/q2;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$11", f = "RealtimeTransportTest.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$11, reason: invalid class name */
    public static final class AnonymousClass11 extends vh5.l implements p {
        final /* synthetic */ h0 $firstUploadProgress;
        final /* synthetic */ w $resumeUploadProgressChannel;
        final /* synthetic */ String $tag;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$11$1", f = "RealtimeTransportTest.kt", l = {392}, m = "invokeSuspend")
        /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$11$1, reason: invalid class name */
        public static final class AnonymousClass1 extends vh5.l implements p {
            final /* synthetic */ h0 $firstUploadProgress;
            final /* synthetic */ w $resumeUploadProgressChannel;
            final /* synthetic */ String $tag;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(h0 h0Var, w wVar, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$firstUploadProgress = h0Var;
                this.$resumeUploadProgressChannel = wVar;
                this.$tag = str;
            }

            @Override // vh5.a
            public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$firstUploadProgress, this.$resumeUploadProgressChannel, this.$tag, continuation);
            }

            @Override // vh5.a
            public final Object invokeSuspend(Object obj) {
                uh5.a aVar = uh5.a.f373049d;
                int i16 = this.label;
                if (i16 == 0) {
                    ResultKt.throwOnFailure(obj);
                    RealtimeTransportTest$testAllLargeFileTypes$11$1$resumeUploadProgress$1 realtimeTransportTest$testAllLargeFileTypes$11$1$resumeUploadProgress$1 = new RealtimeTransportTest$testAllLargeFileTypes$11$1$resumeUploadProgress$1(this.$resumeUploadProgressChannel, null);
                    this.label = 1;
                    obj = y3.c(5000L, realtimeTransportTest$testAllLargeFileTypes$11$1$resumeUploadProgress$1, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Long l16 = (Long) obj;
                String str = this.$tag;
                if (l16 != null) {
                    o.b(l16, this.$firstUploadProgress.f292782d);
                    return f0.f319900a;
                }
                throw new IllegalArgumentException((str + " resume upload no progress").toString());
            }

            @Override // di5.p
            public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
                return ((AnonymousClass1) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(h0 h0Var, w wVar, String str, Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
            this.$firstUploadProgress = h0Var;
            this.$resumeUploadProgressChannel = wVar;
            this.$tag = str;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            AnonymousClass11 anonymousClass11 = new AnonymousClass11(this.$firstUploadProgress, this.$resumeUploadProgressChannel, this.$tag, continuation);
            anonymousClass11.L$0 = obj;
            return anonymousClass11;
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            uh5.a aVar = uh5.a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return kotlinx.coroutines.l.d((x0) this.L$0, null, null, new AnonymousClass1(this.$firstUploadProgress, this.$resumeUploadProgressChannel, this.$tag, null), 3, null);
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super q2> continuation) {
            return ((AnonymousClass11) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$12", f = "RealtimeTransportTest.kt", l = {410}, m = "invokeSuspend")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$12, reason: invalid class name */
    public static final class AnonymousClass12 extends vh5.l implements p {
        final /* synthetic */ w $firstDownloadProgressChannel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(w wVar, Continuation<? super AnonymousClass12> continuation) {
            super(2, continuation);
            this.$firstDownloadProgressChannel = wVar;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass12(this.$firstDownloadProgressChannel, continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            uh5.a aVar = uh5.a.f373049d;
            int i16 = this.label;
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                w wVar = this.$firstDownloadProgressChannel;
                this.label = 1;
                obj = wVar.n(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super Long> continuation) {
            return ((AnonymousClass12) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$14", f = "RealtimeTransportTest.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$14, reason: invalid class name */
    public static final class AnonymousClass14 extends vh5.l implements p {
        int label;

        public AnonymousClass14(Continuation<? super AnonymousClass14> continuation) {
            super(2, continuation);
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass14(continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) throws InterruptedException {
            uh5.a aVar = uh5.a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Thread.sleep(100L);
            return f0.f319900a;
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
            return ((AnonymousClass14) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Lkotlinx/coroutines/q2;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$16", f = "RealtimeTransportTest.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$16, reason: invalid class name */
    public static final class AnonymousClass16 extends vh5.l implements p {
        final /* synthetic */ h0 $firstDownloadProgress;
        final /* synthetic */ w $resumeDownloadProgressChannel;
        final /* synthetic */ String $tag;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$16$1", f = "RealtimeTransportTest.kt", l = {431}, m = "invokeSuspend")
        /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$16$1, reason: invalid class name */
        public static final class AnonymousClass1 extends vh5.l implements p {
            final /* synthetic */ h0 $firstDownloadProgress;
            final /* synthetic */ w $resumeDownloadProgressChannel;
            final /* synthetic */ String $tag;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(h0 h0Var, w wVar, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$firstDownloadProgress = h0Var;
                this.$resumeDownloadProgressChannel = wVar;
                this.$tag = str;
            }

            @Override // vh5.a
            public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$firstDownloadProgress, this.$resumeDownloadProgressChannel, this.$tag, continuation);
            }

            @Override // vh5.a
            public final Object invokeSuspend(Object obj) {
                uh5.a aVar = uh5.a.f373049d;
                int i16 = this.label;
                if (i16 == 0) {
                    ResultKt.throwOnFailure(obj);
                    RealtimeTransportTest$testAllLargeFileTypes$16$1$resumeDownloadProgress$1 realtimeTransportTest$testAllLargeFileTypes$16$1$resumeDownloadProgress$1 = new RealtimeTransportTest$testAllLargeFileTypes$16$1$resumeDownloadProgress$1(this.$resumeDownloadProgressChannel, null);
                    this.label = 1;
                    obj = y3.c(5000L, realtimeTransportTest$testAllLargeFileTypes$16$1$resumeDownloadProgress$1, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Long l16 = (Long) obj;
                String str = this.$tag;
                if (l16 != null) {
                    o.b(l16, this.$firstDownloadProgress.f292782d);
                    return f0.f319900a;
                }
                throw new IllegalArgumentException((str + " resume download no progress").toString());
            }

            @Override // di5.p
            public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
                return ((AnonymousClass1) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass16(h0 h0Var, w wVar, String str, Continuation<? super AnonymousClass16> continuation) {
            super(2, continuation);
            this.$firstDownloadProgress = h0Var;
            this.$resumeDownloadProgressChannel = wVar;
            this.$tag = str;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            AnonymousClass16 anonymousClass16 = new AnonymousClass16(this.$firstDownloadProgress, this.$resumeDownloadProgressChannel, this.$tag, continuation);
            anonymousClass16.L$0 = obj;
            return anonymousClass16;
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            uh5.a aVar = uh5.a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return kotlinx.coroutines.l.d((x0) this.L$0, null, null, new AnonymousClass1(this.$firstDownloadProgress, this.$resumeDownloadProgressChannel, this.$tag, null), 3, null);
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super q2> continuation) {
            return ((AnonymousClass16) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Lkotlinx/coroutines/q2;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$19", f = "RealtimeTransportTest.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$19, reason: invalid class name */
    public static final class AnonymousClass19 extends vh5.l implements p {
        final /* synthetic */ w $hitCacheUploadResultChannel;
        final /* synthetic */ LocalDateTime $startHitCacheUploadTime;
        final /* synthetic */ String $tag;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$19$1", f = "RealtimeTransportTest.kt", l = {460}, m = "invokeSuspend")
        /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$19$1, reason: invalid class name */
        public static final class AnonymousClass1 extends vh5.l implements p {
            final /* synthetic */ w $hitCacheUploadResultChannel;
            final /* synthetic */ LocalDateTime $startHitCacheUploadTime;
            final /* synthetic */ String $tag;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LocalDateTime localDateTime, w wVar, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$startHitCacheUploadTime = localDateTime;
                this.$hitCacheUploadResultChannel = wVar;
                this.$tag = str;
            }

            @Override // vh5.a
            public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$startHitCacheUploadTime, this.$hitCacheUploadResultChannel, this.$tag, continuation);
            }

            @Override // vh5.a
            public final Object invokeSuspend(Object obj) {
                uh5.a aVar = uh5.a.f373049d;
                int i16 = this.label;
                if (i16 == 0) {
                    ResultKt.throwOnFailure(obj);
                    RealtimeTransportTest$testAllLargeFileTypes$19$1$hitCacheUploadErr$1 realtimeTransportTest$testAllLargeFileTypes$19$1$hitCacheUploadErr$1 = new RealtimeTransportTest$testAllLargeFileTypes$19$1$hitCacheUploadErr$1(this.$hitCacheUploadResultChannel, null);
                    this.label = 1;
                    obj = y3.c(1000L, realtimeTransportTest$testAllLargeFileTypes$19$1$hitCacheUploadErr$1, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    num.intValue();
                }
                Duration.between(LocalDateTime.now(), this.$startHitCacheUploadTime).toMillis();
                return f0.f319900a;
            }

            @Override // di5.p
            public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
                return ((AnonymousClass1) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass19(LocalDateTime localDateTime, w wVar, String str, Continuation<? super AnonymousClass19> continuation) {
            super(2, continuation);
            this.$startHitCacheUploadTime = localDateTime;
            this.$hitCacheUploadResultChannel = wVar;
            this.$tag = str;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            AnonymousClass19 anonymousClass19 = new AnonymousClass19(this.$startHitCacheUploadTime, this.$hitCacheUploadResultChannel, this.$tag, continuation);
            anonymousClass19.L$0 = obj;
            return anonymousClass19;
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            uh5.a aVar = uh5.a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return kotlinx.coroutines.l.d((x0) this.L$0, null, null, new AnonymousClass1(this.$startHitCacheUploadTime, this.$hitCacheUploadResultChannel, this.$tag, null), 3, null);
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super q2> continuation) {
            return ((AnonymousClass19) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Lkotlinx/coroutines/q2;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$6", f = "RealtimeTransportTest.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$6, reason: invalid class name */
    public static final class AnonymousClass6 extends vh5.l implements p {
        final /* synthetic */ w $downloadResultChannel;
        final /* synthetic */ String $tag;
        final /* synthetic */ int $type;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$6$1", f = "RealtimeTransportTest.kt", l = {363}, m = "invokeSuspend")
        /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$6$1, reason: invalid class name */
        public static final class AnonymousClass1 extends vh5.l implements p {
            final /* synthetic */ w $downloadResultChannel;
            final /* synthetic */ String $tag;
            final /* synthetic */ int $type;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(w wVar, String str, int i16, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$downloadResultChannel = wVar;
                this.$tag = str;
                this.$type = i16;
            }

            @Override // vh5.a
            public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$downloadResultChannel, this.$tag, this.$type, continuation);
            }

            @Override // vh5.a
            public final Object invokeSuspend(Object obj) {
                uh5.a aVar = uh5.a.f373049d;
                int i16 = this.label;
                if (i16 == 0) {
                    ResultKt.throwOnFailure(obj);
                    RealtimeTransportTest$testAllLargeFileTypes$6$1$downloadErr$1 realtimeTransportTest$testAllLargeFileTypes$6$1$downloadErr$1 = new RealtimeTransportTest$testAllLargeFileTypes$6$1$downloadErr$1(this.$downloadResultChannel, null);
                    this.label = 1;
                    obj = y3.c(3000L, realtimeTransportTest$testAllLargeFileTypes$6$1$downloadErr$1, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Integer num = (Integer) obj;
                String str = this.$tag;
                int i17 = this.$type;
                if (num != null) {
                    num.intValue();
                    return f0.f319900a;
                }
                throw new IllegalArgumentException((str + " type " + i17 + " not finish download in 3000 ms").toString());
            }

            @Override // di5.p
            public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
                return ((AnonymousClass1) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(w wVar, String str, int i16, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$downloadResultChannel = wVar;
            this.$tag = str;
            this.$type = i16;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$downloadResultChannel, this.$tag, this.$type, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            uh5.a aVar = uh5.a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return kotlinx.coroutines.l.d((x0) this.L$0, null, null, new AnonymousClass1(this.$downloadResultChannel, this.$tag, this.$type, null), 3, null);
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super q2> continuation) {
            return ((AnonymousClass6) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$7", f = "RealtimeTransportTest.kt", l = {376}, m = "invokeSuspend")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$7, reason: invalid class name */
    public static final class AnonymousClass7 extends vh5.l implements p {
        final /* synthetic */ w $firstUploadProgressChannel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(w wVar, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$firstUploadProgressChannel = wVar;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass7(this.$firstUploadProgressChannel, continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            uh5.a aVar = uh5.a.f373049d;
            int i16 = this.label;
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                w wVar = this.$firstUploadProgressChannel;
                this.label = 1;
                obj = wVar.n(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super Long> continuation) {
            return ((AnonymousClass7) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$9", f = "RealtimeTransportTest.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testAllLargeFileTypes$9, reason: invalid class name */
    public static final class AnonymousClass9 extends vh5.l implements p {
        int label;

        public AnonymousClass9(Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass9(continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) throws InterruptedException {
            uh5.a aVar = uh5.a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Thread.sleep(100L);
            return f0.f319900a;
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
            return ((AnonymousClass9) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest", f = "RealtimeTransportTest.kt", l = {c0.CTRL_INDEX}, m = "testSmallFileTypes")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testSmallFileTypes$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01011 extends d {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C01011(Continuation<? super C01011> continuation) {
            super(continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RealtimeTransportTest.this.testSmallFileTypes(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Lkotlinx/coroutines/q2;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testSmallFileTypes$3", f = "RealtimeTransportTest.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testSmallFileTypes$3, reason: invalid class name */
    public static final class AnonymousClass3 extends vh5.l implements p {
        final /* synthetic */ String $tag;
        final /* synthetic */ w $uploadResultChannel;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testSmallFileTypes$3$1", f = "RealtimeTransportTest.kt", l = {e2.CTRL_INDEX}, m = "invokeSuspend")
        /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testSmallFileTypes$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends vh5.l implements p {
            final /* synthetic */ String $tag;
            final /* synthetic */ w $uploadResultChannel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(w wVar, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$uploadResultChannel = wVar;
                this.$tag = str;
            }

            @Override // vh5.a
            public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$uploadResultChannel, this.$tag, continuation);
            }

            @Override // vh5.a
            public final Object invokeSuspend(Object obj) {
                uh5.a aVar = uh5.a.f373049d;
                int i16 = this.label;
                if (i16 == 0) {
                    ResultKt.throwOnFailure(obj);
                    RealtimeTransportTest$testSmallFileTypes$3$1$uploadErr$1 realtimeTransportTest$testSmallFileTypes$3$1$uploadErr$1 = new RealtimeTransportTest$testSmallFileTypes$3$1$uploadErr$1(this.$uploadResultChannel, null);
                    this.label = 1;
                    obj = y3.c(3000L, realtimeTransportTest$testSmallFileTypes$3$1$uploadErr$1, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Integer num = (Integer) obj;
                String str = this.$tag;
                if (num != null) {
                    num.intValue();
                    return f0.f319900a;
                }
                throw new IllegalArgumentException((str + " not finish upload in 3000 ms").toString());
            }

            @Override // di5.p
            public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
                return ((AnonymousClass1) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(w wVar, String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$uploadResultChannel = wVar;
            this.$tag = str;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$uploadResultChannel, this.$tag, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            uh5.a aVar = uh5.a.f373049d;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return kotlinx.coroutines.l.d((x0) this.L$0, null, null, new AnonymousClass1(this.$uploadResultChannel, this.$tag, null), 3, null);
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super q2> continuation) {
            return ((AnonymousClass3) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    private final int bool2int(boolean bool) {
        return bool ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkEmbedTypeValid(int[] iArr) {
        if (iArr[0] == 2 && iArr.length == 2) {
            int i16 = iArr[1];
        }
    }

    private final byte[] genFileContent(int type) {
        hi5.d dVar = e.f262034d;
        Integer num = fileType2SizeMap.get(Integer.valueOf(type));
        o.d(num);
        int iIntValue = num.intValue();
        dVar.getClass();
        e eVar = e.f262035e;
        eVar.getClass();
        byte[] bArr = new byte[iIntValue];
        ((hi5.a) eVar).i().nextBytes(bArr);
        return bArr;
    }

    private final String localDataTime2Str(LocalDateTime time) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(time.getMonthValue());
        sb6.append(time.getDayOfMonth());
        sb6.append(time.getHour());
        sb6.append(time.getMinute());
        return sb6.toString();
    }

    private final CdnLogic.C2CDownloadRequest param2DownloadRequest(FileTransportParam param, String tag, String aesKey, int fileType, String fileID) {
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.bizid = param.getBizType();
        c2CDownloadRequest.apptype = param.getAppType();
        StringBuilder sb6 = new StringBuilder();
        LocalDateTime time = param.getTime();
        o.d(time);
        sb6.append(localDataTime2Str(time));
        sb6.append(tag);
        c2CDownloadRequest.fileKey = sb6.toString();
        c2CDownloadRequest.aeskey = aesKey;
        c2CDownloadRequest.tryRealtimeTransportProtocol = param.getTryRealTimeTransport();
        c2CDownloadRequest.fileid = fileID;
        c2CDownloadRequest.fileType = fileType;
        c2CDownloadRequest.concurrentCount = param.getConcurrentCount();
        c2CDownloadRequest.debugIP = param.getDebugIP();
        File file = new File(baseFolder);
        LocalDateTime time2 = param.getTime();
        o.d(time2);
        c2CDownloadRequest.setSavePath(ai5.q.g(ai5.q.g(ai5.q.g(file, localDataTime2Str(time2)), tag), fileType + "_down").getPath());
        return c2CDownloadRequest;
    }

    private final CdnLogic.C2CUploadRequest param2UploadRequest(FileTransportParam param, String tag, String aesKey) {
        CdnLogic.C2CUploadRequest c2CUploadRequest = new CdnLogic.C2CUploadRequest();
        int[] embedType = param.getEmbedType();
        LocalDateTime time = param.getTime();
        o.d(time);
        prepareUploadFilesAndSetRequestPaths(embedType, tag, time, c2CUploadRequest);
        c2CUploadRequest.fileType = param.getEmbedType()[0];
        c2CUploadRequest.apptype = param.getAppType();
        c2CUploadRequest.bizid = param.getBizType();
        StringBuilder sb6 = new StringBuilder();
        LocalDateTime time2 = param.getTime();
        o.d(time2);
        sb6.append(localDataTime2Str(time2));
        sb6.append(tag);
        c2CUploadRequest.fileKey = sb6.toString();
        c2CUploadRequest.toUser = "tiemuhuaguo";
        c2CUploadRequest.forwardAeskey = aesKey;
        c2CUploadRequest.trySafeCdn = true;
        c2CUploadRequest.tryRealtimeTransportProtocol = param.getTryRealTimeTransport();
        c2CUploadRequest.concurrentCount = param.getConcurrentCount();
        c2CUploadRequest.debugIP = param.getDebugIP();
        return c2CUploadRequest;
    }

    private final String param2tag(FileTransportParam param) {
        return "app" + param.getAppType() + "_biz" + param.getBizType() + "_rt" + bool2int(param.getTryRealTimeTransport()) + "_type" + z.X(param.getEmbedType(), "-", null, null, 0, null, null, 62, null);
    }

    private final void prepareUploadFilesAndSetRequestPaths(int[] iArr, String str, LocalDateTime localDateTime, CdnLogic.C2CUploadRequest c2CUploadRequest) {
        File fileG = ai5.q.g(ai5.q.g(new File(baseFolder), localDataTime2Str(localDateTime)), str);
        w6.f(fileG.getPath());
        w6.v(fileG.getPath());
        int length = iArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = iArr[i16];
            File fileG2 = ai5.q.g(fileG, i17 + "_up");
            w6.e(fileG2.getPath());
            w6.a(fileG2.getPath(), genFileContent(i17));
            if (i17 == 3) {
                c2CUploadRequest.setThumbfilePath(fileG2.getPath());
            } else if (i17 != 2 || i16 == 0) {
                c2CUploadRequest.setFilePath(fileG2.getPath());
            } else {
                c2CUploadRequest.setMidimgPath(fileG2.getPath());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0357 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0541  */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v14, types: [di5.l, java.lang.Object, kotlin.coroutines.Continuation, th5.l, zk5.u, zk5.w] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v22, types: [di5.l, java.lang.Object, kotlin.coroutines.Continuation, th5.l, zk5.u] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x02ac -> B:38:0x02b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0358 -> B:51:0x035e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object testAllLargeFileTypes(com.tencent.mars.cdn.RealtimeTransportTest.FileTransportParam r34, kotlin.coroutines.Continuation<? super oh5.f0> r35) {
        /*
            Method dump skipped, instructions count: 1394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mars.cdn.RealtimeTransportTest.testAllLargeFileTypes(com.tencent.mars.cdn.RealtimeTransportTest$FileTransportParam, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object testSmallFileTypes(com.tencent.mars.cdn.RealtimeTransportTest.FileTransportParam r20, kotlin.coroutines.Continuation<? super oh5.f0> r21) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mars.cdn.RealtimeTransportTest.testSmallFileTypes(com.tencent.mars.cdn.RealtimeTransportTest$FileTransportParam, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final int upAlign16(int size) {
        return (size + 16) - (size % 16);
    }

    public final void test() {
        b.a(false, false, null, null, 0, new AnonymousClass1(LocalDateTime.now()), 31, null);
    }
}
