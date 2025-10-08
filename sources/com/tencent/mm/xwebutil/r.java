package com.tencent.mm.xwebutil;

import android.content.BroadcastReceiver;
import android.view.View;
import android.webkit.ValueCallback;
import android.widget.RelativeLayout;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f201495a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f201496b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f201497c;

    /* renamed from: d, reason: collision with root package name */
    public final String f201498d;

    /* renamed from: e, reason: collision with root package name */
    public final String f201499e;

    /* renamed from: f, reason: collision with root package name */
    public final String f201500f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.xweb.i f201501g;

    /* renamed from: h, reason: collision with root package name */
    public final ITPPlayer f201502h;

    /* renamed from: i, reason: collision with root package name */
    public final p f201503i;

    /* renamed from: j, reason: collision with root package name */
    public final eo.e f201504j;

    /* renamed from: k, reason: collision with root package name */
    public final eo.c f201505k;

    /* renamed from: l, reason: collision with root package name */
    public final WeakReference f201506l;

    /* renamed from: m, reason: collision with root package name */
    public final ValueCallback f201507m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f201508n;

    public r(MMActivity mMActivity, RelativeLayout relativeLayout, View view, RelativeLayout relativeLayout2, WeImageView weImageView, XWebAudioPlayerProgress xWebAudioPlayerProgress, String str, String str2, String str3, String str4, long j16, long j17, long j18, com.tencent.xweb.i iVar, ITPPlayer iTPPlayer, p pVar, eo.e eVar, eo.c cVar, BroadcastReceiver broadcastReceiver, ValueCallback valueCallback) {
        this.f201495a = new WeakReference(mMActivity);
        new WeakReference(relativeLayout);
        new WeakReference(view);
        new WeakReference(relativeLayout2);
        this.f201496b = new WeakReference(weImageView);
        this.f201497c = new WeakReference(xWebAudioPlayerProgress);
        this.f201498d = str;
        this.f201499e = str3;
        this.f201500f = str4;
        this.f201501g = iVar;
        this.f201502h = iTPPlayer;
        this.f201503i = pVar;
        this.f201504j = eVar;
        this.f201505k = cVar;
        this.f201506l = new WeakReference(broadcastReceiver);
        this.f201507m = valueCallback;
        this.f201508n = false;
    }

    public MMActivity a() {
        WeakReference weakReference = this.f201495a;
        if (weakReference == null) {
            return null;
        }
        return (MMActivity) weakReference.get();
    }

    public XWebAudioPlayerProgress b() {
        WeakReference weakReference = this.f201497c;
        if (weakReference == null) {
            return null;
        }
        return (XWebAudioPlayerProgress) weakReference.get();
    }
}
