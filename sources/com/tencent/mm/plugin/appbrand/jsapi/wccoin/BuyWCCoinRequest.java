package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u000b\b\u0002\u0018\u0000 32\u00020\u0001:\u00014B\t\b\u0016\u00a2\u0006\u0004\b0\u00101B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b0\u00102J\u0010\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0014J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016R\"\u0010\u0013\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0017\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\"\u0010\u001e\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010!\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b\"\u0004\b \u0010\u001dR\"\u0010$\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\"\u0010'\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010\u001a\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b&\u0010\u001dR\"\u0010)\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010\u001a\u001a\u0004\b(\u0010\u001b\"\u0004\b%\u0010\u001dR\"\u0010/\u001a\u00020*8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b\r\u0010-\"\u0004\b+\u0010.\u00a8\u00065"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/wccoin/BuyWCCoinRequest;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "getTaskClass", "Landroid/os/Parcel;", "parcel", "Loh5/f0;", "readParcel", "dest", "", "flags", "writeToParcel", "d", "I", "b", "()I", "l", "(I)V", "businessId", "e", "h", "r", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", "f", "Ljava/lang/String;", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "panelShowType", "g", "o", "mode", "c", "m", "customCount", "i", "q", "productId", "a", "agreementVersion", "", "n", "J", "()J", "(J)V", "diffWeCoinCount", "<init>", "()V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/wccoin/a", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class BuyWCCoinRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final a CREATOR = new a(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int businessId;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int scene;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String panelShowType;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mode;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    private String customCount;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String productId;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    private String agreementVersion;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    private long diffWeCoinCount;

    public BuyWCCoinRequest() {
        this.panelShowType = "";
        this.mode = "";
        this.customCount = "";
        this.productId = "";
        this.agreementVersion = "";
    }

    /* renamed from: a, reason: from getter */
    public final String getAgreementVersion() {
        return this.agreementVersion;
    }

    /* renamed from: b, reason: from getter */
    public final int getBusinessId() {
        return this.businessId;
    }

    /* renamed from: c, reason: from getter */
    public final String getCustomCount() {
        return this.customCount;
    }

    /* renamed from: d, reason: from getter */
    public final long getDiffWeCoinCount() {
        return this.diffWeCoinCount;
    }

    /* renamed from: e, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* renamed from: f, reason: from getter */
    public final String getPanelShowType() {
        return this.panelShowType;
    }

    /* renamed from: g, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return d.class;
    }

    /* renamed from: h, reason: from getter */
    public final int getScene() {
        return this.scene;
    }

    public final void i(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.agreementVersion = str;
    }

    public final void l(int i16) {
        this.businessId = i16;
    }

    public final void m(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.customCount = str;
    }

    public final void n(long j16) {
        this.diffWeCoinCount = j16;
    }

    public final void o(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.mode = str;
    }

    public final void p(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.panelShowType = str;
    }

    public final void q(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.productId = str;
    }

    public final void r(int i16) {
        this.scene = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.businessId = parcel.readInt();
        this.scene = parcel.readInt();
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        this.panelShowType = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        this.mode = string2;
        String string3 = parcel.readString();
        if (string3 == null) {
            string3 = "";
        }
        this.customCount = string3;
        String string4 = parcel.readString();
        if (string4 == null) {
            string4 = "";
        }
        this.productId = string4;
        String string5 = parcel.readString();
        this.agreementVersion = string5 != null ? string5 : "";
        this.diffWeCoinCount = parcel.readLong();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeInt(this.businessId);
        dest.writeInt(this.scene);
        dest.writeString(this.panelShowType);
        dest.writeString(this.mode);
        dest.writeString(this.customCount);
        dest.writeString(this.productId);
        dest.writeString(this.agreementVersion);
        dest.writeLong(this.diffWeCoinCount);
    }

    public BuyWCCoinRequest(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.panelShowType = "";
        this.mode = "";
        this.customCount = "";
        this.productId = "";
        this.agreementVersion = "";
        readParcel(parcel);
    }
}
