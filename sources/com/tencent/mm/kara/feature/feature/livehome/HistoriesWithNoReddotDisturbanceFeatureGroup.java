package com.tencent.mm.kara.feature.feature.livehome;

import bg0.f0;
import java.util.Calendar;
import java.util.Date;
import of0.a;
import yf0.e;

/* loaded from: classes9.dex */
public class HistoriesWithNoReddotDisturbanceFeatureGroup extends e {

    @a
    public int dayOfTheWeek_countThatHappened = 0;

    @a
    public int dayOfTheWeek_countThatRecalled = 0;

    @a
    public float dayOfTheWeek_proportionThatRecalled = 0.0f;

    @a
    public int hourOfTheDay_countThatHappened = 0;

    @a
    public int hourOfTheDay_countThatRecalled = 0;

    @a
    public float hourOfTheDay_proportionThatRecalled = 0.0f;

    @a
    public int hourOfTheWeekAndDay_countThatHappened = 0;

    @a
    public int hourOfTheWeekAndDay_countThatRecalled = 0;

    @a
    public float hourOfTheWeekAndDay_proportionThatRecalled = 0.0f;

    @a
    public int total_countThatHappened = 0;

    @a
    public int total_countThatRecalled = 0;

    @a
    public float total_proportionThatRecalled = 0.0f;

    @Override // yf0.e, of0.b
    public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.build();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jD = wf0.e.d(jCurrentTimeMillis);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jCurrentTimeMillis));
        int i16 = calendar.get(11);
        int i17 = calendar.get(7);
        f0 f0Var = f0.f15264e;
        this.dayOfTheWeek_countThatHappened = f0Var.d(1, true, jD, jCurrentTimeMillis, i17);
        int iD = f0Var.d(2, true, jD, jCurrentTimeMillis, i17);
        this.dayOfTheWeek_countThatRecalled = iD;
        int i18 = this.dayOfTheWeek_countThatHappened;
        if (i18 > 0) {
            this.dayOfTheWeek_proportionThatRecalled = iD / i18;
        }
        this.hourOfTheDay_countThatHappened = f0Var.e(1, true, jD, jCurrentTimeMillis, i17);
        int iE = f0Var.e(2, true, jD, jCurrentTimeMillis, i17);
        this.hourOfTheDay_countThatRecalled = iE;
        int i19 = this.hourOfTheDay_countThatHappened;
        if (i19 > 0) {
            this.hourOfTheDay_proportionThatRecalled = iE / i19;
        }
        this.hourOfTheWeekAndDay_countThatHappened = f0Var.c(1, true, jD, jCurrentTimeMillis, i17, i16);
        int iC = f0Var.c(2, true, jD, jCurrentTimeMillis, i17, i16);
        this.hourOfTheWeekAndDay_countThatRecalled = iC;
        int i26 = this.hourOfTheWeekAndDay_countThatHappened;
        if (i26 > 0) {
            this.hourOfTheWeekAndDay_proportionThatRecalled = iC / i26;
        }
        this.total_countThatHappened = f0Var.b(1, true, jD, jCurrentTimeMillis);
        int iB = f0Var.b(2, true, jD, jCurrentTimeMillis);
        this.total_countThatRecalled = iB;
        int i27 = this.total_countThatHappened;
        if (i27 > 0) {
            this.total_proportionThatRecalled = iB / i27;
        }
    }

    @Override // of0.b
    public String getName() {
        return "HistoriesWithNoReddotDisturbanceFeatureGroup";
    }
}
