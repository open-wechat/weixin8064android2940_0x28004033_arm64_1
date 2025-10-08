package lc5;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qbar.QbarNative$QbarAiModelParam;
import com.tencent.wechat.aff.iam_scan.d0;
import com.tencent.wechat.aff.iam_scan.m;
import com.tencent.wechat.aff.iam_scan.p;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.z;
import xm3.r;

/* loaded from: classes13.dex */
public abstract class f {
    public static final d0 a(r wxqBarAiModelParam) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        o.g(wxqBarAiModelParam, "wxqBarAiModelParam");
        QbarNative$QbarAiModelParam qbarNative$QbarAiModelParam = wxqBarAiModelParam.f425371b;
        d0 d0Var = new d0();
        String str6 = "";
        if (qbarNative$QbarAiModelParam == null || (str = qbarNative$QbarAiModelParam.detect_model_bin_path_) == null) {
            str = "";
        }
        d0Var.f202788d = str;
        d0Var.f202796o = qbarNative$QbarAiModelParam != null ? qbarNative$QbarAiModelParam.detectModelVersion : null;
        if (qbarNative$QbarAiModelParam == null || (str2 = qbarNative$QbarAiModelParam.superresolution_model_bin_path_) == null) {
            str2 = "";
        }
        d0Var.f202789e = str2;
        if (qbarNative$QbarAiModelParam == null || (str3 = qbarNative$QbarAiModelParam.superResolutionModelVersion) == null) {
            str3 = "";
        }
        d0Var.f202798q = str3;
        d0Var.f202790f = qbarNative$QbarAiModelParam != null ? qbarNative$QbarAiModelParam.enable_seg : false;
        if (qbarNative$QbarAiModelParam == null || (str4 = qbarNative$QbarAiModelParam.qbar_segmentation_model_path_) == null) {
            str4 = "";
        }
        d0Var.f202791g = str4;
        d0Var.f202794m = qbarNative$QbarAiModelParam != null ? qbarNative$QbarAiModelParam.det_model_use_fp16 : false;
        d0Var.f202792h = qbarNative$QbarAiModelParam != null ? qbarNative$QbarAiModelParam.enable_reverse_cls : false;
        if (qbarNative$QbarAiModelParam != null && (str5 = qbarNative$QbarAiModelParam.qbar_reverse_cls_model_path_) != null) {
            str6 = str5;
        }
        d0Var.f202793i = str6;
        int[] readers = wxqBarAiModelParam.f425374e;
        o.f(readers, "readers");
        boolean z16 = !(readers.length == 0);
        LinkedList linkedList = d0Var.f202800s;
        if (z16) {
            int[] readers2 = wxqBarAiModelParam.f425374e;
            o.f(readers2, "readers");
            linkedList.addAll(z.s0(readers2));
        }
        d0Var.f202801t = wxqBarAiModelParam.f425373d;
        LinkedList linkedList2 = d0Var.f202802u;
        linkedList2.clear();
        List list = wxqBarAiModelParam.f425375f;
        if (list != null) {
            linkedList2.addAll(list);
        }
        LinkedList linkedList3 = d0Var.f202803v;
        linkedList3.clear();
        List list2 = wxqBarAiModelParam.f425376g;
        if (list2 != null) {
            linkedList3.addAll(list2);
        }
        d0Var.f202804w = p.Android_CrossPlatform;
        d0Var.f202805x = wxqBarAiModelParam.f425370a == 0 ? m.SCAN_VIDEO : m.SCAN_FILE;
        StringBuilder sb6 = new StringBuilder("transformToScanQBarModelParams ScanQBarModelParams: {\ndetectModelPath: ");
        sb6.append(d0Var.f202788d);
        sb6.append(",\nsuperResolutionModelPath: ");
        sb6.append(d0Var.f202789e);
        sb6.append(",\nsegmentationModelPath: ");
        sb6.append(d0Var.f202791g);
        sb6.append(", enableSeg: ");
        sb6.append(d0Var.f202790f);
        sb6.append(",\nreverseClsModelPath: ");
        sb6.append(d0Var.f202793i);
        sb6.append(", enableReverseCls: ");
        sb6.append(d0Var.f202792h);
        sb6.append(",\nenableDetectFp16: ");
        sb6.append(d0Var.f202794m);
        sb6.append(",\nsupportReaderType: ");
        o.f(linkedList, "getSupportReaderType(...)");
        sb6.append(n0.e0(linkedList, ",", null, null, 0, null, null, 62, null));
        sb6.append(",\nblackInterval: ");
        sb6.append(d0Var.f202801t);
        sb6.append(",\nwhiteList: ");
        o.f(linkedList2, "getWhiteList(...)");
        sb6.append(n0.e0(linkedList2, ",", null, null, 0, null, null, 62, null));
        sb6.append(",\nblackList: ");
        o.f(linkedList3, "getBlackList(...)");
        sb6.append(n0.e0(linkedList3, ",", null, null, 0, null, null, 62, null));
        sb6.append(",\nscanMode: ");
        sb6.append(d0Var.f202805x);
        sb6.append("\n}");
        m2.j("MicroMsg.WXQBarAiModelParamUtils", sb6.toString(), null);
        return d0Var;
    }
}
