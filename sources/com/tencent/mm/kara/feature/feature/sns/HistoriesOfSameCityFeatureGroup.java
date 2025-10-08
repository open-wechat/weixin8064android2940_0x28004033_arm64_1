package com.tencent.mm.kara.feature.feature.sns;

import android.text.TextUtils;
import bg0.s1;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.Calendar;
import java.util.Date;
import of0.a;
import wq4.i24;
import yf0.e;

/* loaded from: classes4.dex */
public class HistoriesOfSameCityFeatureGroup extends e {

    @a
    public SameCityHabitsFeatureGroup image;

    @a
    public SameCityHabitsFeatureGroup video;

    @a
    public SameCityHabitsFeatureGroup webview;

    /* loaded from: classes9.dex */
    public class SameCityHabitsFeatureGroup extends e {
        private final int TYPE;
        private String city;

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

        public SameCityHabitsFeatureGroup(String str, int i16, String str2) {
            this.groupName = str;
            this.TYPE = i16;
            this.city = str2;
        }

        @Override // yf0.e, of0.b
        public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
            super.build();
            if (TextUtils.isEmpty(this.city)) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD = wf0.e.d(jCurrentTimeMillis);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(jCurrentTimeMillis));
            int i16 = calendar.get(11);
            int i17 = calendar.get(7);
            s1 s1Var = s1.f15375e;
            this.total_countThatHappened = s1Var.j(11, this.TYPE, jD, jCurrentTimeMillis, this.city);
            int iJ = s1Var.j(12, this.TYPE, jD, jCurrentTimeMillis, this.city);
            this.total_countThatRecalled = iJ;
            int i18 = this.total_countThatHappened;
            if (i18 > 0) {
                this.total_proportionThatRecalled = iJ / i18;
            }
            this.dayOfTheWeek_countThatHappened = s1Var.l(11, this.TYPE, jD, jCurrentTimeMillis, i17, this.city);
            int iL = s1Var.l(12, this.TYPE, jD, jCurrentTimeMillis, i17, this.city);
            this.dayOfTheWeek_countThatRecalled = iL;
            int i19 = this.dayOfTheWeek_countThatHappened;
            if (i19 > 0) {
                this.dayOfTheWeek_proportionThatRecalled = iL / i19;
            }
            this.hourOfTheDay_countThatHappened = s1Var.m(11, this.TYPE, jD, jCurrentTimeMillis, i16, this.city);
            int iM = s1Var.m(12, this.TYPE, jD, jCurrentTimeMillis, i16, this.city);
            this.hourOfTheDay_countThatRecalled = iM;
            int i26 = this.hourOfTheDay_countThatHappened;
            if (i26 > 0) {
                this.hourOfTheDay_proportionThatRecalled = iM / i26;
            }
            this.hourOfTheWeekAndDay_countThatHappened = s1Var.k(11, this.TYPE, jD, jCurrentTimeMillis, i17, i16, this.city);
            int iK = s1Var.k(12, this.TYPE, jD, jCurrentTimeMillis, i17, i16, this.city);
            this.hourOfTheWeekAndDay_countThatRecalled = iK;
            int i27 = this.hourOfTheWeekAndDay_countThatHappened;
            if (i27 > 0) {
                this.hourOfTheWeekAndDay_proportionThatRecalled = iK / i27;
            }
        }

        @Override // of0.b
        public String getName() {
            return this.groupName;
        }
    }

    public HistoriesOfSameCityFeatureGroup(SnsInfo snsInfo) {
        i24 i24Var;
        String str;
        TimeLineObject timeLine = snsInfo.getTimeLine();
        String strSubstring = "";
        if (timeLine != null && (i24Var = timeLine.Location) != null && (str = i24Var.f401272f) != null) {
            strSubstring = str;
        }
        strSubstring = strSubstring.endsWith("\u5e02") ? strSubstring.substring(0, strSubstring.length() - 1) : strSubstring;
        this.image = new SameCityHabitsFeatureGroup("image", 1, strSubstring);
        this.video = new SameCityHabitsFeatureGroup("video", 15, strSubstring);
        this.webview = new SameCityHabitsFeatureGroup("webview", 3, strSubstring);
    }

    @Override // of0.b
    public String getName() {
        return "historiesOfSameCity";
    }
}
