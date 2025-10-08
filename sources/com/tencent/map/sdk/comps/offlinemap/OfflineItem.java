package com.tencent.map.sdk.comps.offlinemap;

/* loaded from: classes11.dex */
public class OfflineItem {
    private String name;
    private int percentage;
    private String pinyin;
    private long size;
    private boolean upgrade = true;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineItem)) {
            return false;
        }
        OfflineItem offlineItem = (OfflineItem) obj;
        String str = this.name;
        if (str == null ? offlineItem.name != null : !str.equals(offlineItem.name)) {
            return false;
        }
        String str2 = this.pinyin;
        String str3 = offlineItem.pinyin;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public String getName() {
        return this.name;
    }

    public int getPercentage() {
        return this.percentage;
    }

    public String getPinyin() {
        return this.pinyin;
    }

    public long getSize() {
        return this.size;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.pinyin;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public boolean isUpgrade() {
        return this.upgrade;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPercentage(int i16) {
        this.percentage = i16;
    }

    public void setPinyin(String str) {
        this.pinyin = str;
    }

    public void setSize(long j16) {
        this.size = j16;
    }

    public void setUpgrade(boolean z16) {
        this.upgrade = z16;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("OfflineItem{name='");
        stringBuffer.append(this.name);
        stringBuffer.append("', pinyin='");
        stringBuffer.append(this.pinyin);
        stringBuffer.append("', size=");
        stringBuffer.append(this.size);
        stringBuffer.append(", upgrade=");
        stringBuffer.append(this.upgrade);
        stringBuffer.append(", percentage=");
        stringBuffer.append(this.percentage);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
