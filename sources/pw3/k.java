package pw3;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public int f331510a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f331511b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f331512c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f331513d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f331514e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f331515f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f331516g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f331517h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f331518i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f331519j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f331520k = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f331521l = 0;

    public boolean a(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("checkTypeIsSame", "com.tencent.mm.plugin.sns.data.CalInfo");
        if (SnsInfo.isPhotoType(i16) && SnsInfo.isPhotoType(i17)) {
            SnsMethodCalculate.markEndTimeMs("checkTypeIsSame", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        boolean z16 = i16 == i17;
        SnsMethodCalculate.markEndTimeMs("checkTypeIsSame", "com.tencent.mm.plugin.sns.data.CalInfo");
        return z16;
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("initCal", "com.tencent.mm.plugin.sns.data.CalInfo");
        this.f331511b = -1;
        this.f331519j = -1;
        this.f331510a = -1;
        this.f331514e = "";
        this.f331515f = "";
        this.f331516g = "";
        this.f331520k = -1;
        this.f331512c = -1;
        this.f331517h = -1;
        this.f331518i = 0;
        this.f331513d = 0;
        this.f331521l = 0;
        SnsMethodCalculate.markEndTimeMs("initCal", "com.tencent.mm.plugin.sns.data.CalInfo");
    }

    public boolean c(int i16) {
        SnsMethodCalculate.markStartTimeMs("isOneLineType", "com.tencent.mm.plugin.sns.data.CalInfo");
        if (i16 != 15 && i16 != 18 && i16 != 26 && i16 != 34 && i16 != 59 && i16 != 28 && i16 != 29 && i16 != 55 && i16 != 56) {
            switch (i16) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    switch (i16) {
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            break;
                        default:
                            switch (i16) {
                                case 42:
                                case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                                case 44:
                                case 45:
                                case 46:
                                case 47:
                                case 48:
                                    break;
                                default:
                                    switch (i16) {
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                            break;
                                        default:
                                            SnsMethodCalculate.markEndTimeMs("isOneLineType", "com.tencent.mm.plugin.sns.data.CalInfo");
                                            return false;
                                    }
                            }
                    }
            }
        }
        SnsMethodCalculate.markEndTimeMs("isOneLineType", "com.tencent.mm.plugin.sns.data.CalInfo");
        return true;
    }

    public boolean d() {
        SnsMethodCalculate.markStartTimeMs("isOnlyOne", "com.tencent.mm.plugin.sns.data.CalInfo");
        int i16 = this.f331517h;
        if (i16 == 2) {
            SnsMethodCalculate.markEndTimeMs("isOnlyOne", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        if (this.f331511b == -1) {
            SnsMethodCalculate.markEndTimeMs("isOnlyOne", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        if (!a(i16, this.f331512c)) {
            SnsMethodCalculate.markEndTimeMs("isOnlyOne", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        if (c(this.f331517h)) {
            SnsMethodCalculate.markEndTimeMs("isOnlyOne", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        if (c(this.f331512c)) {
            SnsMethodCalculate.markEndTimeMs("isOnlyOne", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        if (this.f331518i > 1 || this.f331513d > 1) {
            SnsMethodCalculate.markEndTimeMs("isOnlyOne", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        String str = this.f331516g;
        if (str != null && !str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("isOnlyOne", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        String str2 = this.f331514e;
        if (str2 != null && !str2.equals("")) {
            SnsMethodCalculate.markEndTimeMs("isOnlyOne", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        if (this.f331510a != this.f331511b) {
            SnsMethodCalculate.markEndTimeMs("isOnlyOne", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isOnlyOne", "com.tencent.mm.plugin.sns.data.CalInfo");
        return false;
    }

    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("isOnlyTwo", "com.tencent.mm.plugin.sns.data.CalInfo");
        if (this.f331519j == -1) {
            SnsMethodCalculate.markEndTimeMs("isOnlyTwo", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        if (!a(this.f331512c, this.f331520k)) {
            SnsMethodCalculate.markEndTimeMs("isOnlyTwo", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        if (c(this.f331520k)) {
            SnsMethodCalculate.markEndTimeMs("isOnlyTwo", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        if (this.f331521l > 1) {
            SnsMethodCalculate.markEndTimeMs("isOnlyTwo", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        String str = this.f331515f;
        if (str != null && !str.equals("")) {
            SnsMethodCalculate.markEndTimeMs("isOnlyTwo", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        if (this.f331511b != this.f331519j) {
            SnsMethodCalculate.markEndTimeMs("isOnlyTwo", "com.tencent.mm.plugin.sns.data.CalInfo");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isOnlyTwo", "com.tencent.mm.plugin.sns.data.CalInfo");
        return false;
    }
}
