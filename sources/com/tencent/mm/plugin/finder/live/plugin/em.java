package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.gift.widget.FinderRandomAnimTextView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class em {

    /* renamed from: a */
    public final boolean f106539a;

    /* renamed from: b */
    public final boolean f106540b;

    /* renamed from: c */
    public final int f106541c;

    /* renamed from: d */
    public final TextView f106542d;

    /* renamed from: e */
    public final TextView f106543e;

    /* renamed from: f */
    public final MMPAGView f106544f;

    /* renamed from: g */
    public final FinderLiveGiftTextView f106545g;

    /* renamed from: h */
    public final FinderRandomAnimTextView f106546h;

    /* renamed from: i */
    public final View f106547i;

    /* renamed from: j */
    public final ViewGroup f106548j;

    /* renamed from: k */
    public final ViewGroup f106549k;

    /* renamed from: l */
    public final View f106550l;

    /* renamed from: m */
    public final TextView f106551m;

    public em(ViewGroup container, boolean z16, boolean z17, boolean z18, int i16) {
        ViewGroup.LayoutParams layoutParams;
        kotlin.jvm.internal.o.g(container, "container");
        this.f106539a = z17;
        this.f106540b = z18;
        this.f106541c = i16;
        TextView textView = (TextView) container.findViewById(R.id.ezs);
        this.f106542d = textView;
        TextView textView2 = (TextView) container.findViewById(R.id.ezt);
        this.f106543e = textView2;
        MMPAGView mMPAGView = (MMPAGView) container.findViewById(R.id.ezw);
        this.f106544f = mMPAGView;
        FinderLiveGiftTextView finderLiveGiftTextView = (FinderLiveGiftTextView) container.findViewById(R.id.ezr);
        this.f106545g = finderLiveGiftTextView;
        FinderRandomAnimTextView finderRandomAnimTextView = (FinderRandomAnimTextView) container.findViewById(R.id.ezq);
        this.f106546h = finderRandomAnimTextView;
        this.f106547i = container.findViewById(R.id.agx);
        this.f106548j = (ViewGroup) container.findViewById(R.id.ezv);
        this.f106549k = (ViewGroup) container.findViewById(R.id.ezu);
        this.f106550l = container.findViewById(R.id.qn4);
        this.f106551m = (TextView) container.findViewById(R.id.qn5);
        if (z18) {
            ViewGroup.LayoutParams layoutParams2 = mMPAGView != null ? mMPAGView.getLayoutParams() : null;
            if (layoutParams2 != null) {
                layoutParams2.width = (int) container.getContext().getResources().getDimension(R.dimen.cs);
            }
            layoutParams = mMPAGView != null ? mMPAGView.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = (int) container.getContext().getResources().getDimension(R.dimen.cs);
            }
            if (finderLiveGiftTextView != null) {
                finderLiveGiftTextView.setTextSize(1, 12.0f);
            }
            if (finderRandomAnimTextView != null) {
                finderRandomAnimTextView.setTextSize(12.0f);
                return;
            }
            return;
        }
        if (!z17) {
            if (z16) {
                if (textView != null) {
                    textView.setTextSize(1, 15.0f);
                }
                if (textView2 != null) {
                    textView2.setTextSize(1, 15.0f);
                }
                View viewFindViewById = container.findViewById(R.id.agx);
                layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.height = (int) container.getContext().getResources().getDimension(R.dimen.cz);
                }
            } else {
                if (textView != null) {
                    textView.setTextSize(1, 17.0f);
                }
                if (textView2 != null) {
                    textView2.setTextSize(1, 17.0f);
                }
                View viewFindViewById2 = container.findViewById(R.id.agx);
                layoutParams = viewFindViewById2 != null ? viewFindViewById2.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.height = (int) container.getContext().getResources().getDimension(R.dimen.db);
                }
            }
            if (finderLiveGiftTextView != null) {
                finderLiveGiftTextView.setTextSize(1, 22.0f);
            }
            if (finderRandomAnimTextView != null) {
                finderRandomAnimTextView.setTextSize(22.0f);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setTextSize(1, 12.0f);
        }
        if (textView2 != null) {
            textView2.setTextSize(1, 12.0f);
        }
        ViewGroup.LayoutParams layoutParams3 = mMPAGView != null ? mMPAGView.getLayoutParams() : null;
        if (layoutParams3 != null) {
            layoutParams3.width = (int) container.getContext().getResources().getDimension(R.dimen.db);
        }
        ViewGroup.LayoutParams layoutParams4 = mMPAGView != null ? mMPAGView.getLayoutParams() : null;
        if (layoutParams4 != null) {
            layoutParams4.height = (int) container.getContext().getResources().getDimension(R.dimen.db);
        }
        if (finderLiveGiftTextView != null) {
            finderLiveGiftTextView.setTextSize(1, 17.0f);
        }
        if (finderRandomAnimTextView != null) {
            finderRandomAnimTextView.setTextSize(17.0f);
        }
        ViewGroup.LayoutParams layoutParams5 = container.getLayoutParams();
        if (layoutParams5 != null) {
            layoutParams5.height = (int) container.getContext().getResources().getDimension(R.dimen.db);
        }
        View viewFindViewById3 = container.findViewById(R.id.agx);
        ViewGroup.LayoutParams layoutParams6 = viewFindViewById3 != null ? viewFindViewById3.getLayoutParams() : null;
        if (layoutParams6 != null) {
            layoutParams6.width = kn.U;
        }
        View viewFindViewById4 = container.findViewById(R.id.agx);
        layoutParams = viewFindViewById4 != null ? viewFindViewById4.getLayoutParams() : null;
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = (int) container.getContext().getResources().getDimension(R.dimen.cz);
    }
}
