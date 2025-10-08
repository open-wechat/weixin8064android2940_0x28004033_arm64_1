package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.EmojiStoreExptChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMTabView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class EmojiStoreV2TabView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f92806d;

    /* renamed from: e, reason: collision with root package name */
    public int f92807e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f92808f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f92809g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f92810h;

    /* renamed from: i, reason: collision with root package name */
    public final Matrix f92811i;

    /* renamed from: m, reason: collision with root package name */
    public MMTabView f92812m;

    /* renamed from: n, reason: collision with root package name */
    public MMTabView f92813n;

    /* renamed from: o, reason: collision with root package name */
    public h0 f92814o;

    /* renamed from: p, reason: collision with root package name */
    public final View.OnClickListener f92815p;

    /* renamed from: q, reason: collision with root package name */
    public final IListener f92816q;

    /* renamed from: com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2TabView$2, reason: invalid class name */
    public class AnonymousClass2 extends IListener<EmojiStoreExptChangeEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1836181400;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            x3.h(new g0(this));
            return false;
        }
    }

    public EmojiStoreV2TabView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f92807e = 0;
        this.f92811i = new Matrix();
        this.f92815p = new f0(this);
        this.f92816q = new AnonymousClass2(com.tencent.mm.app.b0.f50648d);
        a();
    }

    public final void a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f92809g = linearLayout;
        linearLayout.setBackgroundResource(R.color.aaw);
        this.f92809g.setId(R.id.deh);
        this.f92809g.setOrientation(0);
        addView(this.f92809g, new RelativeLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(getContext());
        this.f92810h = imageView;
        imageView.setImageMatrix(this.f92811i);
        this.f92810h.setScaleType(ImageView.ScaleType.MATRIX);
        this.f92810h.setId(R.id.dei);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, is4.a.b(getContext(), 3));
        layoutParams.addRule(8, R.id.deh);
        addView(this.f92810h, layoutParams);
        MMTabView mMTabView = new MMTabView(getContext(), 0);
        mMTabView.setTag(0);
        View.OnClickListener onClickListener = this.f92815p;
        mMTabView.setOnClickListener(onClickListener);
        this.f92812m = mMTabView;
        if (!x8.K0(com.tencent.mm.plugin.emoji.model.o.a().f92197e)) {
            this.f92812m.setText(com.tencent.mm.plugin.emoji.model.o.a().f92197e);
        } else if (com.tencent.mm.plugin.emoji.model.o.a().f92196d) {
            this.f92812m.setText(R.string.byx);
        } else {
            this.f92812m.setText(R.string.byw);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, getResources().getDimensionPixelSize(R.dimen.aci));
        layoutParams2.weight = 1.0f;
        this.f92809g.addView(this.f92812m, layoutParams2);
        MMTabView mMTabView2 = new MMTabView(getContext(), 1);
        mMTabView2.setTag(1);
        mMTabView2.setOnClickListener(onClickListener);
        this.f92813n = mMTabView2;
        mMTabView2.setText(R.string.f47058bz2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, getResources().getDimensionPixelSize(R.dimen.aci));
        layoutParams3.weight = 1.0f;
        this.f92809g.addView(this.f92813n, layoutParams3);
    }

    public int getCurentIndex() {
        return this.f92807e;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = (i18 - i16) / 2;
        this.f92806d = i26;
        Bitmap bitmap = this.f92808f;
        if ((bitmap == null || bitmap.getWidth() != i26) && i26 > 0) {
            Object[] objArr = new Object[2];
            Bitmap bitmap2 = this.f92808f;
            objArr[0] = Integer.valueOf(bitmap2 == null ? -1 : bitmap2.getWidth());
            objArr[1] = Integer.valueOf(i26);
            m2.s("MicroMsg.emoji.EmojiStoreV2TabView", "sharp width changed, from %d to %d", objArr);
            int iB = is4.a.b(getContext(), 3);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iB));
            arrayList.add(Integer.valueOf(i26));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2TabView", "initSharpBarBitmap", "(I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2TabView", "initSharpBarBitmap", "(I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            this.f92808f = bitmapCreateBitmap;
            new Canvas(this.f92808f).drawColor(getResources().getColor(R.color.aaq));
            Matrix matrix = this.f92811i;
            matrix.setTranslate(this.f92806d * (this.f92807e + 0.0f), 0.0f);
            this.f92810h.setImageMatrix(matrix);
            this.f92810h.setImageBitmap(this.f92808f);
        }
        setTo(this.f92807e);
    }

    public void setOnTabClickListener(h0 h0Var) {
        this.f92814o = h0Var;
    }

    public void setPersonTabUnReadCount(String str) {
        MMTabView mMTabView = this.f92813n;
        if (mMTabView != null) {
            mMTabView.setUnread(str);
        }
    }

    public void setTo(int i16) {
        this.f92807e = i16;
        this.f92812m.setTextColor(i16 == 0 ? getResources().getColor(R.color.aaq) : getContext().getResources().getColor(R.color.FG_0));
        this.f92813n.setTextColor(this.f92807e == 1 ? getResources().getColor(R.color.aaq) : getContext().getResources().getColor(R.color.FG_0));
    }

    public EmojiStoreV2TabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f92807e = 0;
        this.f92811i = new Matrix();
        this.f92815p = new f0(this);
        this.f92816q = new AnonymousClass2(com.tencent.mm.app.b0.f50648d);
        a();
    }
}
