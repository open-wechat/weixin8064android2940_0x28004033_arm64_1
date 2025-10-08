package com.tencent.mm.kara.feature.feature.livehome;

import bg0.k0;
import java.util.Calendar;
import java.util.Date;
import of0.a;
import yf0.e;

/* loaded from: classes9.dex */
public class HistoriesWithAnchorFeatureGroup extends e {
    private String anchorId;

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

    public HistoriesWithAnchorFeatureGroup(String str) {
        this.anchorId = str;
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
        k0 k0Var = k0.f15321e;
        this.dayOfTheWeek_countThatHappened = k0Var.d(this.anchorId, 1, false, jD, jCurrentTimeMillis, i17);
        int iD = k0Var.d(this.anchorId, 2, false, jD, jCurrentTimeMillis, i17);
        this.dayOfTheWeek_countThatRecalled = iD;
        int i18 = this.dayOfTheWeek_countThatHappened;
        if (i18 > 0) {
            this.dayOfTheWeek_proportionThatRecalled = iD / i18;
        }
        this.hourOfTheDay_countThatHappened = k0Var.e(this.anchorId, 1, false, jD, jCurrentTimeMillis, i17);
        int iE = k0Var.e(this.anchorId, 2, false, jD, jCurrentTimeMillis, i17);
        this.hourOfTheDay_countThatRecalled = iE;
        int i19 = this.hourOfTheDay_countThatHappened;
        if (i19 > 0) {
            this.hourOfTheDay_proportionThatRecalled = iE / i19;
        }
        this.hourOfTheWeekAndDay_countThatHappened = k0Var.c(this.anchorId, 1, false, jD, jCurrentTimeMillis, i17, i16);
        int iC = k0Var.c(this.anchorId, 2, false, jD, jCurrentTimeMillis, i17, i16);
        this.hourOfTheWeekAndDay_countThatRecalled = iC;
        int i26 = this.hourOfTheWeekAndDay_countThatHappened;
        if (i26 > 0) {
            this.hourOfTheWeekAndDay_proportionThatRecalled = iC / i26;
        }
        this.total_countThatHappened = k0Var.b(this.anchorId, 1, false, jD, jCurrentTimeMillis);
        int iB = k0Var.b(this.anchorId, 2, false, jD, jCurrentTimeMillis);
        this.total_countThatRecalled = iB;
        int i27 = this.total_countThatHappened;
        if (i27 > 0) {
            this.total_proportionThatRecalled = iB / i27;
        }
    }

    @Override // of0.b
    public String getName() {
        return "HistoriesWithAnchorFeatureGroup";
    }
}
