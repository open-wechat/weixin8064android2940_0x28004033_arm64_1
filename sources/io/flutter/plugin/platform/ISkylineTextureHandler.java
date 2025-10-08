package io.flutter.plugin.platform;

import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import gl.d4;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&J<\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H&J2\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H&J\"\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&J*\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H&J\"\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&\u00a8\u0006\u0015\u00c0\u0006\u0003"}, d2 = {"Lio/flutter/plugin/platform/ISkylineTextureHandler;", "", "", "engineId", "", "type", d4.COL_ID, "Landroid/graphics/SurfaceTexture;", "onCreateTexture", "surfaceTexture", "width", "height", "Loh5/f0;", "onTextureReady", "onTextureUpdate", "onTextureDestroy", "Landroid/view/MotionEvent;", "motionEvent", "onTextureTouch", "", "onDestroyTexture", "skyline_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public interface ISkylineTextureHandler {
    SurfaceTexture onCreateTexture(int engineId, String type, int id6);

    boolean onDestroyTexture(int engineId, String type, int id6);

    void onTextureDestroy(int i16, String str, int i17);

    void onTextureReady(int i16, String str, int i17, SurfaceTexture surfaceTexture, int i18, int i19);

    void onTextureTouch(int i16, String str, int i17, MotionEvent motionEvent);

    void onTextureUpdate(int i16, String str, int i17, int i18, int i19);
}
