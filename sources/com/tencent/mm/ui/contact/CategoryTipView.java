package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes4.dex */
public class CategoryTipView extends RelativeLayout implements q14.e {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f193403h = 0;

    /* renamed from: d, reason: collision with root package name */
    public TextView f193404d;

    /* renamed from: e, reason: collision with root package name */
    public int f193405e;

    /* renamed from: f, reason: collision with root package name */
    public long f193406f;

    /* renamed from: g, reason: collision with root package name */
    public String f193407g;

    public CategoryTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f193404d = null;
        this.f193405e = 0;
        this.f193406f = 0L;
        this.f193407g = "";
        b();
    }

    public void a(int i16) throws Resources.NotFoundException {
        this.f193405e = i16;
        if (!c()) {
            setVisibility(8);
            this.f193404d.setVisibility(8);
            return;
        }
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("StoryShouldShowEntraceInFavorFriend", 1);
        if (iB == 1 && (i16 & 1) != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CategoryTipView", "%s showStoryCategory has new story %s", this, Integer.valueOf(iB));
            setVisibility(0);
            this.f193404d.setVisibility(0);
            Drawable drawable = getContext().getResources().getDrawable(R.raw.icon_outlined_one_day_video_blue);
            drawable.setBounds(0, 0, is4.a.b(getContext(), 20), is4.a.b(getContext(), 20));
            this.f193404d.setCompoundDrawables(null, null, drawable, null);
            this.f193404d.invalidate();
            return;
        }
        if (iB != 1 || (i16 & 2) == 0) {
            setVisibility(8);
            this.f193404d.setVisibility(8);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CategoryTipView", "%s showStoryCategory has story %s", this, Integer.valueOf(iB));
        setVisibility(0);
        this.f193404d.setVisibility(0);
        Drawable drawableE = gk.e(getContext(), R.raw.icons_outlined_one_day_video, getContext().getResources().getColor(R.color.f35552f5));
        drawableE.setBounds(0, 0, is4.a.b(getContext(), 20), is4.a.b(getContext(), 20));
        this.f193404d.setCompoundDrawables(null, null, drawableE, null);
        this.f193404d.invalidate();
    }

    public final void b() {
        LayoutInflater.from(getContext()).inflate(R.layout.f44083dc, (ViewGroup) this, true);
        this.f193404d = (TextView) findViewById(R.id.cfz);
        setOnClickListener(new m0(this));
        ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
        List list = v14.i.f377854a;
        WeakReference weakReference = new WeakReference(this);
        List list2 = v14.i.f377854a;
        if (list2.contains(weakReference)) {
            return;
        }
        list2.add(weakReference);
    }

    public final boolean c() {
        Object tag = getTag();
        return tag != null && (tag instanceof Integer) && ((Integer) tag).intValue() == 32;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i16) {
        super.onVisibilityChanged(view, i16);
        if (i16 == 0) {
            this.f193407g = com.tencent.mm.ui.y2.a(String.valueOf(6L));
        }
    }

    public CategoryTipView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f193404d = null;
        this.f193405e = 0;
        this.f193406f = 0L;
        this.f193407g = "";
        b();
    }
}
