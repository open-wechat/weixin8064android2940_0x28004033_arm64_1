package qs2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import d05.z;
import kotlin.jvm.internal.o;
import ps2.m;
import ti4.n;
import ti4.v;
import ti4.y;

/* loaded from: classes9.dex */
public final class h implements n {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f339523d;

    /* renamed from: e, reason: collision with root package name */
    public int f339524e;

    public h(AppCompatActivity activity) {
        o.g(activity, "activity");
        this.f339523d = activity;
    }

    @Override // ti4.n
    public void D4(String query, boolean z16) {
        o.g(query, "query");
    }

    @Override // ti4.o
    public Context I() {
        return this.f339523d;
    }

    @Override // vh4.c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public WebSearchWebView getWebView() {
        if (!e3.f()) {
            return null;
        }
        AppCompatActivity activity = this.f339523d;
        o.g(activity, "activity");
        return ((m) ((ps2.a) z.f207384a.a(activity).c(ps2.a.class))).K3();
    }

    @Override // ti4.m, ti4.o
    public y c() {
        AppCompatActivity activity = this.f339523d;
        o.g(activity, "activity");
        return ((m) ((ps2.a) z.f207384a.a(activity).c(ps2.a.class))).I3();
    }

    @Override // vh4.c
    public int q2() {
        return fi5.d.b(this.f339524e / is4.a.g(this.f339523d));
    }

    @Override // ti4.m, ti4.o
    public v d() {
        if (!e3.f()) {
            return null;
        }
        AppCompatActivity activity = this.f339523d;
        o.g(activity, "activity");
        return (j) ((oh5.n) ((m) ((ps2.a) z.f207384a.a(activity).c(ps2.a.class))).f330549h).getValue();
    }
}
