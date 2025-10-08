package com.tencent.mm.plugin.recordvideo.plugin.filter;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ki3.r2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oi3.b;
import oi3.d;
import oi3.e;
import oi3.g;
import rd5.t0;
import ui3.y;
import ui3.z;
import yd0.a;
import yd0.c;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0014B\u0019\u0012\u0006\u0010B\u001a\u00020A\u0012\b\u0010D\u001a\u0004\u0018\u00010C\u00a2\u0006\u0004\bE\u0010FJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u001a\u0010\u0012\u001a\u00020\r8\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010%\u001a\u00020 8\u0006\u00a2\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010+\u001a\u00020&8\u0006\u00a2\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\"\u00102\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R.\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u000204038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010@\u001a\u0002048\u0006X\u0086D\u00a2\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\u00a8\u0006G"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/filter/PhotoFilterPlugin;", "Landroid/widget/RelativeLayout;", "Lki3/r2;", "Lui3/z;", "status", "Loh5/f0;", "setStatus", "Landroid/graphics/Bitmap;", "bitmap", "setPreImage", "", "visibility", "setVisibility", "", "d", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "", "Loi3/d;", "f", "Ljava/util/List;", "getItemViews", "()Ljava/util/List;", "itemViews", "Landroid/view/ViewGroup;", "g", "Landroid/view/ViewGroup;", "getSeekBarLayout", "()Landroid/view/ViewGroup;", "seekBarLayout", "Landroid/widget/SeekBar;", "h", "Landroid/widget/SeekBar;", "getSeekBar", "()Landroid/widget/SeekBar;", "seekBar", "Landroid/widget/TextView;", "i", "Landroid/widget/TextView;", "getProgressDescTv", "()Landroid/widget/TextView;", "progressDescTv", "m", "I", "getLastSelectedIndex", "()I", "setLastSelectedIndex", "(I)V", "lastSelectedIndex", "", "", "n", "Ljava/util/Map;", "getWeightMap", "()Ljava/util/Map;", "setWeightMap", "(Ljava/util/Map;)V", "weightMap", "o", "F", "getDefaultWeight", "()F", "defaultWeight", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class PhotoFilterPlugin extends RelativeLayout implements r2 {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String TAG;

    /* renamed from: e, reason: collision with root package name */
    public z f146531e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final List itemViews;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final ViewGroup seekBarLayout;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final SeekBar seekBar;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final TextView progressDescTv;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int lastSelectedIndex;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public Map weightMap;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final float defaultWeight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoFilterPlugin(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.TAG = "MicroMsg.PhotoFilterPlugin";
        this.itemViews = new ArrayList();
        this.weightMap = new LinkedHashMap();
        this.defaultWeight = 0.8f;
        LayoutInflater.from(context).inflate(R.layout.c9p, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.mhq);
        o.f(viewFindViewById, "findViewById(...)");
        this.seekBarLayout = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.e4v);
        o.f(viewFindViewById2, "findViewById(...)");
        SeekBar seekBar = (SeekBar) viewFindViewById2;
        this.seekBar = seekBar;
        View viewFindViewById3 = findViewById(R.id.e4w);
        o.f(viewFindViewById3, "findViewById(...)");
        this.progressDescTv = (TextView) viewFindViewById3;
        e eVar = new e(this);
        seekBar.setOnSeekBarChangeListener(new b(this));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.kv7);
        c cVar = c.f434831a;
        for (a aVar : c.f434832b) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.c9o, (ViewGroup) linearLayout, false);
            linearLayout.addView(viewInflate);
            List list = this.itemViews;
            o.d(viewInflate);
            list.add(new d(viewInflate, aVar.f434826a, aVar.f434827b, eVar));
        }
    }

    public static final void a(PhotoFilterPlugin photoFilterPlugin, int i16, float f16) {
        photoFilterPlugin.getClass();
        m2.j(photoFilterPlugin.TAG, "postFuncType " + i16 + ", " + f16, null);
        photoFilterPlugin.lastSelectedIndex = i16;
        photoFilterPlugin.weightMap.put(Integer.valueOf(i16), Float.valueOf(f16));
        Bundle bundle = new Bundle();
        bundle.putInt("EDIT_FILTER_INDEX_INT", i16);
        bundle.putFloat("EDIT_FILTER_COLOR_WEIGHT_FLOAT", f16);
        z zVar = photoFilterPlugin.f146531e;
        if (zVar != null) {
            zVar.l(y.Q1, bundle);
        }
    }

    public final float getDefaultWeight() {
        return this.defaultWeight;
    }

    public final List<d> getItemViews() {
        return this.itemViews;
    }

    public final int getLastSelectedIndex() {
        return this.lastSelectedIndex;
    }

    public final TextView getProgressDescTv() {
        return this.progressDescTv;
    }

    public final SeekBar getSeekBar() {
        return this.seekBar;
    }

    public final ViewGroup getSeekBarLayout() {
        return this.seekBarLayout;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final Map<Integer, Float> getWeightMap() {
        return this.weightMap;
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        if (getVisibility() != 0) {
            return false;
        }
        setVisibility(8);
        return true;
    }

    public final void setLastSelectedIndex(int i16) {
        this.lastSelectedIndex = i16;
    }

    public final void setPreImage(Bitmap bitmap) {
        o.g(bitmap, "bitmap");
        ((t0) t0.f344539d).g(new g(this, bitmap));
    }

    public final void setStatus(z status) {
        o.g(status, "status");
        this.f146531e = status;
    }

    @Override // android.view.View, ki3.r2
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        if (i16 == 0) {
            ((d) ((ArrayList) this.itemViews).get(this.lastSelectedIndex)).a();
        }
    }

    public final void setWeightMap(Map<Integer, Float> map) {
        o.g(map, "<set-?>");
        this.weightMap = map;
    }
}
