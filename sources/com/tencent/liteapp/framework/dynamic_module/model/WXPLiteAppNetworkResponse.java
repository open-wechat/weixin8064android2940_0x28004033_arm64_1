package com.tencent.liteapp.framework.dynamic_module.model;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ic.a;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c1;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b#\u0010$J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016J\t\u0010\u0007\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tH\u00c6\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0006H\u00d6\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u00d6\u0003R\u0017\u0010\u000b\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR0\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"\u00a8\u0006%"}, d2 = {"Lcom/tencent/liteapp/framework/dynamic_module/model/WXPLiteAppNetworkResponse;", "Lic/a;", "", "", "", "toMap", "", "component1", "component2", "Ljava/nio/ByteBuffer;", "component3", "errCode", "errMsg", "data", "copy", "toString", "hashCode", "other", "", "equals", "I", "getErrCode", "()I", "Ljava/lang/String;", "getErrMsg", "()Ljava/lang/String;", "Ljava/nio/ByteBuffer;", "getData", "()Ljava/nio/ByteBuffer;", TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, "Ljava/util/Map;", "getExtraInfo", "()Ljava/util/Map;", "setExtraInfo", "(Ljava/util/Map;)V", "<init>", "(ILjava/lang/String;Ljava/nio/ByteBuffer;)V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final /* data */ class WXPLiteAppNetworkResponse extends a {
    private final ByteBuffer data;
    private final int errCode;
    private final String errMsg;
    private Map<String, String> extraInfo;

    public WXPLiteAppNetworkResponse(int i16, String errMsg, ByteBuffer byteBuffer) {
        o.g(errMsg, "errMsg");
        this.errCode = i16;
        this.errMsg = errMsg;
        this.data = byteBuffer;
    }

    public static /* synthetic */ WXPLiteAppNetworkResponse copy$default(WXPLiteAppNetworkResponse wXPLiteAppNetworkResponse, int i16, String str, ByteBuffer byteBuffer, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i16 = wXPLiteAppNetworkResponse.errCode;
        }
        if ((i17 & 2) != 0) {
            str = wXPLiteAppNetworkResponse.errMsg;
        }
        if ((i17 & 4) != 0) {
            byteBuffer = wXPLiteAppNetworkResponse.data;
        }
        return wXPLiteAppNetworkResponse.copy(i16, str, byteBuffer);
    }

    /* renamed from: component1, reason: from getter */
    public final int getErrCode() {
        return this.errCode;
    }

    /* renamed from: component2, reason: from getter */
    public final String getErrMsg() {
        return this.errMsg;
    }

    /* renamed from: component3, reason: from getter */
    public final ByteBuffer getData() {
        return this.data;
    }

    public final WXPLiteAppNetworkResponse copy(int errCode, String errMsg, ByteBuffer data) {
        o.g(errMsg, "errMsg");
        return new WXPLiteAppNetworkResponse(errCode, errMsg, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WXPLiteAppNetworkResponse)) {
            return false;
        }
        WXPLiteAppNetworkResponse wXPLiteAppNetworkResponse = (WXPLiteAppNetworkResponse) other;
        return this.errCode == wXPLiteAppNetworkResponse.errCode && o.b(this.errMsg, wXPLiteAppNetworkResponse.errMsg) && o.b(this.data, wXPLiteAppNetworkResponse.data);
    }

    public final ByteBuffer getData() {
        return this.data;
    }

    public final int getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.errCode) * 31) + this.errMsg.hashCode()) * 31;
        ByteBuffer byteBuffer = this.data;
        return iHashCode + (byteBuffer == null ? 0 : byteBuffer.hashCode());
    }

    public final void setExtraInfo(Map<String, String> map) {
        this.extraInfo = map;
    }

    @Override // ic.a
    public Map<String, Object> toMap() {
        Map<String, Object> mapK = c1.k(new l("errCode", Integer.valueOf(this.errCode)), new l("errMsg", this.errMsg));
        ByteBuffer byteBuffer = this.data;
        if (byteBuffer != null) {
            mapK.put("data", byteBuffer);
        }
        Map<String, String> map = this.extraInfo;
        if (map != null) {
            mapK.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, map);
        }
        return mapK;
    }

    public String toString() {
        return "WXPLiteAppNetworkResponse(errCode=" + this.errCode + ", errMsg=" + this.errMsg + ", data=" + this.data + ')';
    }
}
