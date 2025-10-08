package com.tencent.pigeon.flutter_voip_status;

import gl.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/pigeon/flutter_voip_status/GetFinderImageFileRequest;", "", d4.COL_USERNAME, "", "url", "urlToken", "decodeKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDecodeKey", "()Ljava/lang/String;", "getUrl", "getUrlToken", "getUsername", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class GetFinderImageFileRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String decodeKey;
    private final String url;
    private final String urlToken;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip_status/GetFinderImageFileRequest$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_voip_status/GetFinderImageFileRequest;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final GetFinderImageFileRequest fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            Object obj4 = list.get(3);
            o.e(obj4, "null cannot be cast to non-null type kotlin.String");
            return new GetFinderImageFileRequest((String) obj, (String) obj2, (String) obj3, (String) obj4);
        }
    }

    public GetFinderImageFileRequest(String username, String url, String urlToken, String decodeKey) {
        o.g(username, "username");
        o.g(url, "url");
        o.g(urlToken, "urlToken");
        o.g(decodeKey, "decodeKey");
        this.username = username;
        this.url = url;
        this.urlToken = urlToken;
        this.decodeKey = decodeKey;
    }

    public static /* synthetic */ GetFinderImageFileRequest copy$default(GetFinderImageFileRequest getFinderImageFileRequest, String str, String str2, String str3, String str4, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = getFinderImageFileRequest.username;
        }
        if ((i16 & 2) != 0) {
            str2 = getFinderImageFileRequest.url;
        }
        if ((i16 & 4) != 0) {
            str3 = getFinderImageFileRequest.urlToken;
        }
        if ((i16 & 8) != 0) {
            str4 = getFinderImageFileRequest.decodeKey;
        }
        return getFinderImageFileRequest.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUrlToken() {
        return this.urlToken;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDecodeKey() {
        return this.decodeKey;
    }

    public final GetFinderImageFileRequest copy(String username, String url, String urlToken, String decodeKey) {
        o.g(username, "username");
        o.g(url, "url");
        o.g(urlToken, "urlToken");
        o.g(decodeKey, "decodeKey");
        return new GetFinderImageFileRequest(username, url, urlToken, decodeKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetFinderImageFileRequest)) {
            return false;
        }
        GetFinderImageFileRequest getFinderImageFileRequest = (GetFinderImageFileRequest) other;
        return o.b(this.username, getFinderImageFileRequest.username) && o.b(this.url, getFinderImageFileRequest.url) && o.b(this.urlToken, getFinderImageFileRequest.urlToken) && o.b(this.decodeKey, getFinderImageFileRequest.decodeKey);
    }

    public final String getDecodeKey() {
        return this.decodeKey;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlToken() {
        return this.urlToken;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (((((this.username.hashCode() * 31) + this.url.hashCode()) * 31) + this.urlToken.hashCode()) * 31) + this.decodeKey.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(this.username, this.url, this.urlToken, this.decodeKey);
    }

    public String toString() {
        return "GetFinderImageFileRequest(username=" + this.username + ", url=" + this.url + ", urlToken=" + this.urlToken + ", decodeKey=" + this.decodeKey + ')';
    }
}
