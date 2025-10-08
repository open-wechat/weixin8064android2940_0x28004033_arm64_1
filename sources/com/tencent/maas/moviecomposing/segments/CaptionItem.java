package com.tencent.maas.moviecomposing.segments;

import com.tencent.maas.model.time.MJTimeRange;
import java.util.Objects;

/* loaded from: classes6.dex */
public class CaptionItem {

    /* renamed from: a, reason: collision with root package name */
    public final String f29962a;

    /* renamed from: b, reason: collision with root package name */
    public final MJTimeRange f29963b;

    public CaptionItem(String str, MJTimeRange mJTimeRange) {
        this.f29962a = str;
        this.f29963b = mJTimeRange;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CaptionItem captionItem = (CaptionItem) obj;
        return Objects.equals(this.f29962a, captionItem.f29962a) && Objects.equals(this.f29963b, captionItem.f29963b);
    }

    public String getText() {
        return this.f29962a;
    }

    public MJTimeRange getTimeRange() {
        return this.f29963b;
    }

    public String toString() {
        return "CaptionItem{text='" + this.f29962a + "', timeRange=" + this.f29963b + '}';
    }
}
