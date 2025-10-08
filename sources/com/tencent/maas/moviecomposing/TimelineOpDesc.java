package com.tencent.maas.moviecomposing;

import com.tencent.maas.model.time.MJTime;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class TimelineOpDesc {

    /* renamed from: a, reason: collision with root package name */
    public final String f29861a;

    /* renamed from: b, reason: collision with root package name */
    public final MJTime f29862b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29863c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29864d;

    /* renamed from: e, reason: collision with root package name */
    public final String f29865e;

    /* renamed from: f, reason: collision with root package name */
    public final String f29866f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f29867g;

    public TimelineOpDesc(String str, MJTime mJTime, String str2) {
        this(str, mJTime, str2, null, null, null, null);
    }

    public String getFocusedSegmentID() {
        return this.f29863c;
    }

    public MJTime getPlayheadTime() {
        return this.f29862b;
    }

    public String getRedoValue() {
        return this.f29865e;
    }

    public String getTitle() {
        return this.f29861a;
    }

    public String getUndoValue() {
        return this.f29864d;
    }

    public Map<String, String> getUserInfos() {
        return this.f29867g;
    }

    public String getValueFormatter() {
        return this.f29866f;
    }

    public TimelineOpDesc(String str, MJTime mJTime, String str2, String str3, String str4, String str5) {
        this(str, mJTime, str2, str3, str4, str5, null);
    }

    public TimelineOpDesc(String str, MJTime mJTime, String str2, String str3, String str4, String str5, HashMap<String, String> map) {
        this.f29861a = str;
        this.f29862b = mJTime;
        this.f29863c = str2;
        this.f29864d = str3;
        this.f29865e = str4;
        this.f29866f = str5;
        this.f29867g = map;
    }
}
