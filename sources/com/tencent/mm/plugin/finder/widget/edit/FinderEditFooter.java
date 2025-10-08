package com.tencent.mm.plugin.finder.widget.edit;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.t5;
import com.tencent.mm.pluginsdk.ui.k0;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import gp2.a;
import gp2.b;
import gp2.c;
import gz.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0002B\u001d\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B%\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0004\b\u000f\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\t\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/finder/widget/edit/FinderEditFooter;", "Lcom/tencent/mm/ui/widget/InputPanelLinearLayout;", "Lgp2/a;", "alignModeChangeListener", "Loh5/f0;", "setAlignModeChangeListener", "Lcom/tencent/mm/pluginsdk/ui/k0;", "smileyTextListener", "setSmileyTextOperationListener", "", "getCurrentAlignMode", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderEditFooter extends InputPanelLinearLayout {

    /* renamed from: o */
    public static final /* synthetic */ int f128744o = 0;

    /* renamed from: f */
    public ImageButton f128745f;

    /* renamed from: g */
    public ImageButton f128746g;

    /* renamed from: h */
    public ChatFooterPanel f128747h;

    /* renamed from: i */
    public int f128748i;

    /* renamed from: m */
    public a f128749m;

    /* renamed from: n */
    public int f128750n;

    public FinderEditFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f128748i = 101;
        this.f128750n = 201;
        b();
    }

    @Override // com.tencent.mm.ui.widget.InputPanelLinearLayout, y45.v
    public void C2(boolean z16, int i16) {
        super.C2(z16, i16);
        if (!z16) {
            if (this.f128750n == 201) {
                ChatFooterPanel chatFooterPanel = this.f128747h;
                if (chatFooterPanel != null) {
                    chatFooterPanel.setVisibility(8);
                    return;
                } else {
                    o.o("smileyPanel");
                    throw null;
                }
            }
            return;
        }
        this.f128750n = 201;
        ImageButton imageButton = this.f128745f;
        if (imageButton == null) {
            o.o("emojiBtn");
            throw null;
        }
        imageButton.setImageResource(R.raw.icons_outlined_emoji);
        ChatFooterPanel chatFooterPanel2 = this.f128747h;
        if (chatFooterPanel2 != null) {
            chatFooterPanel2.setVisibility(0);
        } else {
            o.o("smileyPanel");
            throw null;
        }
    }

    public final void b() {
        View.inflate(getContext(), R.layout.ag9, this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.m7o);
        View viewFindViewById = findViewById(R.id.d_r);
        o.f(viewFindViewById, "findViewById(...)");
        ImageButton imageButton = (ImageButton) viewFindViewById;
        this.f128745f = imageButton;
        imageButton.setOnClickListener(new b(this));
        View viewFindViewById2 = findViewById(R.id.sc);
        o.f(viewFindViewById2, "findViewById(...)");
        ImageButton imageButton2 = (ImageButton) viewFindViewById2;
        this.f128746g = imageButton2;
        imageButton2.setOnClickListener(new c(this));
        ChatFooterPanel chatFooterPanelAa = ((b0) t5.a()).aa(getContext());
        this.f128747h = chatFooterPanelAa;
        chatFooterPanelAa.setEntranceScene(0);
        ChatFooterPanel chatFooterPanel = this.f128747h;
        if (chatFooterPanel == null) {
            o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel.setSearchSource(4);
        ChatFooterPanel chatFooterPanel2 = this.f128747h;
        if (chatFooterPanel2 == null) {
            o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel2.setVisibility(8);
        ChatFooterPanel chatFooterPanel3 = this.f128747h;
        if (chatFooterPanel3 == null) {
            o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel3.setBackgroundResource(R.drawable.lt);
        ChatFooterPanel chatFooterPanel4 = this.f128747h;
        if (chatFooterPanel4 == null) {
            o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel4.c();
        int iG = d2.g(getContext());
        ChatFooterPanel chatFooterPanel5 = this.f128747h;
        if (chatFooterPanel5 != null) {
            linearLayout.addView(chatFooterPanel5, -1, iG);
        } else {
            o.o("smileyPanel");
            throw null;
        }
    }

    /* renamed from: getCurrentAlignMode, reason: from getter */
    public final int getF128748i() {
        return this.f128748i;
    }

    public final void setAlignModeChangeListener(a alignModeChangeListener) {
        o.g(alignModeChangeListener, "alignModeChangeListener");
        this.f128749m = alignModeChangeListener;
    }

    public final void setSmileyTextOperationListener(k0 smileyTextListener) {
        o.g(smileyTextListener, "smileyTextListener");
        ChatFooterPanel chatFooterPanel = this.f128747h;
        if (chatFooterPanel != null) {
            chatFooterPanel.setOnTextOperationListener(smileyTextListener);
        } else {
            o.o("smileyPanel");
            throw null;
        }
    }

    public FinderEditFooter(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f128748i = 101;
        this.f128750n = 201;
        b();
    }
}
