package com.tencent.mapsdk.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.map.tools.net.NetRequest;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.map.tools.net.processor.RequestProcessor;
import com.tencent.map.tools.net.processor.ResponseProcessor;
import com.tencent.mapsdk.shell.events.NetFlowEventModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class md implements RequestProcessor, ResponseProcessor {

    /* renamed from: b */
    private static final String f31850b = "NetFlow";

    /* renamed from: c */
    private static final boolean f31851c = false;

    /* renamed from: a */
    protected NetFlowEventModel f31852a;

    /* renamed from: d */
    private HashMap<String, String> f31853d;

    /* renamed from: e */
    private boolean f31854e;

    public md() {
        this.f31853d = new HashMap<>();
        this.f31854e = false;
    }

    private boolean a(String str) {
        Uri uri;
        String scheme;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || (scheme = uri.getScheme()) == null || !scheme.startsWith("http")) {
            return false;
        }
        String str2 = uri.getHost() + uri.getPath();
        if (!this.f31853d.containsKey(str2)) {
            Iterator<String> it = this.f31853d.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (str2.contains(next)) {
                    this.f31852a.bizType = this.f31853d.get(next);
                    this.f31854e = true;
                    break;
                }
            }
        } else {
            this.f31852a.bizType = this.f31853d.get(str2);
            this.f31854e = true;
        }
        return this.f31854e;
    }

    @Override // com.tencent.map.tools.net.processor.RequestProcessor
    public void onRequest(NetRequest netRequest) {
        Uri uri;
        String scheme;
        NetFlowEventModel netFlowEventModel = new NetFlowEventModel();
        this.f31852a = netFlowEventModel;
        netFlowEventModel.url = netRequest.url;
        netFlowEventModel.uploadFlow = r1.getBytes().length;
        if (netRequest.postData != null) {
            this.f31852a.uploadFlow += r0.length;
        }
        for (Map.Entry<String, String> entry : netRequest.mapHeaders.entrySet()) {
            this.f31852a.uploadFlow += entry.getKey().getBytes().length + entry.getValue().getBytes().length;
        }
        NetFlowEventModel netFlowEventModel2 = this.f31852a;
        netFlowEventModel2.uploadFlow = netFlowEventModel2.uploadFlow / 1000.0d;
        netFlowEventModel2.uploadFlow = Math.round(r1 * 1000.0d) / 1000.0d;
        this.f31852a.uploadTime = System.currentTimeMillis();
        String str = netRequest.url;
        boolean z16 = false;
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (scheme = uri.getScheme()) != null && scheme.startsWith("http")) {
            String str2 = uri.getHost() + uri.getPath();
            if (!this.f31853d.containsKey(str2)) {
                Iterator<String> it = this.f31853d.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String next = it.next();
                    if (str2.contains(next)) {
                        this.f31852a.bizType = this.f31853d.get(next);
                        this.f31854e = true;
                        break;
                    }
                }
            } else {
                this.f31852a.bizType = this.f31853d.get(str2);
                this.f31854e = true;
            }
            z16 = this.f31854e;
        }
        if (z16) {
            return;
        }
        this.f31852a.bizType = "";
    }

    public void onResponse(NetResponse netResponse) {
        if (netResponse.available()) {
            NetFlowEventModel netFlowEventModel = this.f31852a;
            netFlowEventModel.errorCode = netResponse.statusCode;
            if (netResponse.errorCode != 0) {
                if (netResponse.errorData != null) {
                    netFlowEventModel.downloadFlow = r6.length;
                } else {
                    netFlowEventModel.downloadFlow = -1.0d;
                }
            } else {
                if (netResponse.data != null) {
                    netFlowEventModel.downloadFlow = r6.length;
                } else {
                    netFlowEventModel.downloadFlow = -1.0d;
                }
            }
            netFlowEventModel.downloadFlow = netFlowEventModel.downloadFlow / 1000.0d;
            netFlowEventModel.downloadFlow = Math.round(r1 * 1000.0d) / 1000.0d;
        } else {
            this.f31852a.errorCode = -100;
        }
        this.f31852a.downloadTime = System.currentTimeMillis();
    }

    public md(HashMap<String, String> map) {
        HashMap<String, String> map2 = new HashMap<>();
        this.f31853d = map2;
        this.f31854e = false;
        map2.putAll(map);
    }
}
