package io.flutter.embedding.android;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;

/* loaded from: classes12.dex */
class FlutterDrawInfoView extends View {
    private static final String TAG = "FlutterDrawInfoView";
    private FlutterEngine flutterEngine;
    private boolean needNotifyDraw;

    public FlutterDrawInfoView(Context context) {
        super(context);
        this.needNotifyDraw = false;
    }

    public void bindFlutterEngine(FlutterEngine flutterEngine) {
        this.flutterEngine = flutterEngine;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        Log.i(TAG, "onAttachedToWindow");
        this.needNotifyDraw = true;
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        Log.i(TAG, "onDetachedFromWindow");
        this.needNotifyDraw = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.needNotifyDraw) {
            Log.i(TAG, "onDraw");
            this.needNotifyDraw = false;
            FlutterEngine flutterEngine = this.flutterEngine;
            if (flutterEngine != null) {
                flutterEngine.markFlutterViewDraw();
            }
        }
    }
}
