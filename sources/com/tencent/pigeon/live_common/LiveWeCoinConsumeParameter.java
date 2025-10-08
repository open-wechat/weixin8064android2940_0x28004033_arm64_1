package com.tencent.pigeon.live_common;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 @2\u00020\u0001:\u0001@B\u00a9\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\u0015J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJ\u000b\u0010,\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001cJ\u000b\u00106\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0013\u00107\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u000fH\u00c6\u0003J\u00b2\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\u00132\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010<\u001a\u00020=H\u00d6\u0001J\u000e\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\t\u0010?\u001a\u00020\u0007H\u00d6\u0001R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001b\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b(\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001a\u00a8\u0006A"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeParameter;", "", "businessId", "", "consumeMode", "Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeMode;", "sessionId", "", "prepareWecoinConsumeBuff", "", "productTitle", "productTitleInsufficient", "productWecoinPrice", "productWecoinRealPrice", "consumeTipsWording", "", "consumeButtonTitle", "consumeButtonTitleInsufficient", "agreementSelected", "", "agreementString", "(Ljava/lang/Long;Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeMode;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getAgreementSelected", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAgreementString", "()Ljava/lang/String;", "getBusinessId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getConsumeButtonTitle", "getConsumeButtonTitleInsufficient", "getConsumeMode", "()Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeMode;", "getConsumeTipsWording", "()Ljava/util/List;", "getPrepareWecoinConsumeBuff", "()[B", "getProductTitle", "getProductTitleInsufficient", "getProductWecoinPrice", "getProductWecoinRealPrice", "getSessionId", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeMode;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeParameter;", "equals", "other", "hashCode", "", "toList", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class LiveWeCoinConsumeParameter {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean agreementSelected;
    private final String agreementString;
    private final Long businessId;
    private final String consumeButtonTitle;
    private final String consumeButtonTitleInsufficient;
    private final LiveWeCoinConsumeMode consumeMode;
    private final List<String> consumeTipsWording;
    private final byte[] prepareWecoinConsumeBuff;
    private final String productTitle;
    private final String productTitleInsufficient;
    private final Long productWecoinPrice;
    private final String productWecoinRealPrice;
    private final String sessionId;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeParameter$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_common/LiveWeCoinConsumeParameter;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveWeCoinConsumeParameter fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Integer num = (Integer) list.get(1);
            LiveWeCoinConsumeMode liveWeCoinConsumeModeOfRaw = num != null ? LiveWeCoinConsumeMode.INSTANCE.ofRaw(num.intValue()) : null;
            String str = (String) list.get(2);
            byte[] bArr = (byte[]) list.get(3);
            String str2 = (String) list.get(4);
            String str3 = (String) list.get(5);
            Object obj2 = list.get(6);
            return new LiveWeCoinConsumeParameter(lValueOf, liveWeCoinConsumeModeOfRaw, str, bArr, str2, str3, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (String) list.get(7), (List) list.get(8), (String) list.get(9), (String) list.get(10), (Boolean) list.get(11), (String) list.get(12));
        }
    }

    public LiveWeCoinConsumeParameter() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getBusinessId() {
        return this.businessId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getConsumeButtonTitle() {
        return this.consumeButtonTitle;
    }

    /* renamed from: component11, reason: from getter */
    public final String getConsumeButtonTitleInsufficient() {
        return this.consumeButtonTitleInsufficient;
    }

    /* renamed from: component12, reason: from getter */
    public final Boolean getAgreementSelected() {
        return this.agreementSelected;
    }

    /* renamed from: component13, reason: from getter */
    public final String getAgreementString() {
        return this.agreementString;
    }

    /* renamed from: component2, reason: from getter */
    public final LiveWeCoinConsumeMode getConsumeMode() {
        return this.consumeMode;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* renamed from: component4, reason: from getter */
    public final byte[] getPrepareWecoinConsumeBuff() {
        return this.prepareWecoinConsumeBuff;
    }

    /* renamed from: component5, reason: from getter */
    public final String getProductTitle() {
        return this.productTitle;
    }

    /* renamed from: component6, reason: from getter */
    public final String getProductTitleInsufficient() {
        return this.productTitleInsufficient;
    }

    /* renamed from: component7, reason: from getter */
    public final Long getProductWecoinPrice() {
        return this.productWecoinPrice;
    }

    /* renamed from: component8, reason: from getter */
    public final String getProductWecoinRealPrice() {
        return this.productWecoinRealPrice;
    }

    public final List<String> component9() {
        return this.consumeTipsWording;
    }

    public final LiveWeCoinConsumeParameter copy(Long businessId, LiveWeCoinConsumeMode consumeMode, String sessionId, byte[] prepareWecoinConsumeBuff, String productTitle, String productTitleInsufficient, Long productWecoinPrice, String productWecoinRealPrice, List<String> consumeTipsWording, String consumeButtonTitle, String consumeButtonTitleInsufficient, Boolean agreementSelected, String agreementString) {
        return new LiveWeCoinConsumeParameter(businessId, consumeMode, sessionId, prepareWecoinConsumeBuff, productTitle, productTitleInsufficient, productWecoinPrice, productWecoinRealPrice, consumeTipsWording, consumeButtonTitle, consumeButtonTitleInsufficient, agreementSelected, agreementString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveWeCoinConsumeParameter)) {
            return false;
        }
        LiveWeCoinConsumeParameter liveWeCoinConsumeParameter = (LiveWeCoinConsumeParameter) other;
        return o.b(this.businessId, liveWeCoinConsumeParameter.businessId) && this.consumeMode == liveWeCoinConsumeParameter.consumeMode && o.b(this.sessionId, liveWeCoinConsumeParameter.sessionId) && o.b(this.prepareWecoinConsumeBuff, liveWeCoinConsumeParameter.prepareWecoinConsumeBuff) && o.b(this.productTitle, liveWeCoinConsumeParameter.productTitle) && o.b(this.productTitleInsufficient, liveWeCoinConsumeParameter.productTitleInsufficient) && o.b(this.productWecoinPrice, liveWeCoinConsumeParameter.productWecoinPrice) && o.b(this.productWecoinRealPrice, liveWeCoinConsumeParameter.productWecoinRealPrice) && o.b(this.consumeTipsWording, liveWeCoinConsumeParameter.consumeTipsWording) && o.b(this.consumeButtonTitle, liveWeCoinConsumeParameter.consumeButtonTitle) && o.b(this.consumeButtonTitleInsufficient, liveWeCoinConsumeParameter.consumeButtonTitleInsufficient) && o.b(this.agreementSelected, liveWeCoinConsumeParameter.agreementSelected) && o.b(this.agreementString, liveWeCoinConsumeParameter.agreementString);
    }

    public final Boolean getAgreementSelected() {
        return this.agreementSelected;
    }

    public final String getAgreementString() {
        return this.agreementString;
    }

    public final Long getBusinessId() {
        return this.businessId;
    }

    public final String getConsumeButtonTitle() {
        return this.consumeButtonTitle;
    }

    public final String getConsumeButtonTitleInsufficient() {
        return this.consumeButtonTitleInsufficient;
    }

    public final LiveWeCoinConsumeMode getConsumeMode() {
        return this.consumeMode;
    }

    public final List<String> getConsumeTipsWording() {
        return this.consumeTipsWording;
    }

    public final byte[] getPrepareWecoinConsumeBuff() {
        return this.prepareWecoinConsumeBuff;
    }

    public final String getProductTitle() {
        return this.productTitle;
    }

    public final String getProductTitleInsufficient() {
        return this.productTitleInsufficient;
    }

    public final Long getProductWecoinPrice() {
        return this.productWecoinPrice;
    }

    public final String getProductWecoinRealPrice() {
        return this.productWecoinRealPrice;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        Long l16 = this.businessId;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        LiveWeCoinConsumeMode liveWeCoinConsumeMode = this.consumeMode;
        int iHashCode2 = (iHashCode + (liveWeCoinConsumeMode == null ? 0 : liveWeCoinConsumeMode.hashCode())) * 31;
        String str = this.sessionId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        byte[] bArr = this.prepareWecoinConsumeBuff;
        int iHashCode4 = (iHashCode3 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        String str2 = this.productTitle;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productTitleInsufficient;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l17 = this.productWecoinPrice;
        int iHashCode7 = (iHashCode6 + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str4 = this.productWecoinRealPrice;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.consumeTipsWording;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.consumeButtonTitle;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.consumeButtonTitleInsufficient;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.agreementSelected;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.agreementString;
        return iHashCode12 + (str7 != null ? str7.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[13];
        objArr[0] = this.businessId;
        LiveWeCoinConsumeMode liveWeCoinConsumeMode = this.consumeMode;
        objArr[1] = liveWeCoinConsumeMode != null ? Integer.valueOf(liveWeCoinConsumeMode.getRaw()) : null;
        objArr[2] = this.sessionId;
        objArr[3] = this.prepareWecoinConsumeBuff;
        objArr[4] = this.productTitle;
        objArr[5] = this.productTitleInsufficient;
        objArr[6] = this.productWecoinPrice;
        objArr[7] = this.productWecoinRealPrice;
        objArr[8] = this.consumeTipsWording;
        objArr[9] = this.consumeButtonTitle;
        objArr[10] = this.consumeButtonTitleInsufficient;
        objArr[11] = this.agreementSelected;
        objArr[12] = this.agreementString;
        return c0.i(objArr);
    }

    public String toString() {
        return "LiveWeCoinConsumeParameter(businessId=" + this.businessId + ", consumeMode=" + this.consumeMode + ", sessionId=" + this.sessionId + ", prepareWecoinConsumeBuff=" + Arrays.toString(this.prepareWecoinConsumeBuff) + ", productTitle=" + this.productTitle + ", productTitleInsufficient=" + this.productTitleInsufficient + ", productWecoinPrice=" + this.productWecoinPrice + ", productWecoinRealPrice=" + this.productWecoinRealPrice + ", consumeTipsWording=" + this.consumeTipsWording + ", consumeButtonTitle=" + this.consumeButtonTitle + ", consumeButtonTitleInsufficient=" + this.consumeButtonTitleInsufficient + ", agreementSelected=" + this.agreementSelected + ", agreementString=" + this.agreementString + ')';
    }

    public LiveWeCoinConsumeParameter(Long l16, LiveWeCoinConsumeMode liveWeCoinConsumeMode, String str, byte[] bArr, String str2, String str3, Long l17, String str4, List<String> list, String str5, String str6, Boolean bool, String str7) {
        this.businessId = l16;
        this.consumeMode = liveWeCoinConsumeMode;
        this.sessionId = str;
        this.prepareWecoinConsumeBuff = bArr;
        this.productTitle = str2;
        this.productTitleInsufficient = str3;
        this.productWecoinPrice = l17;
        this.productWecoinRealPrice = str4;
        this.consumeTipsWording = list;
        this.consumeButtonTitle = str5;
        this.consumeButtonTitleInsufficient = str6;
        this.agreementSelected = bool;
        this.agreementString = str7;
    }

    public /* synthetic */ LiveWeCoinConsumeParameter(Long l16, LiveWeCoinConsumeMode liveWeCoinConsumeMode, String str, byte[] bArr, String str2, String str3, Long l17, String str4, List list, String str5, String str6, Boolean bool, String str7, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : liveWeCoinConsumeMode, (i16 & 4) != 0 ? null : str, (i16 & 8) != 0 ? null : bArr, (i16 & 16) != 0 ? null : str2, (i16 & 32) != 0 ? null : str3, (i16 & 64) != 0 ? null : l17, (i16 & 128) != 0 ? null : str4, (i16 & 256) != 0 ? null : list, (i16 & 512) != 0 ? null : str5, (i16 & 1024) != 0 ? null : str6, (i16 & 2048) != 0 ? null : bool, (i16 & 4096) == 0 ? str7 : null);
    }
}
