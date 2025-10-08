package com.tencent.mm.plugin.story.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import di5.a;
import i24.k;
import i24.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\b\u001f\u0010 B\u001b\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001f\u0010!R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\b\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/CommentsContainer;", "Landroid/widget/RelativeLayout;", "", "i", "Z", "isPause", "()Z", "setPause", "(Z)V", "Lkotlin/Function0;", "Loh5/f0;", "m", "Ldi5/a;", "getItemClickListener", "()Ldi5/a;", "setItemClickListener", "(Ldi5/a;)V", "itemClickListener", "n", "getOnLoop", "setOnLoop", "onLoop", "o", "isUnread", "setUnread", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class CommentsContainer extends RelativeLayout {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f162004r = 0;

    /* renamed from: d, reason: collision with root package name */
    public final String f162005d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f162006e;

    /* renamed from: f, reason: collision with root package name */
    public int f162007f;

    /* renamed from: g, reason: collision with root package name */
    public long f162008g;

    /* renamed from: h, reason: collision with root package name */
    public long f162009h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public boolean isPause;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public a itemClickListener;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public a onLoop;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public boolean isUnread;

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f162014p;

    /* renamed from: q, reason: collision with root package name */
    public final Runnable f162015q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentsContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f162005d = "MicroMsg.CommentsContainer";
        this.f162006e = new ArrayList();
        this.f162007f = -1;
        new Random();
        this.isPause = true;
        this.f162014p = new k(this);
        this.f162015q = new l(this);
    }

    public static void d(CommentsContainer commentsContainer, List storyComments, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        commentsContainer.getClass();
        o.g(storyComments, "storyComments");
        commentsContainer.isUnread = z16;
        ArrayList arrayList = commentsContainer.f162006e;
        arrayList.clear();
        arrayList.addAll(storyComments);
        commentsContainer.f162007f = -1;
        commentsContainer.f162009h = 4000L;
    }

    public final void a() {
        m2.j(this.f162005d, "LogStory: pause " + this, null);
        this.isPause = true;
        removeCallbacks(this.f162014p);
        removeCallbacks(this.f162015q);
        removeAllViews();
        this.f162007f = -1;
    }

    public final void b() {
        m2.j(this.f162005d, "LogStory: restart " + this, null);
        c();
    }

    public final void c() {
        m2.j(this.f162005d, "LogStory: resume " + this, null);
        this.isPause = false;
        if (this.f162007f != 0) {
            Runnable runnable = this.f162014p;
            removeCallbacks(runnable);
            removeCallbacks(this.f162015q);
            removeAllViews();
            this.f162007f = -1;
            postDelayed(runnable, 300L);
        }
    }

    public final a getItemClickListener() {
        return this.itemClickListener;
    }

    public final a getOnLoop() {
        return this.onLoop;
    }

    public final void setItemClickListener(a aVar) {
        this.itemClickListener = aVar;
    }

    public final void setOnLoop(a aVar) {
        this.onLoop = aVar;
    }

    public final void setPause(boolean z16) {
        this.isPause = z16;
    }

    public final void setUnread(boolean z16) {
        this.isUnread = z16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentsContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
