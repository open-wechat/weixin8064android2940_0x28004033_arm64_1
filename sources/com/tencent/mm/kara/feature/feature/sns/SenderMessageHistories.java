package com.tencent.mm.kara.feature.feature.sns;

import android.text.TextUtils;
import java.util.Calendar;
import java.util.Date;
import of0.a;
import yf0.e;

/* loaded from: classes9.dex */
public class SenderMessageHistories extends e {

    @a
    public SenderTypeMessageHistories image;

    @a
    public SenderTypeMessageHistories video;

    @a
    public SenderTypeMessageHistories web;

    public class SenderTypeMessageHistories extends e {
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

        public SenderTypeMessageHistories(String str, String str2, int i16) {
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
            bg0.e eVar = bg0.e.f15251e;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD = wf0.e.d(jCurrentTimeMillis);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(jCurrentTimeMillis));
            int i16 = calendar.get(11);
            int i17 = calendar.get(7);
            this.dayOfTheWeek_countThatHappened = eVar.d(this.userName, 1, this.TYPE, jD, jCurrentTimeMillis, i17);
            int iD = eVar.d(this.userName, 2, this.TYPE, jD, jCurrentTimeMillis, i17);
            this.dayOfTheWeek_countThatRecalled = iD;
            int i18 = this.dayOfTheWeek_countThatHappened;
            if (i18 > 0) {
                this.dayOfTheWeek_proportionThatRecalled = iD / i18;
            }
            this.hourOfTheDay_countThatHappened = eVar.e(this.userName, 1, this.TYPE, jD, jCurrentTimeMillis, i16);
            int iE = eVar.e(this.userName, 2, this.TYPE, jD, jCurrentTimeMillis, i16);
            this.hourOfTheDay_countThatRecalled = iE;
            int i19 = this.hourOfTheDay_countThatHappened;
            if (i19 > 0) {
                this.hourOfTheDay_proportionThatRecalled = iE / i19;
            }
            this.hourOfTheWeekAndDay_countThatHappened = eVar.c(this.userName, 1, this.TYPE, jD, jCurrentTimeMillis, i17, i16);
            int iC = eVar.c(this.userName, 2, this.TYPE, jD, jCurrentTimeMillis, i17, i16);
            this.hourOfTheWeekAndDay_countThatRecalled = iC;
            int i26 = this.hourOfTheWeekAndDay_countThatHappened;
            if (i26 > 0) {
                this.hourOfTheWeekAndDay_proportionThatRecalled = iC / i26;
            }
            this.total_countThatHappened = eVar.b(this.userName, 1, this.TYPE, jD, jCurrentTimeMillis);
            int iB = eVar.b(this.userName, 2, this.TYPE, jD, jCurrentTimeMillis);
            this.total_countThatRecalled = iB;
            int i27 = this.total_countThatHappened;
            if (i27 > 0) {
                this.total_proportionThatRecalled = iB / i27;
            }
        }

        @Override // of0.b
        public String getName() {
            return this.groupName;
        }
    }

    public SenderMessageHistories(String str) {
        this.image = new SenderTypeMessageHistories(str, "image", 1);
        this.video = new SenderTypeMessageHistories(str, "video", 2);
        this.web = new SenderTypeMessageHistories(str, "webview", 3);
    }

    @Override // of0.b
    public String getName() {
        return "sender_messageHistories";
    }
}
