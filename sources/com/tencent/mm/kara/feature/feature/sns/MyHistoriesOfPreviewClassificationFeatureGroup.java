package com.tencent.mm.kara.feature.feature.sns;

import bg0.s1;
import java.util.Calendar;
import java.util.Date;
import of0.a;
import yf0.e;

/* loaded from: classes9.dex */
public class MyHistoriesOfPreviewClassificationFeatureGroup extends e {

    @a
    public MyTypeHabitsFeatureGroup image = new MyTypeHabitsFeatureGroup("image", 1);

    @a
    public MyTypeHabitsFeatureGroup video = new MyTypeHabitsFeatureGroup("video", 15);

    @a
    public MyTypeHabitsFeatureGroup webview = new MyTypeHabitsFeatureGroup("webview", 3);

    public class MyTypeHabitsFeatureGroup extends e {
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

        public MyTypeHabitsFeatureGroup(String str, int i16) {
            this.groupName = str;
            this.TYPE = i16;
        }

        @Override // yf0.e, of0.b
        public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
            super.build();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD = wf0.e.d(jCurrentTimeMillis);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(jCurrentTimeMillis));
            int i16 = calendar.get(11);
            int i17 = calendar.get(7);
            s1 s1Var = s1.f15375e;
            this.total_countThatHappened = s1Var.b(11, this.TYPE, jD, jCurrentTimeMillis);
            int iB = s1Var.b(12, this.TYPE, jD, jCurrentTimeMillis);
            this.total_countThatRecalled = iB;
            int i18 = this.total_countThatHappened;
            if (i18 > 0) {
                this.total_proportionThatRecalled = iB / i18;
            }
            this.dayOfTheWeek_countThatHappened = s1Var.f(11, this.TYPE, jD, jCurrentTimeMillis, i17);
            int iF = s1Var.f(12, this.TYPE, jD, jCurrentTimeMillis, i17);
            this.dayOfTheWeek_countThatRecalled = iF;
            int i19 = this.dayOfTheWeek_countThatHappened;
            if (i19 > 0) {
                this.dayOfTheWeek_proportionThatRecalled = iF / i19;
            }
            this.hourOfTheDay_countThatHappened = s1Var.h(11, this.TYPE, jD, jCurrentTimeMillis, i16);
            int iH = s1Var.h(12, this.TYPE, jD, jCurrentTimeMillis, i16);
            this.hourOfTheDay_countThatRecalled = iH;
            int i26 = this.hourOfTheDay_countThatHappened;
            if (i26 > 0) {
                this.hourOfTheDay_proportionThatRecalled = iH / i26;
            }
            this.hourOfTheWeekAndDay_countThatHappened = s1Var.d(11, this.TYPE, jD, jCurrentTimeMillis, i17, i16);
            int iD = s1Var.d(12, this.TYPE, jD, jCurrentTimeMillis, i17, i16);
            this.hourOfTheWeekAndDay_countThatRecalled = iD;
            int i27 = this.hourOfTheWeekAndDay_countThatHappened;
            if (i27 > 0) {
                this.hourOfTheWeekAndDay_proportionThatRecalled = iD / i27;
            }
        }

        @Override // of0.b
        public String getName() {
            return this.groupName;
        }
    }

    @Override // of0.b
    public String getName() {
        return "historiesOfPreviewClassification";
    }
}
