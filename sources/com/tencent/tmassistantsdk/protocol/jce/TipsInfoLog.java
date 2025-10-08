package com.tencent.tmassistantsdk.protocol.jce;

import com.qq.taf.jce.JceDisplayer;
import com.qq.taf.jce.JceInputStream;
import com.qq.taf.jce.JceOutputStream;
import com.qq.taf.jce.JceStruct;
import com.qq.taf.jce.JceUtil;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;

/* loaded from: classes11.dex */
public final class TipsInfoLog extends JceStruct implements Cloneable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "TipsInfoLog";
    public int authorizedBtnClickCount;
    public int authorizedTipsCount;
    public int cancelBtnClickCount;
    public int downloadBtnClickCount;
    public int downloadTipsCount;
    public String gameChannelId;
    public String gamePackageName;
    public int gameVersionCode;
    public int installBtnClickCount;
    public int installTipsCount;
    public int networkErrorTipsCount;
    public String userId;
    public String userIdType;

    public TipsInfoLog() {
        this.userId = "";
        this.userIdType = "";
        this.gamePackageName = "";
        this.gameVersionCode = 0;
        this.gameChannelId = "";
        this.authorizedTipsCount = 0;
        this.downloadTipsCount = 0;
        this.installTipsCount = 0;
        this.networkErrorTipsCount = 0;
        this.cancelBtnClickCount = 0;
        this.downloadBtnClickCount = 0;
        this.installBtnClickCount = 0;
        this.authorizedBtnClickCount = 0;
    }

    public String className() {
        return "jce.TipsInfoLog";
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Override // com.qq.taf.jce.JceStruct
    public void display(StringBuilder sb6, int i16) {
        JceDisplayer jceDisplayer = new JceDisplayer(sb6, i16);
        jceDisplayer.display(this.userId, "userId");
        jceDisplayer.display(this.userIdType, "userIdType");
        jceDisplayer.display(this.gamePackageName, "gamePackageName");
        jceDisplayer.display(this.gameVersionCode, "gameVersionCode");
        jceDisplayer.display(this.gameChannelId, "gameChannelId");
        jceDisplayer.display(this.authorizedTipsCount, "authorizedTipsCount");
        jceDisplayer.display(this.downloadTipsCount, "downloadTipsCount");
        jceDisplayer.display(this.installTipsCount, "installTipsCount");
        jceDisplayer.display(this.networkErrorTipsCount, "networkErrorTipsCount");
        jceDisplayer.display(this.cancelBtnClickCount, "cancelBtnClickCount");
        jceDisplayer.display(this.downloadBtnClickCount, "downloadBtnClickCount");
        jceDisplayer.display(this.installBtnClickCount, "installBtnClickCount");
        jceDisplayer.display(this.authorizedBtnClickCount, "authorizedBtnClickCount");
    }

    @Override // com.qq.taf.jce.JceStruct
    public void displaySimple(StringBuilder sb6, int i16) {
        JceDisplayer jceDisplayer = new JceDisplayer(sb6, i16);
        jceDisplayer.displaySimple(this.userId, true);
        jceDisplayer.displaySimple(this.userIdType, true);
        jceDisplayer.displaySimple(this.gamePackageName, true);
        jceDisplayer.displaySimple(this.gameVersionCode, true);
        jceDisplayer.displaySimple(this.gameChannelId, true);
        jceDisplayer.displaySimple(this.authorizedTipsCount, true);
        jceDisplayer.displaySimple(this.downloadTipsCount, true);
        jceDisplayer.displaySimple(this.installTipsCount, true);
        jceDisplayer.displaySimple(this.networkErrorTipsCount, true);
        jceDisplayer.displaySimple(this.cancelBtnClickCount, true);
        jceDisplayer.displaySimple(this.downloadBtnClickCount, true);
        jceDisplayer.displaySimple(this.installBtnClickCount, true);
        jceDisplayer.displaySimple(this.authorizedBtnClickCount, false);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        TipsInfoLog tipsInfoLog = (TipsInfoLog) obj;
        return JceUtil.equals(this.userId, tipsInfoLog.userId) && JceUtil.equals(this.userIdType, tipsInfoLog.userIdType) && JceUtil.equals(this.gamePackageName, tipsInfoLog.gamePackageName) && JceUtil.equals(this.gameVersionCode, tipsInfoLog.gameVersionCode) && JceUtil.equals(this.gameChannelId, tipsInfoLog.gameChannelId) && JceUtil.equals(this.authorizedTipsCount, tipsInfoLog.authorizedTipsCount) && JceUtil.equals(this.downloadTipsCount, tipsInfoLog.downloadTipsCount) && JceUtil.equals(this.installTipsCount, tipsInfoLog.installTipsCount) && JceUtil.equals(this.networkErrorTipsCount, tipsInfoLog.networkErrorTipsCount) && JceUtil.equals(this.cancelBtnClickCount, tipsInfoLog.cancelBtnClickCount) && JceUtil.equals(this.downloadBtnClickCount, tipsInfoLog.downloadBtnClickCount) && JceUtil.equals(this.installBtnClickCount, tipsInfoLog.installBtnClickCount) && JceUtil.equals(this.authorizedBtnClickCount, tipsInfoLog.authorizedBtnClickCount);
    }

    public String fullClassName() {
        return TAG;
    }

    public int getAuthorizedBtnClickCount() {
        return this.authorizedBtnClickCount;
    }

    public int getAuthorizedTipsCount() {
        return this.authorizedTipsCount;
    }

    public int getCancelBtnClickCount() {
        return this.cancelBtnClickCount;
    }

    public int getDownloadBtnClickCount() {
        return this.downloadBtnClickCount;
    }

    public int getDownloadTipsCount() {
        return this.downloadTipsCount;
    }

    public String getGameChannelId() {
        return this.gameChannelId;
    }

    public String getGamePackageName() {
        return this.gamePackageName;
    }

    public int getGameVersionCode() {
        return this.gameVersionCode;
    }

    public int getInstallBtnClickCount() {
        return this.installBtnClickCount;
    }

    public int getInstallTipsCount() {
        return this.installTipsCount;
    }

    public int getNetworkErrorTipsCount() {
        return this.networkErrorTipsCount;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUserIdType() {
        return this.userIdType;
    }

    public int hashCode() throws Exception {
        try {
            throw new Exception("Need define key first!");
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
            return 0;
        }
    }

    @Override // com.qq.taf.jce.JceStruct
    public void readFrom(JceInputStream jceInputStream) {
        this.userId = jceInputStream.readString(0, false);
        this.userIdType = jceInputStream.readString(1, false);
        this.gamePackageName = jceInputStream.readString(2, false);
        this.gameVersionCode = jceInputStream.read(this.gameVersionCode, 3, false);
        this.gameChannelId = jceInputStream.readString(4, false);
        this.authorizedTipsCount = jceInputStream.read(this.authorizedTipsCount, 5, false);
        this.downloadTipsCount = jceInputStream.read(this.downloadTipsCount, 6, false);
        this.installTipsCount = jceInputStream.read(this.installTipsCount, 7, false);
        this.networkErrorTipsCount = jceInputStream.read(this.networkErrorTipsCount, 8, false);
        this.cancelBtnClickCount = jceInputStream.read(this.cancelBtnClickCount, 9, false);
        this.downloadBtnClickCount = jceInputStream.read(this.downloadBtnClickCount, 10, false);
        this.installBtnClickCount = jceInputStream.read(this.installBtnClickCount, 11, false);
        this.authorizedBtnClickCount = jceInputStream.read(this.authorizedBtnClickCount, 12, false);
    }

    public void setAuthorizedBtnClickCount(int i16) {
        this.authorizedBtnClickCount = i16;
    }

    public void setAuthorizedTipsCount(int i16) {
        this.authorizedTipsCount = i16;
    }

    public void setCancelBtnClickCount(int i16) {
        this.cancelBtnClickCount = i16;
    }

    public void setDownloadBtnClickCount(int i16) {
        this.downloadBtnClickCount = i16;
    }

    public void setDownloadTipsCount(int i16) {
        this.downloadTipsCount = i16;
    }

    public void setGameChannelId(String str) {
        this.gameChannelId = str;
    }

    public void setGamePackageName(String str) {
        this.gamePackageName = str;
    }

    public void setGameVersionCode(int i16) {
        this.gameVersionCode = i16;
    }

    public void setInstallBtnClickCount(int i16) {
        this.installBtnClickCount = i16;
    }

    public void setInstallTipsCount(int i16) {
        this.installTipsCount = i16;
    }

    public void setNetworkErrorTipsCount(int i16) {
        this.networkErrorTipsCount = i16;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setUserIdType(String str) {
        this.userIdType = str;
    }

    @Override // com.qq.taf.jce.JceStruct
    public void writeTo(JceOutputStream jceOutputStream) throws UnsupportedEncodingException {
        String str = this.userId;
        if (str != null) {
            jceOutputStream.write(str, 0);
        }
        String str2 = this.userIdType;
        if (str2 != null) {
            jceOutputStream.write(str2, 1);
        }
        String str3 = this.gamePackageName;
        if (str3 != null) {
            jceOutputStream.write(str3, 2);
        }
        jceOutputStream.write(this.gameVersionCode, 3);
        String str4 = this.gameChannelId;
        if (str4 != null) {
            jceOutputStream.write(str4, 4);
        }
        jceOutputStream.write(this.authorizedTipsCount, 5);
        jceOutputStream.write(this.downloadTipsCount, 6);
        jceOutputStream.write(this.installTipsCount, 7);
        jceOutputStream.write(this.networkErrorTipsCount, 8);
        jceOutputStream.write(this.cancelBtnClickCount, 9);
        jceOutputStream.write(this.downloadBtnClickCount, 10);
        jceOutputStream.write(this.installBtnClickCount, 11);
        jceOutputStream.write(this.authorizedBtnClickCount, 12);
    }

    public TipsInfoLog(String str, String str2, String str3, int i16, String str4, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36) {
        this.userId = str;
        this.userIdType = str2;
        this.gamePackageName = str3;
        this.gameVersionCode = i16;
        this.gameChannelId = str4;
        this.authorizedTipsCount = i17;
        this.downloadTipsCount = i18;
        this.installTipsCount = i19;
        this.networkErrorTipsCount = i26;
        this.cancelBtnClickCount = i27;
        this.downloadBtnClickCount = i28;
        this.installBtnClickCount = i29;
        this.authorizedBtnClickCount = i36;
    }
}
