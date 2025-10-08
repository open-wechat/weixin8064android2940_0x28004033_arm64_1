package com.tencent.mm.matrix.report;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.matrix.o;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import ml0.l;
import org.json.JSONObject;
import vi.j;
import yh.d0;

/* loaded from: classes11.dex */
public class DynamicMatrixReportBroadcast extends BroadcastReceiver {

    /* renamed from: a */
    public static DynamicMatrixReportBroadcast f64834a;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            j.b("Matrix.DynamicMatrixReportBroadcast", "MatrixReportBroadcast intent == null", new Object[0]);
            return;
        }
        String strL = c2.l(intent, "tag");
        String strL2 = c2.l(intent, "key");
        int iG = c2.g(intent, "type", 0);
        String strL3 = c2.l(intent, "value");
        String strL4 = c2.l(intent, AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
        d0 d0Var = new d0();
        d0Var.f436677b = strL;
        d0Var.f436678c = strL2;
        d0Var.f436676a = iG;
        try {
            d0Var.f436679d = new JSONObject(strL3);
            l lVar = o.INSTANCE.f64824d;
            if (lVar != null) {
                lVar.e(d0Var, strL4);
            }
        } catch (Throwable th6) {
            m2.e("Matrix.DynamicMatrixReportBroadcast", "parse json error : " + th6.getMessage(), null);
        }
    }
}
