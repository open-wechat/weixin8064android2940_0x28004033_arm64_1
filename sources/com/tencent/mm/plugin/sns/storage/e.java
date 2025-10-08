package com.tencent.mm.plugin.sns.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f156246a = new ArrayList();

    public e(Map map) {
        String str;
        int i16 = 0;
        while (true) {
            String str2 = ".ADInfo.adActionExt.adVoteInfoExt.voteItemList.voteResultInfo";
            if (i16 != 0) {
                str2 = ".ADInfo.adActionExt.adVoteInfoExt.voteItemList.voteResultInfo" + i16;
            }
            String str3 = (String) map.get(str2 + ".id");
            boolean z16 = x8.f182599a;
            str3 = str3 == null ? "" : str3;
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            f fVar = new f();
            fVar.f156251a = str3;
            fVar.f156252b = x8.D1((String) map.get(str2 + ".scoring"), 0);
            x8.C1((String) map.get(str2 + ".friends"));
            String str4 = str2 + ".friendsList.userName";
            int i17 = 0;
            while (true) {
                if (i17 == 0) {
                    str = str4;
                } else {
                    str = str4 + i17;
                }
                String str5 = (String) map.get(str);
                str5 = str5 == null ? "" : str5;
                if (TextUtils.isEmpty(str5)) {
                    break;
                }
                fVar.f156253c.add(str5);
                i17++;
            }
            this.f156246a.add(fVar);
            i16++;
        }
    }

    public f a(String str) {
        SnsMethodCalculate.markStartTimeMs("getResultInfoById", "com.tencent.mm.plugin.sns.storage.ADInfo$AdVoteInfoExt");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("getResultInfoById", "com.tencent.mm.plugin.sns.storage.ADInfo$AdVoteInfoExt");
            return null;
        }
        Iterator it = this.f156246a.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (str.equals(fVar.f156251a)) {
                SnsMethodCalculate.markEndTimeMs("getResultInfoById", "com.tencent.mm.plugin.sns.storage.ADInfo$AdVoteInfoExt");
                return fVar;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getResultInfoById", "com.tencent.mm.plugin.sns.storage.ADInfo$AdVoteInfoExt");
        return null;
    }

    public e() {
    }
}
