package com.tencent.mm.plugin.finder.live.controller.base;

import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.g21;
import wq4.v61;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J'\u0010\t\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u00a2\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/controller/base/LiveRoomController;", "Landroidx/lifecycle/c1;", "", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "bu", "business", "(Ljava/lang/Class;)Landroidx/lifecycle/c1;", "ctrl", "controller", "(Ljava/lang/Class;)Lcom/tencent/mm/plugin/finder/live/controller/base/LiveRoomController;", "Lcom/tencent/mm/plugin/finder/live/controller/base/LiveRoomControllerStore;", "store", "Lcom/tencent/mm/plugin/finder/live/controller/base/LiveRoomControllerStore;", "getStore", "()Lcom/tencent/mm/plugin/finder/live/controller/base/LiveRoomControllerStore;", "<init>", "(Lcom/tencent/mm/plugin/finder/live/controller/base/LiveRoomControllerStore;)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public abstract class LiveRoomController extends c1 {
    private final LiveRoomControllerStore store;

    public LiveRoomController(LiveRoomControllerStore store) {
        o.g(store, "store");
        this.store = store;
    }

    public void afterViewMount(ViewGroup pluginLayout) {
        o.g(pluginLayout, "pluginLayout");
    }

    public final <T extends c1> T business(Class<T> bu5) {
        o.g(bu5, "bu");
        return (T) this.store.business(bu5);
    }

    public final <T extends LiveRoomController> T controller(Class<T> ctrl) {
        o.g(ctrl, "ctrl");
        return (T) this.store.controller(ctrl);
    }

    public final LiveRoomControllerStore getStore() {
        return this.store;
    }

    public String name() {
        return getClass().getSimpleName();
    }

    public /* bridge */ /* synthetic */ void onFloatMode() {
    }

    public /* bridge */ /* synthetic */ void onLiveActivate() {
    }

    public abstract /* synthetic */ void onLiveDeactivate();

    public /* bridge */ /* synthetic */ void onLiveEnd() {
    }

    public /* bridge */ /* synthetic */ void onLiveMsg(g21 g21Var) {
    }

    public /* bridge */ /* synthetic */ void onLivePause() {
    }

    public /* bridge */ /* synthetic */ void onLiveResume() {
    }

    public /* bridge */ /* synthetic */ void onLiveSquareMode() {
    }

    public /* bridge */ /* synthetic */ void onLiveStart(v61 v61Var) {
    }

    public /* bridge */ /* synthetic */ void onLiveStartFromWindow() {
    }

    public /* bridge */ /* synthetic */ void onNormalMode() {
    }

    public void onViewMount(ViewGroup pluginLayout) {
        o.g(pluginLayout, "pluginLayout");
    }

    public void onViewUnmount(ViewGroup pluginLayout) {
        o.g(pluginLayout, "pluginLayout");
    }
}
