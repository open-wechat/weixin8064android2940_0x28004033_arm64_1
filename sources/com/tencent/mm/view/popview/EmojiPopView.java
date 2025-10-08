package com.tencent.mm.view.popview;

import a75.h;
import a75.i;
import a75.j;
import a75.k;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import bq.t;
import bq.v;
import com.tencent.mm.R;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d4;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.l4;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.widget.dialog.r3;
import du1.g;
import is4.a;
import java.util.Collections;
import java.util.List;
import rg0.j1;
import ru1.m;
import tw4.e1;

/* loaded from: classes10.dex */
public class EmojiPopView extends AbstractPopView implements u0 {
    public final Runnable A;

    /* renamed from: f */
    public EmojiStatusView f200322f;

    /* renamed from: g */
    public ProgressBar f200323g;

    /* renamed from: h */
    public View f200324h;

    /* renamed from: i */
    public View f200325i;

    /* renamed from: m */
    public View f200326m;

    /* renamed from: n */
    public View f200327n;

    /* renamed from: o */
    public View f200328o;

    /* renamed from: p */
    public TextView f200329p;

    /* renamed from: q */
    public TextView f200330q;

    /* renamed from: r */
    public WindowManager.LayoutParams f200331r;

    /* renamed from: s */
    public int f200332s;

    /* renamed from: t */
    public String f200333t;

    /* renamed from: u */
    public EmojiInfo f200334u;

    /* renamed from: v */
    public String f200335v;

    /* renamed from: w */
    public g f200336w;

    /* renamed from: x */
    public int f200337x;

    /* renamed from: y */
    public boolean f200338y;

    /* renamed from: z */
    public r3 f200339z;

    public EmojiPopView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void e(EmojiPopView emojiPopView) {
        m2.j("MicroMsg.EmojiPopView", "top: %s, %s, %s", emojiPopView.f200333t, Integer.valueOf(emojiPopView.f200332s), Boolean.valueOf(emojiPopView.f200338y));
        if (emojiPopView.f200338y) {
            return;
        }
        int i16 = emojiPopView.f200332s;
        if (i16 == 0 || i16 == 1) {
            m2.j("MicroMsg.EmojiPopView", "showLoading", null);
            emojiPopView.f200338y = true;
            emojiPopView.postDelayed(emojiPopView.A, 100L);
            emojiPopView.f200336w = new g(emojiPopView.f200332s, 3, Collections.singletonList(emojiPopView.f200333t), null);
            j1.n().f345592b.g(emojiPopView.f200336w);
        }
    }

    @Override // com.tencent.mm.view.popview.AbstractPopView
    public void a() {
        f();
        super.a();
    }

    @Override // com.tencent.mm.view.popview.AbstractPopView
    public void d(View view) {
        c(view.getContext());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f200331r.x = iArr[0] - ((getMeasuredWidth() - view.getMeasuredWidth()) / 2);
        this.f200331r.y = (iArr[1] - getMeasuredHeight()) - this.f200321e;
        int i16 = getResources().getDisplayMetrics().widthPixels;
        int measuredWidth = iArr[0] + (view.getMeasuredWidth() / 2);
        if (measuredWidth < getWidth() / 2) {
            this.f200331r.x = measuredWidth - a.b(getContext(), 32);
            this.f200324h.setBackgroundResource(R.drawable.emoji_left_popup_bg);
            this.f200327n.setBackgroundResource(R.drawable.emoji_left_popup_left_bg);
            this.f200328o.setBackgroundResource(R.drawable.emoji_left_popup_right_bg);
            this.f200329p.setBackgroundResource(R.drawable.emoji_left_popup_option_all_bg);
            return;
        }
        if ((getWidth() / 2) + measuredWidth <= i16) {
            this.f200324h.setBackgroundResource(R.drawable.emoji_popup_bg);
            this.f200327n.setBackgroundResource(R.drawable.emoji_popup_left_bg);
            this.f200328o.setBackgroundResource(R.drawable.emoji_popup_right_bg);
            this.f200329p.setBackgroundResource(R.drawable.emoji_popup_option_all_bg);
            return;
        }
        this.f200331r.x = (measuredWidth + a.b(getContext(), 32)) - getMeasuredWidth();
        this.f200324h.setBackgroundResource(R.drawable.emoji_right_popup_bg);
        this.f200327n.setBackgroundResource(R.drawable.emoji_right_popup_left_bg);
        this.f200328o.setBackgroundResource(R.drawable.emoji_right_popup_right_bg);
        this.f200329p.setBackgroundResource(R.drawable.emoji_right_popup_option_all_bg);
    }

    public final void f() {
        m2.j("MicroMsg.EmojiPopView", "hideLoading", null);
        this.f200338y = false;
        removeCallbacks(this.A);
        r3 r3Var = this.f200339z;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }

    public final void g() {
        e1.z(getContext(), getContext().getString(R.string.c0c), "", "", getContext().getString(R.string.vj), null, null);
    }

    @Override // com.tencent.mm.view.popview.AbstractPopView
    /* renamed from: getWindowLayoutParams */
    public WindowManager.LayoutParams getF200345n() {
        return this.f200331r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (a3.q()) {
            j1.n().f345592b.s(698, this);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        List listSingletonList = Collections.singletonList(this.f200333t);
        m2.j("MicroMsg.EmojiPopView", "onSceneEnd: %s, %s, %s, %s", Integer.valueOf(i16), Integer.valueOf(i17), this.f200333t, Integer.valueOf(this.f200332s));
        g gVar = this.f200336w;
        if (gVar == null || n1Var != gVar) {
            return;
        }
        int i18 = gVar.f216074g;
        if (i18 == 3) {
            if (i16 != 0 || i17 != 0) {
                g();
                f();
                return;
            }
            if (this.f200332s == 0) {
                t.g().n(true);
                t.g().l(true);
            } else {
                t.g().m(true);
            }
            r4.f().c().m3(this.f200332s, listSingletonList);
            d4.f183316j.g();
            a();
            return;
        }
        if (i18 == 2) {
            if (i16 != 0 || i17 != 0) {
                g();
                f();
                return;
            }
            if (this.f200332s == 0) {
                t.g().n(true);
                t.g().l(true);
            } else {
                t.g().m(true);
            }
            r4.f().c().J1(listSingletonList, this.f200332s);
            d4 d4Var = d4.f183316j;
            if (d4Var.e() || l4.f183600d.da()) {
                d4Var.g();
            }
            v.f17352a.a(true);
            a();
        }
    }

    public void setEmojiInfo(EmojiInfo emojiInfo) {
        if (emojiInfo == null) {
            this.f200322f.setVisibility(4);
            this.f200323g.setVisibility(0);
            m2.j("MicroMsg.EmojiPopView", "emoji is null. set null", null);
        } else {
            if (emojiInfo.getMd5().equals(this.f200333t)) {
                return;
            }
            this.f200333t = emojiInfo.getMd5();
            this.f200334u = emojiInfo;
            this.f200322f.setStatusListener(new k(this));
            this.f200322f.setEmojiInfo(emojiInfo);
            if (m.f349666b) {
                this.f200330q.setText(emojiInfo.field_meanings);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setPopupType(int r26) {
        /*
            Method dump skipped, instructions count: 1379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.popview.EmojiPopView.setPopupType(int):void");
    }

    public EmojiPopView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f200332s = -1;
        this.f200337x = 0;
        this.f200338y = false;
        this.A = new a75.g(this);
        View.inflate(context, R.layout.a78, this);
        this.f200324h = findViewById(R.id.dd6);
        this.f200322f = (EmojiStatusView) findViewById(R.id.h88);
        this.f200323g = (ProgressBar) findViewById(R.id.lbi);
        this.f200325i = findViewById(R.id.dda);
        this.f200326m = findViewById(R.id.dd8);
        this.f200327n = findViewById(R.id.dd_);
        this.f200328o = findViewById(R.id.dd7);
        this.f200329p = (TextView) findViewById(R.id.dd9);
        this.f200330q = (TextView) findViewById(R.id.ddb);
        setBackground(null);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(2, 262400, 1);
        this.f200331r = layoutParams;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.gravity = 8388659;
        this.f200327n.setOnClickListener(new h(this));
        this.f200328o.setOnClickListener(new i(this));
        this.f200329p.setOnClickListener(new j(this));
        if (a3.q()) {
            j1.n().f345592b.a(698, this);
        }
    }
}
