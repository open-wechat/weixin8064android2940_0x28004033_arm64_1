package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.Bundle;
import com.tencent.map.tools.net.NetAdapter;
import com.tencent.map.tools.net.NetConfig;
import com.tencent.map.tools.net.NetRequest;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.map.tools.net.http.HttpProxyRule;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class lq implements NetAdapter {

    /* renamed from: b, reason: collision with root package name */
    private static final String f31782b = "NetImpl";

    /* renamed from: a, reason: collision with root package name */
    protected Bundle f31783a;

    /* renamed from: d, reason: collision with root package name */
    private boolean f31785d;

    /* renamed from: e, reason: collision with root package name */
    private List<HttpProxyRule> f31786e;

    /* renamed from: i, reason: collision with root package name */
    private String f31790i;

    /* renamed from: c, reason: collision with root package name */
    private boolean f31784c = true;

    /* renamed from: f, reason: collision with root package name */
    private final HashMap<String, String> f31787f = new HashMap<>();

    /* renamed from: g, reason: collision with root package name */
    private final HashSet<Class<? extends md>> f31788g = new HashSet<>();

    /* renamed from: h, reason: collision with root package name */
    private final HashMap<String, Map<String, String>> f31789h = new HashMap<>();

    private void a(boolean z16) {
        this.f31784c = z16;
    }

    private void b(boolean z16) {
        this.f31785d = z16;
    }

    public abstract NetResponse a(NetRequest netRequest);

    public abstract void a();

    public abstract NetResponse b(NetRequest netRequest);

    @Override // com.tencent.map.tools.net.NetAdapter
    public NetResponse doGet(NetRequest netRequest) {
        return a(netRequest);
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public NetResponse doPost(NetRequest netRequest) {
        return b(netRequest);
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public HashSet<Class<? extends md>> getNetFlowProcessor() {
        return this.f31788g;
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public HashMap<String, String> getNetFlowRuleList() {
        return this.f31787f;
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public List<HttpProxyRule> getProxyRuleList() {
        return this.f31786e;
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public HashMap<String, Map<String, String>> getRegionHostList() {
        return this.f31789h;
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public String getSecretKey() {
        return this.f31790i;
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public void initNet(Context context, NetConfig netConfig) {
        try {
            this.f31784c = netConfig.isForceHttps();
            this.f31785d = netConfig.isLogEnable();
            this.f31786e = netConfig.getProxyRuleList();
            this.f31787f.putAll(netConfig.getNetFlowRuleList());
            this.f31790i = netConfig.getSecretKey();
            this.f31788g.add(netConfig.getProcessor());
            HashMap<String, Map<String, String>> regionHostList = netConfig.getRegionHostList();
            if (regionHostList != null) {
                this.f31789h.putAll(regionHostList);
            }
            this.f31783a = netConfig.getArguments();
            a();
        } catch (Exception e16) {
            LogUtil.e(f31782b, "initNet error:" + e16.toString());
        }
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public boolean isForceHttps() {
        return this.f31784c;
    }

    @Override // com.tencent.map.tools.net.NetAdapter
    public boolean isLogEnable() {
        return this.f31785d;
    }

    private void a(List<HttpProxyRule> list) {
        this.f31786e = list;
    }

    private void b(String str) {
        this.f31790i = str;
    }

    private void a(HashMap<String, String> map) {
        this.f31787f.putAll(map);
    }

    private void b(HashMap<String, Map<String, String>> map) {
        if (map != null) {
            this.f31789h.putAll(map);
        }
    }

    private void a(Class<? extends md> cls) {
        this.f31788g.add(cls);
    }

    public static String a(String str) {
        if (str != null) {
            String[] strArrSplit = str.split(";");
            int length = strArrSplit.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                String str2 = strArrSplit[i16];
                if (str2.contains("charset")) {
                    String[] strArrSplit2 = str2.split("=");
                    if (strArrSplit2.length > 1) {
                        return strArrSplit2[1].trim();
                    }
                } else {
                    i16++;
                }
            }
        }
        return "GBK";
    }
}
