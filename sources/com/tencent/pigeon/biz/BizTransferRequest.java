package com.tencent.pigeon.biz;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oa.b;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\u001b\u0010\u0019\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JY\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"J\t\u0010#\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR#\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u00a8\u0006%"}, d2 = {"Lcom/tencent/pigeon/biz/BizTransferRequest;", "", "h5Url", "", "scope", "cgiUrl", b.METHOD, "", "reqHeaders", "", "reqBody", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/Map;Ljava/lang/String;)V", "getCgiUrl", "()Ljava/lang/String;", "getH5Url", "getMethod", "()J", "getReqBody", "getReqHeaders", "()Ljava/util/Map;", "getScope", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class BizTransferRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String cgiUrl;
    private final String h5Url;
    private final long method;
    private final String reqBody;
    private final Map<String, String> reqHeaders;
    private final String scope;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizTransferRequest$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizTransferRequest;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizTransferRequest fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj2;
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            String str3 = (String) obj3;
            Object obj4 = list.get(3);
            if (obj4 instanceof Integer) {
                jLongValue = ((Number) obj4).intValue();
            } else {
                o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj4).longValue();
            }
            return new BizTransferRequest(str, str2, str3, jLongValue, (Map) list.get(4), (String) list.get(5));
        }
    }

    public BizTransferRequest(String h5Url, String scope, String cgiUrl, long j16, Map<String, String> map, String str) {
        o.g(h5Url, "h5Url");
        o.g(scope, "scope");
        o.g(cgiUrl, "cgiUrl");
        this.h5Url = h5Url;
        this.scope = scope;
        this.cgiUrl = cgiUrl;
        this.method = j16;
        this.reqHeaders = map;
        this.reqBody = str;
    }

    public static /* synthetic */ BizTransferRequest copy$default(BizTransferRequest bizTransferRequest, String str, String str2, String str3, long j16, Map map, String str4, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = bizTransferRequest.h5Url;
        }
        if ((i16 & 2) != 0) {
            str2 = bizTransferRequest.scope;
        }
        String str5 = str2;
        if ((i16 & 4) != 0) {
            str3 = bizTransferRequest.cgiUrl;
        }
        String str6 = str3;
        if ((i16 & 8) != 0) {
            j16 = bizTransferRequest.method;
        }
        long j17 = j16;
        if ((i16 & 16) != 0) {
            map = bizTransferRequest.reqHeaders;
        }
        Map map2 = map;
        if ((i16 & 32) != 0) {
            str4 = bizTransferRequest.reqBody;
        }
        return bizTransferRequest.copy(str, str5, str6, j17, map2, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getH5Url() {
        return this.h5Url;
    }

    /* renamed from: component2, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCgiUrl() {
        return this.cgiUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final long getMethod() {
        return this.method;
    }

    public final Map<String, String> component5() {
        return this.reqHeaders;
    }

    /* renamed from: component6, reason: from getter */
    public final String getReqBody() {
        return this.reqBody;
    }

    public final BizTransferRequest copy(String h5Url, String scope, String cgiUrl, long j16, Map<String, String> reqHeaders, String reqBody) {
        o.g(h5Url, "h5Url");
        o.g(scope, "scope");
        o.g(cgiUrl, "cgiUrl");
        return new BizTransferRequest(h5Url, scope, cgiUrl, j16, reqHeaders, reqBody);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizTransferRequest)) {
            return false;
        }
        BizTransferRequest bizTransferRequest = (BizTransferRequest) other;
        return o.b(this.h5Url, bizTransferRequest.h5Url) && o.b(this.scope, bizTransferRequest.scope) && o.b(this.cgiUrl, bizTransferRequest.cgiUrl) && this.method == bizTransferRequest.method && o.b(this.reqHeaders, bizTransferRequest.reqHeaders) && o.b(this.reqBody, bizTransferRequest.reqBody);
    }

    public final String getCgiUrl() {
        return this.cgiUrl;
    }

    public final String getH5Url() {
        return this.h5Url;
    }

    public final long getMethod() {
        return this.method;
    }

    public final String getReqBody() {
        return this.reqBody;
    }

    public final Map<String, String> getReqHeaders() {
        return this.reqHeaders;
    }

    public final String getScope() {
        return this.scope;
    }

    public int hashCode() {
        int iHashCode = ((((((this.h5Url.hashCode() * 31) + this.scope.hashCode()) * 31) + this.cgiUrl.hashCode()) * 31) + Long.hashCode(this.method)) * 31;
        Map<String, String> map = this.reqHeaders;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.reqBody;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.h5Url, this.scope, this.cgiUrl, Long.valueOf(this.method), this.reqHeaders, this.reqBody);
    }

    public String toString() {
        return "BizTransferRequest(h5Url=" + this.h5Url + ", scope=" + this.scope + ", cgiUrl=" + this.cgiUrl + ", method=" + this.method + ", reqHeaders=" + this.reqHeaders + ", reqBody=" + this.reqBody + ')';
    }

    public /* synthetic */ BizTransferRequest(String str, String str2, String str3, long j16, Map map, String str4, int i16, i iVar) {
        this(str, str2, str3, j16, (i16 & 16) != 0 ? null : map, (i16 & 32) != 0 ? null : str4);
    }
}
