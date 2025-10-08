package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.BasePanelKeybordLayout;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class LuckyMoneyWishFooter extends BasePanelKeybordLayout {

    /* renamed from: n, reason: collision with root package name */
    public final MMActivity f138024n;

    /* renamed from: o, reason: collision with root package name */
    public ImageButton f138025o;

    /* renamed from: p, reason: collision with root package name */
    public MMEditText f138026p;

    /* renamed from: q, reason: collision with root package name */
    public Button f138027q;

    /* renamed from: r, reason: collision with root package name */
    public ChatFooterPanel f138028r;

    /* renamed from: s, reason: collision with root package name */
    public int f138029s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f138030t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f138031u;

    public LuckyMoneyWishFooter(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f138029s = 0;
        this.f138030t = false;
        this.f138031u = true;
        MMActivity mMActivity = (MMActivity) context;
        this.f138024n = mMActivity;
        ViewGroup viewGroup = (ViewGroup) View.inflate(mMActivity, R.layout.bva, this);
        this.f138027q = (Button) viewGroup.findViewById(R.id.j7g);
        i(false);
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(R.id.j7f);
        this.f138025o = imageButton;
        imageButton.setOnClickListener(new mo(this));
        MMEditText mMEditText = (MMEditText) viewGroup.findViewById(R.id.j7d);
        this.f138026p = mMEditText;
        mMEditText.setOnTouchListener(new no(this));
        if (com.tencent.mm.pluginsdk.ui.chat.t5.a() == null) {
            this.f138028r = new com.tencent.mm.pluginsdk.ui.chat.e5(mMActivity);
            return;
        }
        ChatFooterPanel chatFooterPanelAa = ((gz.b0) com.tencent.mm.pluginsdk.ui.chat.t5.a()).aa(getContext());
        this.f138028r = chatFooterPanelAa;
        chatFooterPanelAa.setEntranceScene(0);
        this.f138028r.setVisibility(8);
        ((LinearLayout) findViewById(R.id.m7g)).addView(this.f138028r, -1, 0);
        this.f138028r.c();
        this.f138028r.i();
        this.f138028r.setOnTextOperationListener(new oo(this));
    }

    @Override // com.tencent.mm.ui.KeyboardLinearLayout
    public void e(int i16) {
        super.e(i16);
    }

    @Override // com.tencent.mm.ui.BasePanelKeybordLayout
    public List<View> getPanelView() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f138028r);
        return arrayList;
    }

    public final void i(boolean z16) throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.f34690d1);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.f34695d6);
        animationLoadAnimation.setDuration(150L);
        animationLoadAnimation2.setDuration(150L);
        Button button = this.f138027q;
        if (button == null) {
            return;
        }
        if (z16) {
            if (button.getVisibility() == 8 || this.f138027q.getVisibility() == 4) {
                return;
            }
            this.f138027q.startAnimation(animationLoadAnimation2);
            this.f138027q.setVisibility(8);
            return;
        }
        if (button.getVisibility() == 0 || this.f138027q.getVisibility() == 0) {
            return;
        }
        this.f138027q.startAnimation(animationLoadAnimation);
        this.f138027q.setVisibility(0);
    }

    public final void j() {
        int i16 = this.f138029s;
        MMActivity mMActivity = this.f138024n;
        if (i16 == 0) {
            this.f138026p.requestFocus();
            mMActivity.getWindow().setSoftInputMode(16);
            mMActivity.showVKB();
            this.f138028r.postDelayed(new ko(this), 200L);
            return;
        }
        this.f138026p.requestFocus();
        mMActivity.getWindow().setSoftInputMode(32);
        mMActivity.hideVKB();
        this.f138028r.i();
        this.f138028r.postDelayed(new lo(this), 200L);
        ViewGroup.LayoutParams layoutParams = this.f138028r.getLayoutParams();
        if ((layoutParams == null || layoutParams.height > 0) && !(layoutParams != null && com.tencent.mm.sdk.platformtools.d2.j(getContext()) && this.f138031u)) {
            return;
        }
        layoutParams.height = com.tencent.mm.sdk.platformtools.d2.g(getContext());
        this.f138028r.setLayoutParams(layoutParams);
        this.f138031u = false;
    }

    public void setHint(String str) {
        this.f138026p.setHint(str);
    }

    public void setMaxLength(int i16) {
        this.f138026p.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i16)});
    }

    public void setModeClick(boolean z16) {
        this.f138030t = z16;
    }

    public void setOnEditTouchListener(qo qoVar) {
    }

    public void setOnSmileyShowListener(so soVar) {
    }

    public void setOnWishSendImp(ro roVar) {
        this.f138027q.setOnClickListener(new po(this, roVar));
    }

    public void setText(String str) {
        MMEditText mMEditText = this.f138026p;
        if (mMEditText != null) {
            mMEditText.setText("");
            this.f138026p.m(str);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        this.f138029s = 0;
        boolean z16 = i16 == 0;
        if (this.f138028r != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "showState " + z16, null);
            if (z16) {
                j();
                this.f138031u = false;
            } else {
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.c4.b(true);
                this.f138028r.setVisibility(8);
                this.f138025o.setImageResource(R.raw.icons_outlined_emoji);
                this.f138024n.hideVKB();
                setModeClick(true);
                requestLayout();
            }
        }
        super.setVisibility(i16);
    }
}
