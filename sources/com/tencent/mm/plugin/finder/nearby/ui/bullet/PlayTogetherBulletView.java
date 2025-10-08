package com.tencent.mm.plugin.finder.nearby.ui.bullet;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.f;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import kh0.i;
import kotlin.Metadata;
import s65.a1;
import uh2.c;
import wq4.z81;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/ui/bullet/PlayTogetherBulletView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class PlayTogetherBulletView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public z81 f115173d;

    /* renamed from: e, reason: collision with root package name */
    public i f115174e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayTogetherBulletView(Context context, AttributeSet attributeSet) {
        o lifecycle;
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        a1.i(this, new c(this));
        Context context2 = getContext();
        AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
        if (appCompatActivity == null || (lifecycle = appCompatActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(new f() { // from class: com.tencent.mm.plugin.finder.nearby.ui.bullet.PlayTogetherBulletView.2
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onDestroy(y owner) {
                kotlin.jvm.internal.o.g(owner, "owner");
                PlayTogetherBulletView.this.a("onDestroy");
            }
        });
    }

    public final void a(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        m2.j("PlayTogetherBulletView", "onDetach: source=".concat(source), null);
        i iVar = this.f115174e;
        if (iVar != null) {
            m2.j("LinearBulletManager", "release: ", null);
            iVar.d();
            iVar.f289451b.removeAllViews();
        }
        this.f115174e = null;
        this.f115173d = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayTogetherBulletView(Context context, AttributeSet attributeSet, int i16) {
        o lifecycle;
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        a1.i(this, new c(this));
        Context context2 = getContext();
        AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
        if (appCompatActivity == null || (lifecycle = appCompatActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(new f() { // from class: com.tencent.mm.plugin.finder.nearby.ui.bullet.PlayTogetherBulletView.2
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onDestroy(y owner) {
                kotlin.jvm.internal.o.g(owner, "owner");
                PlayTogetherBulletView.this.a("onDestroy");
            }
        });
    }
}
