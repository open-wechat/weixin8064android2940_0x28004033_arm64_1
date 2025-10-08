package com.tencent.mm.plugin.finder.feed.model.internal;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import java.util.List;
import kotlin.Metadata;
import wq4.lt2;
import wq4.sr2;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B'\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\bK\u0010LR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b)\u0010&\"\u0004\b*\u0010(R$\u0010+\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00102\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u0010\u0006\u001a\u0004\b9\u0010\b\"\u0004\b:\u0010!R$\u0010<\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010B\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bB\u0010,\u001a\u0004\bC\u0010.\"\u0004\bD\u00100R$\u0010E\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bE\u0010,\u001a\u0004\bF\u0010.\"\u0004\bG\u00100R$\u0010H\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bH\u0010\u0019\u001a\u0004\bI\u0010\u001b\"\u0004\bJ\u0010\u001d\u00a8\u0006M"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/r0;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "errType", "I", "getErrType", "()I", "errCode", "getErrCode", "", "errMsg", "Ljava/lang/String;", "getErrMsg", "()Ljava/lang/String;", "", "incrementList", "Ljava/util/List;", "getIncrementList", "()Ljava/util/List;", "setIncrementList", "(Ljava/util/List;)V", "Lcom/tencent/mm/protobuf/g;", "lastBuffer", "Lcom/tencent/mm/protobuf/g;", "getLastBuffer", "()Lcom/tencent/mm/protobuf/g;", "setLastBuffer", "(Lcom/tencent/mm/protobuf/g;)V", "pullType", "getPullType", "setPullType", "(I)V", "", "hasMore", "Z", "getHasMore", "()Z", "setHasMore", "(Z)V", "isNeedClear", "setNeedClear", "request", "Ljava/lang/Object;", "getRequest", "()Ljava/lang/Object;", "setRequest", "(Ljava/lang/Object;)V", "Lwq4/sr2;", "bgmInfo", "Lwq4/sr2;", "getBgmInfo", "()Lwq4/sr2;", "setBgmInfo", "(Lwq4/sr2;)V", "refreshInterval", "getRefreshInterval", "setRefreshInterval", "Lwq4/lt2;", "adFeedInfo", "Lwq4/lt2;", "getAdFeedInfo", "()Lwq4/lt2;", "setAdFeedInfo", "(Lwq4/lt2;)V", "response", "getResponse", "setResponse", "cgiProfile", "getCgiProfile", "setCgiProfile", "asyncLoadInfoBuffer", "getAsyncLoadInfoBuffer", "setAsyncLoadInfoBuffer", "<init>", "(IILjava/lang/String;)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class IResponse<T extends r0> {
    private lt2 adFeedInfo;
    private com.tencent.mm.protobuf.g asyncLoadInfoBuffer;
    private sr2 bgmInfo;
    private Object cgiProfile;
    private final int errCode;
    private final String errMsg;
    private final int errType;
    private boolean hasMore;
    private List<? extends T> incrementList;
    private boolean isNeedClear;
    private com.tencent.mm.protobuf.g lastBuffer;
    private int pullType;
    private int refreshInterval;
    private Object request;
    private Object response;

    public IResponse() {
        this(0, 0, null, 7, null);
    }

    public final lt2 getAdFeedInfo() {
        return this.adFeedInfo;
    }

    public final com.tencent.mm.protobuf.g getAsyncLoadInfoBuffer() {
        return this.asyncLoadInfoBuffer;
    }

    public final sr2 getBgmInfo() {
        return this.bgmInfo;
    }

    public final Object getCgiProfile() {
        return this.cgiProfile;
    }

    public final int getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final int getErrType() {
        return this.errType;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<T> getIncrementList() {
        return this.incrementList;
    }

    public final com.tencent.mm.protobuf.g getLastBuffer() {
        return this.lastBuffer;
    }

    public final int getPullType() {
        return this.pullType;
    }

    public final int getRefreshInterval() {
        return this.refreshInterval;
    }

    public final Object getRequest() {
        return this.request;
    }

    public final Object getResponse() {
        return this.response;
    }

    /* renamed from: isNeedClear, reason: from getter */
    public final boolean getIsNeedClear() {
        return this.isNeedClear;
    }

    public final void setAdFeedInfo(lt2 lt2Var) {
        this.adFeedInfo = lt2Var;
    }

    public final void setAsyncLoadInfoBuffer(com.tencent.mm.protobuf.g gVar) {
        this.asyncLoadInfoBuffer = gVar;
    }

    public final void setBgmInfo(sr2 sr2Var) {
        this.bgmInfo = sr2Var;
    }

    public final void setCgiProfile(Object obj) {
        this.cgiProfile = obj;
    }

    public final void setHasMore(boolean z16) {
        this.hasMore = z16;
    }

    public final void setIncrementList(List<? extends T> list) {
        this.incrementList = list;
    }

    public final void setLastBuffer(com.tencent.mm.protobuf.g gVar) {
        this.lastBuffer = gVar;
    }

    public final void setNeedClear(boolean z16) {
        this.isNeedClear = z16;
    }

    public final void setPullType(int i16) {
        this.pullType = i16;
    }

    public final void setRefreshInterval(int i16) {
        this.refreshInterval = i16;
    }

    public final void setRequest(Object obj) {
        this.request = obj;
    }

    public final void setResponse(Object obj) {
        this.response = obj;
    }

    public IResponse(int i16, int i17, String str) {
        this.errType = i16;
        this.errCode = i17;
        this.errMsg = str;
        this.pullType = -1;
        this.hasMore = true;
        this.isNeedClear = true;
        this.refreshInterval = -1;
    }

    public /* synthetic */ IResponse(int i16, int i17, String str, int i18, kotlin.jvm.internal.i iVar) {
        this((i18 & 1) != 0 ? 0 : i16, (i18 & 2) != 0 ? 0 : i17, (i18 & 4) != 0 ? null : str);
    }
}
