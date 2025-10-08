package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class y5 {

    /* renamed from: a, reason: collision with root package name */
    public final TimeLineObject f161718a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f161719b;

    /* renamed from: c, reason: collision with root package name */
    public final String f161720c;

    public y5(TimeLineObject timeLineObject, View view, String str) {
        this.f161718a = timeLineObject;
        this.f161719b = new WeakReference(view);
        this.f161720c = str;
    }
}
