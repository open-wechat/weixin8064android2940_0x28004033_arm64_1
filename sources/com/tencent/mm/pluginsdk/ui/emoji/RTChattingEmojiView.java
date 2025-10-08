package com.tencent.mm.pluginsdk.ui.emoji;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.c4;
import is4.a;

/* loaded from: classes10.dex */
public class RTChattingEmojiView extends FrameLayout {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f180390r = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f180391d;

    /* renamed from: e, reason: collision with root package name */
    public int f180392e;

    /* renamed from: f, reason: collision with root package name */
    public int f180393f;

    /* renamed from: g, reason: collision with root package name */
    public int f180394g;

    /* renamed from: h, reason: collision with root package name */
    public int f180395h;

    /* renamed from: i, reason: collision with root package name */
    public int f180396i;

    /* renamed from: m, reason: collision with root package name */
    public ChattingEmojiView f180397m;

    /* renamed from: n, reason: collision with root package name */
    public ProgressBar f180398n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f180399o;

    /* renamed from: p, reason: collision with root package name */
    public IEmojiInfo f180400p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f180401q;

    public RTChattingEmojiView(Context context) {
        super(context);
        this.f180391d = -1;
        this.f180401q = true;
    }

    public void a() {
        this.f180392e = getContext().getResources().getDimensionPixelSize(R.dimen.f37208wm);
        this.f180393f = getContext().getResources().getDimensionPixelSize(R.dimen.f37206wk);
        this.f180395h = getContext().getResources().getDimensionPixelSize(R.dimen.f37210wo);
        this.f180396i = getContext().getResources().getDimensionPixelSize(R.dimen.f37209wn);
        ChattingEmojiView chattingEmojiView = new ChattingEmojiView(getContext(), null);
        this.f180397m = chattingEmojiView;
        chattingEmojiView.setId(R.id.sta);
        ProgressBar progressBar = new ProgressBar(getContext());
        this.f180398n = progressBar;
        progressBar.setIndeterminateDrawable(getResources().getDrawable(R.drawable.avm));
        TextView textView = new TextView(getContext());
        this.f180399o = textView;
        textView.setText(R.string.bxr);
        this.f180399o.setTextColor(getResources().getColor(R.color.f35746kn));
        int iB = a.b(getContext(), 32);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iB, iB);
        layoutParams.gravity = 17;
        addView(this.f180398n, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        addView(this.f180399o, layoutParams2);
    }

    public void b(IEmojiInfo iEmojiInfo, long j16, boolean z16) {
        c(iEmojiInfo, j16, z16, new c4("").f183299c);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.tencent.mm.api.IEmojiInfo r19, long r20, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.emoji.RTChattingEmojiView.c(com.tencent.mm.api.IEmojiInfo, long, boolean, boolean):void");
    }

    public final void d(int i16) {
        this.f180391d = i16;
        if (i16 == 0) {
            this.f180398n.setVisibility(0);
            this.f180399o.setVisibility(4);
            this.f180397m.setVisibility(4);
            setBackgroundResource(R.drawable.f38936b84);
            return;
        }
        if (i16 == 1) {
            this.f180398n.setVisibility(0);
            this.f180399o.setVisibility(4);
            this.f180397m.setVisibility(4);
            setBackgroundResource(R.drawable.n_);
            return;
        }
        if (i16 == 2) {
            this.f180397m.setVisibility(0);
            this.f180398n.setVisibility(4);
            this.f180399o.setVisibility(4);
            setBackgroundResource(R.drawable.f38936b84);
            return;
        }
        if (i16 != 3) {
            return;
        }
        Drawable drawable = getResources().getDrawable(R.drawable.emoji_download_icon_samll);
        int i17 = this.f180394g;
        drawable.setBounds(0, 0, i17, i17);
        hashCode();
        this.f180399o.setCompoundDrawables(null, drawable, null, null);
        this.f180399o.setText(R.string.bxr);
        this.f180399o.setVisibility(0);
        this.f180398n.setVisibility(4);
        this.f180397m.setVisibility(4);
        setBackgroundResource(R.drawable.n_);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18 = this.f180391d;
        if (i18 == 0 || i18 == 1 || i18 == 3) {
            IEmojiInfo iEmojiInfo = this.f180400p;
            int iMax = (iEmojiInfo == null || iEmojiInfo.getHeight() == 0) ? this.f180392e : Math.max((int) (this.f180400p.getHeight() * this.f180397m.getEmojiDensityScale()), this.f180393f);
            int i19 = this.f180392e;
            if (iMax > i19) {
                iMax = i19;
            }
            int i26 = this.f180395h;
            this.f180394g = i26;
            int i27 = this.f180393f;
            if (iMax >= i27) {
                int i28 = this.f180396i;
                if (iMax < (i26 - i28) + i27) {
                    this.f180394g = i28 + (iMax - i27);
                }
            }
        }
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public boolean performClick() {
        m2.j("MicroMsg.emoji.RTChattingEmojiView", "performClick: %s", Integer.valueOf(this.f180391d));
        int i16 = this.f180391d;
        if (i16 == 3) {
            this.f180401q = false;
            this.f180397m.z();
            return true;
        }
        if (i16 == 2) {
            return super.performClick();
        }
        return true;
    }

    public void setChattingEmojiMaxSize(int i16) {
        this.f180392e = i16;
        this.f180397m.setChattingEmojiMaxSize(i16);
    }

    public void setImageBitmap(Bitmap bitmap) {
        d(2);
        if (this.f180397m == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.setDensity(this.f180397m.getEmojiDensity());
        this.f180397m.setImageBitmap(bitmap);
    }

    public RTChattingEmojiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f180391d = -1;
        this.f180401q = true;
    }

    public RTChattingEmojiView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f180391d = -1;
        this.f180401q = true;
    }
}
