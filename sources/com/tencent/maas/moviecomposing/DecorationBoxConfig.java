package com.tencent.maas.moviecomposing;

import com.tencent.maas.handlebox.model.MJHandleBoxBorderStyle;
import com.tencent.maas.handlebox.model.MJHandleBoxItem;
import com.tencent.maas.handlebox.model.MJHandleBoxTitle;
import com.tencent.maas.model.MJEdgeInsets;
import java.util.List;

/* loaded from: classes6.dex */
public class DecorationBoxConfig {

    /* renamed from: a, reason: collision with root package name */
    public final String f29818a;

    /* renamed from: b, reason: collision with root package name */
    public final List f29819b;

    /* renamed from: c, reason: collision with root package name */
    public final List f29820c;

    /* renamed from: d, reason: collision with root package name */
    public final MJEdgeInsets f29821d;

    /* renamed from: e, reason: collision with root package name */
    public final MJHandleBoxBorderStyle f29822e;

    public DecorationBoxConfig(String str, List list, List list2, MJEdgeInsets mJEdgeInsets, MJHandleBoxBorderStyle mJHandleBoxBorderStyle) {
        this.f29818a = str;
        this.f29819b = list;
        this.f29820c = list2;
        this.f29821d = mJEdgeInsets;
        this.f29822e = mJHandleBoxBorderStyle;
    }

    public MJHandleBoxBorderStyle getBorderStyle() {
        return this.f29822e;
    }

    public List<MJHandleBoxItem> getBoxItems() {
        return this.f29819b;
    }

    public MJEdgeInsets getEdgeInsets() {
        return this.f29821d;
    }

    public String getSegmentID() {
        return this.f29818a;
    }

    public List<MJHandleBoxTitle> getTitles() {
        return this.f29820c;
    }
}
