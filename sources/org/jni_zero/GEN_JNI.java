package org.jni_zero;

import J.N;

/* loaded from: classes15.dex */
public class GEN_JNI {
    public static final boolean REQUIRE_MOCK = false;
    public static final boolean TESTING_ENABLED = false;

    public static void org_chromium_base_ApplicationStatus_onApplicationStateChange(int i16) {
        N.MiAkQ_SU(i16);
    }

    public static long org_chromium_base_BaseFeatureMap_getNativeMap() {
        return N.MshdYEWu();
    }

    public static void org_chromium_base_CommandLine_appendSwitch(String str) {
        N.M5K_ewhl(str);
    }

    public static void org_chromium_base_CommandLine_appendSwitchWithValue(String str, String str2) {
        N.MUoYiNbY(str, str2);
    }

    public static void org_chromium_base_CommandLine_appendSwitchesAndArguments(String[] strArr) {
        N.MPquHBNa(strArr);
    }

    public static String org_chromium_base_CommandLine_getSwitchValue(String str) {
        return N.MZJ2lrZY(str);
    }

    public static String[] org_chromium_base_CommandLine_getSwitchesFlattened() {
        return N.MHzche6O();
    }

    public static boolean org_chromium_base_CommandLine_hasSwitch(String str) {
        return N.MsCvypjU(str);
    }

    public static void org_chromium_base_CommandLine_init(String[] strArr) {
        N.MDkrKi31(strArr);
    }

    public static void org_chromium_base_CommandLine_removeSwitch(String str) {
        N.M1cMYXGO(str);
    }

    public static int org_chromium_base_CpuFeatures_getCoreCount() {
        return N.MOiBJ1qS();
    }

    public static long org_chromium_base_CpuFeatures_getCpuFeatures() {
        return N.ML0T8q1U();
    }

    public static void org_chromium_base_EarlyTraceEvent_recordEarlyAsyncBeginEvent(String str, long j16, long j17) {
        N.M_Gv8TwM(str, j16, j17);
    }

    public static void org_chromium_base_EarlyTraceEvent_recordEarlyAsyncEndEvent(long j16, long j17) {
        N.MrKsqeCD(j16, j17);
    }

    public static void org_chromium_base_EarlyTraceEvent_recordEarlyBeginEvent(String str, long j16, int i16, long j17) {
        N.MrWG2uUW(str, j16, i16, j17);
    }

    public static void org_chromium_base_EarlyTraceEvent_recordEarlyEndEvent(String str, long j16, int i16, long j17) {
        N.MmyrhqXB(str, j16, i16, j17);
    }

    public static void org_chromium_base_EarlyTraceEvent_recordEarlyToplevelBeginEvent(String str, long j16, int i16, long j17) {
        N.M7UXCmoq(str, j16, i16, j17);
    }

    public static void org_chromium_base_EarlyTraceEvent_recordEarlyToplevelEndEvent(String str, long j16, int i16, long j17) {
        N.MRlw2LEn(str, j16, i16, j17);
    }

    public static boolean org_chromium_base_FeatureList_isInitialized() {
        return N.MFTJCvBh();
    }

    public static String org_chromium_base_FeatureMap_getFieldTrialParamByFeature(long j16, String str, String str2) {
        return N.MkEZDArf(j16, str, str2);
    }

    public static boolean org_chromium_base_FeatureMap_getFieldTrialParamByFeatureAsBoolean(long j16, String str, String str2, boolean z16) {
        return N.MR5ZSvGM(j16, str, str2, z16);
    }

    public static double org_chromium_base_FeatureMap_getFieldTrialParamByFeatureAsDouble(long j16, String str, String str2, double d16) {
        return N.MVPjCt$S(j16, str, str2, d16);
    }

    public static int org_chromium_base_FeatureMap_getFieldTrialParamByFeatureAsInt(long j16, String str, String str2, int i16) {
        return N.Me$URWJx(j16, str, str2, i16);
    }

    public static String[] org_chromium_base_FeatureMap_getFlattedFieldTrialParamsForFeature(long j16, String str) {
        return N.MV_QqWU4(j16, str);
    }

    public static boolean org_chromium_base_FeatureMap_isEnabled(long j16, String str) {
        return N.M2evocmp(j16, str);
    }

    public static boolean org_chromium_base_Features_getFieldTrialParamByFeatureAsBoolean(long j16, String str, boolean z16) {
        return N.M8R55Xut(j16, str, z16);
    }

    public static String org_chromium_base_Features_getFieldTrialParamByFeatureAsString(long j16, String str) {
        return N.M9wfStLu(j16, str);
    }

    public static boolean org_chromium_base_Features_isEnabled(long j16) {
        return N.MRiRQ_Ey(j16);
    }

    public static boolean org_chromium_base_FieldTrialList_createFieldTrial(String str, String str2) {
        return N.MGqzwlIM(str, str2);
    }

    public static String org_chromium_base_FieldTrialList_findFullName(String str) {
        return N.MdC43qwX(str);
    }

    public static String org_chromium_base_FieldTrialList_getVariationParameter(String str, String str2) {
        return N.MZWMOP4I(str, str2);
    }

    public static void org_chromium_base_FieldTrialList_logActiveTrials() {
        N.MHz6Fn06();
    }

    public static boolean org_chromium_base_FieldTrialList_trialExists(String str) {
        return N.Mmqqda9c(str);
    }

    public static String org_chromium_base_FileUtils_getAbsoluteFilePath(String str) {
        return N.MWck3aif(str);
    }

    public static boolean org_chromium_base_ImportantFileWriterAndroid_writeFileAtomically(String str, byte[] bArr) {
        return N.MsOKBrZ5(str, bArr);
    }

    public static void org_chromium_base_JavaExceptionReporter_reportJavaException(boolean z16, Throwable th6) {
        N.MLlibBXh(z16, th6);
    }

    public static void org_chromium_base_JavaExceptionReporter_reportJavaStackTrace(String str) {
        N.MmS4zlEt(str);
    }

    public static void org_chromium_base_JavaHandlerThread_initializeThread(long j16, long j17) {
        N.MJcct7gJ(j16, j17);
    }

    public static void org_chromium_base_JavaHandlerThread_onLooperStopped(long j16) {
        N.MYwg$x8E(j16);
    }

    public static void org_chromium_base_MemoryPressureListener_onMemoryPressure(int i16) {
        N.MZJzyjAa(i16);
    }

    public static void org_chromium_base_PathService_override(int i16, String str) {
        N.M6H_IiaF(i16, str);
    }

    public static void org_chromium_base_PowerMonitor_onBatteryChargingChanged() {
        N.MCImhGql();
    }

    public static void org_chromium_base_PowerMonitor_onThermalStatusChanged(int i16) {
        N.MQNVaF2F(i16);
    }

    public static void org_chromium_base_SysUtils_logPageFaultCountToTracing() {
        N.MOXOasS5();
    }

    public static void org_chromium_base_TraceEvent_addViewDump(int i16, int i17, boolean z16, boolean z17, String str, String str2, long j16) {
        N.MmnP6i1r(i16, i17, z16, z17, str, str2, j16);
    }

    public static void org_chromium_base_TraceEvent_begin(String str, String str2) {
        N.M9XfPu17(str, str2);
    }

    public static void org_chromium_base_TraceEvent_beginToplevel(String str) {
        N.M_y76mct(str);
    }

    public static void org_chromium_base_TraceEvent_beginWithIntArg(String str, int i16) {
        N.MfyKGfoR(str, i16);
    }

    public static void org_chromium_base_TraceEvent_end(String str, String str2, long j16) {
        N.Mw73xTww(str, str2, j16);
    }

    public static void org_chromium_base_TraceEvent_endToplevel(String str) {
        N.MLJecZJ9(str);
    }

    public static void org_chromium_base_TraceEvent_finishAsync(String str, long j16) {
        N.MffNhCLU(str, j16);
    }

    public static void org_chromium_base_TraceEvent_initViewHierarchyDump(long j16, Object obj) {
        N.Ml5G_GLY(j16, obj);
    }

    public static void org_chromium_base_TraceEvent_instant(String str, String str2) {
        N.ML40H8ed(str, str2);
    }

    public static void org_chromium_base_TraceEvent_instantAndroidIPC(String str, long j16) {
        N.MgOW0Igo(str, j16);
    }

    public static void org_chromium_base_TraceEvent_instantAndroidToolbar(int i16, int i17, int i18) {
        N.MtoXPJsu(i16, i17, i18);
    }

    public static void org_chromium_base_TraceEvent_registerEnabledObserver() {
        N.MFFzPOVw();
    }

    public static long org_chromium_base_TraceEvent_startActivityDump(String str, long j16) {
        return N.MwX2YEhL(str, j16);
    }

    public static void org_chromium_base_TraceEvent_startAsync(String str, long j16) {
        N.MHopMqLX(str, j16);
    }

    public static boolean org_chromium_base_TraceEvent_viewHierarchyDumpEnabled() {
        return N.MnfJQqTB();
    }

    public static void org_chromium_base_TraceEvent_webViewStartupStage1(long j16, long j17) {
        N.MkM80XCq(j16, j17);
    }

    public static void org_chromium_base_TraceEvent_webViewStartupStage2(long j16, long j17, boolean z16) {
        N.MaLi67Df(j16, j17, z16);
    }

    public static void org_chromium_base_TraceEvent_webViewStartupTotalFactoryInit(long j16, long j17) {
        N.MsUcOjxl(j16, j17);
    }

    public static void org_chromium_base_jank_1tracker_JankMetricUMARecorder_recordJankMetrics(long[] jArr, boolean[] zArr, long j16, long j17, int i16) {
        N.MJ46uzUz(jArr, zArr, j16, j17, i16);
    }

    public static boolean org_chromium_base_library_1loader_LibraryLoader_libraryLoaded(int i16) {
        return N.M81WqFvs(i16);
    }

    public static void org_chromium_base_library_1loader_LibraryPrefetcher_forkAndPrefetchNativeLibrary() {
        N.MUjpxN8d();
    }

    public static int org_chromium_base_library_1loader_LibraryPrefetcher_percentageOfResidentNativeLibraryCode() {
        return N.MdFgVRJJ();
    }

    public static void org_chromium_base_library_1loader_LibraryPrefetcher_periodicallyCollectResidency() {
        N.MLXZo1U6();
    }

    public static long org_chromium_base_metrics_NativeUmaRecorder_addActionCallbackForTesting(Object obj) {
        return N.MEfoV$c9_ForTesting(obj);
    }

    public static long org_chromium_base_metrics_NativeUmaRecorder_createHistogramSnapshotForTesting() {
        return N.MlZcyPle_ForTesting();
    }

    public static void org_chromium_base_metrics_NativeUmaRecorder_destroyHistogramSnapshotForTesting(long j16) {
        N.MqHgOQAN_ForTesting(j16);
    }

    public static long[] org_chromium_base_metrics_NativeUmaRecorder_getHistogramSamplesForTesting(String str) {
        return N.MDr5ROsj_ForTesting(str);
    }

    public static int org_chromium_base_metrics_NativeUmaRecorder_getHistogramTotalCountForTesting(String str, long j16) {
        return N.MP$RSyC4_ForTesting(str, j16);
    }

    public static int org_chromium_base_metrics_NativeUmaRecorder_getHistogramValueCountForTesting(String str, int i16, long j16) {
        return N.M_1WxmXI_ForTesting(str, i16, j16);
    }

    public static long org_chromium_base_metrics_NativeUmaRecorder_recordBooleanHistogram(String str, long j16, boolean z16) {
        return N.MtKTTHie(str, j16, z16);
    }

    public static long org_chromium_base_metrics_NativeUmaRecorder_recordExponentialHistogram(String str, long j16, int i16, int i17, int i18, int i19) {
        return N.MILRV9Ch(str, j16, i16, i17, i18, i19);
    }

    public static long org_chromium_base_metrics_NativeUmaRecorder_recordLinearHistogram(String str, long j16, int i16, int i17, int i18, int i19) {
        return N.M$oMD214(str, j16, i16, i17, i18, i19);
    }

    public static long org_chromium_base_metrics_NativeUmaRecorder_recordSparseHistogram(String str, long j16, int i16) {
        return N.Mk1ai9mx(str, j16, i16);
    }

    public static void org_chromium_base_metrics_NativeUmaRecorder_recordUserAction(String str, long j16) {
        N.MTDsfZGe(str, j16);
    }

    public static void org_chromium_base_metrics_NativeUmaRecorder_removeActionCallbackForTesting(long j16) {
        N.MUBbgum1_ForTesting(j16);
    }

    public static String org_chromium_base_metrics_StatisticsRecorderAndroid_toJson(int i16) {
        return N.MvO$oy3r(i16);
    }

    public static boolean org_chromium_base_task_TaskRunnerImpl_belongsToCurrentThread(long j16) {
        return N.MdFi6sVQ(j16);
    }

    public static void org_chromium_base_task_TaskRunnerImpl_destroy(long j16) {
        N.MERCiIV8(j16);
    }

    public static long org_chromium_base_task_TaskRunnerImpl_init(int i16, int i17) {
        return N.M5_IQXaH(i16, i17);
    }

    public static void org_chromium_base_task_TaskRunnerImpl_postDelayedTask(long j16, Object obj, long j17, String str) {
        N.MGnQU$47(j16, obj, j17, str);
    }

    public static String org_chromium_net_GURLUtils_getOrigin(String str) {
        return N.MpCt7siL(str);
    }

    public static void org_chromium_net_HttpNegotiateAuthenticator_setResult(long j16, Object obj, int i16, String str) {
        N.M0s8NeYn(j16, obj, i16, str);
    }

    public static boolean org_chromium_net_HttpUtil_isAllowedHeader(String str, String str2) {
        return N.MorcXgQd(str, str2);
    }

    public static void org_chromium_net_NetworkActiveNotifier_notifyOfDefaultNetworkActive(long j16) {
        N.MSZPA7qE(j16);
    }

    public static void org_chromium_net_NetworkChangeNotifier_notifyConnectionCostChanged(long j16, Object obj, int i16) {
        N.Mg0W7eRL(j16, obj, i16);
    }

    public static void org_chromium_net_NetworkChangeNotifier_notifyConnectionTypeChanged(long j16, Object obj, int i16, long j17) {
        N.MbPIImnU(j16, obj, i16, j17);
    }

    public static void org_chromium_net_NetworkChangeNotifier_notifyMaxBandwidthChanged(long j16, Object obj, int i16) {
        N.Mt26m31j(j16, obj, i16);
    }

    public static void org_chromium_net_NetworkChangeNotifier_notifyOfNetworkConnect(long j16, Object obj, long j17, int i16) {
        N.MBT1i5cd(j16, obj, j17, i16);
    }

    public static void org_chromium_net_NetworkChangeNotifier_notifyOfNetworkDisconnect(long j16, Object obj, long j17) {
        N.MDpuHJTB(j16, obj, j17);
    }

    public static void org_chromium_net_NetworkChangeNotifier_notifyOfNetworkSoonToDisconnect(long j16, Object obj, long j17) {
        N.MiJIMrTb(j16, obj, j17);
    }

    public static void org_chromium_net_NetworkChangeNotifier_notifyPurgeActiveNetworkList(long j16, Object obj, long[] jArr) {
        N.MpF$179U(j16, obj, jArr);
    }

    public static void org_chromium_net_ProxyChangeListener_proxySettingsChanged(long j16, Object obj) {
        N.MCIk73GZ(j16, obj);
    }

    public static void org_chromium_net_ProxyChangeListener_proxySettingsChangedTo(long j16, Object obj, String str, int i16, String str2, String[] strArr) {
        N.MyoFZt$2(j16, obj, str, i16, str2, strArr);
    }

    public static void org_chromium_net_X509Util_notifyClientCertStoreChanged() {
        N.MJdorYDE();
    }

    public static void org_chromium_net_X509Util_notifyTrustStoreChanged() {
        N.M6C2IQIc();
    }

    public static long org_chromium_net_impl_CronetBidirectionalStream_createBidirectionalStream(Object obj, long j16, boolean z16, boolean z17, int i16, boolean z18, int i17, long j17) {
        return N.MqTDYvZd(obj, j16, z16, z17, i16, z18, i17, j17);
    }

    public static void org_chromium_net_impl_CronetBidirectionalStream_destroy(long j16, Object obj, boolean z16) {
        N.MS2l1kNx(j16, obj, z16);
    }

    public static boolean org_chromium_net_impl_CronetBidirectionalStream_readData(long j16, Object obj, Object obj2, int i16, int i17) {
        return N.Md_rPmgC(j16, obj, obj2, i16, i17);
    }

    public static void org_chromium_net_impl_CronetBidirectionalStream_sendRequestHeaders(long j16, Object obj) {
        N.MGLIR7Sc(j16, obj);
    }

    public static int org_chromium_net_impl_CronetBidirectionalStream_start(long j16, Object obj, String str, int i16, String str2, String[] strArr, boolean z16) {
        return N.McDUim_I(j16, obj, str, i16, str2, strArr, z16);
    }

    public static boolean org_chromium_net_impl_CronetBidirectionalStream_writevData(long j16, Object obj, Object[] objArr, int[] iArr, int[] iArr2, boolean z16) {
        return N.MwJCBTMQ(j16, obj, objArr, iArr, iArr2, z16);
    }

    public static void org_chromium_net_impl_CronetLibraryLoader_cronetInitOnInitThread() {
        N.MROCxiBo();
    }

    public static String org_chromium_net_impl_CronetLibraryLoader_getCronetVersion() {
        return N.M6xubM8G();
    }

    public static void org_chromium_net_impl_CronetLibraryLoader_setMinLogLevel(int i16) {
        N.Mrxu2pQS(i16);
    }

    public static long org_chromium_net_impl_CronetUploadDataStream_attachUploadDataToRequest(Object obj, long j16, long j17) {
        return N.MA4X1aZa(obj, j16, j17);
    }

    public static long org_chromium_net_impl_CronetUploadDataStream_createAdapterForTesting(Object obj) {
        return N.MnDEFloP_ForTesting(obj);
    }

    public static long org_chromium_net_impl_CronetUploadDataStream_createUploadDataStreamForTesting(Object obj, long j16, long j17) {
        return N.MymnNC4__ForTesting(obj, j16, j17);
    }

    public static void org_chromium_net_impl_CronetUploadDataStream_destroy(long j16) {
        N.MMW1G0N1(j16);
    }

    public static void org_chromium_net_impl_CronetUploadDataStream_onReadSucceeded(long j16, Object obj, int i16, boolean z16) {
        N.MpWH3VIr(j16, obj, i16, z16);
    }

    public static void org_chromium_net_impl_CronetUploadDataStream_onRewindSucceeded(long j16, Object obj) {
        N.MFpRjSMv(j16, obj);
    }

    public static void org_chromium_net_impl_CronetUrlRequestContext_addPkp(long j16, String str, byte[][] bArr, boolean z16, long j17) {
        N.Muq3ic6p(j16, str, bArr, z16, j17);
    }

    public static void org_chromium_net_impl_CronetUrlRequestContext_addQuicHint(long j16, String str, int i16, int i17) {
        N.MyRIv1Ij(j16, str, i16, i17);
    }

    public static void org_chromium_net_impl_CronetUrlRequestContext_configureNetworkQualityEstimatorForTesting(long j16, Object obj, boolean z16, boolean z17, boolean z18) {
        N.M6sIJDgy_ForTesting(j16, obj, z16, z17, z18);
    }

    public static long org_chromium_net_impl_CronetUrlRequestContext_createRequestContextAdapter(long j16) {
        return N.M135Cu0D(j16);
    }

    public static long org_chromium_net_impl_CronetUrlRequestContext_createRequestContextConfig(byte[] bArr) {
        return N.MB3ntV7V(bArr);
    }

    public static void org_chromium_net_impl_CronetUrlRequestContext_destroy(long j16, Object obj) {
        N.MeBvNXm5(j16, obj);
    }

    public static boolean org_chromium_net_impl_CronetUrlRequestContext_getEnableTelemetry(long j16, Object obj) {
        return N.MjAZnhE4(j16, obj);
    }

    public static byte[] org_chromium_net_impl_CronetUrlRequestContext_getHistogramDeltas() {
        return N.M7CZ_Klr();
    }

    public static void org_chromium_net_impl_CronetUrlRequestContext_initRequestContextOnInitThread(long j16, Object obj) {
        N.M6Dz0nZ5(j16, obj);
    }

    public static void org_chromium_net_impl_CronetUrlRequestContext_provideRTTObservations(long j16, Object obj, boolean z16) {
        N.MpnFLFF2(j16, obj, z16);
    }

    public static void org_chromium_net_impl_CronetUrlRequestContext_provideThroughputObservations(long j16, Object obj, boolean z16) {
        N.MnPUhNKP(j16, obj, z16);
    }

    public static void org_chromium_net_impl_CronetUrlRequestContext_startNetLogToDisk(long j16, Object obj, String str, boolean z16, int i16) {
        N.MTULt02u(j16, obj, str, z16, i16);
    }

    public static boolean org_chromium_net_impl_CronetUrlRequestContext_startNetLogToFile(long j16, Object obj, String str, boolean z16) {
        return N.MgwJQAH1(j16, obj, str, z16);
    }

    public static void org_chromium_net_impl_CronetUrlRequestContext_stopNetLog(long j16, Object obj) {
        N.MKFm_qQ7(j16, obj);
    }

    public static boolean org_chromium_net_impl_CronetUrlRequest_addRequestHeader(long j16, Object obj, String str, String str2) {
        return N.MvHusd1J(j16, obj, str, str2);
    }

    public static long org_chromium_net_impl_CronetUrlRequest_createRequestAdapter(Object obj, long j16, String str, int i16, boolean z16, boolean z17, boolean z18, int i17, boolean z19, int i18, int i19, long j17) {
        return N.MuOIsMvf(obj, j16, str, i16, z16, z17, z18, i17, z19, i18, i19, j17);
    }

    public static void org_chromium_net_impl_CronetUrlRequest_destroy(long j16, Object obj, boolean z16) {
        N.M4znfYdB(j16, obj, z16);
    }

    public static void org_chromium_net_impl_CronetUrlRequest_followDeferredRedirect(long j16, Object obj) {
        N.Mhp54Oqs(j16, obj);
    }

    public static void org_chromium_net_impl_CronetUrlRequest_getStatus(long j16, Object obj, Object obj2) {
        N.MgIIMpT9(j16, obj, obj2);
    }

    public static boolean org_chromium_net_impl_CronetUrlRequest_readData(long j16, Object obj, Object obj2, int i16, int i17) {
        return N.MfCxA8r3(j16, obj, obj2, i16, i17);
    }

    public static boolean org_chromium_net_impl_CronetUrlRequest_setHttpMethod(long j16, Object obj, String str) {
        return N.M51RPBJe(j16, obj, str);
    }

    public static void org_chromium_net_impl_CronetUrlRequest_start(long j16, Object obj) {
        N.MabZ5m6r(j16, obj);
    }

    public static void org_chromium_net_mm_CronetJsBinding_cancelAllRequests(long j16) {
        N.MTHIRrV3(j16);
    }

    public static void org_chromium_net_mm_CronetJsBinding_destroy(long j16) {
        N.Mr2MmWUZ(j16);
    }

    public static long org_chromium_net_mm_CronetJsBinding_initCronetJsBinding(Object obj, long j16, long j17, long j18) {
        return N.MsmDK0Nf(obj, j16, j17, j18);
    }

    public static void org_chromium_net_mm_CronetJsBinding_setupConfig(long j16, String str, String str2, long j17, long j18, long j19, long j26, String str3, boolean z16) {
        N.MHxUAYRd(j16, str, str2, j17, j18, j19, j26, str3, z16);
    }

    public static void org_chromium_net_mm_CronetJsBinding_setupMemoryPressureListener() {
        N.MQhpfJji();
    }
}
