package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class v5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f118519a;

    /* renamed from: b, reason: collision with root package name */
    public final Pattern f118520b;

    /* renamed from: c, reason: collision with root package name */
    public final int f118521c;

    /* renamed from: d, reason: collision with root package name */
    public final int f118522d;

    /* renamed from: e, reason: collision with root package name */
    public final int f118523e;

    /* renamed from: f, reason: collision with root package name */
    public final int f118524f;

    public v5(Context context, boolean z16, boolean z17) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        this.f118519a = context;
        this.f118520b = Pattern.compile("<em class=\"highlight\">\\S+</em>");
        this.f118521c = 22;
        this.f118522d = 5;
        this.f118523e = z16 ? z17 ? context.getResources().getColor(R.color.BW_100_Alpha_0_5) : context.getResources().getColor(R.color.BW_100_Alpha_0_5) : z17 ? context.getResources().getColor(R.color.BW_100_Alpha_0_5) : context.getResources().getColor(R.color.FG_1);
        int color = (z16 || z17) ? context.getResources().getColor(R.color.BW_100_Alpha_0_8) : context.getResources().getColor(R.color.FG_0);
        this.f118524f = color;
    }
}
