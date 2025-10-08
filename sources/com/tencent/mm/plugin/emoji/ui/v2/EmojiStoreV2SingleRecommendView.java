package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.EmotionStateChangeEvent;
import com.tencent.mm.plugin.emoji.model.t0;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.ad;
import dl.u4;
import java.util.ArrayList;
import rg0.j1;
import wq4.xf0;

/* loaded from: classes10.dex */
public class EmojiStoreV2SingleRecommendView extends ChatFooterPanel.RecommendView implements t0, View.OnClickListener {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f92791t = 0;

    /* renamed from: d, reason: collision with root package name */
    public ViewGroup f92792d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f92793e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f92794f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f92795g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f92796h;

    /* renamed from: i, reason: collision with root package name */
    public Button f92797i;

    /* renamed from: m, reason: collision with root package name */
    public ProgressBar f92798m;

    /* renamed from: n, reason: collision with root package name */
    public String f92799n;

    /* renamed from: o, reason: collision with root package name */
    public EmojiGroupInfo f92800o;

    /* renamed from: p, reason: collision with root package name */
    public du1.l f92801p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f92802q;

    /* renamed from: r, reason: collision with root package name */
    public final q3 f92803r;

    /* renamed from: s, reason: collision with root package name */
    public final IListener f92804s;

    public EmojiStoreV2SingleRecommendView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f92802q = true;
        this.f92803r = new e0(this);
        this.f92804s = new IListener<EmotionStateChangeEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2SingleRecommendView.2
            {
                this.__eventId = 449099204;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                EmotionStateChangeEvent emotionStateChangeEvent = (EmotionStateChangeEvent) iEvent;
                if (!(emotionStateChangeEvent instanceof EmotionStateChangeEvent)) {
                    return false;
                }
                String str = emotionStateChangeEvent.f51454g.f214209d;
                int i16 = EmojiStoreV2SingleRecommendView.f92791t;
                EmojiStoreV2SingleRecommendView emojiStoreV2SingleRecommendView = EmojiStoreV2SingleRecommendView.this;
                emojiStoreV2SingleRecommendView.getClass();
                u4 u4Var = emotionStateChangeEvent.f51454g;
                if (x8.K0(u4Var.f214206a) || !u4Var.f214206a.equalsIgnoreCase(emojiStoreV2SingleRecommendView.f92799n)) {
                    return false;
                }
                String str2 = u4Var.f214206a;
                int i17 = u4Var.f214207b;
                int i18 = u4Var.f214208c;
                q3 q3Var = emojiStoreV2SingleRecommendView.f92803r;
                if (i17 == 6) {
                    Message messageObtain = Message.obtain();
                    messageObtain.getData().putString("product_id", str2);
                    messageObtain.getData().putInt("progress", i18);
                    messageObtain.what = 131075;
                    if (q3Var == null) {
                        return false;
                    }
                    q3Var.sendMessage(messageObtain);
                    return false;
                }
                m2.j("MicroMsg.emoji.EmojiStoreV2SingleRecommendView", "product status:%d", Integer.valueOf(i17));
                Message messageObtain2 = Message.obtain();
                messageObtain2.getData().putString("product_id", str2);
                messageObtain2.getData().putInt("status", i17);
                messageObtain2.what = 131076;
                if (q3Var == null) {
                    return false;
                }
                q3Var.sendMessage(messageObtain2);
                return false;
            }
        };
        a();
    }

    private void setTitleName(EmojiGroupInfo emojiGroupInfo) {
        Button button = this.f92797i;
        if (button != null) {
            int i16 = emojiGroupInfo.field_buttonType;
            if (i16 == 1) {
                button.setVisibility(0);
                this.f92797i.setText(R.string.byn);
            } else if (i16 != 2) {
                button.setVisibility(8);
            } else {
                button.setVisibility(0);
                this.f92797i.setText(R.string.f48355gv4);
            }
        }
        if (!x8.K0(emojiGroupInfo.field_packName)) {
            this.f92795g.setText(emojiGroupInfo.field_packName);
        }
        if (this.f92796h != null) {
            if (x8.K0(emojiGroupInfo.field_recommandWord)) {
                this.f92796h.setVisibility(8);
            } else {
                this.f92796h.setVisibility(0);
                this.f92796h.setText(emojiGroupInfo.field_recommandWord);
            }
        }
    }

    @Override // com.tencent.mm.plugin.emoji.model.t0
    public void J0(boolean z16) {
    }

    public final void a() {
        if (this.f92802q) {
            this.f92792d = (ViewGroup) ad.b(getContext()).inflate(R.layout.a87, this);
        } else {
            this.f92792d = (ViewGroup) ad.b(getContext()).inflate(R.layout.a88, this);
        }
        this.f92793e = (ImageView) this.f92792d.findViewById(R.id.dai);
        this.f92794f = (ImageView) this.f92792d.findViewById(R.id.dbh);
        this.f92795g = (TextView) this.f92792d.findViewById(R.id.deq);
        this.f92796h = (TextView) this.f92792d.findViewById(R.id.deu);
        this.f92797i = (Button) this.f92792d.findViewById(R.id.db6);
        this.f92798m = (ProgressBar) this.f92792d.findViewById(R.id.db7);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f92804s.alive();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleRecommendView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view == this.f92793e) {
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().b().S0(this.f92799n);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12068, 2, this.f92799n, Integer.valueOf(this.f92800o.field_recommandType));
        } else {
            ViewGroup viewGroup = this.f92792d;
            hu1.r rVar = hu1.r.f265228a;
            if (view == viewGroup) {
                xf0 xf0VarA = new pt1.i(this.f92800o.y0()).a(true);
                String str = xf0VarA.f414252d;
                boolean z16 = x8.f182599a;
                hu1.a0 a0Var = new hu1.a0(str != null ? str : "", xf0VarA, null);
                a0Var.f383223f = 108;
                a0Var.f383170a = 8;
                rVar.a(getContext(), a0Var);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12068, 4, this.f92799n, Integer.valueOf(this.f92800o.field_recommandType));
            } else if (view == this.f92797i) {
                EmojiGroupInfo emojiGroupInfo = this.f92800o;
                int i16 = emojiGroupInfo.field_buttonType;
                if (i16 == 1) {
                    this.f92801p = new du1.l(this.f92799n);
                    j1.n().f345592b.g(this.f92801p);
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var.c(12068, 3, this.f92799n, Integer.valueOf(this.f92800o.field_recommandType));
                    g0Var.c(12066, 0, 8, "", this.f92799n);
                } else if (i16 == 2) {
                    xf0 xf0VarA2 = new pt1.i(emojiGroupInfo.y0()).a(true);
                    String str2 = xf0VarA2.f414252d;
                    boolean z17 = x8.f182599a;
                    hu1.a0 a0Var2 = new hu1.a0(str2 != null ? str2 : "", xf0VarA2, null);
                    a0Var2.f383223f = 108;
                    a0Var2.f383170a = 8;
                    rVar.a(getContext(), a0Var2);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12068, 4, this.f92799n, Integer.valueOf(this.f92800o.field_recommandType));
                } else {
                    m2.j("MicroMsg.emoji.EmojiStoreV2SingleRecommendView", "unknown buttonType do nothing.", null);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2SingleRecommendView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f92804s.dead();
    }

    @Override // com.tencent.mm.plugin.emoji.model.t0
    public void r(String str, String str2, String str3, String str4, String str5) {
        j1.n().f345592b.g(new du1.l(str, str2, str3, null, str5));
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel.RecommendView
    public void setProductID(String str) {
        this.f92799n = str;
        if (x8.K0(str)) {
            this.f92792d.setVisibility(8);
            return;
        }
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        this.f92800o = r4.f().b().r1(this.f92799n, false);
        this.f92793e.setOnClickListener(this);
        this.f92797i.setOnClickListener(this);
        this.f92792d.setOnClickListener(this);
        setTitleName(this.f92800o);
        this.f92798m.setVisibility(8);
        vu0.a aVarB = vu0.a.b();
        String str2 = this.f92800o.field_BigIconUrl;
        aVarB.h(str2, this.f92794f, cu1.f.c(this.f92799n, str2, true, new Object[0]));
    }

    public EmojiStoreV2SingleRecommendView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f92802q = true;
        this.f92803r = new e0(this);
        this.f92804s = new IListener<EmotionStateChangeEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2SingleRecommendView.2
            {
                this.__eventId = 449099204;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                EmotionStateChangeEvent emotionStateChangeEvent = (EmotionStateChangeEvent) iEvent;
                if (!(emotionStateChangeEvent instanceof EmotionStateChangeEvent)) {
                    return false;
                }
                String str = emotionStateChangeEvent.f51454g.f214209d;
                int i162 = EmojiStoreV2SingleRecommendView.f92791t;
                EmojiStoreV2SingleRecommendView emojiStoreV2SingleRecommendView = EmojiStoreV2SingleRecommendView.this;
                emojiStoreV2SingleRecommendView.getClass();
                u4 u4Var = emotionStateChangeEvent.f51454g;
                if (x8.K0(u4Var.f214206a) || !u4Var.f214206a.equalsIgnoreCase(emojiStoreV2SingleRecommendView.f92799n)) {
                    return false;
                }
                String str2 = u4Var.f214206a;
                int i17 = u4Var.f214207b;
                int i18 = u4Var.f214208c;
                q3 q3Var = emojiStoreV2SingleRecommendView.f92803r;
                if (i17 == 6) {
                    Message messageObtain = Message.obtain();
                    messageObtain.getData().putString("product_id", str2);
                    messageObtain.getData().putInt("progress", i18);
                    messageObtain.what = 131075;
                    if (q3Var == null) {
                        return false;
                    }
                    q3Var.sendMessage(messageObtain);
                    return false;
                }
                m2.j("MicroMsg.emoji.EmojiStoreV2SingleRecommendView", "product status:%d", Integer.valueOf(i17));
                Message messageObtain2 = Message.obtain();
                messageObtain2.getData().putString("product_id", str2);
                messageObtain2.getData().putInt("status", i17);
                messageObtain2.what = 131076;
                if (q3Var == null) {
                    return false;
                }
                q3Var.sendMessage(messageObtain2);
                return false;
            }
        };
        a();
    }
}
