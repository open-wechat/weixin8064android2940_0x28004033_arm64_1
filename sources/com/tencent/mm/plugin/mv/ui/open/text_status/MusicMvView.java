package com.tencent.mm.plugin.mv.ui.open.text_status;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import gb3.c;
import gb3.d;
import gb3.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import rg0.j1;
import wq4.i72;
import xa3.u;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018B\u0019\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0017\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0002R#\u0010\u000b\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/open/text_status/MusicMvView;", "", "Landroid/widget/RelativeLayout;", "Loh5/f0;", "getSongIdWithCheckPermission", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "e", "Loh5/g;", "getVideoContainer", "()Landroid/widget/FrameLayout;", "videoContainer", "Lgb3/c;", "f", "getLyricManager", "()Lgb3/c;", "lyricManager", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MusicMvView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final i72 f142081d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g videoContainer;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g lyricManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        new u();
        this.f142081d = new i72();
        this.videoContainer = h.a(new e(this));
        this.lyricManager = h.a(new d(context, this));
        View.inflate(context, R.layout.czv, this);
    }

    private final c getLyricManager() {
        return (c) ((n) this.lyricManager).getValue();
    }

    private final void getSongIdWithCheckPermission() {
        j1.d().g(new za3.g(this.f142081d, hashCode()));
    }

    private final FrameLayout getVideoContainer() {
        return (FrameLayout) ((n) this.videoContainer).getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MusicMvView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }
}
