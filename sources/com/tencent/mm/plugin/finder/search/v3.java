package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.TextView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;

/* loaded from: classes2.dex */
public final class v3 {

    /* renamed from: a, reason: collision with root package name */
    public TextView f118510a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f118511b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f118512c;

    /* renamed from: d, reason: collision with root package name */
    public View f118513d;

    /* renamed from: e, reason: collision with root package name */
    public View f118514e;

    public v3(a4 a4Var) {
    }

    public final TextView a() {
        TextView textView = this.f118512c;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("hintText");
        throw null;
    }

    public final TextView b() {
        TextView textView = this.f118510a;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o(MimeTypes.BASE_TYPE_TEXT);
        throw null;
    }
}
