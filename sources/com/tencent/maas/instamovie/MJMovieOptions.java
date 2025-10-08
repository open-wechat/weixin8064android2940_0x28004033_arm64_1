package com.tencent.maas.instamovie;

import com.tencent.maas.model.time.MJTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public class MJMovieOptions {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29575a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29576b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f29577c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f29578d;

    /* renamed from: e, reason: collision with root package name */
    public final float f29579e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f29580f;

    /* renamed from: g, reason: collision with root package name */
    public final yf.c f29581g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f29582h;

    /* renamed from: i, reason: collision with root package name */
    public final float f29583i;

    /* renamed from: j, reason: collision with root package name */
    public MJTime f29584j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f29585k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f29586l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f29587m;

    /* renamed from: n, reason: collision with root package name */
    public MJTime f29588n;

    /* renamed from: o, reason: collision with root package name */
    public List f29589o;

    public MJMovieOptions(boolean z16, boolean z17, boolean z18) {
        this.f29585k = false;
        this.f29586l = false;
        this.f29587m = false;
        MJTime mJTime = MJTime.PositiveInfinityTime;
        this.f29588n = mJTime;
        this.f29589o = Collections.emptyList();
        this.f29575a = z16;
        this.f29576b = z17;
        this.f29577c = z18;
        this.f29578d = false;
        this.f29579e = 0.0f;
        this.f29580f = true;
        this.f29581g = null;
        this.f29582h = true;
        this.f29583i = Float.POSITIVE_INFINITY;
        this.f29584j = mJTime;
    }

    private boolean hasVideoTranscodingOptimDimensionLevel() {
        return this.f29581g != null;
    }

    private int videoTranscodingOptimDimensionLevel() {
        yf.c cVar = this.f29581g;
        if (cVar == null) {
            return -1;
        }
        return cVar.f435278d;
    }

    public float blankTemplatePreviewOffsetPercent() {
        return this.f29579e;
    }

    public List<String> getDefaultTemplateIDs() {
        return this.f29589o;
    }

    public MJTime getMaxDuration() {
        return this.f29584j;
    }

    public MJTime getRetainOriginalMediaDurationThreshold() {
        return this.f29588n;
    }

    public boolean isAIAnalysisEnabled() {
        return this.f29582h;
    }

    public boolean isBGMMuted() {
        return this.f29577c;
    }

    public boolean isLyricEnabled() {
        return this.f29575a;
    }

    public boolean isOSTMuted() {
        return this.f29576b;
    }

    public boolean isVideoTranscodingOptimEnabled() {
        return this.f29580f;
    }

    public float preprocTimeoutLimitSeconds() {
        return this.f29583i;
    }

    public void setDefaultTemplateIDs(List<String> list) {
        this.f29589o = list;
    }

    public void setMaxDuration(MJTime mJTime) {
        this.f29584j = mJTime;
    }

    public void setRetainOriginalMediaDurationThreshold(MJTime mJTime) {
        this.f29588n = mJTime;
    }

    public void setShouldAutoRecommendBGM(boolean z16) {
        this.f29586l = z16;
    }

    public void setShouldRecommendBGMForRecommendedTemplates(boolean z16) {
        this.f29585k = z16;
    }

    public void setShouldRetainOriginalMediaDuration(boolean z16) {
        this.f29587m = z16;
    }

    public boolean shouldAdjustBlankTemplatePreviewOffset() {
        return this.f29578d;
    }

    public boolean shouldAutoRecommendBGM() {
        return this.f29586l;
    }

    public boolean shouldRecommendBGMForRecommendedTemplates() {
        return this.f29585k;
    }

    public boolean shouldRetainOriginalMediaDuration() {
        return this.f29587m;
    }

    public MJMovieOptions(boolean z16, boolean z17, boolean z18, boolean z19, float f16) {
        this.f29585k = false;
        this.f29586l = false;
        this.f29587m = false;
        MJTime mJTime = MJTime.PositiveInfinityTime;
        this.f29588n = mJTime;
        this.f29589o = Collections.emptyList();
        this.f29575a = z16;
        this.f29576b = z17;
        this.f29577c = z18;
        this.f29578d = z19;
        this.f29579e = f16;
        this.f29580f = true;
        this.f29581g = null;
        this.f29582h = true;
        this.f29583i = Float.POSITIVE_INFINITY;
        this.f29584j = mJTime;
    }

    public MJMovieOptions(boolean z16, boolean z17, boolean z18, boolean z19, float f16, boolean z26, yf.c cVar, boolean z27, float f17) {
        this.f29585k = false;
        this.f29586l = false;
        this.f29587m = false;
        MJTime mJTime = MJTime.PositiveInfinityTime;
        this.f29588n = mJTime;
        this.f29589o = Collections.emptyList();
        this.f29575a = z16;
        this.f29576b = z17;
        this.f29577c = z18;
        this.f29578d = z19;
        this.f29579e = f16;
        this.f29580f = z26;
        this.f29581g = cVar;
        this.f29582h = z27;
        this.f29583i = f17;
        this.f29584j = mJTime;
    }

    private MJMovieOptions(boolean z16, boolean z17, boolean z18, boolean z19, float f16, boolean z26, int i16, boolean z27, float f17) {
        this.f29585k = false;
        this.f29586l = false;
        this.f29587m = false;
        MJTime mJTime = MJTime.PositiveInfinityTime;
        this.f29588n = mJTime;
        this.f29589o = Collections.emptyList();
        this.f29575a = z16;
        this.f29576b = z17;
        this.f29577c = z18;
        this.f29578d = z19;
        this.f29579e = f16;
        this.f29580f = z26;
        this.f29581g = i16 == -1 ? null : yf.c.a(i16);
        this.f29582h = z27;
        this.f29583i = f17;
        this.f29584j = mJTime;
    }

    private MJMovieOptions(boolean z16, boolean z17, boolean z18, boolean z19, float f16, boolean z26, int i16, boolean z27, float f17, MJTime mJTime, boolean z28, boolean z29, boolean z36, MJTime mJTime2, String[] strArr) {
        this.f29585k = false;
        this.f29586l = false;
        this.f29587m = false;
        this.f29588n = MJTime.PositiveInfinityTime;
        this.f29589o = Collections.emptyList();
        this.f29575a = z16;
        this.f29576b = z17;
        this.f29577c = z18;
        this.f29578d = z19;
        this.f29579e = f16;
        this.f29580f = z26;
        this.f29581g = i16 == -1 ? null : yf.c.a(i16);
        this.f29582h = z27;
        this.f29583i = f17;
        this.f29584j = mJTime;
        this.f29585k = z28;
        this.f29586l = z29;
        this.f29587m = z36;
        this.f29588n = mJTime2;
        ArrayList arrayList = new ArrayList(strArr.length);
        Collections.addAll(arrayList, strArr);
        this.f29589o = arrayList;
    }
}
