package com.tencent.pigeon.flutter_voip_status;

import gl.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/pigeon/flutter_voip_status/GetTextStatusImageFileRequest;", "", d4.COL_USERNAME, "", "statusId", "url", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStatusId", "()Ljava/lang/String;", "getUrl", "getUsername", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class GetTextStatusImageFileRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String statusId;
    private final String url;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip_status/GetTextStatusImageFileRequest$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_voip_status/GetTextStatusImageFileRequest;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final GetTextStatusImageFileRequest fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            return new GetTextStatusImageFileRequest((String) obj, (String) obj2, (String) obj3);
        }
    }

    public GetTextStatusImageFileRequest(String username, String statusId, String url) {
        o.g(username, "username");
        o.g(statusId, "statusId");
        o.g(url, "url");
        this.username = username;
        this.statusId = statusId;
        this.url = url;
    }

    public static /* synthetic */ GetTextStatusImageFileRequest copy$default(GetTextStatusImageFileRequest getTextStatusImageFileRequest, String str, String str2, String str3, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = getTextStatusImageFileRequest.username;
        }
        if ((i16 & 2) != 0) {
            str2 = getTextStatusImageFileRequest.statusId;
        }
        if ((i16 & 4) != 0) {
            str3 = getTextStatusImageFileRequest.url;
        }
        return getTextStatusImageFileRequest.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStatusId() {
        return this.statusId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final GetTextStatusImageFileRequest copy(String username, String statusId, String url) {
        o.g(username, "username");
        o.g(statusId, "statusId");
        o.g(url, "url");
        return new GetTextStatusImageFileRequest(username, statusId, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetTextStatusImageFileRequest)) {
            return false;
        }
        GetTextStatusImageFileRequest getTextStatusImageFileRequest = (GetTextStatusImageFileRequest) other;
        return o.b(this.username, getTextStatusImageFileRequest.username) && o.b(this.statusId, getTextStatusImageFileRequest.statusId) && o.b(this.url, getTextStatusImageFileRequest.url);
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (((this.username.hashCode() * 31) + this.statusId.hashCode()) * 31) + this.url.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(this.username, this.statusId, this.url);
    }

    public String toString() {
        return "GetTextStatusImageFileRequest(username=" + this.username + ", statusId=" + this.statusId + ", url=" + this.url + ')';
    }
}
