package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import com.tencent.mm.R;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class u5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f118479a;

    /* renamed from: b, reason: collision with root package name */
    public final Pattern f118480b;

    /* renamed from: c, reason: collision with root package name */
    public final int f118481c;

    /* renamed from: d, reason: collision with root package name */
    public final int f118482d;

    /* renamed from: e, reason: collision with root package name */
    public final int f118483e;

    /* renamed from: f, reason: collision with root package name */
    public final int f118484f;

    public u5(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f118479a = context;
        this.f118480b = Pattern.compile("<em class=\"highlight\">\\S+</em>");
        this.f118481c = 22;
        this.f118482d = 5;
        this.f118483e = context.getResources().getColor(R.color.FG_0);
        this.f118484f = context.getResources().getColor(R.color.FG_1);
    }
}
