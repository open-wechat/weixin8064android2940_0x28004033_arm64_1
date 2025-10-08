package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wq4.ym2;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u00016B\u001d\b\u0007\u0012\u0006\u0010H\u001a\u00020G\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010I\u00a2\u0006\u0004\bK\u0010LJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\tH\u0016R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0016\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0019\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0015R#\u0010\u001c\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0015R#\u0010\u001f\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001e\u0010\u0015R#\u0010\"\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u0015R\u001d\u0010%\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010\u0015R#\u0010(\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010\u0015R\u001d\u0010+\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010\r\u001a\u0004\b*\u0010\u0015R\u001d\u00100\u001a\u0004\u0018\u00010,8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\r\u001a\u0004\b.\u0010/R#\u00105\u001a\n \u0012*\u0004\u0018\u000101018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010\r\u001a\u0004\b3\u00104R.\u0010>\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R0\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E\u00a8\u0006M"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLiveShoppingCouponView;", "Landroid/widget/FrameLayout;", "Lqd2/k0;", "item", "Loh5/f0;", "setBgImg", "setActionButtonStateForVisitor", "setupActionButtonForList", "setupRestrict", "", "getBgColorRes", "", "e", "Loh5/g;", "getDescSize", "()F", "descSize", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "h", "getDiscount", "()Landroid/widget/TextView;", "discount", "i", "getDiscountDesc", "discountDesc", "m", "getTitle", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "n", "getRemain", "remain", "o", "getDesc", "desc", "p", "getCondition", "condition", "q", "getCouponHint", "couponHint", "r", "getRestrict", "restrict", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "s", "getRestrictIcon", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "restrictIcon", "Landroid/widget/ImageView;", "t", "getBackgroundIv", "()Landroid/widget/ImageView;", "backgroundIv", "Lcom/tencent/mm/plugin/finder/view/gc;", "value", "z", "Lcom/tencent/mm/plugin/finder/view/gc;", "getCallback", "()Lcom/tencent/mm/plugin/finder/view/gc;", "setCallback", "(Lcom/tencent/mm/plugin/finder/view/gc;)V", "callback", "Lkotlin/Function1;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ldi5/l;", "getRestrictCallback", "()Ldi5/l;", "setRestrictCallback", "(Ldi5/l;)V", "restrictCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class FinderLiveShoppingCouponView extends FrameLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public di5.l restrictCallback;

    /* renamed from: d, reason: collision with root package name */
    public int f123425d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final oh5.g descSize;

    /* renamed from: f, reason: collision with root package name */
    public boolean f123427f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f123428g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final oh5.g discount;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final oh5.g discountDesc;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final oh5.g title;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final oh5.g remain;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final oh5.g desc;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final oh5.g condition;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final oh5.g couponHint;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public final oh5.g restrict;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public final oh5.g restrictIcon;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public final oh5.g backgroundIv;

    /* renamed from: u, reason: collision with root package name */
    public qd2.k0 f123439u;

    /* renamed from: v, reason: collision with root package name */
    public final Path f123440v;

    /* renamed from: w, reason: collision with root package name */
    public final Path f123441w;

    /* renamed from: x, reason: collision with root package name */
    public final Paint f123442x;

    /* renamed from: y, reason: collision with root package name */
    public final Paint f123443y;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public gc callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingCouponView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        int i16 = R.layout.az8;
        this.f123425d = R.layout.az8;
        this.descSize = oh5.h.a(new mc(context));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yc0.a.f433692b, 0, 0);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f123427f = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.f123428g = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        i16 = this.f123427f ? R.layout.az9 : i16;
        this.f123425d = i16;
        View viewD = d(i16);
        if (viewD != null) {
            addView(viewD);
        }
        setWillNotDraw(false);
        if (!this.f123427f) {
            setBackground(null);
        }
        this.discount = oh5.h.a(new nc(this));
        this.discountDesc = oh5.h.a(new oc(this));
        this.title = oh5.h.a(new vc(this, context));
        this.remain = oh5.h.a(new pc(this));
        this.desc = oh5.h.a(new lc(this));
        this.condition = oh5.h.a(new jc(this));
        this.couponHint = oh5.h.a(new kc(this));
        this.restrict = oh5.h.a(new qc(this));
        this.restrictIcon = oh5.h.a(new sc(this));
        this.backgroundIv = oh5.h.a(new hc(this));
        this.f123440v = new Path();
        this.f123441w = new Path();
        Paint paint = new Paint();
        paint.setColor(context.getColor(R.color.f35930pw));
        paint.setStrokeWidth(is4.a.a(context, 1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        this.f123442x = paint;
        Paint paint2 = new Paint();
        paint2.setColor(context.getColor(getBgColorRes()));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        this.f123443y = paint2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getBackgroundIv() {
        return (ImageView) ((oh5.n) this.backgroundIv).getValue();
    }

    private final TextView getCondition() {
        return (TextView) ((oh5.n) this.condition).getValue();
    }

    private final TextView getCouponHint() {
        return (TextView) ((oh5.n) this.couponHint).getValue();
    }

    private final TextView getDesc() {
        return (TextView) ((oh5.n) this.desc).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getDescSize() {
        return ((Number) ((oh5.n) this.descSize).getValue()).floatValue();
    }

    private final TextView getDiscount() {
        return (TextView) ((oh5.n) this.discount).getValue();
    }

    private final TextView getDiscountDesc() {
        return (TextView) ((oh5.n) this.discountDesc).getValue();
    }

    private final TextView getRemain() {
        return (TextView) ((oh5.n) this.remain).getValue();
    }

    private final TextView getRestrict() {
        return (TextView) ((oh5.n) this.restrict).getValue();
    }

    private final WeImageView getRestrictIcon() {
        return (WeImageView) ((oh5.n) this.restrictIcon).getValue();
    }

    private final TextView getTitle() {
        return (TextView) ((oh5.n) this.title).getValue();
    }

    private final void setActionButtonStateForVisitor(qd2.k0 k0Var) {
        if (k0Var.f335598v.getInteger(21) == 0) {
            e(k0Var.I, false, false, false);
        } else {
            e(k0Var.I, true, true, false);
        }
    }

    private final void setBgImg(qd2.k0 k0Var) {
        String string = k0Var.f335598v.getString(30);
        if (string == null || string.length() == 0) {
            getBackgroundIv().setVisibility(8);
            return;
        }
        gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(k0Var.f335598v.getString(30), f40.f119622f));
        uc ucVar = new uc(this);
        cVarA.getClass();
        cVarA.f247285d = ucVar;
        cVarA.f();
    }

    private final void setupActionButtonForList(qd2.k0 k0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveShoppingCouponView", "set up action button, click_button_style = " + k0Var.f335598v.getInteger(23), null);
        View viewFindViewById = findViewById(R.id.llr);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderLiveShoppingCouponView", "setupActionButtonForList", "(Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowCouponItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderLiveShoppingCouponView", "setupActionButtonForList", "(Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowCouponItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = (TextView) findViewById(R.id.f39186es);
        textView.setMinWidth((int) textView.getResources().getDimension(R.dimen.f36539dj));
        int integer = k0Var.f335598v.getInteger(23);
        if (integer == 0) {
            textView.setTextColor(textView.getContext().getColor(R.color.BW_0_Alpha_0_7));
            textView.setBackground(null);
            textView.setText(k0Var.f335598v.getString(5));
        } else if (integer == 1) {
            f();
            textView.setText(textView.getContext().getString(R.string.f47416db3));
        } else if (integer == 2) {
            f();
            textView.setText(textView.getContext().getString(R.string.f47417db4));
        } else if (integer == 3) {
            View viewFindViewById2 = findViewById(R.id.llr);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderLiveShoppingCouponView", "setupActionButtonForList", "(Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowCouponItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderLiveShoppingCouponView", "setupActionButtonForList", "(Lcom/tencent/mm/plugin/finder/live/view/convert/ShopWindowCouponItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            textView.setTextColor(textView.getContext().getColor(R.color.BW_0_Alpha_0_7));
            textView.setMinWidth(0);
            textView.setMinimumWidth(0);
            textView.setBackground(null);
            textView.setText(textView.getContext().getString(R.string.f47418db5));
        } else if (integer == 4) {
            textView.setTextColor(textView.getContext().getColor(R.color.BW_0_Alpha_0_7));
            textView.setBackground(null);
            textView.setText(textView.getContext().getString(R.string.f47415db2));
        } else if (integer != 5) {
            textView.setMinWidth(0);
            setActionButtonStateForVisitor(k0Var);
        } else {
            f();
            textView.setText(textView.getContext().getString(R.string.db6));
        }
        String string = k0Var.f335598v.getString(5);
        if (string == null || string.length() == 0) {
            return;
        }
        textView.setText(k0Var.f335598v.getString(5));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void setupRestrict(qd2.k0 r5) {
        /*
            r4 = this;
            android.widget.TextView r0 = r4.getRestrict()
            r1 = 31
            if (r0 != 0) goto L9
            goto L12
        L9:
            wq4.ym2 r2 = r5.f335598v
            java.lang.String r2 = r2.getString(r1)
            r0.setText(r2)
        L12:
            com.tencent.mm.ui.widget.imageview.WeImageView r0 = r4.getRestrictIcon()
            if (r0 != 0) goto L19
            goto L42
        L19:
            wq4.ym2 r2 = r5.f335598v
            java.lang.String r1 = r2.getString(r1)
            r2 = 0
            if (r1 == 0) goto L2f
            int r1 = r1.length()
            r3 = 1
            if (r1 <= 0) goto L2b
            r1 = r3
            goto L2c
        L2b:
            r1 = r2
        L2c:
            if (r1 != r3) goto L2f
            goto L30
        L2f:
            r3 = r2
        L30:
            if (r3 == 0) goto L3d
            wq4.ym2 r5 = r5.f335598v
            r1 = 32
            boolean r5 = r5.getBoolean(r1)
            if (r5 == 0) goto L3d
            goto L3f
        L3d:
            r2 = 8
        L3f:
            r0.setVisibility(r2)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView.setupRestrict(qd2.k0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(qd2.k0 r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView.c(qd2.k0, boolean, boolean):void");
    }

    public View d(int i16) {
        md2.p4 p4Var = md2.p4.f304158a;
        int i17 = this.f123425d;
        md2.n4 n4Var = md2.n4.f304136f;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        kotlin.jvm.internal.o.f(layoutInflaterFrom, "from(...)");
        return p4Var.b(i17, this, false, n4Var, context, layoutInflaterFrom);
    }

    public final void e(String str, boolean z16, boolean z17, boolean z18) {
        TextView textView = (TextView) findViewById(R.id.f39186es);
        textView.setText(str);
        textView.setEnabled(z16);
        if (this.f123427f) {
            textView.setWidth((int) textView.getContext().getResources().getDimension(R.dimen.f36468bp));
            if (!z16) {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
                textView.setBackgroundResource(R.drawable.clx);
                return;
            } else if (z17) {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35393an));
                textView.setBackgroundResource(R.drawable.a8d);
                return;
            } else {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35933pz));
                textView.setBackgroundResource(R.drawable.clx);
                return;
            }
        }
        if (z16) {
            if (z17) {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35393an));
                textView.setBackgroundResource(R.drawable.czm);
                return;
            } else {
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35933pz));
                textView.setBackground(null);
                return;
            }
        }
        if (z18) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_1_5));
            textView.setBackgroundResource(R.drawable.cr6);
        } else {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_7));
            textView.setBackground(null);
        }
    }

    public final void f() {
        TextView textView = (TextView) findViewById(R.id.f39186es);
        if (this.f123428g) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35929pv));
            textView.setBackgroundResource(R.drawable.cub);
        } else {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.aaz));
            textView.setBackgroundResource(R.drawable.czm);
        }
    }

    public final void g(TextView textView, int i16, int i17) {
        CharSequence text = textView.getText();
        Paint paint = new Paint();
        paint.setTypeface(textView.getTypeface());
        paint.setTextSize(i17);
        while (paint.measureText(text.toString()) > i16) {
            paint.setTextSize(paint.getTextSize() - is4.a.a(getContext(), 0.5f));
        }
        textView.setTextSize(0, paint.getTextSize());
    }

    public int getBgColorRes() {
        return R.color.acm;
    }

    public final gc getCallback() {
        return this.callback;
    }

    public final di5.l getRestrictCallback() {
        return this.restrictCallback;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ym2 ym2Var;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        if (!this.f123427f) {
            Path path = this.f123440v;
            path.reset();
            Path path2 = this.f123441w;
            path2.reset();
            Rect rect = new Rect();
            float fA = is4.a.a(getContext(), 8.0f);
            float fA2 = is4.a.a(getContext(), 86.0f);
            float fA3 = is4.a.a(getContext(), 6.0f);
            getDrawingRect(rect);
            path.addRoundRect(new RectF(rect), fA, fA, Path.Direction.CCW);
            qd2.k0 k0Var = this.f123439u;
            String string = (k0Var == null || (ym2Var = k0Var.f335598v) == null) ? null : ym2Var.getString(30);
            if (string == null || string.length() == 0) {
                path2.addCircle(getMeasuredWidth() - fA2, 0.0f, fA3, Path.Direction.CCW);
                path2.addCircle(getMeasuredWidth() - fA2, getMeasuredHeight(), fA3, Path.Direction.CCW);
            }
            path.op(path2, Path.Op.DIFFERENCE);
            canvas.clipPath(path);
            canvas.drawPath(path, this.f123442x);
            canvas.drawPath(path, this.f123443y);
        }
        super.onDraw(canvas);
    }

    public final void setCallback(gc gcVar) {
        this.callback = gcVar;
        findViewById(R.id.f39186es).setOnClickListener(new ic(this));
    }

    public final void setRestrictCallback(di5.l lVar) {
        this.restrictCallback = lVar;
    }
}
