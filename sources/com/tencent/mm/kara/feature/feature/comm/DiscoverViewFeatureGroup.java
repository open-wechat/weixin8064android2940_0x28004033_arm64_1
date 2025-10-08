package com.tencent.mm.kara.feature.feature.comm;

import of0.a;
import sr.b;
import sr.c;
import yf0.e;

/* loaded from: classes9.dex */
public class DiscoverViewFeatureGroup extends e {

    @a
    public int numberOfUnreadAtTab = 0;

    @a
    public int badgeAtTab = 0;

    @a
    public int badgeAtMonentCell = 0;

    @a
    public int badgeAtFinderCell = 0;

    @a
    public int numberOfUnreadAtMomentCell = 0;

    @a
    public int numberOfUnreadAtFinderCell = 0;

    @a
    public int[] preSubEntrance = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public float enterProbabilityBaseOnTime = 0.0f;
    public float enterProbabilityBaseOnSeries = 0.0f;

    @a
    public int badgeAtLiveCell = 0;

    @Override // yf0.e, of0.b
    public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.build();
        sr.a aVar = b.f357998a;
        switch (b.f357998a.ordinal()) {
            case 0:
                this.preSubEntrance[0] = 1;
                break;
            case 1:
                this.preSubEntrance[1] = 1;
                break;
            case 2:
                this.preSubEntrance[2] = 1;
                break;
            case 3:
                this.preSubEntrance[3] = 1;
                break;
            case 4:
                this.preSubEntrance[4] = 1;
                break;
            case 5:
                this.preSubEntrance[5] = 1;
                break;
            case 6:
                this.preSubEntrance[6] = 1;
                break;
            case 7:
                this.preSubEntrance[7] = 1;
                break;
            case 8:
                this.preSubEntrance[8] = 1;
                break;
            case 9:
                this.preSubEntrance[9] = 1;
                break;
            case 10:
                this.preSubEntrance[10] = 1;
                break;
        }
        this.numberOfUnreadAtFinderCell = c.f358004f;
        this.numberOfUnreadAtMomentCell = c.f358005g;
        this.badgeAtMonentCell = c.f358000b ? 1 : 0;
        this.badgeAtFinderCell = c.f358001c ? 1 : 0;
        this.badgeAtLiveCell = c.f358002d ? 1 : 0;
        this.badgeAtTab = c.f357999a ? 1 : 0;
        this.numberOfUnreadAtTab = c.f358003e;
    }

    @Override // of0.b
    public String getName() {
        return "discover_view";
    }
}
