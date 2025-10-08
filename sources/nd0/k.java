package nd0;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;

/* loaded from: classes12.dex */
public class k implements FlutterPlugin, EventChannel.StreamHandler, ActivityAware {

    /* renamed from: d */
    public Activity f310050d;

    /* renamed from: e */
    public EventChannel f310051e;

    /* renamed from: f */
    public FlutterPlugin.FlutterPluginBinding f310052f;

    /* renamed from: g */
    public View f310053g;

    /* renamed from: h */
    public EventChannel.EventSink f310054h;

    /* renamed from: i */
    public int f310055i;

    /* renamed from: m */
    public final ViewTreeObserver.OnGlobalLayoutListener f310056m = new j(this);

    public final void a(Activity activity, BinaryMessenger binaryMessenger) {
        if (this.f310051e == null) {
            EventChannel eventChannel = new EventChannel(binaryMessenger, "keyboard_util");
            this.f310051e = eventChannel;
            eventChannel.setStreamHandler(this);
        }
        if (activity == null) {
            return;
        }
        Activity activity2 = this.f310050d;
        if (activity2 == null || !activity2.equals(activity)) {
            View view = this.f310053g;
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.f310056m;
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            this.f310050d = activity;
            View viewFindViewById = activity.findViewById(R.id.content);
            this.f310053g = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        if (this.f310052f != null) {
            a(activityPluginBinding.getActivity(), this.f310052f.getBinaryMessenger());
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f310052f = flutterPluginBinding;
        a(null, flutterPluginBinding.getBinaryMessenger());
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f310050d = null;
        View view = this.f310053g;
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f310056m);
            this.f310053g = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f310052f = null;
        EventChannel eventChannel = this.f310051e;
        if (eventChannel != null) {
            eventChannel.setStreamHandler(null);
        }
        this.f310051e = null;
        this.f310054h = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.f310054h = eventSink;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
