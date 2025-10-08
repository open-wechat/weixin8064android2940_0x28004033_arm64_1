package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import hj3.c2;
import hj3.d2;
import hj3.y1;
import hj3.z1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zh3.f;
import zh3.f0;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0003\u0004\u0014\u0015B\u0019\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B#\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0013J\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/StoryFakeVideoPlayView;", "Landroid/view/TextureView;", "", "getCurPos", "Lhj3/y1;", "h", "Lhj3/y1;", "getCallback", "()Lhj3/y1;", "setCallback", "(Lhj3/y1;)V", "callback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "hj3/z1", "hj3/c2", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class StoryFakeVideoPlayView extends TextureView {

    /* renamed from: o */
    public static final /* synthetic */ int f146841o = 0;

    /* renamed from: d */
    public f f146842d;

    /* renamed from: e */
    public f0 f146843e;

    /* renamed from: f */
    public z1 f146844f;

    /* renamed from: g */
    public boolean f146845g;

    /* renamed from: h, reason: from kotlin metadata */
    public y1 callback;

    /* renamed from: i */
    public int f146847i;

    /* renamed from: m */
    public c2 f146848m;

    /* renamed from: n */
    public List f146849n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFakeVideoPlayView(Context context) {
        super(context);
        o.g(context, "context");
        this.f146844f = z1.f262267d;
        this.f146843e = new f0();
        setSurfaceTextureListener(new d2(this));
    }

    public final void a() {
        m2.j("MicroMsg.Story.StoryFakeVideoPlayView", "stop", null);
        this.f146844f = z1.f262267d;
        c2 c2Var = this.f146848m;
        if (c2Var != null) {
            c2Var.f262154e = true;
        }
    }

    public final y1 getCallback() {
        return this.callback;
    }

    /* renamed from: getCurPos, reason: from getter */
    public final int getF146847i() {
        return this.f146847i;
    }

    public final void setCallback(y1 y1Var) {
        this.callback = y1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFakeVideoPlayView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f146844f = z1.f262267d;
        this.f146843e = new f0();
        setSurfaceTextureListener(new d2(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFakeVideoPlayView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f146844f = z1.f262267d;
        this.f146843e = new f0();
        setSurfaceTextureListener(new d2(this));
    }
}
