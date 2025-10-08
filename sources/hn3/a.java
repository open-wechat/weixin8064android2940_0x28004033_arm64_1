package hn3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import go3.a2;
import iw1.d0;
import iw1.e0;
import nt0.w1;
import rg0.j1;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a */
    public static r4 f263431a = null;

    /* renamed from: b */
    public static boolean f263432b = true;

    /* renamed from: c */
    public static boolean f263433c = true;

    /* renamed from: d */
    public static int f263434d = 4;

    /* renamed from: e */
    public static boolean f263435e = false;

    /* renamed from: f */
    public static int f263436f = 20;

    /* renamed from: g */
    public static int f263437g = 12;

    /* renamed from: h */
    public static int f263438h = 1;

    /* renamed from: i */
    public static int f263439i = 1;

    /* renamed from: j */
    public static boolean f263440j = true;

    /* renamed from: k */
    public static int f263441k = 0;

    /* renamed from: l */
    public static int f263442l = 0;

    /* renamed from: m */
    public static boolean f263443m = false;

    /* renamed from: n */
    public static boolean f263444n = true;

    static {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_image_ocr_disable, 0);
        if (iSa == 1) {
            f263432b = false;
        }
        int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_merge_scan_product_skip_frame_count, 4);
        if (iSa2 > 0) {
            f263434d = iSa2;
        }
        int iSa3 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_merge_upload_image_encode_type, 1);
        if (iSa3 == 1 || iSa3 == 2) {
            f263439i = iSa3;
        }
        int iSa4 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_merge_origin_image_encode_type, 1);
        if (iSa3 == 1 || iSa3 == 2) {
            f263438h = iSa4;
        }
        f263441k = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_merge_scan_similar_threshold, 15);
        f263442l = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_merge_scan_similar_post_threshold, 15);
        f263443m = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_scan_merge_scan_pre_similar_filter, false);
        f263444n = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_scan_merge_scan_post_similar_filter, true);
        if (f263438h == 2 && f263439i == 1) {
            m2.s("MicroMsg.ScanClientConfigManager", "force set encodeImageType: wxam", null);
            f263439i = 2;
        }
        int iSa5 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_merge_disable_image_detect_by_server, 0);
        int iSa6 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_merge_scan_no_result_frame_count_limit, 20);
        if (iSa5 == 1) {
            f263435e = true;
        }
        if (iSa6 > 0) {
            f263436f = iSa6;
        }
        int iSa7 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_merge_scan_no_model_frame_count_limit, 12);
        if (iSa7 > 0) {
            f263437g = iSa7;
        }
        f263440j = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_scan_merge_enable_skip_framge_by_sensor, 1) == 1;
        a();
        m2.j("MicroMsg.ScanClientConfigManager", "updateScanProductConfig config", null);
        m2.j("MicroMsg.ScanClientConfigManager", "ScanClientConfigManager init disableImageOCR config: " + iSa + ", enableImageOCR: " + f263432b + ", configEncodeImageType: " + iSa3 + ", scanProductEncodeImageType: " + f263439i + ", configOriginImageType: " + iSa4 + ", scanProductOriginImageType: " + f263438h + ", skipFrameCount: " + f263434d + ", configDisableServerDetect: " + iSa5 + ", disableImageDetectByServer: " + f263435e + ", configScanNoResultFrame: " + iSa6 + ", scanNoResultFrameCountLimit: " + f263436f + ", enableScanProductSkipFrameBySensor:" + f263440j, "scanNoModelFrameCountLimit:" + f263437g);
        try {
            boolean zA = j1.a();
            m2.j("MicroMsg.ScanClientConfigManager", "initMMKV %s, mmkv: %s", Boolean.valueOf(zA), f263431a);
            if (zA && f263431a == null) {
                f263431a = r4.H(w1.s() + "_scan_client_config_mmkv");
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanClientConfigManager", e16, "checkInitMMKV exception", new Object[0]);
        }
    }

    public static final void a() {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.scan_goods_tabmerge_param, 0);
        if (iSa == 0) {
            f263433c = true;
            a2 a2Var = a2.f254818a;
            String str = z.f182616a;
            m2.j("MicroMsg.ScanClientConfigManager", "updateEnableScanCodeAndProductCombine enable: " + f263433c, null);
            return;
        }
        if (iSa == 1) {
            f263433c = true;
        } else if (iSa == 2) {
            f263433c = false;
        }
        m2.j("MicroMsg.ScanClientConfigManager", "updateEnableScanCodeAndProductCombine update by expt, enable: " + f263433c + ", config: " + iSa, null);
    }
}
