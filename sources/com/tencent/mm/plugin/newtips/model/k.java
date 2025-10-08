package com.tencent.mm.plugin.newtips.model;

import gl.c8;
import ht4.e0;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.i96;

/* loaded from: classes9.dex */
public class k extends c8 {

    /* renamed from: y0 */
    public static final e0 f143545y0 = c8.initAutoDBInfo(k.class);

    public k() {
    }

    @Override // gl.c8, ht4.f0
    public e0 getDBInfo() {
        return f143545y0;
    }

    public String toString() {
        String string;
        LinkedList linkedList;
        i96 i96Var = this.field_parents;
        if (i96Var == null || (linkedList = i96Var.f401422d) == null || linkedList.size() <= 0) {
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder();
            Iterator it = this.field_parents.f401422d.iterator();
            while (it.hasNext()) {
                sb6.append((String) it.next());
                sb6.append(",");
            }
            string = sb6.toString();
        }
        return "NewTipsInfo{field_uniqueId='" + this.field_uniqueId + "', field_path='" + this.field_path + "', field_showType=" + this.field_showType + ", field_title='" + this.field_title + "', field_icon_url='" + this.field_icon_url + "', field_parents=" + string + ", field_tipId=" + this.field_tipId + ", field_priority=" + this.field_priority + ", field_tipType=" + this.field_tipType + ", field_beginShowTime=" + this.field_beginShowTime + ", field_overdueTime=" + this.field_overdueTime + ", field_disappearTime=" + this.field_disappearTime + ", field_minClientVersion=" + this.field_minClientVersion + ", field_maxClientVersion=" + this.field_maxClientVersion + ", field_lang=" + this.field_lang + ", field_reg=" + this.field_regCountry + ", field_state=" + this.field_state + ", field_dynamicPath='" + this.field_dynamicPath + "'}";
    }

    public k(String str, int i16, int i17, int i18, long j16, long j17, long j18, int i19, int i26, String str2) {
        this.field_uniqueId = str;
        this.field_tipId = i16;
        this.field_priority = i17;
        this.field_tipType = i18;
        this.field_beginShowTime = j16;
        this.field_overdueTime = j17;
        this.field_disappearTime = j18;
        this.field_minClientVersion = i19;
        this.field_maxClientVersion = i26;
        this.field_extInfo = str2;
    }
}
