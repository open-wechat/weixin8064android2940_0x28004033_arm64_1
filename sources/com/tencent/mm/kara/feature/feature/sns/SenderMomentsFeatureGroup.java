package com.tencent.mm.kara.feature.feature.sns;

import android.database.Cursor;
import android.text.TextUtils;
import bg0.s1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.w1;
import of0.a;
import wq4.mv5;
import yf0.e;

/* loaded from: classes4.dex */
public class SenderMomentsFeatureGroup extends e {

    @a
    public int count;

    @a
    public int countICommented;

    @a
    public int countILiked;

    @a
    public float proportionICommented;

    @a
    public float proportionILiked;
    private String sender;

    public SenderMomentsFeatureGroup(String str) {
        this.sender = str;
    }

    @Override // yf0.e, of0.b
    public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.build();
        if (TextUtils.isEmpty(this.sender)) {
            return;
        }
        s1 s1Var = s1.f15375e;
        String str = this.sender;
        int i16 = s5.f154916d;
        SnsMethodCalculate.markStartTimeMs("getSnsInfoListByUserName", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        ArrayList arrayList = new ArrayList();
        a2 a2VarIc = l4.ic();
        int i17 = 0;
        a2VarIc.getClass();
        SnsMethodCalculate.markStartTimeMs("getCursorByUserNameNotBuff", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        Cursor cursorV2 = a2VarIc.v2(false, str, -1, false, "", 0, 0);
        SnsMethodCalculate.markEndTimeMs("getCursorByUserNameNotBuff", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        if (cursorV2.getCount() != 0 && cursorV2.moveToFirst()) {
            do {
                SnsInfo snsInfo = new SnsInfo();
                snsInfo.convertFrom(cursorV2);
                arrayList.add(snsInfo);
            } while (cursorV2.moveToNext());
        }
        cursorV2.close();
        SnsMethodCalculate.markEndTimeMs("getSnsInfoListByUserName", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        String strS = w1.s();
        this.count = arrayList.size();
        Iterator it = arrayList.iterator();
        int i18 = 0;
        while (it.hasNext()) {
            SnsInfo snsInfo2 = (SnsInfo) it.next();
            if (snsInfo2 != null) {
                SnsObject snsObjectE = s5.e(snsInfo2);
                LinkedList<mv5> linkedList = snsObjectE.CommentUserList;
                if (linkedList != null && linkedList.contains(strS)) {
                    i17++;
                }
                LinkedList<mv5> linkedList2 = snsObjectE.LikeUserList;
                if (linkedList2 != null && linkedList2.contains(strS)) {
                    i18++;
                }
            }
        }
        this.countICommented = i17;
        this.countILiked = i18;
        int i19 = this.count;
        if (i19 > 0) {
            float f16 = i19;
            this.proportionICommented = i17 / f16;
            this.proportionILiked = i18 / f16;
        }
    }

    @Override // of0.b
    public String getName() {
        return "sender_itsMoments";
    }
}
