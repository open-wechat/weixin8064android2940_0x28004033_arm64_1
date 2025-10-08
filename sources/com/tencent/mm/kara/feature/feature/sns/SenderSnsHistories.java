package com.tencent.mm.kara.feature.feature.sns;

import android.database.Cursor;
import android.text.TextUtils;
import bg0.s1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Calendar;
import java.util.Date;
import of0.a;
import yf0.e;

/* loaded from: classes9.dex */
public class SenderSnsHistories extends e {

    @a
    public SenderTypeSnsHistories image;

    @a
    public SenderTypeSnsHistories video;

    @a
    public SenderTypeSnsHistories web;

    public class SenderTypeSnsHistories extends e {
        private final int TYPE;

        @a
        public int dayOfTheWeek_countThatHappened;

        @a
        public int dayOfTheWeek_countThatRecalled;

        @a
        public float dayOfTheWeek_proportionThatRecalled;
        private String groupName;

        @a
        public int hourOfTheDay_countThatHappened;

        @a
        public int hourOfTheDay_countThatRecalled;

        @a
        public float hourOfTheDay_proportionThatRecalled;

        @a
        public int hourOfTheWeekAndDay_countThatHappened;

        @a
        public int hourOfTheWeekAndDay_countThatRecalled;

        @a
        public float hourOfTheWeekAndDay_proportionThatRecalled;

        @a
        public int total_countThatHappened;

        @a
        public int total_countThatRecalled;

        @a
        public float total_proportionThatRecalled;
        private String userName;

        public SenderTypeSnsHistories(String str, String str2, int i16) {
            this.userName = str;
            this.groupName = str2;
            this.TYPE = i16;
        }

        @Override // yf0.e, of0.b
        public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
            super.build();
            if (TextUtils.isEmpty(this.userName)) {
                return;
            }
            s1 s1Var = s1.f15375e;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD = wf0.e.d(jCurrentTimeMillis);
            a2 a2VarIc = l4.ic();
            String str = this.userName;
            a2VarIc.getClass();
            SnsMethodCalculate.markStartTimeMs("getCursorByUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            Cursor cursorV2 = a2VarIc.v2(true, str, 0, false, "", (int) (jD / 1000), (int) (jCurrentTimeMillis / 1000));
            SnsMethodCalculate.markEndTimeMs("getCursorByUserName", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(jCurrentTimeMillis));
            int i16 = calendar.get(11);
            int i17 = calendar.get(7);
            int iC = 0;
            int i18 = 0;
            int i19 = 0;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            int i36 = 0;
            while (cursorV2.moveToNext()) {
                SnsInfo snsInfo = new SnsInfo();
                snsInfo.convertFrom(cursorV2);
                if (snsInfo.isValid()) {
                    Cursor cursor = cursorV2;
                    int iG = i36 + s1Var.g(snsInfo.getSnsId(), 11, this.TYPE, jD, jCurrentTimeMillis, i17);
                    int iG2 = i28 + s1Var.g(snsInfo.getSnsId(), 12, this.TYPE, jD, jCurrentTimeMillis, i17);
                    int i37 = i29 + s1Var.i(snsInfo.getSnsId(), 11, this.TYPE, jD, jCurrentTimeMillis, i16);
                    int i38 = i26 + s1Var.i(snsInfo.getSnsId(), 12, this.TYPE, jD, jCurrentTimeMillis, i16);
                    int iE = i27 + s1Var.e(snsInfo.getSnsId(), 11, this.TYPE, jD, jCurrentTimeMillis, i16, i16);
                    int iE2 = i19 + s1Var.e(snsInfo.getSnsId(), 12, this.TYPE, jD, jCurrentTimeMillis, i16, i16);
                    int iC2 = i18 + s1Var.c(snsInfo.getSnsId(), 11, this.TYPE, jD, jCurrentTimeMillis);
                    iC += s1Var.c(snsInfo.getSnsId(), 12, this.TYPE, jD, jCurrentTimeMillis);
                    i19 = iE2;
                    i18 = iC2;
                    cursorV2 = cursor;
                    i36 = iG;
                    i28 = iG2;
                    i29 = i37;
                    i26 = i38;
                    i27 = iE;
                }
            }
            Cursor cursor2 = cursorV2;
            int i39 = i36;
            cursor2.close();
            this.dayOfTheWeek_countThatHappened = i39;
            this.dayOfTheWeek_countThatRecalled = i28;
            this.hourOfTheDay_countThatHappened = i29;
            this.hourOfTheDay_countThatRecalled = i26;
            this.hourOfTheWeekAndDay_countThatHappened = i27;
            this.hourOfTheWeekAndDay_countThatRecalled = i19;
            this.total_countThatHappened = i18;
            this.total_countThatRecalled = iC;
            if (i39 > 0) {
                this.dayOfTheWeek_proportionThatRecalled = i28 / i39;
            }
            if (i29 > 0) {
                this.hourOfTheDay_proportionThatRecalled = i26 / i29;
            }
            if (i27 > 0) {
                this.hourOfTheWeekAndDay_proportionThatRecalled = i19 / i27;
            }
            if (i18 > 0) {
                this.total_proportionThatRecalled = iC / i18;
            }
        }

        @Override // of0.b
        public String getName() {
            return this.groupName;
        }
    }

    public SenderSnsHistories(String str) {
        this.image = new SenderTypeSnsHistories(str, "image", 1);
        this.video = new SenderTypeSnsHistories(str, "video", 15);
        this.web = new SenderTypeSnsHistories(str, "webview", 3);
    }

    @Override // of0.b
    public String getName() {
        return "sender_momentHistories";
    }
}
