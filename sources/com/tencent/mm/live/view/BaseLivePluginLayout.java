package com.tencent.mm.live.view;

import aj0.b;
import aj0.c;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import dj0.a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xi0.g;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0004\b\u001f\u0010 J\b\u0010\u0006\u001a\u00020\u0005H&J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/live/view/BaseLivePluginLayout;", "Landroid/widget/RelativeLayout;", "Ldj0/a;", "Laj0/c;", "Lxi0/g;", "", "getRelativeLayoutId", "Laj0/a;", "plugin", "Loh5/f0;", "registerPlugin", "", "isLandscape", "getCurrentOrientation", "getPluginSize", "Ljava/util/concurrent/CopyOnWriteArrayList;", "pluginList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getPluginList", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "setParent", "(Landroid/view/ViewGroup;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-logic_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public abstract class BaseLivePluginLayout extends RelativeLayout implements a, c, g {
    private ViewGroup parent;
    private final CopyOnWriteArrayList<aj0.a> pluginList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLivePluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.pluginList = new CopyOnWriteArrayList<>();
        View viewInflate = LayoutInflater.from(context).inflate(getRelativeLayoutId(), (ViewGroup) this, true);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.parent = (ViewGroup) viewInflate;
    }

    public int getCurrentOrientation() {
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        return ((Activity) context).getWindow().getWindowManager().getDefaultDisplay().getRotation();
    }

    public abstract /* synthetic */ int getLiveRole();

    @Override // android.view.View, android.view.ViewParent
    public final ViewGroup getParent() {
        return this.parent;
    }

    public final CopyOnWriteArrayList<aj0.a> getPluginList() {
        return this.pluginList;
    }

    public int getPluginSize() {
        return this.pluginList.size();
    }

    public abstract int getRelativeLayoutId();

    public boolean isLandscape() {
        m2.j("BaseLivePluginLayout", "isLandscape orientation: " + getContext().getResources().getConfiguration().orientation + " context: " + getContext() + "  hashCode: " + getContext().getResources().getConfiguration().hashCode() + " configuration: " + getContext().getResources().getConfiguration(), null);
        return getContext().getResources().getConfiguration().orientation == 2;
    }

    public void mount() {
        Iterator<T> it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((aj0.a) it.next()).y0();
        }
    }

    public void onActivityResult(int i16, int i17, Intent intent) {
        Iterator<T> it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((aj0.a) it.next()).A0(i16, i17, intent);
        }
    }

    public boolean onBackPress() {
        for (aj0.a aVar : this.pluginList) {
            if (aVar.B0()) {
                m2.j(name(), aVar.name() + " handle back-press", null);
                return true;
            }
        }
        return false;
    }

    public abstract void onCallStateChanged(int i16, String str);

    public boolean onSwipeBack() {
        for (aj0.a aVar : this.pluginList) {
            if (aVar.H0()) {
                m2.j(name(), aVar.name() + " handle onSwipeBack", null);
                return true;
            }
        }
        return false;
    }

    public void pause() {
        Iterator<T> it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((aj0.a) it.next()).I0();
        }
    }

    @Override // aj0.c
    public void registerPlugin(aj0.a aVar) {
        if (aVar != null) {
            m2.j(name(), "register plugin " + aVar.name(), null);
            this.pluginList.add(aVar);
        }
    }

    public void resume() {
        setVisibility(0);
        Iterator<T> it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((aj0.a) it.next()).J0();
        }
    }

    public final void setParent(ViewGroup viewGroup) {
        o.g(viewGroup, "<set-?>");
        this.parent = viewGroup;
    }

    public void start() {
        Iterator<T> it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((aj0.a) it.next()).L0();
        }
    }

    @Override // aj0.c
    public void statusChange(b status, Bundle bundle) {
        o.g(status, "status");
        Iterator<T> it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((aj0.a) it.next()).M0(status, bundle);
        }
    }

    public void stop() {
        Iterator<T> it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((aj0.a) it.next()).N0();
        }
    }

    public void unMount() {
        Iterator<T> it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((aj0.a) it.next()).O0();
        }
    }
}
