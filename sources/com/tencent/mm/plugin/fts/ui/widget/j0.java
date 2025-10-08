package com.tencent.mm.plugin.fts.ui.widget;

import android.content.Context;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes15.dex */
public class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f129939a;

    /* renamed from: b, reason: collision with root package name */
    public i0 f129940b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f129941c = false;

    /* renamed from: d, reason: collision with root package name */
    public final FTSVoiceInputLayoutImpl f129942d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f129943e;

    /* renamed from: f, reason: collision with root package name */
    public final ProgressBar f129944f;

    /* renamed from: g, reason: collision with root package name */
    public long f129945g;

    /* renamed from: h, reason: collision with root package name */
    public long f129946h;

    /* renamed from: i, reason: collision with root package name */
    public long f129947i;

    /* renamed from: j, reason: collision with root package name */
    public Toast f129948j;

    public j0(Context context, FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl, TextView textView, ProgressBar progressBar) {
        g0 g0Var = new g0(this);
        h0 h0Var = new h0(this);
        this.f129939a = (MMActivity) context;
        this.f129942d = fTSVoiceInputLayoutImpl;
        this.f129943e = textView;
        this.f129944f = progressBar;
        fTSVoiceInputLayoutImpl.setFTSVoiceDetectListener(g0Var);
        fTSVoiceInputLayoutImpl.setLongClickLisnter(h0Var);
    }
}
