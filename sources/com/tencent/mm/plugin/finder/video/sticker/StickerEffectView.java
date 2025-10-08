package com.tencent.mm.plugin.finder.video.sticker;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import di5.a;
import di5.l;
import di5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ln2.h;
import org.json.JSONException;
import ou4.j;
import pj0.u;
import pu4.i;
import wq4.dw3;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002'(B!\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\b$\u0010%B\u001b\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\b$\u0010&R2\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001a\u00a8\u0006)"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/sticker/StickerEffectView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/Function1;", "Lwq4/dw3;", "Loh5/f0;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ldi5/l;", "getSelectionCallback", "()Ldi5/l;", "setSelectionCallback", "(Ldi5/l;)V", "selectionCallback", "Lkotlin/Function0;", "B", "Ldi5/a;", "getLoadMoreCallback", "()Ldi5/a;", "setLoadMoreCallback", "(Ldi5/a;)V", "loadMoreCallback", "Lln2/a;", "moreDiffCallback", "Lln2/a;", "getMoreDiffCallback", "()Lln2/a;", "setMoreDiffCallback", "(Lln2/a;)V", "historyDiffCallback", "getHistoryDiffCallback", "setHistoryDiffCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "ln2/k", "ln2/l", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerEffectView extends ConstraintLayout {

    /* renamed from: A */
    public l selectionCallback;

    /* renamed from: B, reason: from kotlin metadata */
    public a loadMoreCallback;

    /* renamed from: v */
    public final String f123032v;

    /* renamed from: w */
    public final ln2.l f123033w;

    /* renamed from: x */
    public String f123034x;

    /* renamed from: y */
    public dw3 f123035y;

    /* renamed from: z */
    public final p f123036z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerEffectView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f123032v = "MicroMsg.StickerEffectView";
        View.inflate(context, R.layout.agc, this);
        setBackgroundResource(R.drawable.yl);
        View viewFindViewById = findViewById(R.id.d_2);
        o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = findViewById(R.id.d_3);
        o.f(viewFindViewById2, "findViewById(...)");
        ViewPager viewPager = (ViewPager) viewFindViewById2;
        ((TabLayout) viewFindViewById).setupWithViewPager(viewPager);
        ln2.l lVar = new ln2.l(this);
        this.f123033w = lVar;
        viewPager.setAdapter(lVar);
        viewPager.setCurrentItem(1);
        this.f123036z = new h(this);
        i.f330806a.e(new ln2.i(this));
    }

    public static final void A(StickerEffectView stickerEffectView, u uVar) throws JSONException {
        String str = stickerEffectView.f123034x;
        if (str == null || uVar != u.f327774f) {
            l lVar = stickerEffectView.selectionCallback;
            if (lVar != null) {
                lVar.invoke(null);
                return;
            }
            return;
        }
        String packDir = i.f330806a.b(str);
        o.g(packDir, "packDir");
        j jVar = new j();
        jVar.f322570c = packDir;
        jVar.b(packDir);
        if (!jVar.a()) {
            m2.j(stickerEffectView.f123032v, "onLoaderFin: sticker is not valid", null);
            w6.f(packDir);
            return;
        }
        if (x8.K0(jVar.f322568a)) {
            String str2 = stickerEffectView.f123034x;
            o.d(str2);
            jVar.f322568a = str2;
        }
        l lVar2 = stickerEffectView.selectionCallback;
        if (lVar2 != null) {
            lVar2.invoke(stickerEffectView.f123035y);
        }
    }

    public final ln2.a getHistoryDiffCallback() {
        return null;
    }

    public final a getLoadMoreCallback() {
        return this.loadMoreCallback;
    }

    public final ln2.a getMoreDiffCallback() {
        return null;
    }

    public final l getSelectionCallback() {
        return this.selectionCallback;
    }

    public final void setHistoryDiffCallback(ln2.a aVar) {
    }

    public final void setLoadMoreCallback(a aVar) {
        this.loadMoreCallback = aVar;
    }

    public final void setMoreDiffCallback(ln2.a aVar) {
    }

    public final void setSelectionCallback(l lVar) {
        this.selectionCallback = lVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerEffectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
