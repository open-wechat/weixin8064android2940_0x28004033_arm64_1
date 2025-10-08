package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.BaseEmojiView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes10.dex */
public class LuckyMoneyTextInputView extends LinearLayout implements a6 {

    /* renamed from: d, reason: collision with root package name */
    public MMEditText f138017d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f138018e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f138019f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f138020g;

    /* renamed from: h, reason: collision with root package name */
    public BaseEmojiView f138021h;

    /* renamed from: i, reason: collision with root package name */
    public nj f138022i;

    /* renamed from: m, reason: collision with root package name */
    public View.OnClickListener f138023m;

    public LuckyMoneyTextInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bv8, (ViewGroup) this, true);
        this.f138017d = (MMEditText) viewInflate.findViewById(R.id.j6x);
        this.f138018e = (TextView) viewInflate.findViewById(R.id.j6z);
        this.f138019f = (LinearLayout) viewInflate.findViewById(R.id.j0o);
        this.f138020g = (ImageView) viewInflate.findViewById(R.id.j0p);
        this.f138021h = (BaseEmojiView) viewInflate.findViewById(R.id.j0n);
        this.f138017d.setOnFocusChangeListener(new go(this));
        this.f138019f.setOnClickListener(new ho(this));
        this.f138019f.setVisibility(8);
        this.f138020g.setContentDescription(viewInflate.getContext().getString(R.string.gj7));
        this.f138017d.setMaxLines(Integer.MAX_VALUE);
        this.f138017d.setFilters(new InputFilter[0]);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void a() {
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void b() {
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public String d(int i16) {
        return null;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int e() {
        return 0;
    }

    public void f(boolean z16) {
        if (z16) {
            this.f138019f.setVisibility(8);
            return;
        }
        this.f138019f.setVisibility(0);
        this.f138020g.setVisibility(0);
        this.f138021h.setVisibility(8);
    }

    public void g(IEmojiInfo iEmojiInfo) {
        this.f138019f.setTag("delete");
        this.f138020g.setVisibility(8);
        this.f138021h.setVisibility(0);
        this.f138021h.setEmojiInfo(iEmojiInfo);
    }

    public String getInput() {
        return this.f138017d.getText().toString();
    }

    public int getInputViewId() {
        return getId();
    }

    public void setHintText(String str) {
        this.f138017d.setHint(str);
    }

    public void setOnInputValidChangerListener(nj njVar) {
        this.f138022i = njVar;
    }

    public void setTitle(String str) {
        this.f138018e.setText(str);
    }

    public void setmOnEmojiSelectClickListener(View.OnClickListener onClickListener) {
        this.f138023m = onClickListener;
    }
}
