package dev.fluttercommunity.plus.connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.EventChannel;
import zg5.a;
import zg5.b;

/* loaded from: classes12.dex */
public class ConnectivityBroadcastReceiver extends BroadcastReceiver implements EventChannel.StreamHandler {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f210817i = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Context f210818d;

    /* renamed from: e, reason: collision with root package name */
    public final a f210819e;

    /* renamed from: f, reason: collision with root package name */
    public EventChannel.EventSink f210820f;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f210821g = new Handler(Looper.getMainLooper());

    /* renamed from: h, reason: collision with root package name */
    public ConnectivityManager.NetworkCallback f210822h;

    public ConnectivityBroadcastReceiver(Context context, a aVar) {
        this.f210818d = context;
        this.f210819e = aVar;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        ConnectivityManager.NetworkCallback networkCallback = this.f210822h;
        if (networkCallback != null) {
            this.f210819e.f444758a.unregisterNetworkCallback(networkCallback);
            this.f210822h = null;
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.f210820f = eventSink;
        b bVar = new b(this);
        this.f210822h = bVar;
        this.f210819e.f444758a.registerDefaultNetworkCallback(bVar);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        EventChannel.EventSink eventSink = this.f210820f;
        if (eventSink != null) {
            eventSink.success(this.f210819e.a());
        }
    }
}
