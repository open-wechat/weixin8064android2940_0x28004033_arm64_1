package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import fn0.b;
import java.util.ArrayList;
import java.util.Iterator;
import ki3.r2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uh3.y;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u00a2\u0006\u0004\b%\u0010&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0017R*\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0007j\b\u0012\u0004\u0012\u00020\u0002`\b8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0011\u001a\u00020\u000e8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010 \u001a\u00020\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001b\u00a8\u0006'"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BasePluginLayout;", "Landroid/widget/RelativeLayout;", "Lki3/r2;", "", "visibility", "Loh5/f0;", "setVisibility", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "getPluginList", "()Ljava/util/ArrayList;", "pluginList", "", "e", "Z", "isAttached", "()Z", "setAttached", "(Z)V", "", "f", "J", "getStartTimeMs", "()J", "setStartTimeMs", "(J)V", "startTimeMs", "g", "getBrowserTimeMs", "setBrowserTimeMs", "browserTimeMs", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public abstract class BasePluginLayout extends RelativeLayout implements r2 {

    /* renamed from: d, reason: from kotlin metadata */
    public final ArrayList pluginList;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isAttached;

    /* renamed from: f, reason: from kotlin metadata */
    public long startTimeMs;

    /* renamed from: g, reason: from kotlin metadata */
    public long browserTimeMs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.pluginList = new ArrayList();
    }

    public final long getBrowserTimeMs() {
        return this.browserTimeMs;
    }

    public final ArrayList<r2> getPluginList() {
        return this.pluginList;
    }

    public final long getStartTimeMs() {
        return this.startTimeMs;
    }

    public final r2 j(Class clazz) {
        o.g(clazz, "clazz");
        for (r2 r2Var : this.pluginList) {
            if (o.b(r2Var.name(), clazz.getName())) {
                return r2Var;
            }
        }
        return null;
    }

    public void k(y navigator, RecordConfigProvider configProvider) {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        Iterator it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((r2) it.next()).s(configProvider);
        }
    }

    public void n(y navigator, RecordConfigProvider configProvider, Bundle bundle) {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        k(navigator, configProvider);
    }

    public void onActivityResult(int i16, int i17, Intent intent) {
        Iterator it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((r2) it.next()).onActivityResult(i16, i17, intent);
        }
    }

    public void onAttach() {
        m2.j("MicroMsg.BasePluginLayout", "onAttach: ", null);
        this.isAttached = true;
        Iterator it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((r2) it.next()).onAttach();
        }
    }

    public boolean onBackPress() {
        Iterator it = this.pluginList.iterator();
        while (it.hasNext()) {
            if (((r2) it.next()).onBackPress()) {
                return true;
            }
        }
        return false;
    }

    public void onDetach() {
        this.browserTimeMs = System.currentTimeMillis() - this.startTimeMs;
        this.isAttached = false;
        Iterator it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((r2) it.next()).onDetach();
        }
    }

    public void onPause() {
        Iterator it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((r2) it.next()).onPause();
        }
    }

    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        Iterator it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((r2) it.next()).onRequestPermissionsResult(i16, permissions, grantResults);
        }
    }

    public void onResume() {
        m2.j("MicroMsg.BasePluginLayout", "onResume: ", null);
        this.startTimeMs = System.currentTimeMillis();
        Iterator it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((r2) it.next()).onResume();
        }
    }

    public void q(b bVar) {
        m2.j("MicroMsg.BasePluginLayout", "loadCurrentPage: start", null);
        onAttach();
        reset();
        setVisibility(0);
    }

    public void r() {
    }

    public void release() {
        Iterator it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((r2) it.next()).release();
        }
    }

    public void reset() {
        Iterator it = this.pluginList.iterator();
        while (it.hasNext()) {
            ((r2) it.next()).reset();
        }
    }

    public final void setAttached(boolean z16) {
        this.isAttached = z16;
    }

    public final void setBrowserTimeMs(long j16) {
        this.browserTimeMs = j16;
    }

    public final void setStartTimeMs(long j16) {
        this.startTimeMs = j16;
    }

    @Override // android.view.View, ki3.r2
    public void setVisibility(int i16) {
        m2.j("MicroMsg.BasePluginLayout", "setVisibility: visibility = " + i16, null);
        super.setVisibility(i16);
        if (i16 == 0) {
            onResume();
        } else {
            onPause();
        }
    }

    public void t() {
    }

    public void x(Bundle outState) {
        o.g(outState, "outState");
    }
}
