package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b0\b\u0002\u0018\u0000 ;2\u00020\u0001:\u0001<B\t\b\u0016\u00a2\u0006\u0004\b8\u00109B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b8\u0010:J\u0010\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0014J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0017\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\u001e\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\u000f\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\"\u0010%\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b#\u0010\u0011\"\u0004\b$\u0010\u0013R\"\u0010(\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010\u0019\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR\"\u0010+\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010\u000f\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010\u0013R\"\u0010-\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010\u000f\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b,\u0010\u0013R\"\u00100\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b/\u0010\u0013R\"\u00103\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b2\u0010\u0013R\"\u00105\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b4\u0010\u001b\"\u0004\b.\u0010\u001dR\"\u00107\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b6\u0010\u0011\"\u0004\b1\u0010\u0013\u00a8\u0006="}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/wccoin/ConsumeWCCoinRequest;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "getTaskClass", "Landroid/os/Parcel;", "parcel", "Loh5/f0;", "readParcel", "dest", "", "flags", "writeToParcel", "", "d", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "q", "(Ljava/lang/String;)V", "buff", "e", "r", "businessId", "f", "I", "h", "()I", BaseSwitches.V, "(I)V", "mode", "g", "i", "w", "productTitle", "l", "x", "productTitleInsufficient", "m", "y", "productWecoinPrice", "n", "z", "productWecoinRealPrice", "u", "consumeTipsWording", "o", "s", "consumeButtonTitle", "p", "t", "consumeButtonTitleInsufficient", "a", "agreementSelected", "b", "agreementString", "<init>", "()V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/wccoin/e", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class ConsumeWCCoinRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final e CREATOR = new e(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String buff;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String businessId;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mode;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String productTitle;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    private String productTitleInsufficient;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int productWecoinPrice;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    private String productWecoinRealPrice;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    private String consumeTipsWording;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String consumeButtonTitle;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String consumeButtonTitleInsufficient;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int agreementSelected;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    private String agreementString;

    public ConsumeWCCoinRequest() {
        this.buff = "";
        this.businessId = "";
        this.productTitle = "";
        this.productTitleInsufficient = "";
        this.productWecoinRealPrice = "";
        this.consumeTipsWording = "";
        this.consumeButtonTitle = "";
        this.consumeButtonTitleInsufficient = "";
        this.agreementSelected = -1;
        this.agreementString = "";
    }

    /* renamed from: a, reason: from getter */
    public final int getAgreementSelected() {
        return this.agreementSelected;
    }

    /* renamed from: b, reason: from getter */
    public final String getAgreementString() {
        return this.agreementString;
    }

    /* renamed from: c, reason: from getter */
    public final String getBuff() {
        return this.buff;
    }

    /* renamed from: d, reason: from getter */
    public final String getBusinessId() {
        return this.businessId;
    }

    /* renamed from: e, reason: from getter */
    public final String getConsumeButtonTitle() {
        return this.consumeButtonTitle;
    }

    /* renamed from: f, reason: from getter */
    public final String getConsumeButtonTitleInsufficient() {
        return this.consumeButtonTitleInsufficient;
    }

    /* renamed from: g, reason: from getter */
    public final String getConsumeTipsWording() {
        return this.consumeTipsWording;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return j.class;
    }

    /* renamed from: h, reason: from getter */
    public final int getMode() {
        return this.mode;
    }

    /* renamed from: i, reason: from getter */
    public final String getProductTitle() {
        return this.productTitle;
    }

    /* renamed from: l, reason: from getter */
    public final String getProductTitleInsufficient() {
        return this.productTitleInsufficient;
    }

    /* renamed from: m, reason: from getter */
    public final int getProductWecoinPrice() {
        return this.productWecoinPrice;
    }

    /* renamed from: n, reason: from getter */
    public final String getProductWecoinRealPrice() {
        return this.productWecoinRealPrice;
    }

    public final void o(int i16) {
        this.agreementSelected = i16;
    }

    public final void p(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.agreementString = str;
    }

    public final void q(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.buff = str;
    }

    public final void r(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.businessId = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        this.buff = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        this.businessId = string2;
        this.mode = parcel.readInt();
        String string3 = parcel.readString();
        if (string3 == null) {
            string3 = "";
        }
        this.productTitle = string3;
        String string4 = parcel.readString();
        if (string4 == null) {
            string4 = "";
        }
        this.productTitleInsufficient = string4;
        this.productWecoinPrice = parcel.readInt();
        String string5 = parcel.readString();
        if (string5 == null) {
            string5 = "";
        }
        this.productWecoinRealPrice = string5;
        String string6 = parcel.readString();
        if (string6 == null) {
            string6 = "";
        }
        this.consumeTipsWording = string6;
        String string7 = parcel.readString();
        if (string7 == null) {
            string7 = "";
        }
        this.consumeButtonTitle = string7;
        String string8 = parcel.readString();
        if (string8 == null) {
            string8 = "";
        }
        this.consumeButtonTitleInsufficient = string8;
        this.agreementSelected = parcel.readInt();
        String string9 = parcel.readString();
        this.agreementString = string9 != null ? string9 : "";
    }

    public final void s(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.consumeButtonTitle = str;
    }

    public final void t(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.consumeButtonTitleInsufficient = str;
    }

    public final void u(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.consumeTipsWording = str;
    }

    public final void v(int i16) {
        this.mode = i16;
    }

    public final void w(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.productTitle = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.buff);
        dest.writeString(this.businessId);
        dest.writeInt(this.mode);
        dest.writeString(this.productTitle);
        dest.writeString(this.productTitleInsufficient);
        dest.writeInt(this.productWecoinPrice);
        dest.writeString(this.productWecoinRealPrice);
        dest.writeString(this.consumeTipsWording);
        dest.writeString(this.consumeButtonTitle);
        dest.writeString(this.consumeButtonTitleInsufficient);
        dest.writeInt(this.agreementSelected);
        dest.writeString(this.agreementString);
    }

    public final void x(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.productTitleInsufficient = str;
    }

    public final void y(int i16) {
        this.productWecoinPrice = i16;
    }

    public final void z(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.productWecoinRealPrice = str;
    }

    public ConsumeWCCoinRequest(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.buff = "";
        this.businessId = "";
        this.productTitle = "";
        this.productTitleInsufficient = "";
        this.productWecoinRealPrice = "";
        this.consumeTipsWording = "";
        this.consumeButtonTitle = "";
        this.consumeButtonTitleInsufficient = "";
        this.agreementSelected = -1;
        this.agreementString = "";
        readParcel(parcel);
    }
}
