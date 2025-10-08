package com.tencent.mm.plugin.sns.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.i3;
import wq4.r50;

/* loaded from: classes4.dex */
public class AdSnsInfo extends gl.m {
    public static final String COL_ID = "rowid";
    public static final String TABLEINDEXHEAD = "serverAdSnsTimeHeadIndex";
    public static final String TABLEINDEXLOCALFLAG = "AdsnsLocalflagIndex";
    public static final String TABLEINDEXMULTI1 = "adsnsMultiIndex1";
    public static final String TABLEINDEXMULTI2 = "adsnsMultiIndex2";
    public static final String TABLEINDEXSOURCE = "serverAdSnsTimeSourceTypeIndex";
    public static final String TABLEINDEXTIME = "serverAdSnsTimeIndex";
    public static final String TABLEINDEXUSERNAME = "serverAdSnsNameIndex";
    public static final String TAG = "MicroMsg.AdSnsInfo";
    public String contentByteMd5 = null;
    protected int localid;
    protected static ht4.e0 info = gl.m.initAutoDBInfo(AdSnsInfo.class);
    protected static Map<String, ADXml> cacheAdXml = new ConcurrentHashMap();
    protected static Map<String, ADInfo> cacheAdInfo = new ConcurrentHashMap();

    public static ADXml getADXmlCache(String str) {
        SnsMethodCalculate.markStartTimeMs("getADXmlCache", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        if (x8.K0(str) || !cacheAdXml.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("getADXmlCache", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return null;
        }
        ADXml aDXml = cacheAdXml.get(str);
        SnsMethodCalculate.markEndTimeMs("getADXmlCache", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return aDXml;
    }

    public void addSourceFlag(int i16) {
        SnsMethodCalculate.markStartTimeMs("addSourceFlag", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        this.field_sourceType = i16 | this.field_sourceType;
        SnsMethodCalculate.markEndTimeMs("addSourceFlag", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    @Override // gl.m, ht4.f0
    public void convertFrom(Cursor cursor) {
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        super.convertFrom(cursor);
        this.localid = (int) this.systemRowid;
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public SnsInfo convertToSnsInfo() {
        SnsMethodCalculate.markStartTimeMs("convertToSnsInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        SnsInfo snsInfo = new SnsInfo();
        snsInfo.setTimeLine(getTimeLine());
        snsInfo.setLocalid(this.localid);
        snsInfo.setUserName(this.field_userName);
        snsInfo.setCreateTime(this.field_createTime);
        snsInfo.setLikeFlag(this.field_likeFlag);
        snsInfo.setSnsId(this.field_snsId);
        snsInfo.field_sourceType = this.field_sourceType;
        snsInfo.field_content = this.field_content;
        snsInfo.addSourceFlag(2);
        snsInfo.addSourceFlag(32);
        snsInfo.field_attrBuf = this.field_attrBuf;
        TimeLineObject timeLine = snsInfo.getTimeLine();
        timeLine.UserName = this.field_userName;
        snsInfo.setPravited(timeLine.Privated);
        snsInfo.setExtFlag();
        snsInfo.setTimeLine(timeLine);
        r50 r50Var = timeLine.ContentObj;
        if (r50Var != null) {
            snsInfo.setTypeFlag(r50Var.f408747e);
            snsInfo.setSubTypeFlag(timeLine.ContentObj.f408751i);
        }
        snsInfo.setAdSnsInfo(this);
        SnsMethodCalculate.markEndTimeMs("convertToSnsInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return snsInfo;
    }

    public ADInfo getAdInfo() {
        ADInfo aDInfo;
        SnsMethodCalculate.markStartTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        String str = this.field_adinfo;
        if (str == null) {
            aDInfo = null;
        } else {
            if (cacheAdInfo.containsKey(str)) {
                ADInfo aDInfo2 = cacheAdInfo.get(this.field_adinfo);
                SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
                return aDInfo2;
            }
            aDInfo = new ADInfo(this.field_adinfo);
            cacheAdInfo.put(this.field_adinfo, aDInfo);
        }
        if (aDInfo == null) {
            aDInfo = new ADInfo(null);
        }
        SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return aDInfo;
    }

    public ADXml getAdXml() {
        ADXml aDXml;
        SnsMethodCalculate.markStartTimeMs("getAdXml", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        String str = this.field_adxml;
        if (str == null) {
            aDXml = null;
        } else {
            if (cacheAdXml.containsKey(str)) {
                ADXml aDXml2 = cacheAdXml.get(this.field_adxml);
                SnsMethodCalculate.markEndTimeMs("getAdXml", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
                return aDXml2;
            }
            aDXml = new ADXml(this.field_adxml);
            or3.a.f(aDXml, pw3.x0.t0(this.field_snsId));
            cacheAdXml.put(this.field_adxml, aDXml);
        }
        if (aDXml == null) {
            aDXml = new ADXml(null);
        }
        SnsMethodCalculate.markEndTimeMs("getAdXml", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return aDXml;
    }

    public ADInfo getAtAdInfo() {
        ADInfo aDInfo;
        SnsMethodCalculate.markStartTimeMs("getAtAdInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        String str = this.field_atAdinfo;
        if (str == null) {
            aDInfo = null;
        } else {
            if (cacheAdInfo.containsKey(str)) {
                ADInfo aDInfo2 = cacheAdInfo.get(this.field_atAdinfo);
                SnsMethodCalculate.markEndTimeMs("getAtAdInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
                return aDInfo2;
            }
            aDInfo = new ADInfo(this.field_atAdinfo);
            cacheAdInfo.put(this.field_atAdinfo, aDInfo);
        }
        if (aDInfo == null) {
            aDInfo = new ADInfo(null);
        }
        SnsMethodCalculate.markEndTimeMs("getAtAdInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return aDInfo;
    }

    public com.tencent.mm.protobuf.g getAtFriendRemindInfoSelfInfo() {
        SnsMethodCalculate.markStartTimeMs("getAtFriendRemindInfoSelfInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        if (getRemindInfoGroup() == null || getRemindInfoGroup().f401304e == null || getRemindInfoGroup().f401304e.f403037f == null) {
            SnsMethodCalculate.markEndTimeMs("getAtFriendRemindInfoSelfInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return null;
        }
        com.tencent.mm.protobuf.g gVar = getRemindInfoGroup().f401304e.f403037f.f405660f;
        SnsMethodCalculate.markEndTimeMs("getAtFriendRemindInfoSelfInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return gVar;
    }

    public com.tencent.mm.protobuf.g getAtFriendRemindInfoSourceInfo() {
        SnsMethodCalculate.markStartTimeMs("getAtFriendRemindInfoSourceInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        if (getRemindInfoGroup() == null || getRemindInfoGroup().f401304e == null || getRemindInfoGroup().f401304e.f403036e == null) {
            SnsMethodCalculate.markEndTimeMs("getAtFriendRemindInfoSourceInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return null;
        }
        com.tencent.mm.protobuf.g gVar = getRemindInfoGroup().f401304e.f403036e.f405660f;
        SnsMethodCalculate.markEndTimeMs("getAtFriendRemindInfoSourceInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return gVar;
    }

    @Override // gl.m, ht4.f0
    public ht4.e0 getDBInfo() {
        SnsMethodCalculate.markStartTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        ht4.e0 e0Var = info;
        SnsMethodCalculate.markEndTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return e0Var;
    }

    public int getExpId() {
        SnsMethodCalculate.markStartTimeMs("getExpId", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        ADXml recXml = getRecXml();
        int i16 = recXml == null ? 0 : recXml.recExpId;
        SnsMethodCalculate.markEndTimeMs("getExpId", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return i16;
    }

    public String getLocalid() {
        SnsMethodCalculate.markStartTimeMs("getLocalid", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        String strI = r2.i("ad_table_", this.localid);
        SnsMethodCalculate.markEndTimeMs("getLocalid", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return strI;
    }

    public int getRecSrc() {
        SnsMethodCalculate.markStartTimeMs("getRecSrc", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        ADXml recXml = getRecXml();
        int i16 = recXml == null ? 0 : recXml.recSrc;
        SnsMethodCalculate.markEndTimeMs("getRecSrc", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return i16;
    }

    public ADXml getRecXml() {
        ADXml aDXml;
        SnsMethodCalculate.markStartTimeMs("getRecXml", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        String str = this.field_recxml;
        if (str == null) {
            aDXml = null;
        } else {
            if (cacheAdXml.containsKey(str)) {
                ADXml aDXml2 = cacheAdXml.get(this.field_recxml);
                SnsMethodCalculate.markEndTimeMs("getRecXml", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
                return aDXml2;
            }
            aDXml = new ADXml(this.field_recxml);
            or3.a.f(aDXml, pw3.x0.t0(this.field_snsId));
            cacheAdXml.put(this.field_recxml, aDXml);
        }
        if (aDXml == null) {
            aDXml = new ADXml(null);
        }
        SnsMethodCalculate.markEndTimeMs("getRecXml", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return aDXml;
    }

    public i3 getRemindInfoGroup() {
        i3 i3Var;
        SnsMethodCalculate.markStartTimeMs("getRemindInfoGroup", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        i3 i3Var2 = null;
        try {
        } catch (Exception e16) {
            e = e16;
            i3Var = null;
        }
        if (this.field_remindInfoGroup != null) {
            i3Var = new i3();
            try {
                i3Var.parseFrom(this.field_remindInfoGroup);
            } catch (Exception e17) {
                e = e17;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdSnsInfo", "parse remindInfo error! " + e.getMessage(), null);
                i3Var2 = i3Var;
                SnsMethodCalculate.markEndTimeMs("getRemindInfoGroup", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
                return i3Var2;
            }
            i3Var2 = i3Var;
        }
        SnsMethodCalculate.markEndTimeMs("getRemindInfoGroup", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return i3Var2;
    }

    public String getSnsId() {
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        String strJ = r2.j("ad_table_", this.field_snsId);
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return strJ;
    }

    public int getSource() {
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        ADXml recXml = getRecXml();
        int i16 = recXml == null ? 0 : recXml.recSrc;
        SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return i16;
    }

    public TimeLineObject getTimeLine() {
        TimeLineObject timeLineObject;
        SnsMethodCalculate.markStartTimeMs("getTimeLine", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        String strT0 = pw3.x0.t0(this.field_snsId);
        if (this.field_content == null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, 124);
            pw3.p.c("error timeLineObject, field==null, snsId=" + strT0, new RuntimeException("field_content==null"));
            TimeLineObject timeLineObjectH = tv0.y.h();
            SnsMethodCalculate.markEndTimeMs("getTimeLine", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return timeLineObjectH;
        }
        if (this.contentByteMd5 == null) {
            this.contentByteMd5 = rj.k.g(this.field_content) + rj.k.g(this.field_attrBuf);
        }
        if (SnsInfo.cacheTimeLine.containsKey(this.contentByteMd5) && (timeLineObject = SnsInfo.cacheTimeLine.get(this.contentByteMd5)) != null && timeLineObject.ContentObj != null) {
            SnsMethodCalculate.markEndTimeMs("getTimeLine", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return timeLineObject;
        }
        try {
            TimeLineObject timeLineObject2 = (TimeLineObject) new TimeLineObject().parseFrom(this.field_content);
            if (timeLineObject2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdSnsInfo", "error timeLineObj is null! snsid = " + getSnsId(), null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, 124);
                pw3.p.c("error timeLineObject, timeLineObj==null, snsId=" + strT0, new RuntimeException("timeLineObj==null"));
                TimeLineObject timeLineObjectH2 = tv0.y.h();
                SnsMethodCalculate.markEndTimeMs("getTimeLine", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
                return timeLineObjectH2;
            }
            if (timeLineObject2.ContentObj != null) {
                SnsInfo.cacheTimeLine.put(this.contentByteMd5, timeLineObject2);
                SnsMethodCalculate.markEndTimeMs("getTimeLine", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
                return timeLineObject2;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdSnsInfo", "error timeLineObj.ContentObj is null!  snsid = " + getSnsId(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, 124);
            pw3.p.c("error timeLineObject, ContentObj==null, snsId=" + strT0, new RuntimeException("ContentObj==null"));
            TimeLineObject timeLineObjectH3 = tv0.y.h();
            SnsMethodCalculate.markEndTimeMs("getTimeLine", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return timeLineObjectH3;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdSnsInfo", "error get snsinfo timeline! parse exp=" + e16, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, 124);
            pw3.p.c("error timeLineObject, parse exp, snsId=" + strT0, e16);
            TimeLineObject timeLineObjectH4 = tv0.y.h();
            SnsMethodCalculate.markEndTimeMs("getTimeLine", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return timeLineObjectH4;
        }
    }

    public com.tencent.mm.protobuf.g getTimelineRemindInfoSelfInfo() {
        SnsMethodCalculate.markStartTimeMs("getTimelineRemindInfoSelfInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        if (getRemindInfoGroup() == null || getRemindInfoGroup().f401303d == null || getRemindInfoGroup().f401303d.f403037f == null) {
            SnsMethodCalculate.markEndTimeMs("getTimelineRemindInfoSelfInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return null;
        }
        com.tencent.mm.protobuf.g gVar = getRemindInfoGroup().f401303d.f403037f.f405660f;
        SnsMethodCalculate.markEndTimeMs("getTimelineRemindInfoSelfInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return gVar;
    }

    public com.tencent.mm.protobuf.g getTimelineRemindInfoSourceInfo() {
        SnsMethodCalculate.markStartTimeMs("getTimelineRemindInfoSourceInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        if (getRemindInfoGroup() == null || getRemindInfoGroup().f401303d == null || getRemindInfoGroup().f401303d.f403036e == null) {
            SnsMethodCalculate.markEndTimeMs("getTimelineRemindInfoSourceInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return null;
        }
        com.tencent.mm.protobuf.g gVar = getRemindInfoGroup().f401303d.f403036e.f405660f;
        SnsMethodCalculate.markEndTimeMs("getTimelineRemindInfoSourceInfo", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return gVar;
    }

    public boolean isExposured() {
        SnsMethodCalculate.markStartTimeMs("isExposured", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        boolean z16 = (this.field_localFlag & 128) > 0;
        SnsMethodCalculate.markEndTimeMs("isExposured", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return z16;
    }

    public boolean isLocalInvisible() {
        SnsMethodCalculate.markStartTimeMs("isLocalInvisible", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        boolean z16 = (this.field_localFlag & 256) > 0;
        SnsMethodCalculate.markEndTimeMs("isLocalInvisible", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return z16;
    }

    public boolean isRecExpAd() {
        SnsMethodCalculate.markStartTimeMs("isRecExpAd", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        ADXml adXml = getAdXml();
        if (adXml == null) {
            SnsMethodCalculate.markEndTimeMs("isRecExpAd", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return false;
        }
        boolean zIsRecExpAd = adXml.isRecExpAd();
        SnsMethodCalculate.markEndTimeMs("isRecExpAd", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return zIsRecExpAd;
    }

    public boolean isSourceExist(int i16) {
        SnsMethodCalculate.markStartTimeMs("isSourceExist", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        boolean z16 = (i16 & this.field_sourceType) > 0;
        SnsMethodCalculate.markEndTimeMs("isSourceExist", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return z16;
    }

    public void readFromBundle(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("readFromBundle", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        if (bundle == null) {
            SnsMethodCalculate.markEndTimeMs("readFromBundle", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return;
        }
        convertFrom((ContentValues) bundle.getParcelable("values"));
        this.localid = bundle.getInt("localid");
        SnsMethodCalculate.markEndTimeMs("readFromBundle", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public void removeSourceFlag(int i16) {
        SnsMethodCalculate.markStartTimeMs("removeSourceFlag", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        this.field_sourceType = (~i16) & this.field_sourceType;
        SnsMethodCalculate.markEndTimeMs("removeSourceFlag", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public void setAttrBuf(byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("setAttrBuf", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        this.field_attrBuf = bArr;
        this.contentByteMd5 = rj.k.g(this.field_content) + rj.k.g(this.field_attrBuf);
        SnsMethodCalculate.markEndTimeMs("setAttrBuf", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public boolean setContent(String str) {
        SnsMethodCalculate.markStartTimeMs("setContent", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        try {
            this.field_content = tv0.y.p(str).toByteArray();
            this.contentByteMd5 = rj.k.g(this.field_content) + rj.k.g(this.field_attrBuf);
            SnsMethodCalculate.markEndTimeMs("setContent", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AdSnsInfo", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("setContent", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
            return false;
        }
    }

    public void setExposures() {
        SnsMethodCalculate.markStartTimeMs("setExposures", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        this.field_localFlag |= 128;
        SnsMethodCalculate.markEndTimeMs("setExposures", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public void setLocalInvisible() {
        SnsMethodCalculate.markStartTimeMs("setLocalInvisible", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        this.field_localFlag |= 256;
        SnsMethodCalculate.markEndTimeMs("setLocalInvisible", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public void setLocalVisible() {
        SnsMethodCalculate.markStartTimeMs("setLocalVisible", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        this.field_localFlag &= -257;
        SnsMethodCalculate.markEndTimeMs("setLocalVisible", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public void setNotExposured() {
        SnsMethodCalculate.markStartTimeMs("setNotExposured", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        this.field_localFlag &= -129;
        SnsMethodCalculate.markEndTimeMs("setNotExposured", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public void setRemindInfoGroup(i3 i3Var) {
        SnsMethodCalculate.markStartTimeMs("setRemindInfoGroup", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        try {
            this.field_remindInfoGroup = i3Var.toByteArray();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdSnsInfo", "remindInfo toBytes error! " + e16.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setRemindInfoGroup", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public void setSnsId(long j16) {
        SnsMethodCalculate.markStartTimeMs("setSnsId", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        this.field_snsId = j16;
        if (j16 != 0) {
            setStringSeq(j16);
        }
        SnsMethodCalculate.markEndTimeMs("setSnsId", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public void setStringSeq(long j16) {
        SnsMethodCalculate.markStartTimeMs("setStringSeq", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        String strT0 = pw3.x0.t0(j16);
        this.field_stringSeq = strT0;
        this.field_stringSeq = pw3.x0.B(strT0);
        SnsMethodCalculate.markEndTimeMs("setStringSeq", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public void setTimeLine(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("setTimeLine", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        try {
            this.field_content = timeLineObject.toByteArray();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AdSnsInfo", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("setTimeLine", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
    }

    public Bundle writeToBundle() {
        SnsMethodCalculate.markStartTimeMs("writeToBundle", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        Bundle bundle = new Bundle();
        bundle.putParcelable("values", super.convertTo());
        bundle.putInt("localid", this.localid);
        SnsMethodCalculate.markEndTimeMs("writeToBundle", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return bundle;
    }

    public ContentValues convertFrom(ContentValues contentValues) {
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        this.field_snsId = contentValues.getAsLong("snsId").longValue();
        this.field_userName = contentValues.getAsString("userName");
        this.field_localFlag = contentValues.getAsInteger("localFlag").intValue();
        this.field_createTime = contentValues.getAsInteger("createTime").intValue();
        this.field_head = contentValues.getAsInteger("head").intValue();
        this.field_localPrivate = contentValues.getAsInteger("localPrivate").intValue();
        this.field_type = contentValues.getAsInteger("type").intValue();
        this.field_sourceType = contentValues.getAsInteger("sourceType").intValue();
        this.field_likeFlag = contentValues.getAsInteger("likeFlag").intValue();
        this.field_pravited = contentValues.getAsInteger("pravited").intValue();
        this.field_stringSeq = contentValues.getAsString("stringSeq");
        this.field_content = contentValues.getAsByteArray("content");
        this.field_attrBuf = contentValues.getAsByteArray("attrBuf");
        this.field_postBuf = contentValues.getAsByteArray("postBuf");
        this.field_adinfo = contentValues.getAsString(gl.m.COL_ADINFO);
        this.field_adxml = contentValues.getAsString(gl.m.COL_ADXML);
        this.field_createAdTime = contentValues.getAsInteger(gl.m.COL_CREATEADTIME).intValue();
        this.field_exposureTime = contentValues.getAsInteger(gl.m.COL_EXPOSURETIME).intValue();
        this.field_firstControlTime = contentValues.getAsInteger(gl.m.COL_FIRSTCONTROLTIME).intValue();
        this.field_recxml = contentValues.getAsString(gl.m.COL_RECXML);
        this.field_subType = contentValues.getAsInteger("subType").intValue();
        this.systemRowid = contentValues.getAsLong("rowid").longValue();
        this.field_atAdinfo = contentValues.getAsString(gl.m.COL_ATADINFO);
        this.field_remindInfoGroup = contentValues.getAsByteArray(gl.m.COL_REMINDINFOGROUP);
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.AdSnsInfo");
        return contentValues;
    }
}
