package com.tencent.mm.plugin.mmsight.segment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class RecyclerThumbSeekBar extends RelativeLayout {

    /* renamed from: w */
    public static final /* synthetic */ int f140068w = 0;

    /* renamed from: d */
    public String f140069d;

    /* renamed from: e */
    public int f140070e;

    /* renamed from: f */
    public int f140071f;

    /* renamed from: g */
    public int f140072g;

    /* renamed from: h */
    public int f140073h;

    /* renamed from: i */
    public g f140074i;

    /* renamed from: m */
    public h f140075m;

    /* renamed from: n */
    public RecyclerView f140076n;

    /* renamed from: o */
    public z f140077o;

    /* renamed from: p */
    public SliderSeekBar f140078p;

    /* renamed from: q */
    public int f140079q;

    /* renamed from: r */
    public VideoTransPara f140080r;

    /* renamed from: s */
    public final i f140081s;

    /* renamed from: t */
    public final Runnable f140082t;

    /* renamed from: u */
    public final t2 f140083u;

    /* renamed from: v */
    public final k1 f140084v;

    public RecyclerThumbSeekBar(Context context) {
        super(context);
        this.f140071f = -1;
        this.f140081s = new i(4, new q(this));
        this.f140082t = new s(this);
        this.f140083u = new v(this);
        this.f140084v = new w(this);
        e();
    }

    public static int a(RecyclerThumbSeekBar recyclerThumbSeekBar, int i16) {
        z zVar = recyclerThumbSeekBar.f140077o;
        if (zVar == null) {
            throw new IllegalStateException("recyclerAdapter is null");
        }
        if (recyclerThumbSeekBar.f140071f <= 0) {
            throw new IllegalStateException("durationMs <= 0");
        }
        zVar.getItemCount();
        return (int) (Math.min(Math.max(0.0f, i16 / recyclerThumbSeekBar.f140071f), 1.0f) * recyclerThumbSeekBar.f140073h * (recyclerThumbSeekBar.f140077o.getItemCount() - 2));
    }

    private void setViewWidth(int i16) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = i16;
        setLayoutParams(layoutParams);
    }

    public float b() {
        SliderSeekBar sliderSeekBar = this.f140078p;
        if (sliderSeekBar == null) {
            return 0.0f;
        }
        float fD = d(sliderSeekBar.getRightSliderBound(), true);
        this.f140078p.getRightSliderBound();
        Math.round(this.f140071f * fD);
        return fD;
    }

    public float c() {
        SliderSeekBar sliderSeekBar = this.f140078p;
        if (sliderSeekBar == null) {
            return 0.0f;
        }
        float fD = d(sliderSeekBar.getLeftSliderBound(), false);
        this.f140078p.getLeftSliderBound();
        Math.round(this.f140071f * fD);
        return fD;
    }

    public final float d(int i16, boolean z16) {
        RecyclerView recyclerView;
        if (this.f140077o == null || (recyclerView = this.f140076n) == null) {
            return 0.0f;
        }
        View viewJ0 = recyclerView.j0(i16, 0.0f);
        if (viewJ0 == null) {
            m2.s("RecyclerThumbSeekBar", "getPositionInTotalRange x[%d] isEnd[%b], view is null.", Integer.valueOf(i16), Boolean.valueOf(z16));
            return 0.0f;
        }
        int iT0 = this.f140076n.t0(viewJ0);
        int itemCount = this.f140077o.getItemCount();
        if (iT0 < 1) {
            return 0.0f;
        }
        if (iT0 >= itemCount - 1) {
            return 1.0f;
        }
        return ((iT0 - 1) + ((i16 - viewJ0.getLeft()) / viewJ0.getWidth())) / (itemCount - 2);
    }

    public final void e() {
        this.f140076n = new RecyclerView(getContext(), null);
        this.f140076n.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f140076n.setHasFixedSize(true);
        is4.a.h(getContext(), R.dimen.ad_);
        this.f140079q = is4.a.h(getContext(), R.dimen.ad9);
        addView(this.f140076n, new RelativeLayout.LayoutParams(-1, -1));
        this.f140078p = new SliderSeekBar(getContext(), null);
        addView(this.f140078p, new RelativeLayout.LayoutParams(-1, -1));
        this.f140078p.setOnSliderTouchListener(this.f140084v);
        this.f140076n.f(this.f140083u);
    }

    public void f(String str) {
        m2.j("RecyclerThumbSeekBar", "initAsync %s", str);
        if (x8.K0(str) || !w6.k(str)) {
            x3.h(new u(this));
        } else {
            this.f140069d = str;
            post(this.f140082t);
        }
    }

    public void g() {
        a0 a0Var;
        this.f140071f = -1;
        this.f140069d = null;
        i iVar = this.f140081s;
        if (iVar != null) {
            iVar.b();
        }
        z zVar = this.f140077o;
        if (zVar != null && (a0Var = zVar.f140308d) != null) {
            q3[] q3VarArr = a0Var.f140175c;
            if (q3VarArr != null && q3VarArr.length != 0) {
                for (int i16 = 0; i16 < q3VarArr.length; i16++) {
                    q3 q3Var = q3VarArr[i16];
                    if (q3Var != null) {
                        q3Var.getSerial().f220771b.g();
                        q3VarArr[i16] = null;
                    }
                }
            }
            this.f140077o.f140308d = null;
            this.f140077o = null;
        }
        SliderSeekBar sliderSeekBar = this.f140078p;
        if (sliderSeekBar != null) {
            sliderSeekBar.d();
        }
    }

    public int getDurationMs() {
        return this.f140071f;
    }

    public int getRightSliderPosition() {
        return this.f140078p.getRightSliderBound();
    }

    public void setCurrentCursorPosition(float f16) {
        SliderSeekBar sliderSeekBar = this.f140078p;
        float left = 0.0f;
        if (this.f140077o != null && this.f140076n != null) {
            float itemCount = (r1.getItemCount() - 2) * f16;
            int iFloor = (int) Math.floor(itemCount);
            float f17 = itemCount - iFloor;
            h3 h3VarO0 = this.f140076n.o0(iFloor + 1);
            if (h3VarO0 != null) {
                View view = h3VarO0.itemView;
                left = (view.getLeft() + (view.getWidth() * f17)) / getWidth();
            }
        }
        sliderSeekBar.setCursorPos(left);
    }

    public void setOnPreparedListener(g gVar) {
        this.f140074i = gVar;
    }

    public void setThumbBarSeekListener(h hVar) {
        this.f140075m = hVar;
    }

    public void setVideoTransPara(VideoTransPara videoTransPara) {
        this.f140080r = videoTransPara;
        if (videoTransPara.f66757h <= videoTransPara.f66758i) {
            this.f140078p.f140138f = true;
        }
    }

    public RecyclerThumbSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f140071f = -1;
        this.f140081s = new i(4, new q(this));
        this.f140082t = new s(this);
        this.f140083u = new v(this);
        this.f140084v = new w(this);
        e();
    }

    public RecyclerThumbSeekBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140071f = -1;
        this.f140081s = new i(4, new q(this));
        this.f140082t = new s(this);
        this.f140083u = new v(this);
        this.f140084v = new w(this);
        e();
    }
}
