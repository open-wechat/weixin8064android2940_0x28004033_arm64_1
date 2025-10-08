package com.tencent.mm.plugin.finder.extension.reddot.render;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.c1;
import androidx.lifecycle.j0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.m9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import g4.w1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.l;
import p42.a0;
import p42.b;
import p42.e;
import p42.f0;
import p42.n0;
import p42.o0;
import p42.w;
import p42.z;
import ph5.c0;
import wk5.i0;
import wq4.kr2;
import wq4.lq2;
import wq4.m70;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\tLMNOPQRSTB\u001d\b\u0016\u0012\b\u0010E\u001a\u0004\u0018\u00010D\u0012\b\u0010G\u001a\u0004\u0018\u00010F\u00a2\u0006\u0004\bH\u0010IB%\b\u0016\u0012\b\u0010E\u001a\u0004\u0018\u00010D\u0012\b\u0010G\u001a\u0004\u0018\u00010F\u0012\u0006\u0010J\u001a\u00020\u0004\u00a2\u0006\u0004\bH\u0010KJ\u0006\u0010\u0003\u001a\u00020\u0002R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\f\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0018\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010)\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010/\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\b\"\u0004\b-\u0010.R\"\u00103\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010\b\"\u0004\b2\u0010.R$\u0010;\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010C\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B\u00a8\u0006U"}, d2 = {"Lcom/tencent/mm/plugin/finder/extension/reddot/render/RenderView;", "Landroid/widget/LinearLayout;", "", "getShowTitle", "", "h", "Loh5/g;", "getDEFAULT_AVATAR_NODE_MARGIN_END", "()I", "DEFAULT_AVATAR_NODE_MARGIN_END", "i", "getDEFAULT_TEXT_NODE_MARGIN_END", "DEFAULT_TEXT_NODE_MARGIN_END", "", "w", "Z", "getHasInit", "()Z", "setHasInit", "(Z)V", "hasInit", "x", "getIgnoreDetachResetState", "setIgnoreDetachResetState", "ignoreDetachResetState", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/lang/String;", "getRenderStrategyId", "()Ljava/lang/String;", "setRenderStrategyId", "(Ljava/lang/String;)V", "renderStrategyId", "Lwq4/m70;", "value", "B", "Lwq4/m70;", "getRenderState", "()Lwq4/m70;", "setRenderState", "(Lwq4/m70;)V", "renderState", "C", "I", "getFriendRemarkFlag", "setFriendRemarkFlag", "(I)V", "friendRemarkFlag", "D", "getShowLines", "setShowLines", "showLines", "Lcom/tencent/mm/plugin/finder/extension/reddot/ra;", ExifInterface.LONGITUDE_EAST, "Lcom/tencent/mm/plugin/finder/extension/reddot/ra;", "getCtrlInfo", "()Lcom/tencent/mm/plugin/finder/extension/reddot/ra;", "setCtrlInfo", "(Lcom/tencent/mm/plugin/finder/extension/reddot/ra;)V", "ctrlInfo", "Lwq4/kr2;", "F", "Lwq4/kr2;", "getShowInfo", "()Lwq4/kr2;", "setShowInfo", "(Lwq4/kr2;)V", "showInfo", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "AlignAbsoluteSizeSpan", "p42/w", "p42/x", "p42/y", "FontWeightAbsoluteSizeSpan", "p42/b0", "p42/e0", "p42/f0", "com/tencent/mm/plugin/finder/extension/reddot/render/a", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RenderView extends LinearLayout {
    public static final /* synthetic */ int G = 0;

    /* renamed from: A, reason: from kotlin metadata */
    public String renderStrategyId;

    /* renamed from: B, reason: from kotlin metadata */
    public m70 renderState;

    /* renamed from: C, reason: from kotlin metadata */
    public int friendRemarkFlag;

    /* renamed from: D, reason: from kotlin metadata */
    public int showLines;

    /* renamed from: E, reason: from kotlin metadata */
    public ra ctrlInfo;

    /* renamed from: F, reason: from kotlin metadata */
    public kr2 showInfo;

    /* renamed from: d, reason: collision with root package name */
    public final int f100076d;

    /* renamed from: e, reason: collision with root package name */
    public final int f100077e;

    /* renamed from: f, reason: collision with root package name */
    public final int f100078f;

    /* renamed from: g, reason: collision with root package name */
    public final int f100079g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g DEFAULT_AVATAR_NODE_MARGIN_END;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g DEFAULT_TEXT_NODE_MARGIN_END;

    /* renamed from: m, reason: collision with root package name */
    public final int f100082m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f100083n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f100084o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f100085p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f100086q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f100087r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f100088s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f100089t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f100090u;

    /* renamed from: v, reason: collision with root package name */
    public final int f100091v;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public boolean hasInit;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public boolean ignoreDetachResetState;

    /* renamed from: y, reason: collision with root package name */
    public String f100094y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f100095z;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/extension/reddot/render/RenderView$AlignAbsoluteSizeSpan;", "Lcom/tencent/mm/plugin/finder/extension/reddot/render/RenderView$FontWeightAbsoluteSizeSpan;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class AlignAbsoluteSizeSpan extends FontWeightAbsoluteSizeSpan {

        /* renamed from: e, reason: collision with root package name */
        public final float f100096e;

        public AlignAbsoluteSizeSpan(int i16, float f16, int i17) {
            super(i16, i17);
            this.f100096e = f16;
        }

        @Override // com.tencent.mm.plugin.finder.extension.reddot.render.RenderView.FontWeightAbsoluteSizeSpan, android.text.style.AbsoluteSizeSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint tp5) {
            o.g(tp5, "tp");
            float fAscent = tp5.ascent();
            super.updateDrawState(tp5);
            float f16 = tp5.getFontMetrics().ascent;
            int i16 = tp5.baselineShift;
            float f17 = this.f100096e;
            tp5.baselineShift = i16 + ((int) ((fAscent - (fAscent * f17)) - (f16 - (f17 * f16))));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/extension/reddot/render/RenderView$FontWeightAbsoluteSizeSpan;", "Landroid/text/style/AbsoluteSizeSpan;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static class FontWeightAbsoluteSizeSpan extends AbsoluteSizeSpan {

        /* renamed from: d, reason: collision with root package name */
        public final int f100097d;

        public FontWeightAbsoluteSizeSpan(int i16, int i17) {
            super(i16);
            this.f100097d = i17;
        }

        @Override // android.text.style.AbsoluteSizeSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds5) {
            o.g(ds5, "ds");
            super.updateDrawState(ds5);
            int i16 = this.f100097d;
            if (i16 == 1) {
                oj.o0(ds5, 1.0f);
            } else if (i16 != 2) {
                oj.q0(ds5);
            } else {
                oj.p0(ds5);
            }
        }
    }

    public RenderView(Context context) {
        super(context);
        this.f100076d = getContext().getResources().getColor(R.color.FG_1);
        this.f100077e = (int) getContext().getResources().getDimension(R.dimen.f36550dv);
        this.f100078f = (int) getContext().getResources().getDimension(R.dimen.f36506cn);
        this.f100079g = (int) getContext().getResources().getDimension(R.dimen.f36462bl);
        this.DEFAULT_AVATAR_NODE_MARGIN_END = h.a(new z(this));
        this.DEFAULT_TEXT_NODE_MARGIN_END = h.a(new a0(this));
        this.f100082m = getContext().getResources().getColor(R.color.BW_0_Alpha_0_1);
        this.f100091v = Integer.MAX_VALUE;
        this.f100094y = "";
        setOrientation(0);
        setGravity(8388629);
        oc0 oc0Var = oc0.f120146a;
        boolean z16 = oc0Var.d() == 1;
        this.f100083n = z16;
        boolean z17 = oc0Var.i() == 1;
        this.f100084o = z17;
        boolean z18 = oc0Var.a() == 1;
        this.f100085p = z18;
        boolean zB = oc0Var.b();
        this.f100086q = zB;
        boolean zF = oc0Var.f();
        this.f100087r = zF;
        boolean zC = oc0Var.c();
        this.f100088s = zC;
        boolean zE = oc0Var.e();
        this.f100089t = zE;
        boolean zG = oc0Var.g();
        this.f100090u = zG;
        int iH = oc0Var.h();
        this.f100091v = iH;
        m2.j(g(), "init enableFontScale=" + z16 + ",enableDropRedDot=" + z17 + ",multilineContrlByServer=" + z18 + ",breakLineBalanced=" + zB + ",renderMaxWidthContainMargin=" + zF + ",calLineWidthWithLayoutDesiredWidth=" + zC + ",lineEllipseWithSystem=" + zE + "\uff0crenderTimecostReport=" + zG + ",renderTimecostThreshold=" + iH + '!', null);
        this.renderState = m70.ORIGINAL_CONTENT;
    }

    public static final int a(RenderView renderView, List list) {
        int default_text_node_margin_end;
        renderView.getClass();
        int i16 = 0;
        int i17 = 0;
        for (Object obj : list) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            int i19 = ((o0) obj).f324320a;
            if (i19 == 3) {
                if (i17 != list.size() - 1) {
                    default_text_node_margin_end = renderView.getDEFAULT_AVATAR_NODE_MARGIN_END();
                    i16 += default_text_node_margin_end;
                }
            } else if (i19 == 1 && i17 < list.size() - 1 && ((o0) list.get(i18)).f324320a != 1) {
                default_text_node_margin_end = renderView.getDEFAULT_TEXT_NODE_MARGIN_END();
                i16 += default_text_node_margin_end;
            }
            i17 = i18;
        }
        return i16;
    }

    public static final int b(RenderView renderView, f0 f0Var, int i16, List list) throws Resources.NotFoundException {
        int i17;
        renderView.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((o0) next).f324320a == i16) {
                arrayList.add(next);
            }
        }
        Iterator it5 = arrayList.iterator();
        int i18 = 0;
        while (it5.hasNext()) {
            o0 o0Var = (o0) it5.next();
            int i19 = o0Var.f324320a;
            if (i19 == 1) {
                Context context = renderView.getContext();
                o.f(context, "getContext(...)");
                i17 = new a(renderView, context).i(f0Var, o0Var);
            } else if (i19 != 3) {
                i17 = 0;
            } else {
                Context context2 = renderView.getContext();
                o.f(context2, "getContext(...)");
                i17 = new w(renderView, context2).h(f0Var, o0Var) + renderView.f100079g;
            }
            i18 += i17;
        }
        return i18;
    }

    public static final BitmapDrawable c(RenderView renderView, CharSequence charSequence, int i16, int i17, float f16, float f17, l lVar, p42.a aVar, int i18) {
        renderView.getClass();
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(i17);
        renderView.f(textPaint, i18);
        textPaint.setTextSize(f16);
        int i19 = aVar != null ? aVar.f324205a : 0;
        int i26 = aVar != null ? aVar.f324206b : 0;
        float f18 = i19;
        float f19 = i26;
        float fFloatValue = ((Number) lVar.f319907d).floatValue() + textPaint.measureText(charSequence, 0, charSequence.length()) + ((Number) lVar.f319907d).floatValue() + f18 + f19;
        Number number = (Number) lVar.f319908e;
        float fFloatValue2 = number.floatValue() + (textPaint.getFontMetrics().bottom - textPaint.getFontMetrics().top) + number.floatValue();
        int i27 = (int) fFloatValue;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf((int) fFloatValue2));
        arrayList.add(Integer.valueOf(i27));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/extension/reddot/render/RenderView", "createCapsuleDrawable", "(Ljava/lang/CharSequence;IIFFLkotlin/Pair;Lcom/tencent/mm/plugin/finder/extension/reddot/render/CapsuleMarginInfo;I)Landroid/graphics/drawable/BitmapDrawable;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/extension/reddot/render/RenderView", "createCapsuleDrawable", "(Ljava/lang/CharSequence;IIFFLkotlin/Pair;Lcom/tencent/mm/plugin/finder/extension/reddot/render/CapsuleMarginInfo;I)Landroid/graphics/drawable/BitmapDrawable;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        RectF rectF = new RectF(f18, 2.0f, fFloatValue - f19, fFloatValue2 - 2.0f);
        canvas.drawRoundRect(rectF, f17, f17, textPaint);
        textPaint.setColor(i16);
        canvas.drawText(charSequence, 0, charSequence.length(), f18 + r8.intValue(), (((textPaint.getFontMetrics().bottom - textPaint.getFontMetrics().top) / 2) - textPaint.getFontMetrics().bottom) + rectF.centerY(), textPaint);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(renderView.getResources(), bitmapCreateBitmap);
        bitmapDrawable.setBounds(0, 0, i27, (int) rectF.height());
        return bitmapDrawable;
    }

    public static final Drawable d(RenderView renderView, Drawable drawable, int i16) {
        renderView.getClass();
        if (i16 == 0) {
            drawable.mutate().setColorFilter(null);
        } else {
            int iArgb = Color.argb(255, Color.red(i16), Color.green(i16), Color.blue(i16));
            int iAlpha = Color.alpha(i16);
            drawable.mutate().setColorFilter(new PorterDuffColorFilter(iArgb, PorterDuff.Mode.SRC_ATOP));
            drawable.setAlpha(iAlpha);
        }
        return drawable;
    }

    private final int getDEFAULT_AVATAR_NODE_MARGIN_END() {
        return ((Number) this.DEFAULT_AVATAR_NODE_MARGIN_END.getValue()).intValue();
    }

    private final int getDEFAULT_TEXT_NODE_MARGIN_END() {
        return ((Number) this.DEFAULT_TEXT_NODE_MARGIN_END.getValue()).intValue();
    }

    public final void e(CharSequence tag, e renderParams, lq2 renderTmpl, b bVar) {
        o.g(tag, "tag");
        o.g(renderParams, "renderParams");
        o.g(renderTmpl, "renderTmpl");
        this.f100094y = tag.toString();
        this.ctrlInfo = renderParams.f324243e;
        this.showInfo = renderParams.f324244f;
        this.f100095z = renderParams.f324242d == p42.c.f324215d;
        boolean z16 = this.f100084o && renderParams.f324240b;
        if (!z16) {
            setLayoutParams(new ViewGroup.LayoutParams(renderParams.f324239a, -1));
            this.showLines = 0;
            this.friendRemarkFlag = 0;
            setRenderState(m70.ORIGINAL_CONTENT);
        }
        Context context = getContext();
        o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(mb3.b.class);
        o.f(c1VarA, "get(...)");
        d05.e.launch$default((d05.e) c1VarA, null, null, new n0(renderTmpl, this, z16, bVar, renderParams, null), 3, null);
    }

    public final void f(Paint paint, int i16) {
        o.g(paint, "paint");
        if (i16 == 1) {
            oj.o0(paint, 1.0f);
        } else if (i16 != 2) {
            oj.q0(paint);
        } else {
            oj.p0(paint);
        }
    }

    public final String g() {
        return "Finder.RenderView#" + this.f100094y;
    }

    public final ra getCtrlInfo() {
        return this.ctrlInfo;
    }

    public final int getFriendRemarkFlag() {
        return this.friendRemarkFlag;
    }

    public final boolean getHasInit() {
        return this.hasInit;
    }

    public final boolean getIgnoreDetachResetState() {
        return this.ignoreDetachResetState;
    }

    public final m70 getRenderState() {
        return this.renderState;
    }

    public final String getRenderStrategyId() {
        return this.renderStrategyId;
    }

    public final kr2 getShowInfo() {
        return this.showInfo;
    }

    public final int getShowLines() {
        return this.showLines;
    }

    public final CharSequence getShowTitle() {
        String string;
        StringBuilder sb6 = new StringBuilder();
        w1 w1Var = new w1(this);
        while (w1Var.hasNext()) {
            View view = (View) w1Var.next();
            TextView textView = (TextView) view.findViewById(R.id.f40741d52);
            if (textView != null) {
                CharSequence text = textView.getText();
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                sb6.append(string);
            } else if (view.findViewById(R.id.g19) != null) {
                sb6.append("[avatar]");
            }
        }
        String string2 = sb6.toString();
        o.f(string2, "toString(...)");
        return i0.r(string2, "$", "[icon]", false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j0 j0Var = m9.f99932a;
        if (m9.f99934c || this.ignoreDetachResetState) {
            return;
        }
        this.friendRemarkFlag = 0;
        setRenderState(m70.ORIGINAL_CONTENT);
    }

    public final void setCtrlInfo(ra raVar) {
        this.ctrlInfo = raVar;
    }

    public final void setFriendRemarkFlag(int i16) {
        this.friendRemarkFlag = i16;
    }

    public final void setHasInit(boolean z16) {
        this.hasInit = z16;
    }

    public final void setIgnoreDetachResetState(boolean z16) {
        this.ignoreDetachResetState = z16;
    }

    public final void setRenderState(m70 value) {
        boolean z16;
        o.g(value, "value");
        if (value != this.renderState) {
            boolean z17 = false;
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (z17) {
                m2.j(g(), "Debug modify renderState from " + this.renderState + " to " + value + '!', null);
            }
        }
        this.renderState = value;
    }

    public final void setRenderStrategyId(String str) {
        this.renderStrategyId = str;
    }

    public final void setShowInfo(kr2 kr2Var) {
        this.showInfo = kr2Var;
    }

    public final void setShowLines(int i16) {
        this.showLines = i16;
    }

    public RenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f100076d = getContext().getResources().getColor(R.color.FG_1);
        this.f100077e = (int) getContext().getResources().getDimension(R.dimen.f36550dv);
        this.f100078f = (int) getContext().getResources().getDimension(R.dimen.f36506cn);
        this.f100079g = (int) getContext().getResources().getDimension(R.dimen.f36462bl);
        this.DEFAULT_AVATAR_NODE_MARGIN_END = h.a(new z(this));
        this.DEFAULT_TEXT_NODE_MARGIN_END = h.a(new a0(this));
        this.f100082m = getContext().getResources().getColor(R.color.BW_0_Alpha_0_1);
        this.f100091v = Integer.MAX_VALUE;
        this.f100094y = "";
        setOrientation(0);
        setGravity(8388629);
        oc0 oc0Var = oc0.f120146a;
        boolean z16 = oc0Var.d() == 1;
        this.f100083n = z16;
        boolean z17 = oc0Var.i() == 1;
        this.f100084o = z17;
        boolean z18 = oc0Var.a() == 1;
        this.f100085p = z18;
        boolean zB = oc0Var.b();
        this.f100086q = zB;
        boolean zF = oc0Var.f();
        this.f100087r = zF;
        boolean zC = oc0Var.c();
        this.f100088s = zC;
        boolean zE = oc0Var.e();
        this.f100089t = zE;
        boolean zG = oc0Var.g();
        this.f100090u = zG;
        int iH = oc0Var.h();
        this.f100091v = iH;
        m2.j(g(), "init enableFontScale=" + z16 + ",enableDropRedDot=" + z17 + ",multilineContrlByServer=" + z18 + ",breakLineBalanced=" + zB + ",renderMaxWidthContainMargin=" + zF + ",calLineWidthWithLayoutDesiredWidth=" + zC + ",lineEllipseWithSystem=" + zE + "\uff0crenderTimecostReport=" + zG + ",renderTimecostThreshold=" + iH + '!', null);
        this.renderState = m70.ORIGINAL_CONTENT;
    }

    public RenderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f100076d = getContext().getResources().getColor(R.color.FG_1);
        this.f100077e = (int) getContext().getResources().getDimension(R.dimen.f36550dv);
        this.f100078f = (int) getContext().getResources().getDimension(R.dimen.f36506cn);
        this.f100079g = (int) getContext().getResources().getDimension(R.dimen.f36462bl);
        this.DEFAULT_AVATAR_NODE_MARGIN_END = h.a(new z(this));
        this.DEFAULT_TEXT_NODE_MARGIN_END = h.a(new a0(this));
        this.f100082m = getContext().getResources().getColor(R.color.BW_0_Alpha_0_1);
        this.f100091v = Integer.MAX_VALUE;
        this.f100094y = "";
        setOrientation(0);
        setGravity(8388629);
        oc0 oc0Var = oc0.f120146a;
        boolean z16 = oc0Var.d() == 1;
        this.f100083n = z16;
        boolean z17 = oc0Var.i() == 1;
        this.f100084o = z17;
        boolean z18 = oc0Var.a() == 1;
        this.f100085p = z18;
        boolean zB = oc0Var.b();
        this.f100086q = zB;
        boolean zF = oc0Var.f();
        this.f100087r = zF;
        boolean zC = oc0Var.c();
        this.f100088s = zC;
        boolean zE = oc0Var.e();
        this.f100089t = zE;
        boolean zG = oc0Var.g();
        this.f100090u = zG;
        int iH = oc0Var.h();
        this.f100091v = iH;
        m2.j(g(), "init enableFontScale=" + z16 + ",enableDropRedDot=" + z17 + ",multilineContrlByServer=" + z18 + ",breakLineBalanced=" + zB + ",renderMaxWidthContainMargin=" + zF + ",calLineWidthWithLayoutDesiredWidth=" + zC + ",lineEllipseWithSystem=" + zE + "\uff0crenderTimecostReport=" + zG + ",renderTimecostThreshold=" + iH + '!', null);
        this.renderState = m70.ORIGINAL_CONTENT;
    }
}
