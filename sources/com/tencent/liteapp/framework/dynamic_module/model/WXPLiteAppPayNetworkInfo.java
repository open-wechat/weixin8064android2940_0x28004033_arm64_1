package com.tencent.liteapp.framework.dynamic_module.model;

import com.tencent.kinda.framework.app.KindaPlatformUtil;
import com.tencent.kinda.framework.module.impl.KindaUUIDService;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.sdk.platformtools.m2;
import ic.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.l;
import org.json.JSONObject;
import ph5.c1;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b(\b\u0086\b\u0018\u0000 32\u00020\u0001:\u00013B7\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\f\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u00a2\u0006\u0004\b1\u00102J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016J\t\u0010\u0006\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\b\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\t\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\nH\u00c6\u0003J\t\u0010\r\u001a\u00020\fH\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0007H\u00c6\u0003JE\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u0007H\u00c6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0007H\u00d6\u0001J\u0013\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u00d6\u0003R\"\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\"\u0010\u0012\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010+\u001a\u0004\b\u0013\u0010,\"\u0004\b-\u0010.R\"\u0010\u0014\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b/\u0010!\"\u0004\b0\u0010#\u00a8\u00064"}, d2 = {"Lcom/tencent/liteapp/framework/dynamic_module/model/WXPLiteAppPayNetworkInfo;", "Lic/a;", "", "", "", "toMap", "component1", "", "component2", "component3", "Lorg/json/JSONObject;", "component4", "", "component5", "component6", "oaid", "adbEnable", "developmentSettingEnable", "extendInfo", "isWechatClient", "fontLevel", "copy", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "getOaid", "()Ljava/lang/String;", "setOaid", "(Ljava/lang/String;)V", "I", "getAdbEnable", "()I", "setAdbEnable", "(I)V", "getDevelopmentSettingEnable", "setDevelopmentSettingEnable", "Lorg/json/JSONObject;", "getExtendInfo", "()Lorg/json/JSONObject;", "setExtendInfo", "(Lorg/json/JSONObject;)V", "Z", "()Z", "setWechatClient", "(Z)V", "getFontLevel", "setFontLevel", "<init>", "(Ljava/lang/String;IILorg/json/JSONObject;ZI)V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final /* data */ class WXPLiteAppPayNetworkInfo extends a {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "WXPLiteAppPayNetworkInfo";
    private int adbEnable;
    private int developmentSettingEnable;
    private JSONObject extendInfo;
    private int fontLevel;
    private boolean isWechatClient;
    private String oaid;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/liteapp/framework/dynamic_module/model/WXPLiteAppPayNetworkInfo$Companion;", "", "()V", "TAG", "", "make", "Lcom/tencent/liteapp/framework/dynamic_module/model/WXPLiteAppPayNetworkInfo;", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WXPLiteAppPayNetworkInfo make() {
            JSONObject jSONObject;
            KindaUUIDService kindaUUIDService = new KindaUUIDService();
            ITransmitKvData extendInfo = kindaUUIDService.getExtendInfo();
            KindaPlatformUtil kindaPlatformUtil = new KindaPlatformUtil();
            try {
                jSONObject = new JSONObject(extendInfo.toJson());
            } catch (Exception e16) {
                m2.j(WXPLiteAppPayNetworkInfo.TAG, "extendInfo to json fail: " + e16, null);
                jSONObject = new JSONObject();
            }
            String oaid = kindaUUIDService.getOaid();
            o.f(oaid, "getOaid(...)");
            boolean zAdbEnable = kindaUUIDService.adbEnable();
            boolean zDevelopmentSettingEnable = kindaUUIDService.developmentSettingEnable();
            WXPLiteAppPayNetworkInfo wXPLiteAppPayNetworkInfo = new WXPLiteAppPayNetworkInfo(oaid, zAdbEnable ? 1 : 0, zDevelopmentSettingEnable ? 1 : 0, jSONObject, kindaUUIDService.isWechatClient(), kindaPlatformUtil.getFontLevel());
            m2.j(WXPLiteAppPayNetworkInfo.TAG, "make WXPLiteAppPayNetworkInfo: " + wXPLiteAppPayNetworkInfo, null);
            return wXPLiteAppPayNetworkInfo;
        }
    }

    public WXPLiteAppPayNetworkInfo(String oaid, int i16, int i17, JSONObject extendInfo, boolean z16, int i18) {
        o.g(oaid, "oaid");
        o.g(extendInfo, "extendInfo");
        this.oaid = oaid;
        this.adbEnable = i16;
        this.developmentSettingEnable = i17;
        this.extendInfo = extendInfo;
        this.isWechatClient = z16;
        this.fontLevel = i18;
    }

    public static /* synthetic */ WXPLiteAppPayNetworkInfo copy$default(WXPLiteAppPayNetworkInfo wXPLiteAppPayNetworkInfo, String str, int i16, int i17, JSONObject jSONObject, boolean z16, int i18, int i19, Object obj) {
        if ((i19 & 1) != 0) {
            str = wXPLiteAppPayNetworkInfo.oaid;
        }
        if ((i19 & 2) != 0) {
            i16 = wXPLiteAppPayNetworkInfo.adbEnable;
        }
        int i26 = i16;
        if ((i19 & 4) != 0) {
            i17 = wXPLiteAppPayNetworkInfo.developmentSettingEnable;
        }
        int i27 = i17;
        if ((i19 & 8) != 0) {
            jSONObject = wXPLiteAppPayNetworkInfo.extendInfo;
        }
        JSONObject jSONObject2 = jSONObject;
        if ((i19 & 16) != 0) {
            z16 = wXPLiteAppPayNetworkInfo.isWechatClient;
        }
        boolean z17 = z16;
        if ((i19 & 32) != 0) {
            i18 = wXPLiteAppPayNetworkInfo.fontLevel;
        }
        return wXPLiteAppPayNetworkInfo.copy(str, i26, i27, jSONObject2, z17, i18);
    }

    /* renamed from: component1, reason: from getter */
    public final String getOaid() {
        return this.oaid;
    }

    /* renamed from: component2, reason: from getter */
    public final int getAdbEnable() {
        return this.adbEnable;
    }

    /* renamed from: component3, reason: from getter */
    public final int getDevelopmentSettingEnable() {
        return this.developmentSettingEnable;
    }

    /* renamed from: component4, reason: from getter */
    public final JSONObject getExtendInfo() {
        return this.extendInfo;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsWechatClient() {
        return this.isWechatClient;
    }

    /* renamed from: component6, reason: from getter */
    public final int getFontLevel() {
        return this.fontLevel;
    }

    public final WXPLiteAppPayNetworkInfo copy(String oaid, int adbEnable, int developmentSettingEnable, JSONObject extendInfo, boolean isWechatClient, int fontLevel) {
        o.g(oaid, "oaid");
        o.g(extendInfo, "extendInfo");
        return new WXPLiteAppPayNetworkInfo(oaid, adbEnable, developmentSettingEnable, extendInfo, isWechatClient, fontLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WXPLiteAppPayNetworkInfo)) {
            return false;
        }
        WXPLiteAppPayNetworkInfo wXPLiteAppPayNetworkInfo = (WXPLiteAppPayNetworkInfo) other;
        return o.b(this.oaid, wXPLiteAppPayNetworkInfo.oaid) && this.adbEnable == wXPLiteAppPayNetworkInfo.adbEnable && this.developmentSettingEnable == wXPLiteAppPayNetworkInfo.developmentSettingEnable && o.b(this.extendInfo, wXPLiteAppPayNetworkInfo.extendInfo) && this.isWechatClient == wXPLiteAppPayNetworkInfo.isWechatClient && this.fontLevel == wXPLiteAppPayNetworkInfo.fontLevel;
    }

    public final int getAdbEnable() {
        return this.adbEnable;
    }

    public final int getDevelopmentSettingEnable() {
        return this.developmentSettingEnable;
    }

    public final JSONObject getExtendInfo() {
        return this.extendInfo;
    }

    public final int getFontLevel() {
        return this.fontLevel;
    }

    public final String getOaid() {
        return this.oaid;
    }

    public int hashCode() {
        return (((((((((this.oaid.hashCode() * 31) + Integer.hashCode(this.adbEnable)) * 31) + Integer.hashCode(this.developmentSettingEnable)) * 31) + this.extendInfo.hashCode()) * 31) + Boolean.hashCode(this.isWechatClient)) * 31) + Integer.hashCode(this.fontLevel);
    }

    public final boolean isWechatClient() {
        return this.isWechatClient;
    }

    public final void setAdbEnable(int i16) {
        this.adbEnable = i16;
    }

    public final void setDevelopmentSettingEnable(int i16) {
        this.developmentSettingEnable = i16;
    }

    public final void setExtendInfo(JSONObject jSONObject) {
        o.g(jSONObject, "<set-?>");
        this.extendInfo = jSONObject;
    }

    public final void setFontLevel(int i16) {
        this.fontLevel = i16;
    }

    public final void setOaid(String str) {
        o.g(str, "<set-?>");
        this.oaid = str;
    }

    public final void setWechatClient(boolean z16) {
        this.isWechatClient = z16;
    }

    @Override // ic.a
    public Map<String, Object> toMap() {
        return c1.k(new l("oaid", this.oaid), new l("adbEnable", Integer.valueOf(this.adbEnable)), new l("developmentSettingEnable", Integer.valueOf(this.developmentSettingEnable)), new l("extendInfo", this.extendInfo), new l("isWechatClient", Boolean.valueOf(this.isWechatClient)), new l("fontLevel", Integer.valueOf(this.fontLevel)));
    }

    public String toString() {
        return "WXPLiteAppPayNetworkInfo(oaid=" + this.oaid + ", adbEnable=" + this.adbEnable + ", developmentSettingEnable=" + this.developmentSettingEnable + ", extendInfo=" + this.extendInfo + ", isWechatClient=" + this.isWechatClient + ", fontLevel=" + this.fontLevel + ')';
    }
}
