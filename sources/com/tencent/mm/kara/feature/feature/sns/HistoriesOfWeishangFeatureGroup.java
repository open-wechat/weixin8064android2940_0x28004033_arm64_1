package com.tencent.mm.kara.feature.feature.sns;

import bg0.s1;
import java.util.Calendar;
import java.util.Date;
import of0.a;
import yf0.e;

/* loaded from: classes9.dex */
public class HistoriesOfWeishangFeatureGroup extends e {

    @a
    public WeishangWebviewFeatureGroup image = new WeishangWebviewFeatureGroup("image", 1);

    @a
    public WeishangWebviewFeatureGroup video = new WeishangWebviewFeatureGroup("video", 15);

    @a
    public WeishangWebviewFeatureGroup webview = new WeishangWebviewFeatureGroup("webview", 3);

    public class WeishangWebviewFeatureGroup extends e {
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

        public WeishangWebviewFeatureGroup(String str, int i16) {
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
            this.total_countThatHappened = s1Var.n(11, this.TYPE, jD, jCurrentTimeMillis);
            int iN = s1Var.n(12, this.TYPE, jD, jCurrentTimeMillis);
            this.total_countThatRecalled = iN;
            int i18 = this.total_countThatHappened;
            if (i18 > 0) {
                this.total_proportionThatRecalled = iN / i18;
            }
            this.dayOfTheWeek_countThatHappened = s1Var.p(11, this.TYPE, jD, jCurrentTimeMillis, i17);
            int iP = s1Var.p(12, this.TYPE, jD, jCurrentTimeMillis, i17);
            this.dayOfTheWeek_countThatRecalled = iP;
            int i19 = this.dayOfTheWeek_countThatHappened;
            if (i19 > 0) {
                this.dayOfTheWeek_proportionThatRecalled = iP / i19;
            }
            this.hourOfTheDay_countThatHappened = s1Var.q(11, this.TYPE, jD, jCurrentTimeMillis, i16);
            int iQ = s1Var.q(12, this.TYPE, jD, jCurrentTimeMillis, i16);
            this.hourOfTheDay_countThatRecalled = iQ;
            int i26 = this.hourOfTheDay_countThatHappened;
            if (i26 > 0) {
                this.hourOfTheDay_proportionThatRecalled = iQ / i26;
            }
            this.hourOfTheWeekAndDay_countThatHappened = s1Var.o(11, this.TYPE, jD, jCurrentTimeMillis, i17, i16);
            int iO = s1Var.o(12, this.TYPE, jD, jCurrentTimeMillis, i17, i16);
            this.hourOfTheWeekAndDay_countThatRecalled = iO;
            int i27 = this.hourOfTheWeekAndDay_countThatHappened;
            if (i27 > 0) {
                this.hourOfTheWeekAndDay_proportionThatRecalled = iO / i27;
            }
        }

        @Override // of0.b
        public String getName() {
            return this.groupName;
        }
    }

    @Override // of0.b
    public String getName() {
        return "historiesOfWeishang";
    }
}
