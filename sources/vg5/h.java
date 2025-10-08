package vg5;

import android.os.Handler;
import android.os.HandlerThread;
import com.tme.karaoke.lib_singscore.IAllGroveCallback;
import com.tme.karaoke.lib_singscore.IGroveAndHitCallback;
import com.tme.karaoke.lib_singscore.IScoreResultCallback;
import com.tme.karaoke.lib_singscore.ScorerNativeBridge;
import di5.l;

/* loaded from: classes14.dex */
public final class h implements c {

    /* renamed from: a, reason: collision with root package name */
    public final l f381561a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f381562b;

    /* renamed from: c, reason: collision with root package name */
    public final ScorerNativeBridge f381563c = new ScorerNativeBridge();

    /* renamed from: d, reason: collision with root package name */
    public final String f381564d = "TSKScore";

    /* renamed from: e, reason: collision with root package name */
    public HandlerThread f381565e;

    /* renamed from: f, reason: collision with root package name */
    public Handler f381566f;

    /* renamed from: g, reason: collision with root package name */
    public volatile int f381567g;

    /* renamed from: h, reason: collision with root package name */
    public IScoreResultCallback f381568h;

    /* renamed from: i, reason: collision with root package name */
    public IAllGroveCallback f381569i;

    /* renamed from: j, reason: collision with root package name */
    public IGroveAndHitCallback f381570j;

    public h(l lVar, a aVar, HandlerThread handlerThread) {
        this.f381561a = lVar;
        this.f381562b = handlerThread;
    }
}
