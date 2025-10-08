package com.tencent.mm.plugin.sns.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.vfs.w6;
import gl.fa;
import java.io.IOException;

/* loaded from: classes4.dex */
public class s1 extends fa implements iw3.h {
    public static final ht4.e0 S = fa.initAutoDBInfo(s1.class);
    public String Q = "";
    public String R;

    public Long D0() {
        SnsMethodCalculate.markStartTimeMs("getSnsObjId", "com.tencent.mm.plugin.sns.storage.SnsCover");
        Long lValueOf = Long.valueOf(this.field_snsBgId);
        SnsMethodCalculate.markEndTimeMs("getSnsObjId", "com.tencent.mm.plugin.sns.storage.SnsCover");
        return lValueOf;
    }

    public String E0() {
        SnsMethodCalculate.markStartTimeMs("getThumbPath", "com.tencent.mm.plugin.sns.storage.SnsCover");
        if (w6.k(this.field_localThumb)) {
            String str = this.field_localThumb;
            SnsMethodCalculate.markEndTimeMs("getThumbPath", "com.tencent.mm.plugin.sns.storage.SnsCover");
            return str;
        }
        String str2 = this.field_thumbUrl;
        SnsMethodCalculate.markEndTimeMs("getThumbPath", "com.tencent.mm.plugin.sns.storage.SnsCover");
        return str2;
    }

    public String F0() {
        SnsMethodCalculate.markStartTimeMs("getVideoPath", "com.tencent.mm.plugin.sns.storage.SnsCover");
        if (w6.k(this.field_localVideo)) {
            String str = this.field_localVideo;
            SnsMethodCalculate.markEndTimeMs("getVideoPath", "com.tencent.mm.plugin.sns.storage.SnsCover");
            return str;
        }
        String str2 = this.field_videoBgUrl;
        SnsMethodCalculate.markEndTimeMs("getVideoPath", "com.tencent.mm.plugin.sns.storage.SnsCover");
        return str2;
    }

    @Override // gl.fa, ht4.f0
    public ht4.e0 getDBInfo() {
        SnsMethodCalculate.markStartTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.SnsCover");
        SnsMethodCalculate.markEndTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.SnsCover");
        return S;
    }

    public FinderObject getFinderObject() {
        SnsMethodCalculate.markStartTimeMs("getFinderObject", "com.tencent.mm.plugin.sns.storage.SnsCover");
        FinderObject finderObject = new FinderObject();
        byte[] bArr = this.field_finderObject;
        if (bArr != null) {
            try {
                finderObject.parseFrom(bArr);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsCover", e16, "FinderObject parseFrom error", new Object[0]);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getFinderObject", "com.tencent.mm.plugin.sns.storage.SnsCover");
        return finderObject;
    }

    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.SnsCover");
        int i16 = this.field_type;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.SnsCover");
        return i16;
    }

    public String getUserName() {
        SnsMethodCalculate.markStartTimeMs("getUserName", "com.tencent.mm.plugin.sns.storage.SnsCover");
        String str = this.field_userName;
        SnsMethodCalculate.markEndTimeMs("getUserName", "com.tencent.mm.plugin.sns.storage.SnsCover");
        return str;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.storage.SnsCover");
        FinderObject finderObject = new FinderObject();
        byte[] bArr = this.field_finderObject;
        if (bArr != null) {
            try {
                finderObject.parseFrom(bArr);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsCover", e16, "FinderObject parseFrom error", new Object[0]);
            }
        }
        String str = "SnsCover{field_userName='" + this.field_userName + "', field_type=" + this.field_type + ", field_snsBgId=" + pw3.x0.t0(this.field_snsBgId) + ", field_thumbUrl='" + this.field_thumbUrl + "', field_imageBgUrl='" + this.field_imageBgUrl + "', field_videoBgUrl='" + this.field_videoBgUrl + "', field_localThumb='" + this.field_localThumb + "', field_localImage='" + this.field_localImage + "', field_localVideo='" + this.field_localVideo + "', field_finderObject=" + pw3.x0.t0(finderObject.getId()) + ", field_finderCheckTime=" + this.field_finderCheckTime + ", field_success=" + this.field_success + ", systemRowid=" + this.systemRowid + ", reportExtraInfo=" + this.Q + '}';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.storage.SnsCover");
        return str;
    }

    public String y0() {
        SnsMethodCalculate.markStartTimeMs("getImagePath", "com.tencent.mm.plugin.sns.storage.SnsCover");
        int i16 = this.field_type;
        if (i16 == 1 || i16 == 6 || i16 == 0) {
            if (w6.k(this.field_localImage)) {
                String str = this.field_localImage;
                SnsMethodCalculate.markEndTimeMs("getImagePath", "com.tencent.mm.plugin.sns.storage.SnsCover");
                return str;
            }
            if (!TextUtils.isEmpty(this.field_imageBgUrl)) {
                String str2 = this.field_imageBgUrl;
                SnsMethodCalculate.markEndTimeMs("getImagePath", "com.tencent.mm.plugin.sns.storage.SnsCover");
                return str2;
            }
        }
        String strE0 = E0();
        SnsMethodCalculate.markEndTimeMs("getImagePath", "com.tencent.mm.plugin.sns.storage.SnsCover");
        return strE0;
    }
}
